package com.google.android.exoplayer2.drm;

import android.util.Log;
import com.google.android.exoplayer2.util.C2493ab;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.drm.a */
/* loaded from: classes.dex */
final class ClearKeyUtil {

    /* renamed from: a */
    private static final String f13749a = "ClearKeyUtil";

    private ClearKeyUtil() {
    }

    /* renamed from: a */
    public static byte[] m23352a(byte[] bArr) {
        return C2493ab.f18334a >= 27 ? bArr : C2493ab.m20333c(m23353a(C2493ab.m20359a(bArr)));
    }

    /* renamed from: b */
    public static byte[] m23350b(byte[] bArr) {
        if (C2493ab.f18334a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C2493ab.m20359a(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m23351b(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m23351b(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return C2493ab.m20333c(sb.toString());
        } catch (JSONException e) {
            Log.e(f13749a, "Failed to adjust response data: " + C2493ab.m20359a(bArr), e);
            return bArr;
        }
    }

    /* renamed from: a */
    private static String m23353a(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* renamed from: b */
    private static String m23351b(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
