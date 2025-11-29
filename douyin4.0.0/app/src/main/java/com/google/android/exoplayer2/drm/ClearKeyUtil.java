package com.google.android.exoplayer2.drm;

import android.util.Log;
import com.google.android.exoplayer2.util.C2855ab;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.drm.a */
/* loaded from: classes.dex */
final class ClearKeyUtil {

    /* renamed from: a */
    private static final String f15775a = "ClearKeyUtil";

    private ClearKeyUtil() {
    }

    /* renamed from: a */
    public static byte[] m25937a(byte[] bArr) {
        return C2855ab.f20360a >= 27 ? bArr : C2855ab.m22918c(m25938a(C2855ab.m22944a(bArr)));
    }

    /* renamed from: b */
    public static byte[] m25935b(byte[] bArr) {
        if (C2855ab.f20360a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C2855ab.m22944a(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m25936b(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m25936b(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return C2855ab.m22918c(sb.toString());
        } catch (JSONException e) {
            Log.e(f15775a, "Failed to adjust response data: " + C2855ab.m22944a(bArr), e);
            return bArr;
        }
    }

    /* renamed from: a */
    private static String m25938a(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* renamed from: b */
    private static String m25936b(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
