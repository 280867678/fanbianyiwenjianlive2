package com.alipay.sdk.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebView;
import com.alipay.sdk.app.C0941i;
import com.alipay.sdk.app.C0942j;
import com.alipay.sdk.app.EnumC0943k;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.cons.C0951a;
import com.alipay.sdk.data.C0952a;
import com.alipay.sdk.sys.C0978a;
import com.coremedia.iso.boxes.AuthorBox;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.slf4j.Marker;

/* renamed from: com.alipay.sdk.util.n */
public class C0998n {

    /* renamed from: f */
    private static final String[] f1081f = {"10.1.5.1013151", "10.1.5.1013148"};

    /* renamed from: g */
    public static String m1388g(Context context) {
        return "-1;-1";
    }

    /* renamed from: a */
    static String m1358a() {
        if (EnvUtils.isSandBox()) {
            return "com.eg.android.AlipayGphoneRC";
        }
        try {
            return C0941i.f943a.get(0).f986a;
        } catch (Throwable unused) {
            return "com.eg.android.AlipayGphone";
        }
    }

    /* renamed from: a */
    static String m1364a(String str) {
        return (!EnvUtils.isSandBox() || !TextUtils.equals(str, "com.eg.android.AlipayGphoneRC")) ? "com.eg.android.AlipayGphone.IAlixPay" : "com.eg.android.AlipayGphoneRC.IAlixPay";
    }

    /* renamed from: b */
    public static Map<String, String> m1375b(String str) {
        HashMap hashMap = new HashMap();
        String[] split = str.split("&");
        for (String str2 : split) {
            int indexOf = str2.indexOf(SimpleComparison.EQUAL_TO_OPERATION, 1);
            if (-1 != indexOf) {
                hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m1367a(C0978a aVar, String str) {
        HashMap hashMap = new HashMap(4);
        int indexOf = str.indexOf(63);
        if (indexOf != -1 && indexOf < str.length() - 1) {
            String[] split = str.substring(indexOf + 1).split("&");
            for (String str2 : split) {
                int indexOf2 = str2.indexOf(61, 1);
                if (indexOf2 != -1 && indexOf2 < str2.length() - 1) {
                    hashMap.put(str2.substring(0, indexOf2), m1374b(aVar, str2.substring(indexOf2 + 1)));
                }
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    public static JSONObject m1380c(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: b */
    public static String m1374b(C0978a aVar, String str) {
        try {
            return URLDecoder.decode(str, EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException e) {
            C0944a.m1108a(aVar, "biz", "H5PayDataAnalysisError", e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m1365a(String str, String str2, String str3) {
        try {
            int indexOf = str3.indexOf(str) + str.length();
            if (indexOf <= str.length()) {
                return "";
            }
            int i = 0;
            if (!TextUtils.isEmpty(str2)) {
                i = str3.indexOf(str2, indexOf);
            }
            if (i < 1) {
                return str3.substring(indexOf);
            }
            return str3.substring(indexOf, i);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m1363a(C0978a aVar, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e) {
            C0944a.m1108a(aVar, AuthorBox.TYPE, "GetPublicKeyFromSignEx", e);
            return null;
        }
    }

    /* renamed from: a */
    public static C0999a m1357a(C0978a aVar, Context context, List<C0952a.C0953a> list) {
        C0999a a;
        if (list == null) {
            return null;
        }
        for (C0952a.C0953a aVar2 : list) {
            if (aVar2 != null && (a = m1356a(aVar, context, aVar2.f986a, aVar2.f987b, aVar2.f988c)) != null && !a.mo12742a(aVar) && !a.mo12741a()) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static C0999a m1356a(C0978a aVar, Context context, String str, int i, String str2) {
        PackageInfo packageInfo;
        if (EnvUtils.isSandBox() && "com.eg.android.AlipayGphone".equals(str)) {
            str = "com.eg.android.AlipayGphoneRC";
        }
        try {
            packageInfo = m1372b(context, str);
        } catch (Throwable th) {
            C0944a.m1107a(aVar, AuthorBox.TYPE, "GetPackageInfoEx", th.getMessage());
            packageInfo = null;
        }
        if (!m1370a(aVar, packageInfo)) {
            return null;
        }
        return m1355a(packageInfo, i, str2);
    }

    /* renamed from: a */
    private static boolean m1370a(C0978a aVar, PackageInfo packageInfo) {
        String str = "";
        boolean z = false;
        if (packageInfo == null) {
            str = str + "info == null";
        } else {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null) {
                str = str + "info.signatures == null";
            } else if (signatureArr.length <= 0) {
                str = str + "info.signatures.length <= 0";
            } else {
                z = true;
            }
        }
        if (!z) {
            C0944a.m1107a(aVar, AuthorBox.TYPE, "NotIncludeSignatures", str);
        }
        return z;
    }

    /* renamed from: b */
    private static PackageInfo m1372b(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, 192);
    }

    /* renamed from: a */
    private static C0999a m1355a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new C0999a(packageInfo, i, str);
    }

    /* renamed from: com.alipay.sdk.util.n$a */
    public static final class C0999a {

        /* renamed from: a */
        public final PackageInfo f1082a;

        /* renamed from: b */
        public final int f1083b;

        /* renamed from: c */
        public final String f1084c;

        public C0999a(PackageInfo packageInfo, int i, String str) {
            this.f1082a = packageInfo;
            this.f1083b = i;
            this.f1084c = str;
        }

        /* renamed from: a */
        public boolean mo12742a(C0978a aVar) {
            Signature[] signatureArr = this.f1082a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String a = C0998n.m1363a(aVar, signature.toByteArray());
                if (a != null && !TextUtils.equals(a, this.f1084c)) {
                    C0944a.m1107a(aVar, "biz", "PublicKeyUnmatch", String.format("Got %s, expected %s", a, this.f1084c));
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        public boolean mo12741a() {
            return this.f1082a.versionCode < this.f1083b;
        }
    }

    /* renamed from: a */
    public static boolean m1368a(Context context) {
        try {
            if (context.getPackageManager().getPackageInfo("com.alipay.android.app", 128) == null) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m1377b(C0978a aVar, Context context, List<C0952a.C0953a> list) {
        try {
            for (C0952a.C0953a aVar2 : list) {
                if (aVar2 != null) {
                    String str = aVar2.f986a;
                    if (EnvUtils.isSandBox() && "com.eg.android.AlipayGphone".equals(str)) {
                        str = "com.eg.android.AlipayGphoneRC";
                    }
                    try {
                        if (context.getPackageManager().getPackageInfo(str, 128) != null) {
                            return true;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        continue;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            C0944a.m1108a(aVar, "biz", "CheckLaunchAppExistEx", th);
            return false;
        }
    }

    /* renamed from: a */
    static boolean m1369a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            if (TextUtils.equals(str, f1081f[0]) || TextUtils.equals(str, f1081f[1])) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m1376b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m1358a(), 128);
            if (packageInfo != null && packageInfo.versionCode < 99) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            C0986c.m1317a(th);
            return false;
        }
    }

    /* renamed from: c */
    public static String m1379c(Context context) {
        String b = m1373b();
        String c = m1378c();
        String d = m1382d(context);
        String e = m1384e(context);
        return " (" + b + ";" + c + ";" + d + ";" + ";" + e + ")" + "(sdk android)";
    }

    /* renamed from: b */
    public static String m1373b() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* renamed from: c */
    public static String m1378c() {
        String d = m1381d();
        int indexOf = d.indexOf("-");
        if (indexOf != -1) {
            d = d.substring(0, indexOf);
        }
        int indexOf2 = d.indexOf("\n");
        if (indexOf2 != -1) {
            d = d.substring(0, indexOf2);
        }
        return "Linux " + d;
    }

    /* JADX INFO: finally extract failed */
    /* renamed from: d */
    private static String m1381d() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            try {
                String readLine = bufferedReader.readLine();
                bufferedReader.close();
                Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(readLine);
                if (!matcher.matches() || matcher.groupCount() < 4) {
                    return "Unavailable";
                }
                return matcher.group(1) + "\n" + matcher.group(2) + ConstantUtils.PLACEHOLDER_STR_ONE + matcher.group(3) + "\n" + matcher.group(4);
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    /* renamed from: d */
    public static String m1382d(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* renamed from: e */
    public static String m1384e(Context context) {
        DisplayMetrics h = m1389h(context);
        return h.widthPixels + Marker.ANY_MARKER + h.heightPixels;
    }

    /* renamed from: h */
    private static DisplayMetrics m1389h(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: f */
    public static String m1386f(Context context) {
        String a = C0997m.m1354a(context);
        return a.substring(0, a.indexOf("://"));
    }

    /* renamed from: a */
    public static String m1359a(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            int nextInt = random.nextInt(3);
            if (nextInt == 0) {
                sb.append(String.valueOf((char) ((int) Math.round((Math.random() * 25.0d) + 65.0d))));
            } else if (nextInt == 1) {
                sb.append(String.valueOf((char) ((int) Math.round((Math.random() * 25.0d) + 97.0d))));
            } else if (nextInt == 2) {
                sb.append(String.valueOf(new Random().nextInt(10)));
            }
        }
        return sb.toString();
    }

    /* renamed from: d */
    public static boolean m1383d(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* renamed from: a */
    static String m1360a(Context context, String str) {
        String str2 = "";
        try {
            String str3 = str2;
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    str3 = str3 + "#M";
                } else {
                    if (runningAppProcessInfo.processName.startsWith(str + ":")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str3);
                        sb.append("#");
                        sb.append(runningAppProcessInfo.processName.replace(str + ":", str2));
                        str3 = sb.toString();
                    }
                }
            }
            str2 = str3;
        } catch (Throwable unused) {
        }
        if (str2.length() > 0) {
            str2 = str2.substring(1);
        }
        return str2.length() == 0 ? "N" : str2;
    }

    /* renamed from: a */
    public static boolean m1371a(C0978a aVar, WebView webView, String str, Activity activity) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith("alipays://platformapi/startApp?".toLowerCase()) || str.toLowerCase().startsWith("intent://platformapi/startapp?".toLowerCase())) {
            try {
                C0999a a = m1357a(aVar, activity, C0941i.f943a);
                if (a != null && !a.mo12741a()) {
                    if (!a.mo12742a(aVar)) {
                        if (str.startsWith("intent://platformapi/startapp")) {
                            str = str.replaceFirst("intent://platformapi/startapp\\?", "alipays://platformapi/startApp?");
                        }
                        activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    }
                }
            } catch (Throwable unused) {
            }
            return true;
        } else if (TextUtils.equals(str, "sdklite://h5quit") || TextUtils.equals(str, "http://m.alipay.com/?action=h5quit")) {
            C0942j.m1094a(C0942j.m1097c());
            activity.finish();
            return true;
        } else if (!str.startsWith("sdklite://h5quit?result=")) {
            return false;
        } else {
            try {
                String substring = str.substring(str.indexOf("sdklite://h5quit?result=") + 24);
                int parseInt = Integer.parseInt(substring.substring(substring.lastIndexOf("&end_code=") + 10));
                if (parseInt != EnumC0943k.SUCCEEDED.mo12662a()) {
                    if (parseInt != EnumC0943k.PAY_WAITTING.mo12662a()) {
                        EnumC0943k b = EnumC0943k.m1100b(EnumC0943k.FAILED.mo12662a());
                        C0942j.m1094a(C0942j.m1093a(b.mo12662a(), b.mo12665b(), ""));
                        activity.runOnUiThread(new RunnableC1000o(activity));
                        return true;
                    }
                }
                if (C0951a.f974u) {
                    StringBuilder sb = new StringBuilder();
                    String decode = URLDecoder.decode(str);
                    String decode2 = URLDecoder.decode(decode);
                    String str3 = decode2.substring(decode2.indexOf("sdklite://h5quit?result=") + 24, decode2.lastIndexOf("&end_code=")).split("&return_url=")[0];
                    int indexOf = decode.indexOf("&return_url=") + 12;
                    sb.append(str3);
                    sb.append("&return_url=");
                    sb.append(decode.substring(indexOf, decode.indexOf("&", indexOf)));
                    sb.append(decode.substring(decode.indexOf("&", indexOf)));
                    str2 = sb.toString();
                } else {
                    String decode3 = URLDecoder.decode(str);
                    str2 = decode3.substring(decode3.indexOf("sdklite://h5quit?result=") + 24, decode3.lastIndexOf("&end_code="));
                }
                EnumC0943k b2 = EnumC0943k.m1100b(parseInt);
                C0942j.m1094a(C0942j.m1093a(b2.mo12662a(), b2.mo12665b(), str2));
            } catch (Exception unused2) {
                C0942j.m1094a(C0942j.m1099e());
            }
            activity.runOnUiThread(new RunnableC1000o(activity));
            return true;
        }
    }

    /* renamed from: a */
    public static String m1361a(C0978a aVar, Context context) {
        return m1362a(aVar, context, context.getPackageName());
    }

    /* renamed from: a */
    private static String m1362a(C0978a aVar, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            C0944a.m1108a(aVar, "biz", "GetPackageInfoEx", th);
            return "";
        }
    }

    /* renamed from: e */
    public static String m1385e(String str) {
        try {
            Uri parse = Uri.parse(str);
            return String.format("%s%s", parse.getAuthority(), parse.getPath());
        } catch (Throwable th) {
            C0986c.m1317a(th);
            return "-";
        }
    }

    /* renamed from: f */
    public static String m1387f(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(str.getBytes());
            return m1366a(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m1366a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(Character.forDigit((b & 240) >> 4, 16));
            sb.append(Character.forDigit(b & 15, 16));
        }
        return sb.toString();
    }
}
