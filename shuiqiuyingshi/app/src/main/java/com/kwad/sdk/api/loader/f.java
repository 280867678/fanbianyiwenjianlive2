package com.kwad.sdk.api.loader;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.kwad.sdk.api.core.TLSConnectionUtils;
import com.kwad.sdk.api.loader.a;
import com.umeng.analytics.pro.am;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpMethods;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a */
    private String f3067a;

    /* renamed from: b */
    private String f3068b;
    private int c;
    private Map<String, String> d = new HashMap();
    private IKsAdSDK e;

    /* loaded from: classes6.dex */
    public interface a {
        void a(a.b bVar);
    }

    public f(String str, IKsAdSDK iKsAdSDK) {
        this.f3068b = str;
        this.f3067a = str;
        this.e = iKsAdSDK;
    }

    private String a() {
        int i;
        Context context = Loader.get().getContext();
        Loader.get();
        String valueOf = String.valueOf(Loader.a(context));
        IKsAdSDK ksAdSDKImpl = Loader.get().getKsAdSDKImpl();
        if (ksAdSDKImpl != null) {
            if (TextUtils.isEmpty(valueOf)) {
                valueOf = ksAdSDKImpl.getSDKVersion();
            }
            i = ksAdSDKImpl.getSDKVersionCode();
        } else {
            i = -1;
        }
        JSONObject appInfo = Loader.get().getKsAdSDKImpl().getAppInfo();
        JSONObject deviceInfo = Loader.get().getKsAdSDKImpl().getDeviceInfo();
        JSONObject networkInfo = Loader.get().getKsAdSDKImpl().getNetworkInfo();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdkApiVersion", BuildConfig.VERSION_NAME);
            jSONObject.put("sdkApiVersionCode", BuildConfig.VERSION_CODE);
            jSONObject.put("sdkVersion", valueOf);
            jSONObject.put("SDKVersionCode", i);
            jSONObject.put("sdkType", 1);
            jSONObject.put("appInfo", appInfo);
            jSONObject.put("deviceInfo", deviceInfo);
            jSONObject.put("networkInfo", networkInfo);
            jSONObject.put("sdkAbi", t.a() ? "arm64-v8a" : "armeabi-v7a");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (this.e != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("version", BuildConfig.VERSION_NAME);
                jSONObject2.put("appId", appInfo.optString("appId"));
                jSONObject2.put("message", this.e.getRM(jSONObject.toString()));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            this.e.sR(this.f3068b, this.d, jSONObject2.toString());
            return jSONObject2.toString();
        }
        return jSONObject.toString();
    }

    private static String a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                try {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (IOException e5) {
                    e5.printStackTrace();
                    return null;
                }
            }
        }
        String str = new String(byteArrayOutputStream.toByteArray());
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return str;
    }

    private void a(String str, String str2) {
        this.d.put(str, str2);
    }

    final void a(a aVar) {
        HttpURLConnection httpURLConnection = null;
        try {
            if (!TextUtils.isEmpty(this.f3067a)) {
                URLConnection openConnection = new URL(this.f3067a).openConnection();
                TLSConnectionUtils.wrapHttpURLConnection(openConnection);
                a("Accept-Language", "zh-CN");
                openConnection.setConnectTimeout(10000);
                openConnection.setReadTimeout(30000);
                openConnection.setUseCaches(false);
                openConnection.setDoInput(true);
                a("Connection", HttpHeaderValues.KEEP_ALIVE);
                a("Charset", "UTF-8");
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) openConnection;
                httpURLConnection2.setRequestMethod(HttpMethods.POST);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setInstanceFollowRedirects(true);
                a("Content-Type", "application/json; charset=UTF-8");
                a("User-Agent", RequestParamsUtils.getUserAgent());
                IKsAdSDK iKsAdSDK = this.e;
                if (iKsAdSDK != null) {
                    iKsAdSDK.addHp(this.d);
                }
                httpURLConnection = httpURLConnection2;
            }
            if (httpURLConnection != null) {
                String a2 = a();
                Map<String, String> map = this.d;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.connect();
                new DataOutputStream(httpURLConnection.getOutputStream()).write(a2.getBytes());
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    String a3 = a(httpURLConnection.getInputStream());
                    a.b bVar = new a.b();
                    JSONObject jSONObject = new JSONObject(a3);
                    if (this.e != null) {
                        String optString = jSONObject.optString("data");
                        if (!TextUtils.isEmpty(optString)) {
                            jSONObject.put("data", new JSONObject(this.e.getRD(optString)));
                        }
                    }
                    bVar.f3061a = jSONObject.optLong("result");
                    bVar.f3062b = jSONObject.optString("errorMsg");
                    bVar.c = new a.C0302a();
                    a.C0302a c0302a = bVar.c;
                    JSONObject optJSONObject = jSONObject.optJSONObject("data");
                    if (optJSONObject != null) {
                        c0302a.f3059a = optJSONObject.optInt("dynamicType");
                        c0302a.f3060b = optJSONObject.optString("dynamicUrl");
                        c0302a.c = optJSONObject.optString("md5");
                        c0302a.d = optJSONObject.optLong(am.aU);
                        c0302a.e = optJSONObject.optString("sdkVersion");
                    }
                    aVar.a(bVar);
                } else if (responseCode / 100 != 3) {
                    throw new RuntimeException("response code = ".concat(String.valueOf(responseCode)));
                } else {
                    if (this.c < 21) {
                        this.f3067a = httpURLConnection.getHeaderField("Location");
                        this.c++;
                        a(aVar);
                    }
                }
            }
            if (httpURLConnection == null) {
                return;
            }
            try {
                httpURLConnection.disconnect();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            if (0 == 0) {
                return;
            }
            try {
                httpURLConnection.disconnect();
            } catch (Exception unused3) {
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception unused4) {
                }
            }
            throw th;
        }
    }
}
