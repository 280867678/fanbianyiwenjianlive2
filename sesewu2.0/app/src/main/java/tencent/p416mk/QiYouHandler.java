package tencent.p416mk;

import com.qq.ssw.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import tencent.p127dc.C1520c0;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;

/* renamed from: tencent.mk.a */
/* loaded from: classes.dex */
public final class QiYouHandler {

    /* renamed from: a */
    public static final QiYouHandler f13900a = new QiYouHandler();

    /* renamed from: c */
    public static JSONObject m7006c(QiYouHandler aVar, String str, String str2, String str3, int i) {
        String str4;
        if ((i & 4) != 0) {
            str4 = C1520c0.f7537d;
            C5964j.m2154d(str4, "DEVICE_ID");
        } else {
            str4 = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("app_type", "local");
        jSONObject.put("mod", str);
        jSONObject.put("code", str2);
        jSONObject.put("build_id", C1520c0.f7539f);
        jSONObject.put("bundle_id", C1520c0.f7540g);
        jSONObject.put("oauth_type", C1520c0.f7541h);
        jSONObject.put("oauth_id", str4);
        jSONObject.put("version", C1520c0.f7536c);
        jSONObject.put("apiV2", "v2");
        return jSONObject;
    }

    /* renamed from: a */
    public final QiYouRequest m7008a() {
        String jSONObject = m7006c(this, "system", "index", null, 4).toString();
        C5964j.m2154d(jSONObject, "jsonObject.toString()");
        return new QiYouRequest(m7005d(jSONObject));
    }

    /* renamed from: b */
    public final QiYouRequest m7007b(String str, String str2) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "page");
        JSONObject c = m7006c(this, "index", "moreStructData", null, 4);
        c.put("id", str);
        c.put("page", str2);
        String jSONObject = c.toString();
        C5964j.m2154d(jSONObject, "jsonObject.toString()");
        return new QiYouRequest(m7005d(jSONObject));
    }

    /* renamed from: d */
    public final String m7005d(String str) {
        String str2 = C1520c0.f7542i;
        String str3 = null;
        try {
            Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
            byte[][] c = OkHttpUtils.m3792c(32, 16, null, str2.getBytes("UTF-8"), 0);
            cipher.init(1, new SecretKeySpec(c[0], "AES"), new IvParameterSpec(c[1]));
            byte[] iv = cipher.getIV();
            byte[] doFinal = cipher.doFinal(str.getBytes("UTF-8"));
            byte[] bArr = new byte[iv.length + doFinal.length];
            System.arraycopy(iv, 0, bArr, 0, iv.length);
            System.arraycopy(doFinal, 0, bArr, iv.length, doFinal.length);
            str3 = OkHttpUtils.m3791d(bArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
        C5964j.m2154d(str3, "encryptData(originalData…t.QiYouConfig.EncryptKey)");
        return str3;
    }
}
