package tencent.p171eo;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import tencent.p127dc.C1556t0;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.MediaType;
import tencent.p703vs.C5964j;

/* renamed from: tencent.eo.b */
/* loaded from: classes.dex */
public final class XiaoHuangShuRequestHelper {

    /* renamed from: a */
    public static final XiaoHuangShuRequestHelper f8562a = null;

    /* renamed from: b */
    public static final MediaType f8563b;

    static {
        MediaType c = MediaType.m7568c("application/octet-stream; charset=utf-8");
        C5964j.m2155c(c);
        C5964j.m2154d(c, "parse(\"application/octet-stream; charset=utf-8\")!!");
        f8563b = c;
    }

    /* renamed from: a */
    public static final AbstractC2790h0 m8870a() {
        return m8864g(m8865f());
    }

    /* renamed from: b */
    public static final AbstractC2790h0 m8869b(int i, int i2) {
        JSONObject f = m8865f();
        f.put("sort_type", 1);
        f.put("topic_id", i);
        f.put("page", i2);
        return m8864g(f);
    }

    /* renamed from: c */
    public static final AbstractC2790h0 m8868c(int i, int i2) {
        JSONObject f = m8865f();
        f.put("note_type", 0);
        f.put("user_id", i);
        f.put("page", i2);
        return m8864g(f);
    }

    /* renamed from: d */
    public static final AbstractC2790h0 m8867d(int i, int i2) {
        JSONObject f = m8865f();
        f.put("category_id", i);
        f.put("group_id", 0);
        f.put("page", i2);
        return m8864g(f);
    }

    /* renamed from: e */
    public static final AbstractC2790h0 m8866e(String str, int i) {
        C5964j.m2153e(str, "kw");
        JSONObject f = m8865f();
        f.put("note_type", 0);
        f.put("q", str);
        f.put("group_id", 0);
        f.put("page", i);
        f.put("note_sort", 0);
        return m8864g(f);
    }

    /* renamed from: f */
    public static final JSONObject m8865f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("s_time", System.currentTimeMillis());
        jSONObject.put("user_token", C1556t0.f7720b);
        return jSONObject;
    }

    /* renamed from: g */
    public static final AbstractC2790h0 m8864g(JSONObject jSONObject) {
        MediaType yVar = f8563b;
        String jSONObject2 = jSONObject.toString();
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, new SecretKeySpec("525202f9149e061d".getBytes("ASCII"), "AES"), new IvParameterSpec("985204f4819ec31c".getBytes()));
        AbstractC2790h0 d = AbstractC2790h0.m7645d(yVar, cipher.doFinal(jSONObject2.getBytes("UTF-8")));
        C5964j.m2154d(d, "create(JSON, XiaoHuangGu…pt(paramJson.toString()))");
        return d;
    }
}
