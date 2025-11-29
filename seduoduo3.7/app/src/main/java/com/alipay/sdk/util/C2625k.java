package com.alipay.sdk.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.alipay.sdk.app.C2565a;
import com.alipay.sdk.app.C2566b;
import com.alipay.sdk.app.EnumC2567c;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.cons.C2575a;
import com.alipay.sdk.data.C2578a;
import com.alipay.sdk.sys.C2605a;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.p369os.VUserHandle;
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

/* renamed from: com.alipay.sdk.util.k */
/* loaded from: classes.dex */
public class C2625k {

    /* renamed from: a */
    public static final String[] f8971a = {"10.1.5.1013151", "10.1.5.1013148"};

    /* renamed from: a */
    public static String m35426a() {
        if (EnvUtils.m35714a()) {
            return "com.eg.android.AlipayGphoneRC";
        }
        try {
            return C2565a.f8815d.get(0).f8864a;
        } catch (Throwable unused) {
            return "com.eg.android.AlipayGphone";
        }
    }

    /* renamed from: b */
    public static Map<String, String> m35404b(String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("&")) {
            int indexOf = str2.indexOf("=", 1);
            if (-1 != indexOf) {
                hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    public static JSONObject m35400c(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: d */
    public static String m35398d(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* renamed from: e */
    public static String m35395e(Context context) {
        DisplayMetrics i = m35388i(context);
        return i.widthPixels + "*" + i.heightPixels;
    }

    /* renamed from: f */
    public static String m35393f() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(readLine);
            if (!matcher.matches() || matcher.groupCount() < 4) {
                return "Unavailable";
            }
            return matcher.group(1) + "\n" + matcher.group(2) + " " + matcher.group(3) + "\n" + matcher.group(4);
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    /* renamed from: g */
    public static String m35390g(Context context) {
        return "-1;-1";
    }

    /* renamed from: h */
    public static ActivityInfo m35389h(Context context) {
        ActivityInfo[] activityInfoArr;
        try {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                for (ActivityInfo activityInfo : context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities) {
                    if (TextUtils.equals(activityInfo.name, activity.getClass().getName())) {
                        return activityInfo;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            C2613c.m35466a(th);
            return null;
        }
    }

    /* renamed from: i */
    public static DisplayMetrics m35388i(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: a */
    public static String m35413a(String str) {
        return (!EnvUtils.m35714a() || !TextUtils.equals(str, "com.eg.android.AlipayGphoneRC")) ? "com.eg.android.AlipayGphone.IAlixPay" : "com.eg.android.AlipayGphoneRC.IAlixPay";
    }

    /* renamed from: c */
    public static String m35402c(Context context) {
        String b = m35410b();
        String c = m35403c();
        String d = m35398d(context);
        String e = m35395e(context);
        return " (" + b + ";" + c + ";" + d + ";;" + e + ")(sdk android)";
    }

    /* renamed from: a */
    public static Map<String, String> m35416a(C2605a aVar, String str) {
        String[] split;
        HashMap hashMap = new HashMap(4);
        int indexOf = str.indexOf(63);
        if (indexOf != -1 && indexOf < str.length() - 1) {
            for (String str2 : str.substring(indexOf + 1).split("&")) {
                int indexOf2 = str2.indexOf(61, 1);
                if (indexOf2 != -1 && indexOf2 < str2.length() - 1) {
                    hashMap.put(str2.substring(0, indexOf2), m35405b(aVar, str2.substring(indexOf2 + 1)));
                }
            }
        }
        return hashMap;
    }

    /* renamed from: d */
    public static boolean m35397d(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* renamed from: com.alipay.sdk.util.k$a */
    /* loaded from: classes.dex */
    public static final class C2627a {

        /* renamed from: a */
        public final PackageInfo f8973a;

        /* renamed from: b */
        public final int f8974b;

        /* renamed from: c */
        public final String f8975c;

        public C2627a(PackageInfo packageInfo, int i, String str) {
            this.f8973a = packageInfo;
            this.f8974b = i;
            this.f8975c = str;
        }

        /* renamed from: a */
        public boolean m35386a(C2605a aVar) {
            Signature[] signatureArr = this.f8973a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String a = C2625k.m35414a(aVar, signature.toByteArray());
                if (a != null && !TextUtils.equals(a, this.f8975c)) {
                    C2568a.m35665a(aVar, "biz", "PublicKeyUnmatch", String.format("Got %s, expected %s", a, this.f8975c));
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        public boolean m35387a() {
            return this.f8973a.versionCode < this.f8974b;
        }
    }

    /* renamed from: e */
    public static String m35394e(String str) {
        try {
            Uri parse = Uri.parse(str);
            return String.format("%s%s", parse.getAuthority(), parse.getPath());
        } catch (Throwable th) {
            C2613c.m35466a(th);
            return "-";
        }
    }

    /* renamed from: b */
    public static String m35405b(C2605a aVar, String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            C2568a.m35664a(aVar, "biz", "H5PayDataAnalysisError", e);
            return "";
        }
    }

    /* renamed from: d */
    public static int m35399d() {
        try {
            return Process.myUid();
        } catch (Throwable th) {
            C2613c.m35466a(th);
            return -200;
        }
    }

    /* renamed from: b */
    public static PackageInfo m35407b(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, 192);
    }

    /* renamed from: c */
    public static String m35403c() {
        String f = m35393f();
        int indexOf = f.indexOf("-");
        if (indexOf != -1) {
            f = f.substring(0, indexOf);
        }
        int indexOf2 = f.indexOf("\n");
        if (indexOf2 != -1) {
            f = f.substring(0, indexOf2);
        }
        return "Linux " + f;
    }

    /* renamed from: b */
    public static boolean m35406b(C2605a aVar, Context context, List<C2578a.C2580a> list) {
        try {
            for (C2578a.C2580a aVar2 : list) {
                if (aVar2 != null) {
                    String str = aVar2.f8864a;
                    if (EnvUtils.m35714a() && "com.eg.android.AlipayGphone".equals(str)) {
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
            C2568a.m35664a(aVar, "biz", "CheckLaunchAppExistEx", th);
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m35396e() {
        try {
            String[] split = C2578a.m35606p().m35612j().split("\\|");
            String str = Build.MODEL;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            for (String str2 : split) {
                if (TextUtils.equals(str, str2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C2613c.m35466a(th);
            return false;
        }
    }

    /* renamed from: f */
    public static String m35392f(Context context) {
        String a = C2624j.m35427a(context);
        return a.substring(0, a.indexOf("://"));
    }

    /* renamed from: f */
    public static String m35391f(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return m35411a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m35412a(String str, String str2, String str3) {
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

    /* renamed from: c */
    public static String m35401c(C2605a aVar, String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            C2568a.m35665a(aVar, "biz", "rflex", e.getClass().getSimpleName());
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m35408b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m35426a(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable th) {
            C2613c.m35466a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static String m35414a(C2605a aVar, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e) {
            C2568a.m35664a(aVar, "auth", "GetPublicKeyFromSignEx", e);
            return null;
        }
    }

    /* renamed from: b */
    public static String m35410b() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* renamed from: b */
    public static int m35409b(int i) {
        return i / VUserHandle.PER_USER_RANGE;
    }

    /* renamed from: a */
    public static C2627a m35418a(C2605a aVar, Context context, List<C2578a.C2580a> list) {
        C2627a a;
        if (list == null) {
            return null;
        }
        for (C2578a.C2580a aVar2 : list) {
            if (aVar2 != null && (a = m35419a(aVar, context, aVar2.f8864a, aVar2.f8865b, aVar2.f8866c)) != null && !a.m35386a(aVar) && !a.m35387a()) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static C2627a m35419a(C2605a aVar, Context context, String str, int i, String str2) {
        PackageInfo packageInfo;
        if (EnvUtils.m35714a() && "com.eg.android.AlipayGphone".equals(str)) {
            str = "com.eg.android.AlipayGphoneRC";
        }
        try {
            packageInfo = m35407b(context, str);
        } catch (Throwable th) {
            C2568a.m35665a(aVar, "auth", "GetPackageInfoEx", th.getMessage());
            packageInfo = null;
        }
        if (!m35417a(aVar, packageInfo)) {
            return null;
        }
        return m35421a(packageInfo, i, str2);
    }

    /* renamed from: a */
    public static boolean m35417a(C2605a aVar, PackageInfo packageInfo) {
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
            C2568a.m35665a(aVar, "auth", "NotIncludeSignatures", str);
        }
        return z;
    }

    /* renamed from: a */
    public static C2627a m35421a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new C2627a(packageInfo, i, str);
    }

    /* renamed from: a */
    public static boolean m35424a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.alipay.android.app", 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m35422a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            if (!TextUtils.equals(str, f8971a[0])) {
                if (!TextUtils.equals(str, f8971a[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static String m35425a(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            int nextInt = random.nextInt(3);
            if (nextInt == 0) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 65.0d)));
            } else if (nextInt == 1) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 97.0d)));
            } else if (nextInt == 2) {
                sb.append(String.valueOf(new Random().nextInt(10)));
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m35423a(Context context, String str) {
        String str2 = "";
        try {
            String str3 = str2;
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService(ServiceManagerNative.ACTIVITY)).getRunningAppProcesses()) {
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
    public static boolean m35415a(C2605a aVar, String str, final Activity activity) {
        int parseInt;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith("alipays://platformapi/startApp?".toLowerCase()) || str.toLowerCase().startsWith("intent://platformapi/startapp?".toLowerCase())) {
            try {
                C2627a a = m35418a(aVar, activity, C2565a.f8815d);
                if (a != null && !a.m35387a() && !a.m35386a(aVar)) {
                    if (str.startsWith("intent://platformapi/startapp")) {
                        str = str.replaceFirst("intent://platformapi/startapp\\?", "alipays://platformapi/startApp?");
                    }
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                }
            } catch (Throwable unused) {
            }
            return true;
        } else if (TextUtils.equals(str, "sdklite://h5quit") || TextUtils.equals(str, "http://m.alipay.com/?action=h5quit")) {
            C2566b.m35676a(C2566b.m35673c());
            activity.finish();
            return true;
        } else if (!str.startsWith("sdklite://h5quit?result=")) {
            return false;
        } else {
            try {
                String substring = str.substring(str.indexOf("sdklite://h5quit?result=") + 24);
                parseInt = Integer.parseInt(substring.substring(substring.lastIndexOf("&end_code=") + 10));
            } catch (Exception unused2) {
                C2566b.m35676a(C2566b.m35671e());
            }
            if (!(parseInt == EnumC2567c.SUCCEEDED.m35669c() || parseInt == EnumC2567c.PAY_WAITTING.m35669c())) {
                EnumC2567c a2 = EnumC2567c.m35670a(EnumC2567c.FAILED.m35669c());
                C2566b.m35676a(C2566b.m35677a(a2.m35669c(), a2.m35668d(), ""));
                activity.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.util.k.1
                    @Override // java.lang.Runnable
                    public void run() {
                        activity.finish();
                    }
                });
                return true;
            }
            if (C2575a.f8843c) {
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
            EnumC2567c a3 = EnumC2567c.m35670a(parseInt);
            C2566b.m35676a(C2566b.m35677a(a3.m35669c(), a3.m35668d(), str2));
            activity.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.util.k.1
                @Override // java.lang.Runnable
                public void run() {
                    activity.finish();
                }
            });
            return true;
        }
    }

    /* renamed from: a */
    public static String m35411a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(Character.forDigit((b & 240) >> 4, 16));
            sb.append(Character.forDigit(b & 15, 16));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m35420a(C2605a aVar) {
        return m35401c(aVar, "ro.build.fingerprint");
    }
}
