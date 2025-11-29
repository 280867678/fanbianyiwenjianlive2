package tencent.p746x9;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import tencent.p374l9.Logger;
import tencent.p467o9.IdManager;
import tencent.p583s1.outline;
import tencent.p591s9.HttpGetRequest;
import tencent.p591s9.HttpRequestFactory;
import tencent.p591s9.HttpResponse;
import tencent.p715w9.SettingsRequest;

/* renamed from: tencent.x9.a */
/* loaded from: classes.dex */
public class DefaultSettingsSpiCall {

    /* renamed from: a */
    public final String f25352a;

    /* renamed from: b */
    public final HttpRequestFactory f25353b;

    public DefaultSettingsSpiCall(String str, HttpRequestFactory bVar) {
        if (str != null) {
            this.f25353b = bVar;
            this.f25352a = str;
            return;
        }
        throw new IllegalArgumentException("url must not be null.");
    }

    /* renamed from: a */
    public final HttpGetRequest m1259a(HttpGetRequest aVar, SettingsRequest fVar) {
        m1258b(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", fVar.f23670a);
        m1258b(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        m1258b(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", "18.2.9");
        m1258b(aVar, "Accept", "application/json");
        m1258b(aVar, "X-CRASHLYTICS-DEVICE-MODEL", fVar.f23671b);
        m1258b(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", fVar.f23672c);
        m1258b(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", fVar.f23673d);
        m1258b(aVar, "X-CRASHLYTICS-INSTALLATION-ID", ((IdManager) fVar.f23674e).m5410c());
        return aVar;
    }

    /* renamed from: b */
    public final void m1258b(HttpGetRequest aVar, String str, String str2) {
        if (str2 != null) {
            aVar.f20196c.put(str, str2);
        }
    }

    /* renamed from: c */
    public final Map<String, String> m1257c(SettingsRequest fVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", fVar.f23677h);
        hashMap.put("display_version", fVar.f23676g);
        hashMap.put("source", Integer.toString(fVar.f23678i));
        String str = fVar.f23675f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    /* renamed from: d */
    public JSONObject m1256d(HttpResponse cVar) {
        int i = cVar.f20197a;
        Logger fVar = Logger.f13258a;
        fVar.m7184e("Settings response code was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str = cVar.f20198b;
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                Logger fVar2 = Logger.f13258a;
                StringBuilder T = outline.m3646T("Failed to parse settings JSON from ");
                T.append(this.f25352a);
                fVar2.m7182g(T.toString(), e);
                fVar2.m7183f("Settings response " + str);
                return null;
            }
        } else {
            StringBuilder U = outline.m3645U("Settings request failed; (status: ", i, ") from ");
            U.append(this.f25352a);
            fVar.m7186c(U.toString());
            return null;
        }
    }
}
