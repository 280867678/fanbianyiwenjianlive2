package p063c.p118i.p119a.p120a.p126g2;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.g2.p */
/* loaded from: classes.dex */
final class C1819p {
    /* renamed from: a */
    public static byte[] m19717a(byte[] bArr) {
        return C2476p0.f10472a >= 27 ? bArr : C2476p0.m17384j0(m19715c(C2476p0.m17449D(bArr)));
    }

    /* renamed from: b */
    public static byte[] m19716b(byte[] bArr) {
        if (C2476p0.f10472a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C2476p0.m17449D(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m19714d(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m19714d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return C2476p0.m17384j0(sb.toString());
        } catch (JSONException e) {
            String valueOf = String.valueOf(C2476p0.m17449D(bArr));
            C2485u.m17300d("ClearKeyUtil", valueOf.length() != 0 ? "Failed to adjust response data: ".concat(valueOf) : new String("Failed to adjust response data: "), e);
            return bArr;
        }
    }

    /* renamed from: c */
    private static String m19715c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* renamed from: d */
    private static String m19714d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
