package com.tencent.open.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.bugly.BUGLY;
import com.tencent.connect.common.Constants;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p414b.C4201a;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.k */
/* loaded from: classes.dex */
public class C4244k {

    /* renamed from: a */
    private static String f19016a = "";

    /* renamed from: b */
    private static String f19017b = "";

    /* renamed from: c */
    private static String f19018c = "";

    /* renamed from: d */
    private static String f19019d = "";

    /* renamed from: e */
    private static int f19020e = -1;

    /* renamed from: f */
    private static String f19021f = null;

    /* renamed from: g */
    private static String f19022g = "0123456789ABCDEF";

    /* renamed from: a */
    private static char m5466a(int i) {
        int i2 = i & 15;
        return i2 < 10 ? (char) (i2 + 48) : (char) ((i2 - 10) + 97);
    }

    /* renamed from: a */
    public static Bundle m5461a(String str) {
        Bundle bundle = new Bundle();
        if (str == null) {
            return bundle;
        }
        try {
            for (String str2 : str.split(ContainerUtils.FIELD_DELIMITER)) {
                String[] split = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
                if (split.length == 2) {
                    bundle.putString(URLDecoder.decode(split[0]), URLDecoder.decode(split[1]));
                }
            }
            return bundle;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static JSONObject m5456a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (str != null) {
            for (String str2 : str.split(ContainerUtils.FIELD_DELIMITER)) {
                String[] split = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
                if (split.length == 2) {
                    try {
                        split[0] = URLDecoder.decode(split[0]);
                        split[1] = URLDecoder.decode(split[1]);
                    } catch (Exception unused) {
                    }
                    try {
                        jSONObject.put(split[0], split[1]);
                    } catch (JSONException e) {
                        C4195f.m5588e("openSDK_LOG.Util", "decodeUrlToJson has exception: " + e.getMessage());
                    }
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static Bundle m5451b(String str) {
        try {
            URL url = new URL(str.replace("auth://", JPushConstants.HTTP_PRE));
            Bundle a = m5461a(url.getQuery());
            a.putAll(m5461a(url.getRef()));
            return a;
        } catch (MalformedURLException unused) {
            return new Bundle();
        }
    }

    /* renamed from: c */
    public static JSONObject m5448c(String str) {
        try {
            URL url = new URL(str.replace("auth://", JPushConstants.HTTP_PRE));
            JSONObject a = m5456a((JSONObject) null, url.getQuery());
            m5456a(a, url.getRef());
            return a;
        } catch (MalformedURLException unused) {
            return new JSONObject();
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.utils.k$a */
    /* loaded from: classes.dex */
    public static class C4245a {

        /* renamed from: a */
        public String f19023a;

        /* renamed from: b */
        public long f19024b;

        /* renamed from: c */
        public long f19025c;

        public C4245a(String str, int i) {
            this.f19023a = str;
            this.f19024b = i;
            String str2 = this.f19023a;
            if (str2 != null) {
                this.f19025c = str2.length();
            }
        }
    }

    /* renamed from: d */
    public static JSONObject m5445d(String str) throws JSONException {
        if (str.equals(BUGLY.SDK_IS_DEV)) {
            str = "{value : false}";
        }
        if (str.equals("true")) {
            str = "{value : true}";
        }
        if (str.contains("allback(")) {
            str = str.replaceFirst("[\\s\\S]*allback\\(([\\s\\S]*)\\);[^\\)]*\\z", "$1").trim();
        }
        if (str.contains("online[0]=")) {
            str = "{online:" + str.charAt(str.length() - 2) + "}";
        }
        return new JSONObject(str);
    }

    /* renamed from: a */
    public static String m5467a() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces != null && networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress()) {
                        return nextElement.getHostAddress().toString();
                    }
                }
            }
            return "";
        } catch (SocketException e) {
            C4195f.m5596a("openSDK_LOG.Util", "getUserIp SocketException ", e);
            return "";
        }
    }

    /* renamed from: e */
    public static boolean m5442e(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: f */
    private static boolean m5441f(Context context) {
        Signature[] signatureArr;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.tencent.mtt", 64);
            String str = packageInfo.versionName;
            if (C4238h.m5477a(str, "4.3") >= 0 && !str.startsWith("4.4") && (signatureArr = packageInfo.signatures) != null) {
                try {
                    MessageDigest instance = MessageDigest.getInstance("MD5");
                    instance.update(signatureArr[0].toByteArray());
                    String a = m5455a(instance.digest());
                    instance.reset();
                    if (a.equals("d8391a394d4a179e6fe7bdb8a301258b")) {
                        return true;
                    }
                } catch (NoSuchAlgorithmException e) {
                    C4195f.m5588e("openSDK_LOG.Util", "isQQBrowerAvailable has exception: " + e.getMessage());
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m5464a(Context context, String str) {
        boolean z;
        try {
            z = m5441f(context);
        } catch (Exception unused) {
            z = false;
        }
        try {
            if (z) {
                m5463a(context, "com.tencent.mtt", "com.tencent.mtt.MainActivity", str);
            } else {
                m5463a(context, "com.android.browser", "com.android.browser.BrowserActivity", str);
            }
            return true;
        } catch (Exception unused2) {
            if (z) {
                try {
                    try {
                        try {
                            m5463a(context, "com.android.browser", "com.android.browser.BrowserActivity", str);
                            return true;
                        } catch (Exception unused3) {
                            m5463a(context, "com.android.chrome", "com.google.android.apps.chrome.Main", str);
                            return true;
                        }
                    } catch (Exception unused4) {
                        return false;
                    }
                } catch (Exception unused5) {
                    m5463a(context, "com.google.android.browser", "com.android.browser.BrowserActivity", str);
                    return true;
                }
            } else {
                try {
                    try {
                        m5463a(context, "com.google.android.browser", "com.android.browser.BrowserActivity", str);
                        return true;
                    } catch (Exception unused6) {
                        m5463a(context, "com.android.chrome", "com.google.android.apps.chrome.Main", str);
                        return true;
                    }
                } catch (Exception unused7) {
                    return false;
                }
            }
        }
    }

    /* renamed from: a */
    private static void m5463a(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, str2));
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        intent.addFlags(268435456);
        intent.setData(Uri.parse(str3));
        context.startActivity(intent);
    }

    /* renamed from: f */
    public static String m5439f(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(m5435i(str));
            byte[] digest = instance.digest();
            if (digest == null) {
                return str;
            }
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(m5466a(b >>> 4));
                sb.append(m5466a(b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            C4195f.m5588e("openSDK_LOG.Util", "encrypt has exception: " + e.getMessage());
            return str;
        }
    }

    /* renamed from: b */
    public static boolean m5454b() {
        return (Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory() : null) != null;
    }

    /* renamed from: a */
    public static String m5455a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            String num = Integer.toString(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD, 16);
            if (num.length() == 1) {
                num = "0" + num;
            }
            sb.append(num);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static final String m5465a(Context context) {
        CharSequence applicationLabel;
        if (context == null || (applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo())) == null) {
            return null;
        }
        return applicationLabel.toString();
    }

    /* renamed from: g */
    public static final boolean m5437g(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith(JPushConstants.HTTP_PRE) || str.startsWith(JPushConstants.HTTPS_PRE);
    }

    /* renamed from: h */
    public static boolean m5436h(String str) {
        return str != null && new File(str).exists();
    }

    /* renamed from: a */
    public static final String m5460a(String str, int i, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        str2 = "UTF-8";
        if (TextUtils.isEmpty(str2)) {
        }
        try {
            if (str.getBytes(str2).length <= i) {
                return str;
            }
            int i2 = 0;
            int i3 = 0;
            while (i2 < str.length()) {
                int i4 = i2 + 1;
                i3 += str.substring(i2, i4).getBytes(str2).length;
                if (i3 > i) {
                    String substring = str.substring(0, i2);
                    if (TextUtils.isEmpty(str3)) {
                        return substring;
                    }
                    return substring + str3;
                }
                i2 = i4;
            }
            return str;
        } catch (Exception e) {
            C4195f.m5588e("openSDK_LOG.Util", "Util.subString has exception: " + e.getMessage());
            return str;
        }
    }

    /* renamed from: b */
    public static boolean m5453b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return true;
        }
        NetworkInfo[] allNetworkInfo = connectivityManager.getAllNetworkInfo();
        if (allNetworkInfo != null) {
            for (NetworkInfo networkInfo : allNetworkInfo) {
                if (networkInfo.isConnectedOrConnecting()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static Bundle m5459a(String str, String str2, String str3, String str4, String str5, String str6) {
        return m5457a(str, str3, str4, str2, str5, str6, "", "", "", "", "", "");
    }

    /* renamed from: a */
    public static Bundle m5457a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        Bundle bundle = new Bundle();
        bundle.putString("openid", str);
        bundle.putString("report_type", str2);
        bundle.putString("act_type", str3);
        bundle.putString("via", str4);
        bundle.putString("app_id", str5);
        bundle.putString("result", str6);
        bundle.putString("type", str7);
        bundle.putString("login_status", str8);
        bundle.putString("need_user_auth", str9);
        bundle.putString("to_uin", str10);
        bundle.putString("call_source", str11);
        bundle.putString("to_type", str12);
        return bundle;
    }

    /* renamed from: a */
    public static Bundle m5458a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Bundle bundle = new Bundle();
        bundle.putString("platform", "1");
        bundle.putString("result", str);
        bundle.putString(JThirdPlatFormInterface.KEY_CODE, str2);
        bundle.putString("tmcost", str3);
        bundle.putString("rate", str4);
        bundle.putString("cmd", str5);
        bundle.putString("uin", str6);
        bundle.putString("appid", str7);
        bundle.putString("share_type", str8);
        bundle.putString("detail", str9);
        bundle.putString("os_ver", Build.VERSION.RELEASE);
        bundle.putString("network", C4201a.m5574a(C4234e.m5503a()));
        bundle.putString("apn", C4201a.m5573b(C4234e.m5503a()));
        bundle.putString("model_name", Build.MODEL);
        bundle.putString("sdk_ver", Constants.SDK_VERSION);
        bundle.putString("packagename", C4234e.m5501b());
        bundle.putString("app_ver", m5446d(C4234e.m5503a(), C4234e.m5501b()));
        return bundle;
    }

    /* renamed from: c */
    public static String m5450c(Context context) {
        Location lastKnownLocation;
        if (context == null) {
            return "";
        }
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            Criteria criteria = new Criteria();
            criteria.setCostAllowed(false);
            criteria.setAccuracy(2);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (bestProvider == null || (lastKnownLocation = locationManager.getLastKnownLocation(bestProvider)) == null) {
                return "";
            }
            double latitude = lastKnownLocation.getLatitude();
            double longitude = lastKnownLocation.getLongitude();
            f19021f = latitude + Marker.ANY_MARKER + longitude;
            return f19021f;
        } catch (Exception e) {
            C4195f.m5593b("openSDK_LOG.Util", "getLocation>>>", e);
            return "";
        }
    }

    /* renamed from: b */
    public static void m5452b(Context context, String str) {
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
                f19017b = packageInfo.versionName;
                f19016a = f19017b.substring(0, f19017b.lastIndexOf(46));
                f19019d = f19017b.substring(f19017b.lastIndexOf(46) + 1, f19017b.length());
                f19020e = packageInfo.versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                C4195f.m5588e("openSDK_LOG.Util", "getPackageInfo has exception: " + e.getMessage());
            } catch (Exception e2) {
                C4195f.m5588e("openSDK_LOG.Util", "getPackageInfo has exception: " + e2.getMessage());
            }
        }
    }

    /* renamed from: c */
    public static String m5449c(Context context, String str) {
        if (context == null) {
            return "";
        }
        m5452b(context, str);
        return f19017b;
    }

    /* renamed from: d */
    public static String m5446d(Context context, String str) {
        if (context == null) {
            return "";
        }
        m5452b(context, str);
        return f19016a;
    }

    /* renamed from: e */
    public static String m5443e(Context context, String str) {
        if (context == null) {
            return "";
        }
        f19018c = m5446d(context, str);
        return f19018c;
    }

    /* renamed from: i */
    public static byte[] m5435i(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static boolean m5447d(Context context) {
        double d;
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            d = Math.sqrt(Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d) + Math.pow(displayMetrics.heightPixels / displayMetrics.ydpi, 2.0d));
        } catch (Throwable unused) {
            d = 0.0d;
        }
        return d > 6.5d;
    }

    /* renamed from: f */
    public static boolean m5440f(Context context, String str) {
        boolean z = !m5447d(context) || C4238h.m5481a(context, Constants.PACKAGE_QQ_PAD) == null;
        if (z && C4238h.m5481a(context, Constants.PACKAGE_TIM) != null) {
            z = false;
        }
        return z ? C4238h.m5474c(context, str) < 0 : z;
    }

    /* renamed from: g */
    public static boolean m5438g(Context context, String str) {
        boolean z = !m5447d(context) || C4238h.m5481a(context, Constants.PACKAGE_QQ_PAD) == null;
        if (z && C4238h.m5481a(context, Constants.PACKAGE_TIM) != null) {
            z = false;
        }
        return z ? C4238h.m5474c(context, str) < 0 : z;
    }

    /* renamed from: a */
    public static boolean m5462a(Context context, boolean z) {
        if (!m5447d(context) || C4238h.m5481a(context, Constants.PACKAGE_QQ_PAD) == null) {
            return !z ? C4238h.m5474c(context, "4.1") >= 0 || C4238h.m5481a(context, Constants.PACKAGE_TIM) != null : C4238h.m5474c(context, "4.1") >= 0 || C4238h.m5481a(context, Constants.PACKAGE_TIM) != null;
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m5444e(Context context) {
        return C4238h.m5474c(context, "5.9.5") >= 0 || C4238h.m5481a(context, Constants.PACKAGE_TIM) != null;
    }
}
