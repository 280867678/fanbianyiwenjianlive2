package com.google.android.exoplayer2.drm;

import android.util.Log;
import com.google.android.exoplayer2.util.b0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ClearKeyUtil.java */
/* loaded from: classes.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4579a = "ClearKeyUtil";

    private a() {
    }

    public static byte[] a(byte[] bArr) {
        return b0.f5637a >= 27 ? bArr : b0.e(a(b0.a(bArr)));
    }

    public static byte[] b(byte[] bArr) {
        if (b0.f5637a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(b0.a(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(b(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(b(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return b0.e(sb.toString());
        } catch (JSONException e) {
            Log.e(f4579a, "Failed to adjust response data: " + b0.a(bArr), e);
            return bArr;
        }
    }

    private static String a(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    private static String b(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
