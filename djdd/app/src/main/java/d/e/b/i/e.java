package d.e.b.i;

import com.duoduo.util.k0;
import com.duoduo.util.s0.c;

/* compiled from: TextTranslater.java */
/* loaded from: classes.dex */
public class e implements b<String> {

    /* renamed from: a  reason: collision with root package name */
    private static e f8094a = new e();

    private e() {
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.String] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // d.e.b.i.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d.e.b.i.f<java.lang.String> b(byte[] r4) {
        /*
            r3 = this;
            d.e.b.i.f r0 = new d.e.b.i.f
            r0.<init>()
            java.lang.String r1 = new java.lang.String
            r1.<init>(r4)
            boolean r4 = com.duoduo.util.k0.e(r1)
            r2 = 0
            if (r4 == 0) goto L_0x0012
            return r2
        L_0x0012:
            java.lang.String r4 = com.duoduo.util.s0.c.k(r1)
            boolean r1 = com.duoduo.util.k0.e(r4)
            if (r1 == 0) goto L_0x001d
            return r2
        L_0x001d:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: JSONException -> 0x0035
            r1.<init>(r4)     // Catch: JSONException -> 0x0035
            r0.f8095a = r4     // Catch: JSONException -> 0x0035
            java.lang.String r4 = "Sign"
            java.lang.String r4 = r1.getString(r4)     // Catch: JSONException -> 0x0035
            r0.f8096b = r4     // Catch: JSONException -> 0x0035
            java.lang.String r4 = "RetCode"
            int r4 = r1.getInt(r4)     // Catch: JSONException -> 0x0035
            r0.f8097c = r4     // Catch: JSONException -> 0x0035
            goto L_0x0037
        L_0x0035:
            r0.f8096b = r2
        L_0x0037:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.i.e.b(byte[]):d.e.b.i.f");
    }

    @Override // d.e.b.i.b
    public String a(byte[] bArr) {
        String str = new String(bArr);
        if (k0.e(str)) {
            return null;
        }
        String k2 = c.k(str);
        if (k0.e(k2)) {
            return null;
        }
        return k2;
    }

    public static e a() {
        return f8094a;
    }
}
