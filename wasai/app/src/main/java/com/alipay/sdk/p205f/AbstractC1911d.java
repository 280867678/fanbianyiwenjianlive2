package com.alipay.sdk.p205f;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import android.widget.TextView;
import com.alipay.sdk.p202c.C1895c;
import com.alipay.sdk.p204e.C1902a;
import com.alipay.sdk.p208h.C1916b;
import com.alipay.sdk.p209i.C1918b;
import com.alipay.sdk.p210j.C1920b;
import com.alipay.sdk.p210j.C1921c;
import com.alipay.sdk.p210j.C1929j;
import com.alipay.sdk.p210j.C1930k;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.tauth.AuthActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.message.BasicHeader;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.d */
/* loaded from: classes.dex */
public abstract class AbstractC1911d {

    /* renamed from: c */
    private static C1902a f8276c;

    /* renamed from: a */
    protected boolean f8277a = true;

    /* renamed from: b */
    protected boolean f8278b = true;

    /* renamed from: a */
    public abstract JSONObject mo16427a() throws JSONException;

    /* renamed from: b */
    public String mo16418b() {
        return "4.9.0";
    }

    /* renamed from: a */
    public List<Header> mo16419a(boolean z, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicHeader("msp-gzip", String.valueOf(z)));
        arrayList.add(new BasicHeader("Operation-Type", "alipay.msp.cashier.dispatch.bytes"));
        arrayList.add(new BasicHeader("content-type", COSRequestHeaderKey.APPLICATION_OCTET_STREAM));
        arrayList.add(new BasicHeader("Version", "2.0"));
        arrayList.add(new BasicHeader("AppId", "TAOBAO"));
        arrayList.add(new BasicHeader("Msp-Param", C1904a.m16430a(str)));
        arrayList.add(new BasicHeader("des-mode", "CBC"));
        return arrayList;
    }

    /* renamed from: c */
    public String mo16417c() throws JSONException {
        HashMap hashMap = new HashMap();
        hashMap.put("device", Build.MODEL);
        hashMap.put("namespace", "com.alipay.mobilecashier");
        hashMap.put("api_name", "com.alipay.mcpay");
        hashMap.put("api_version", mo16418b());
        return m16421a(hashMap, new HashMap());
    }

    /* renamed from: a */
    public static JSONObject m16423a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put(AuthActivity.ACTION_KEY, jSONObject2);
        return jSONObject;
    }

    /* renamed from: a */
    public String mo16422a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        C1918b bVar;
        C1916b a = C1916b.m16403a();
        C1918b a2 = C1918b.m16391a();
        JSONObject a3 = C1921c.m16381a(new JSONObject(), jSONObject);
        try {
            a3.put("tid", a2.f8296a);
            C1895c a4 = C1895c.m16454a();
            Context context = C1916b.m16403a().f8293a;
            C1920b a5 = C1920b.m16387a(context);
            if (TextUtils.isEmpty(a4.f8259a)) {
                String b = C1930k.m16356b();
                String c = C1930k.m16351c();
                String g = C1930k.m16343g(context);
                String i = C1930k.m16341i(context);
                String h = C1930k.m16342h(context);
                String f = Float.toString(new TextView(context).getTextSize());
                a4.f8259a = "Msp/15.5.5 (" + b + ";" + c + ";" + g + ";" + i + ";" + h + ";" + f;
            }
            String str2 = C1920b.m16384b(context).f8320p;
            String d = C1930k.m16349d();
            String a6 = a5.m16388a();
            String b2 = a5.m16385b();
            Context context2 = C1916b.m16403a().f8293a;
            SharedPreferences sharedPreferences = context2.getSharedPreferences("virtualImeiAndImsi", 0);
            String string = sharedPreferences.getString("virtual_imsi", null);
            if (TextUtils.isEmpty(string)) {
                if (TextUtils.isEmpty(C1918b.m16391a().f8296a)) {
                    String c2 = C1916b.m16403a().m16399c();
                    if (TextUtils.isEmpty(c2)) {
                        string = C1895c.m16450b();
                    } else {
                        string = c2.substring(3, 18);
                    }
                } else {
                    string = C1920b.m16387a(context2).m16388a();
                }
                sharedPreferences.edit().putString("virtual_imsi", string).commit();
            }
            Context context3 = C1916b.m16403a().f8293a;
            SharedPreferences sharedPreferences2 = context3.getSharedPreferences("virtualImeiAndImsi", 0);
            String string2 = sharedPreferences2.getString("virtual_imei", null);
            if (TextUtils.isEmpty(string2)) {
                if (TextUtils.isEmpty(C1918b.m16391a().f8296a)) {
                    string2 = C1895c.m16450b();
                } else {
                    string2 = C1920b.m16387a(context3).m16385b();
                }
                sharedPreferences2.edit().putString("virtual_imei", string2).commit();
            }
            if (a2 != null) {
                a4.f8261c = a2.f8297b;
            }
            String replace = Build.MANUFACTURER.replace(";", " ");
            try {
                String replace2 = Build.MODEL.replace(";", " ");
                boolean b3 = C1916b.m16400b();
                String str3 = a5.f8301a;
                WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
                String ssid = connectionInfo != null ? connectionInfo.getSSID() : "-1";
                WifiInfo connectionInfo2 = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
                String bssid = connectionInfo2 != null ? connectionInfo2.getBSSID() : "00";
                StringBuilder sb = new StringBuilder();
                sb.append(a4.f8259a);
                sb.append(";");
                sb.append(str2);
                sb.append(";");
                sb.append(d);
                sb.append(";");
                sb.append("1");
                sb.append(";");
                sb.append(a6);
                sb.append(";");
                sb.append(b2);
                sb.append(";");
                sb.append(a4.f8261c);
                sb.append(";");
                sb.append(replace);
                sb.append(";");
                sb.append(replace2);
                sb.append(";");
                sb.append(b3);
                sb.append(";");
                sb.append(str3);
                sb.append(";-1;-1;");
                sb.append(a4.f8260b);
                sb.append(";");
                sb.append(string);
                sb.append(";");
                sb.append(string2);
                sb.append(";");
                sb.append(ssid);
                sb.append(";");
                sb.append(bssid);
                if (a2 != null) {
                    HashMap<String, String> hashMap = new HashMap<>();
                    bVar = a2;
                    hashMap.put("tid", bVar.f8296a);
                    hashMap.put("utdid", C1916b.m16403a().m16399c());
                    String b4 = a4.m16449b(context, hashMap);
                    if (!TextUtils.isEmpty(b4)) {
                        sb.append(";");
                        sb.append(b4);
                    }
                } else {
                    bVar = a2;
                }
                sb.append(")");
                jSONObject2 = a3;
                try {
                    jSONObject2.put("user_agent", sb.toString());
                    jSONObject2.put("has_alipay", C1930k.m16350c(a.f8293a));
                    jSONObject2.put("has_msp_app", C1930k.m16355b(a.f8293a));
                    jSONObject2.put("external_info", str);
                    jSONObject2.put("app_key", "2014052600006128");
                    jSONObject2.put("utdid", a.m16399c());
                    jSONObject2.put("new_client_key", bVar.f8297b);
                    C1895c.m16454a();
                    jSONObject2.put("pa", C1895c.m16453a(a.f8293a));
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                jSONObject2 = a3;
            }
        } catch (Throwable unused3) {
            jSONObject2 = a3;
        }
        return jSONObject2.toString();
    }

    /* renamed from: a */
    public static String m16421a(HashMap<String, String> hashMap, HashMap<String, String> hashMap2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            jSONObject2.put(entry.getKey(), entry.getValue());
        }
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry<String, String> entry2 : hashMap2.entrySet()) {
            jSONObject3.put(entry2.getKey(), entry2.getValue());
        }
        jSONObject2.put("params", jSONObject3);
        jSONObject.put("data", jSONObject2);
        return jSONObject.toString();
    }

    /* renamed from: a */
    private static boolean m16424a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has("params")) {
                return false;
            }
            String optString = jSONObject.getJSONObject("params").optString("public_key", null);
            if (TextUtils.isEmpty(optString)) {
                return false;
            }
            C1916b.m16403a();
            C1895c.m16454a().m16451a(optString);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public C1909b mo16426a(Context context, String str) throws Throwable {
        return m16425a(context, str, C1929j.m16366a(context), true);
    }

    /* renamed from: a */
    public final C1909b m16425a(Context context, String str, String str2, boolean z) throws Throwable {
        Header[] allHeaders;
        String name;
        C1912e eVar = new C1912e(this.f8278b);
        C1910c a = eVar.m16416a(new C1909b(mo16417c(), mo16422a(str, mo16427a())), this.f8277a);
        if (f8276c == null) {
            f8276c = new C1902a(context, str2);
        } else if (!TextUtils.equals(str2, f8276c.f8268a)) {
            f8276c.f8268a = str2;
        }
        HttpResponse a2 = f8276c.m16435a(a.f8275b, mo16419a(a.f8274a, str));
        String str3 = null;
        if (a2 != null && (allHeaders = a2.getAllHeaders()) != null && allHeaders.length > 0) {
            int length = allHeaders.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    Header header = allHeaders[i];
                    if (header != null && (name = header.getName()) != null && name.equalsIgnoreCase("msp-gzip")) {
                        str3 = header.getValue();
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        C1909b a3 = eVar.m16415a(new C1910c(Boolean.valueOf(str3).booleanValue(), m16420a(a2)));
        return (a3 == null || !m16424a(a3.f8272a) || !z) ? a3 : m16425a(context, str, str2, false);
    }

    /* renamed from: a */
    private static byte[] m16420a(HttpResponse httpResponse) throws IllegalStateException, IOException {
        InputStream inputStream;
        Throwable th;
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            inputStream = httpResponse.getEntity().getContent();
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception unused) {
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                try {
                    byteArrayOutputStream2.close();
                } catch (Exception unused4) {
                }
                return byteArray;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
    }
}
