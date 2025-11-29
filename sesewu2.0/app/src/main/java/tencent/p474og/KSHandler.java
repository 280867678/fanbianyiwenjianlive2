package tencent.p474og;

import com.openssl.utils.EncryptUtil;
import com.qq.ssw.v2.nidongde.p012ks.api.model.request.KSRequest;
import java.util.List;
import org.json.JSONObject;
import tencent.p049at.C0969e;
import tencent.p127dc.C1543n;
import tencent.p703vs.C5964j;

/* renamed from: tencent.og.a */
/* loaded from: classes.dex */
public final class KSHandler {
    /* renamed from: a */
    public static final KSRequest m5332a(int i) {
        JSONObject e = m5328e();
        e.put("date", "");
        e.put("page", String.valueOf(i));
        String encode = EncryptUtil.encode(e.toString());
        C5964j.m2154d(encode, "data");
        return new KSRequest(encode, 0L, false, 6, null);
    }

    /* renamed from: b */
    public static final KSRequest m5331b(int i, String str) {
        C5964j.m2153e(str, "tag");
        JSONObject e = m5328e();
        e.put("limit", "24");
        e.put("page", String.valueOf(i));
        e.put("tag", str);
        e.put("type", "newest");
        String encode = EncryptUtil.encode(e.toString());
        C5964j.m2154d(encode, "data");
        return new KSRequest(encode, 0L, false, 6, null);
    }

    /* renamed from: c */
    public static final KSRequest m5330c(int i, String str) {
        C5964j.m2153e(str, "userId");
        JSONObject e = m5328e();
        e.put("limit", "24");
        e.put("page", String.valueOf(i));
        e.put("uid", str);
        String encode = EncryptUtil.encode(e.toString());
        C5964j.m2154d(encode, "data");
        return new KSRequest(encode, 0L, false, 6, null);
    }

    /* renamed from: d */
    public static final KSRequest m5329d(String str, int i) {
        C5964j.m2153e(str, "keyword");
        JSONObject e = m5328e();
        e.put("limit", "24");
        e.put("page", String.valueOf(i));
        e.put("kwy", str);
        String encode = EncryptUtil.encode(e.toString());
        C5964j.m2154d(encode, "data");
        return new KSRequest(encode, 0L, false, 6, null);
    }

    /* renamed from: e */
    public static final JSONObject m5328e() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bundle_id", C1543n.f7655e);
        jSONObject.put("new_player", C1543n.f7656f);
        jSONObject.put("oauth_type", "android");
        jSONObject.put("oauth_id", C1543n.f7652b);
        jSONObject.put("theme", "kslive");
        jSONObject.put("version", C1543n.f7653c);
        jSONObject.put("token", "");
        for (String str : C1543n.f7659i) {
            C5964j.m2154d(str, "crack_header");
            List p = C0969e.m9836p(str, new String[]{","}, false, 0, 6);
            jSONObject.put((String) p.get(0), p.get(1));
        }
        return jSONObject;
    }
}
