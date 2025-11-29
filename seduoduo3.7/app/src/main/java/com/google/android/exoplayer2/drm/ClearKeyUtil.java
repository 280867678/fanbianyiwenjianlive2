package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ClearKeyUtil {
    /* renamed from: a */
    public static byte[] m29564a(byte[] bArr) {
        return Util.f19577a >= 27 ? bArr : Util.m25278c(m29565a(Util.m25320a(bArr)));
    }

    /* renamed from: b */
    public static byte[] m29562b(byte[] bArr) {
        if (Util.f19577a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(Util.m25320a(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m29563b(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m29563b(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return Util.m25278c(sb.toString());
        } catch (JSONException e) {
            String valueOf = String.valueOf(Util.m25320a(bArr));
            Log.m25599a("ClearKeyUtil", valueOf.length() != 0 ? "Failed to adjust response data: ".concat(valueOf) : new String("Failed to adjust response data: "), e);
            return bArr;
        }
    }

    /* renamed from: a */
    public static String m29565a(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* renamed from: b */
    public static String m29563b(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
