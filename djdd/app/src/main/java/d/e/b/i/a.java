package d.e.b.i;

import com.duoduo.util.k0;
import com.duoduo.util.s0.c;
import org.json.JSONObject;

/* compiled from: EncryptJsonTranslater.java */
/* loaded from: classes.dex */
public class a implements b<JSONObject> {

    /* renamed from: a  reason: collision with root package name */
    private static a f8091a = new a();

    private a() {
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [org.json.JSONObject, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // d.e.b.i.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d.e.b.i.f<org.json.JSONObject> b(byte[] r6) {
        /*
            r5 = this;
            java.lang.String r0 = "Sign"
            d.e.b.i.f r1 = new d.e.b.i.f
            r1.<init>()
            java.lang.String r2 = new java.lang.String
            r2.<init>(r6)
            boolean r6 = com.duoduo.util.k0.e(r2)
            r3 = 0
            if (r6 == 0) goto L_0x0014
            return r3
        L_0x0014:
            java.lang.String r6 = com.duoduo.util.s0.c.e(r2)
            boolean r2 = com.duoduo.util.k0.e(r6)
            if (r2 == 0) goto L_0x001f
            return r3
        L_0x001f:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: JSONException -> 0x003e
            r2.<init>(r6)     // Catch: JSONException -> 0x003e
            r1.f8095a = r2     // Catch: JSONException -> 0x003e
            java.lang.String r4 = "RetCode"
            int r4 = r2.getInt(r4)     // Catch: JSONException -> 0x003e
            r1.f8097c = r4     // Catch: JSONException -> 0x003e
            boolean r4 = r2.has(r0)     // Catch: JSONException -> 0x003e
            if (r4 == 0) goto L_0x003b
            java.lang.String r0 = r2.getString(r0)     // Catch: JSONException -> 0x003e
            r1.f8096b = r0     // Catch: JSONException -> 0x003e
            goto L_0x0048
        L_0x003b:
            r1.f8096b = r3     // Catch: JSONException -> 0x003e
            goto L_0x0048
        L_0x003e:
            r1.f8096b = r3
            r0 = 1
            d.e.b.a.UseHttps = r0
            java.lang.String r0 = "EncryptJsonTranslater"
            com.duoduo.util.o0.c(r0, r6)
        L_0x0048:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.i.a.b(byte[]):d.e.b.i.f");
    }

    @Override // d.e.b.i.b
    public JSONObject a(byte[] bArr) {
        String str = new String(bArr);
        if (k0.e(str)) {
            return null;
        }
        String e2 = c.e(str);
        if (k0.e(e2)) {
            return null;
        }
        try {
            return new JSONObject(e2);
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static a a() {
        return f8091a;
    }
}
