package com.google.android.exoplayer2.drm;

import android.util.Log;
import com.fasterxml.jackson.core.C4781d;
import com.google.android.exoplayer2.util.C6812ad;
import com.xiaomi.mipush.sdk.C16737c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.drm.a */
/* loaded from: classes4.dex */
final class C6053a {

    /* renamed from: a */
    private static final String f17893a = "ClearKeyUtil";

    private C6053a() {
    }

    /* renamed from: a */
    public static byte[] m50715a(byte[] bArr) {
        return C6812ad.f22479a >= 27 ? bArr : C6812ad.m47741c(m50716a(C6812ad.m47767a(bArr)));
    }

    /* renamed from: b */
    public static byte[] m50713b(byte[] bArr) {
        if (C6812ad.f22479a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(C6812ad.m47767a(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(C16737c.f52602r);
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m50714b(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m50714b(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return C6812ad.m47741c(sb.toString());
        } catch (JSONException e) {
            Log.e(f17893a, "Failed to adjust response data: " + C6812ad.m47767a(bArr), e);
            return bArr;
        }
    }

    /* renamed from: a */
    private static String m50716a(String str) {
        return str.replace('+', '-').replace(C4781d.f14060a, '_');
    }

    /* renamed from: b */
    private static String m50714b(String str) {
        return str.replace('-', '+').replace('_', C4781d.f14060a);
    }
}
