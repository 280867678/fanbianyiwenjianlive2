package p063c.p120j.p121a.p122a.p128g2;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.g2.p */
/* loaded from: classes.dex */
final class C1843p {
    /* renamed from: a */
    public static byte[] m20724a(byte[] bArr) {
        return C2500p0.f10500a >= 27 ? bArr : C2500p0.m18391j0(m20722c(C2500p0.m18456D(bArr)));
    }

    /* renamed from: b */
    public static byte[] m20723b(byte[] bArr) {
        if (C2500p0.f10500a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C2500p0.m18456D(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m20721d(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m20721d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return C2500p0.m18391j0(sb.toString());
        } catch (JSONException e) {
            String valueOf = String.valueOf(C2500p0.m18456D(bArr));
            C2509u.m18307d("ClearKeyUtil", valueOf.length() != 0 ? "Failed to adjust response data: ".concat(valueOf) : new String("Failed to adjust response data: "), e);
            return bArr;
        }
    }

    /* renamed from: c */
    private static String m20722c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* renamed from: d */
    private static String m20721d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
