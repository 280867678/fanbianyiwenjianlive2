package p063c.p118i.p119a.p120a.p126g2;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.g2.p */
/* loaded from: classes.dex */
final class C1801p {
    /* renamed from: a */
    public static byte[] m8647a(byte[] bArr) {
        return C2458p0.f10466a >= 27 ? bArr : C2458p0.m11965j0(m8649c(C2458p0.m11900D(bArr)));
    }

    /* renamed from: b */
    public static byte[] m8648b(byte[] bArr) {
        if (C2458p0.f10466a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C2458p0.m11900D(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m8650d(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m8650d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return C2458p0.m11965j0(sb.toString());
        } catch (JSONException e) {
            String valueOf = String.valueOf(C2458p0.m11900D(bArr));
            C2467u.m12050d("ClearKeyUtil", valueOf.length() != 0 ? "Failed to adjust response data: ".concat(valueOf) : new String("Failed to adjust response data: "), e);
            return bArr;
        }
    }

    /* renamed from: c */
    private static String m8649c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* renamed from: d */
    private static String m8650d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
