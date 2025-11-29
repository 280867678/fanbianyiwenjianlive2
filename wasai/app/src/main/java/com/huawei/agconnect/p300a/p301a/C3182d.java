package com.huawei.agconnect.p300a.p301a;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.agconnect.a.a.d */
/* loaded from: classes.dex */
class C3182d implements AbstractC3180b {

    /* renamed from: a */
    private final JSONObject f15252a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3182d(InputStream inputStream) {
        this.f15252a = m9472a(inputStream);
    }

    /* renamed from: a */
    private JSONObject m9472a(InputStream inputStream) {
        String str;
        String str2;
        if (inputStream != null) {
            try {
                return new JSONObject(C3186h.m9461a(inputStream, "UTF-8"));
            } catch (IOException unused) {
                str = "InputStreamReader";
                str2 = "IOException when reading the 'Config' from InputStream.";
                Log.e(str, str2);
                return new JSONObject();
            } catch (JSONException unused2) {
                str = "InputStreamReader";
                str2 = "JSONException when reading the 'Config' from InputStream.";
                Log.e(str, str2);
                return new JSONObject();
            }
        }
        return new JSONObject();
    }

    @Override // com.huawei.agconnect.p300a.p301a.AbstractC3180b
    /* renamed from: a */
    public String mo9464a(String str, String str2) {
        if (str.endsWith("/")) {
            return str2;
        }
        String[] split = str.split("/");
        try {
            JSONObject jSONObject = this.f15252a;
            for (int i = 1; i < split.length; i++) {
                if (i == split.length - 1) {
                    str = jSONObject.get(split[i]).toString();
                    return str;
                }
                jSONObject = jSONObject.getJSONObject(split[i]);
            }
        } catch (JSONException unused) {
            Log.w("InputStreamReader", "JSONException when reading 'path': " + str);
        }
        return str2;
    }
}
