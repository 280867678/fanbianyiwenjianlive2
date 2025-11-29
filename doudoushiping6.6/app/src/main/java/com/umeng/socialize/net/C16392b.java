package com.umeng.socialize.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.one.cucumber.constants.AbstractC8888a;
import com.one.cucumber.constants.C8915i;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.net.utils.URequest;
import com.umeng.socialize.p421e.p423b.C16315a;
import com.umeng.socialize.p421e.p425d.C16323b;
import com.umeng.socialize.p421e.p426e.C16326a;
import com.umeng.socialize.utils.C16502a;
import com.umeng.socialize.utils.C16503b;
import com.youdao.sdk.app.other.AbstractC17353t;
import io.reactivex.annotations.AbstractC17760g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.b */
/* loaded from: classes5.dex */
public class C16392b extends URequest {
    public C16392b(String str) {
        super("https://api.weibo.com/oauth2/getaid.json");
        this.f51455j = URequest.RequestMethod.GET;
        String b = C16502a.m22597b();
        String a = C16326a.m23191a(C16502a.m22599a(), b);
        String a2 = m22987a(C16502a.m22599a());
        m22831a("appkey", str);
        m22831a("mfp", a2);
        m22831a(C16323b.f50955o, b);
        m22831a(C16323b.f50956p, a);
        this.f51453h = C16396c.class;
    }

    /* renamed from: a */
    private static int m22985a(byte[] bArr, int i, int i2) {
        if (i >= bArr.length) {
            return -1;
        }
        return Math.min(bArr.length - i, i2);
    }

    /* renamed from: a */
    private static String m22987a(Context context) {
        String str;
        try {
            str = new String(m22984b(context).getBytes(), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            str = "";
        }
        try {
            return m22983b(str, "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDHHM0Fi2Z6+QYKXqFUX2Cy6AaWq3cPi+GSn9oeAwQbPZR75JB7Netm0HtBVVbtPhzT7UO2p1JhFUKWqrqoYuAjkgMVPmA0sFrQohns5EE44Y86XQopD4ZO+dE5KjUZFE6vrPO3rWW3np2BqlgKpjnYZri6TJApmIpGcQg9/G/3zQIDAQAB");
        } catch (Exception unused2) {
            return "";
        }
    }

    /* renamed from: a */
    private static PublicKey m22986a(String str) {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(C16315a.m23253a(str.getBytes())));
    }

    /* renamed from: b */
    private static String m22984b(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String e = m22980e();
            if (!TextUtils.isEmpty(e)) {
                jSONObject.put("1", e);
            }
            String a = C16503b.m22595a(context);
            if (!TextUtils.isEmpty(a)) {
                jSONObject.put("2", a);
            }
            String c = m22982c(context);
            if (!TextUtils.isEmpty(c)) {
                jSONObject.put("3", c);
            }
            String d = m22981d(context);
            if (!TextUtils.isEmpty(d)) {
                jSONObject.put("4", d);
            }
            String e2 = m22979e(context);
            if (!TextUtils.isEmpty(e2)) {
                jSONObject.put("5", e2);
            }
            String f = m22978f(context);
            if (!TextUtils.isEmpty(f)) {
                jSONObject.put(AbstractC8888a.f28876f, f);
            }
            String j = m22974j();
            if (!TextUtils.isEmpty(j)) {
                jSONObject.put("7", j);
            }
            String g = m22977g(context);
            if (!TextUtils.isEmpty(g)) {
                jSONObject.put("10", g);
            }
            String k = m22972k();
            if (!TextUtils.isEmpty(k)) {
                jSONObject.put("13", k);
            }
            String l = m22971l();
            if (!TextUtils.isEmpty(l)) {
                jSONObject.put("14", l);
            }
            String m = m22970m();
            if (!TextUtils.isEmpty(m)) {
                jSONObject.put(ConstantUtils.DEFAULT_CHARACTER_LIMIT, m);
            }
            String h = m22976h(context);
            if (!TextUtils.isEmpty(h)) {
                jSONObject.put("16", h);
            }
            String i = m22975i(context);
            if (!TextUtils.isEmpty(i)) {
                jSONObject.put(C8915i.f29290d, i);
            }
            String n = m22969n();
            if (!TextUtils.isEmpty(n)) {
                jSONObject.put("18", n);
            }
            String j2 = m22973j(context);
            if (!TextUtils.isEmpty(j2)) {
                jSONObject.put("19", j2);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static String m22983b(String str, String str2) {
        Throwable th;
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, m22986a(str2));
        byte[] bytes = str.getBytes("UTF-8");
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 0;
            while (true) {
                try {
                    int a = m22985a(bytes, i, 117);
                    if (a == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(cipher.doFinal(bytes, i, a));
                    i += a;
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            }
            byteArrayOutputStream.flush();
            String str3 = AbstractC17353t.f55154i + new String(C16315a.m23251c(byteArrayOutputStream.toByteArray()), "UTF-8");
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused2) {
            }
            return str3;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: c */
    private static String m22982c(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: d */
    private static String m22981d(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: e */
    private static String m22980e() {
        return "Android 1";
    }

    /* renamed from: e */
    private static String m22979e(Context context) {
        WifiInfo connectionInfo;
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI);
            return (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) ? "" : connectionInfo.getMacAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: f */
    private static String m22978f(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getSimSerialNumber();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: g */
    private static String m22977g(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: h */
    private static String m22976h(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            return String.valueOf(displayMetrics.widthPixels) + "*" + displayMetrics.heightPixels;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: i */
    private static String m22975i(Context context) {
        try {
            WifiInfo connectionInfo = ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo();
            return connectionInfo != null ? connectionInfo.getSSID() : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: j */
    private static String m22974j() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.serialno", "unknown");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: j */
    private static String m22973j(Context context) {
        NetworkInfo activeNetworkInfo;
        String str;
        String str2 = AbstractC17760g.f56392a;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
        }
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.getType() == 0) {
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        str = "2G";
                        str2 = str;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        str = "3G";
                        str2 = str;
                        break;
                    case 13:
                        str = "4G";
                        str2 = str;
                        break;
                }
            } else if (activeNetworkInfo.getType() == 1) {
                str = AopConstants.WIFI;
                str2 = str;
            }
            return str2;
        }
        return str2;
    }

    /* renamed from: k */
    private static String m22972k() {
        try {
            return Build.CPU_ABI;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: l */
    private static String m22971l() {
        try {
            return Build.MODEL;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: m */
    private static String m22970m() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return Long.toString(statFs.getBlockCount() * statFs.getBlockSize());
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: n */
    private static String m22969n() {
        try {
            return Build.BRAND;
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: a */
    public Map<String, Object> mo22832a() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.f51452g);
        return hashMap;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: b */
    public JSONObject mo22828b() {
        return null;
    }

    @Override // com.umeng.socialize.net.utils.URequest
    /* renamed from: c */
    public String mo22826c() {
        return m22830a(m22818i(), mo22832a());
    }
}
