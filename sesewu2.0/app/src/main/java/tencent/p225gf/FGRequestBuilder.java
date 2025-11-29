package tencent.p225gf;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.request.FGRequest;
import org.json.JSONObject;
import tencent.p127dc.C1533i;
import tencent.p703vs.C5964j;

/* renamed from: tencent.gf.b */
/* loaded from: classes.dex */
public final class FGRequestBuilder {
    /* renamed from: a */
    public static final FGRequest m8432a() {
        return m8429d(m8430c());
    }

    /* renamed from: b */
    public static final FGRequest m8431b(int i, String str) {
        C5964j.m2153e(str, "kw");
        JSONObject c = m8430c();
        c.put("size", "50");
        c.put("page", String.valueOf(i));
        c.put("keyword", str);
        return m8429d(c);
    }

    /* renamed from: c */
    public static final JSONObject m8430c() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("__package_hash__", C1533i.f7599h);
        jSONObject.put("app_status", C1533i.f7598g);
        jSONObject.put("bundle_id", C1533i.f7597f);
        jSONObject.put("new_player", "fx");
        jSONObject.put("system_app_type", "local");
        jSONObject.put("system_build_aff", "");
        jSONObject.put("system_build_id", C1533i.f7600i);
        jSONObject.put("system_iid", C1533i.f7596e);
        jSONObject.put("system_oauth_id", C1533i.f7595d);
        jSONObject.put("system_oauth_type", "android");
        jSONObject.put("system_token", C1533i.f7594c);
        jSONObject.put("system_version", C1533i.f7601j);
        return jSONObject;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:2|(2:27|3)|25|9|(6:12|(1:14)|15|(2:17|30)(1:31)|18|10)|29|19|20|23|24|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a2, code lost:
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
        r8.printStackTrace();
        r3 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0083 A[Catch: Exception -> 0x00a2, TryCatch #2 {Exception -> 0x00a2, blocks: (B:9:0x006d, B:10:0x0080, B:12:0x0083, B:14:0x0087, B:17:0x008d, B:18:0x0092, B:19:0x009c), top: B:25:0x006d }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.qq.ssw.v2.nidongde.fiftygrey.api.model.request.FGRequest m8429d(org.json.JSONObject r8) {
        /*
            java.lang.String r8 = r8.toString()
            java.lang.String r0 = "BwcnBzRjN2U/MmZhYjRmND4xPjI+NWQwZWU0YmI2MWQ3YjAzKw8cEywsIS4BIg=="
            java.lang.String r2 = com.p003qq.lib.EncryptUtil.encrypt(r8, r0)
            r8 = 1
            java.lang.Object[] r0 = new java.lang.Object[r8]
            long r3 = java.lang.System.currentTimeMillis()
            r1 = 1000(0x3e8, float:1.401E-42)
            long r5 = (long) r1
            long r3 = r3 / r5
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r3 = 0
            r0[r3] = r1
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r0, r8)
            java.lang.String r0 = "%010d"
            java.lang.String r4 = java.lang.String.format(r0, r8)
            java.lang.String r8 = "format(format, *args)"
            tencent.p703vs.C5964j.m2154d(r4, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "_ver=v1&data="
            r8.append(r0)
            r8.append(r2)
            java.lang.String r0 = "&timestamp="
            r8.append(r0)
            r8.append(r4)
            java.lang.String r0 = "81d7beac44a86f4337f534ec93328370"
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.String r0 = "UTF-8"
            java.lang.String r1 = ""
            java.lang.String r5 = "SHA-256"
            java.security.MessageDigest r5 = java.security.MessageDigest.getInstance(r5)     // Catch: java.io.UnsupportedEncodingException -> L63 java.security.NoSuchAlgorithmException -> L68
            byte[] r8 = r8.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L63 java.security.NoSuchAlgorithmException -> L68
            r5.update(r8)     // Catch: java.io.UnsupportedEncodingException -> L63 java.security.NoSuchAlgorithmException -> L68
            byte[] r8 = r5.digest()     // Catch: java.io.UnsupportedEncodingException -> L63 java.security.NoSuchAlgorithmException -> L68
            java.lang.String r8 = tencent.p562rb.OkHttpUtils.m3786i(r8)     // Catch: java.io.UnsupportedEncodingException -> L63 java.security.NoSuchAlgorithmException -> L68
            goto L6d
        L63:
            r8 = move-exception
            r8.printStackTrace()
            goto L6c
        L68:
            r8 = move-exception
            r8.printStackTrace()
        L6c:
            r8 = r1
        L6d:
            java.lang.String r5 = "MD5"
            java.security.MessageDigest r5 = java.security.MessageDigest.getInstance(r5)     // Catch: java.lang.Exception -> La2
            byte[] r8 = r8.getBytes(r0)     // Catch: java.lang.Exception -> La2
            byte[] r8 = r5.digest(r8)     // Catch: java.lang.Exception -> La2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La2
            r0.<init>()     // Catch: java.lang.Exception -> La2
        L80:
            int r5 = r8.length     // Catch: java.lang.Exception -> La2
            if (r3 >= r5) goto L9c
            r5 = r8[r3]     // Catch: java.lang.Exception -> La2
            if (r5 >= 0) goto L89
            int r5 = r5 + 256
        L89:
            r6 = 16
            if (r5 >= r6) goto L92
            java.lang.String r6 = "0"
            r0.append(r6)     // Catch: java.lang.Exception -> La2
        L92:
            java.lang.String r5 = java.lang.Integer.toHexString(r5)     // Catch: java.lang.Exception -> La2
            r0.append(r5)     // Catch: java.lang.Exception -> La2
            int r3 = r3 + 1
            goto L80
        L9c:
            java.lang.String r8 = r0.toString()     // Catch: java.lang.Exception -> La2
            r3 = r8
            goto La7
        La2:
            r8 = move-exception
            r8.printStackTrace()
            r3 = r1
        La7:
            com.qq.ssw.v2.nidongde.fiftygrey.api.model.request.FGRequest r8 = new com.qq.ssw.v2.nidongde.fiftygrey.api.model.request.FGRequest
            java.lang.String r0 = "data"
            tencent.p703vs.C5964j.m2154d(r2, r0)
            java.lang.String r0 = "sign"
            tencent.p703vs.C5964j.m2154d(r3, r0)
            r5 = 0
            r6 = 8
            r7 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p225gf.FGRequestBuilder.m8429d(org.json.JSONObject):com.qq.ssw.v2.nidongde.fiftygrey.api.model.request.FGRequest");
    }
}
