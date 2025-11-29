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
import com.alipay.sdk.app.C1647a;
import com.alipay.sdk.app.C1655b;
import com.alipay.sdk.app.EnumC1656c;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p115b.C1658a;
import com.alipay.sdk.p121g.C1685a;
import com.google.android.exoplayer2.extractor.p185b.DefaultOggSeeker;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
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

/* renamed from: com.alipay.sdk.util.l */
/* loaded from: classes.dex */
public class C1710l {

    /* renamed from: a */
    static final String f11550a = "com.eg.android.AlipayGphone";

    /* renamed from: b */
    static final int f11551b = 125;

    /* renamed from: c */
    private static final String f11552c = "com.alipay.android.app";

    /* renamed from: d */
    private static final String f11553d = "com.eg.android.AlipayGphoneRC";

    /* renamed from: e */
    private static final int f11554e = 99;

    /* renamed from: f */
    private static final String[] f11555f = {"10.1.5.1013151", "10.1.5.1013148"};

    /* renamed from: g */
    public static String m32455g(Context context) {
        return "-1;-1";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m32493a() {
        if (EnvUtils.m32830b()) {
            return f11553d;
        }
        try {
            return C1647a.f11208a.get(0).f11374a;
        } catch (Throwable unused) {
            return f11550a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m32478a(String str) {
        return (!EnvUtils.m32830b() || !TextUtils.equals(str, f11553d)) ? "com.eg.android.AlipayGphone.IAlixPay" : "com.eg.android.AlipayGphoneRC.IAlixPay";
    }

    /* renamed from: b */
    public static Map<String, String> m32469b(String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(C1685a.f11438b)) {
            int indexOf = str2.indexOf("=", 1);
            if (-1 != indexOf) {
                hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m32481a(C1685a aVar, String str) {
        String[] split;
        HashMap hashMap = new HashMap(4);
        int indexOf = str.indexOf(63);
        if (indexOf != -1 && indexOf < str.length() - 1) {
            for (String str2 : str.substring(indexOf + 1).split(C1685a.f11438b)) {
                int indexOf2 = str2.indexOf(61, 1);
                if (indexOf2 != -1 && indexOf2 < str2.length() - 1) {
                    hashMap.put(str2.substring(0, indexOf2), m32470b(aVar, str2.substring(indexOf2 + 1)));
                }
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    public static JSONObject m32465c(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: b */
    public static String m32470b(C1685a aVar, String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            C1648a.m32785a(aVar, C1654b.f11265b, C1654b.f11285v, e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m32477a(String str, String str2, String str3) {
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
    public static String m32479a(C1685a aVar, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e) {
            C1648a.m32785a(aVar, C1654b.f11267d, C1654b.f11279p, e);
            return null;
        }
    }

    /* renamed from: a */
    public static C1712a m32483a(C1685a aVar, Context context, List<C1658a.C1660a> list) {
        C1712a a;
        if (list == null) {
            return null;
        }
        for (C1658a.C1660a aVar2 : list) {
            if (aVar2 != null && (a = m32484a(aVar, context, aVar2.f11374a, aVar2.f11375b, aVar2.f11376c)) != null && !a.m32451a(aVar) && !a.m32452a()) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static C1712a m32484a(C1685a aVar, Context context, String str, int i, String str2) {
        PackageInfo packageInfo;
        if (EnvUtils.m32830b() && f11550a.equals(str)) {
            str = f11553d;
        }
        try {
            packageInfo = m32472b(context, str);
        } catch (Throwable th) {
            C1648a.m32786a(aVar, C1654b.f11267d, C1654b.f11276m, th.getMessage());
            packageInfo = null;
        }
        if (!m32482a(aVar, packageInfo)) {
            return null;
        }
        return m32488a(packageInfo, i, str2);
    }

    /* renamed from: a */
    private static boolean m32482a(C1685a aVar, PackageInfo packageInfo) {
        String str = "";
        boolean z = false;
        if (packageInfo == null) {
            str = str + "info == null";
        } else if (packageInfo.signatures == null) {
            str = str + "info.signatures == null";
        } else if (packageInfo.signatures.length <= 0) {
            str = str + "info.signatures.length <= 0";
        } else {
            z = true;
        }
        if (!z) {
            C1648a.m32786a(aVar, C1654b.f11267d, C1654b.f11277n, str);
        }
        return z;
    }

    /* renamed from: b */
    private static PackageInfo m32472b(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, PsExtractor.f17126f);
    }

    /* renamed from: a */
    private static C1712a m32488a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new C1712a(packageInfo, i, str);
    }

    /* renamed from: com.alipay.sdk.util.l$a */
    /* loaded from: classes.dex */
    public static final class C1712a {

        /* renamed from: a */
        public final PackageInfo f11557a;

        /* renamed from: b */
        public final int f11558b;

        /* renamed from: c */
        public final String f11559c;

        public C1712a(PackageInfo packageInfo, int i, String str) {
            this.f11557a = packageInfo;
            this.f11558b = i;
            this.f11559c = str;
        }

        /* renamed from: a */
        public boolean m32451a(C1685a aVar) {
            Signature[] signatureArr = this.f11557a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String a = C1710l.m32479a(aVar, signature.toByteArray());
                if (a != null && !TextUtils.equals(a, this.f11559c)) {
                    C1648a.m32786a(aVar, C1654b.f11265b, C1654b.f11287x, String.format("Got %s, expected %s", a, this.f11559c));
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        public boolean m32452a() {
            return this.f11557a.versionCode < this.f11558b;
        }
    }

    /* renamed from: a */
    public static boolean m32491a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f11552c, 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m32471b(C1685a aVar, Context context, List<C1658a.C1660a> list) {
        try {
            for (C1658a.C1660a aVar2 : list) {
                if (aVar2 != null) {
                    String str = aVar2.f11374a;
                    if (EnvUtils.m32830b() && f11550a.equals(str)) {
                        str = f11553d;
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
            C1648a.m32785a(aVar, C1654b.f11265b, C1654b.f11242Y, th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m32489a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            if (!TextUtils.equals(str, f11555f[0])) {
                if (!TextUtils.equals(str, f11555f[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m32473b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m32493a(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable th) {
            C1699e.m32533a(th);
            return false;
        }
    }

    /* renamed from: c */
    public static String m32467c(Context context) {
        String b = m32475b();
        String c = m32468c();
        String d = m32463d(context);
        String e = m32460e(context);
        return " (" + b + C1705g.f11536b + c + C1705g.f11536b + d + C1705g.f11536b + C1705g.f11536b + e + ")(sdk android)";
    }

    /* renamed from: b */
    public static String m32475b() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* renamed from: c */
    public static String m32468c() {
        String f = m32458f();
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

    /* renamed from: f */
    private static String m32458f() {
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

    /* renamed from: d */
    public static String m32463d(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* renamed from: e */
    public static String m32460e(Context context) {
        DisplayMetrics i = m32453i(context);
        return i.widthPixels + "*" + i.heightPixels;
    }

    /* renamed from: i */
    private static DisplayMetrics m32453i(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: f */
    public static String m32457f(Context context) {
        String a = C1709k.m32495a(context);
        return a.substring(0, a.indexOf("://"));
    }

    /* renamed from: a */
    public static String m32492a(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            switch (random.nextInt(3)) {
                case 0:
                    sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 65.0d)));
                    break;
                case 1:
                    sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 97.0d)));
                    break;
                case 2:
                    sb.append(String.valueOf(new Random().nextInt(10)));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: d */
    public static boolean m32462d(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m32490a(Context context, String str) {
        String str2 = "";
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    str2 = str2 + "#M";
                } else {
                    if (runningAppProcessInfo.processName.startsWith(str + ":")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str2);
                        sb.append("#");
                        sb.append(runningAppProcessInfo.processName.replace(str + ":", ""));
                        str2 = sb.toString();
                    }
                }
            }
        } catch (Throwable unused) {
            str2 = "";
        }
        if (str2.length() > 0) {
            str2 = str2.substring(1);
        }
        return str2.length() == 0 ? "N" : str2;
    }

    /* renamed from: a */
    public static boolean m32480a(C1685a aVar, String str, final Activity activity) {
        C1712a a;
        int parseInt;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith(C1634a.f11105l.toLowerCase()) || str.toLowerCase().startsWith(C1634a.f11106m.toLowerCase())) {
            try {
                a = m32483a(aVar, activity, C1647a.f11208a);
            } catch (Throwable unused) {
            }
            if (a != null && !a.m32452a() && !a.m32451a(aVar)) {
                if (str.startsWith("intent://platformapi/startapp")) {
                    str = str.replaceFirst("intent://platformapi/startapp\\?", C1634a.f11105l);
                }
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            }
            return true;
        } else if (TextUtils.equals(str, C1634a.f11108o) || TextUtils.equals(str, C1634a.f11109p)) {
            C1655b.m32745a(C1655b.m32742c());
            activity.finish();
            return true;
        } else if (!str.startsWith(C1634a.f11107n)) {
            return false;
        } else {
            try {
                String substring = str.substring(str.indexOf(C1634a.f11107n) + 24);
                parseInt = Integer.parseInt(substring.substring(substring.lastIndexOf(C1634a.f11110q) + 10));
            } catch (Exception unused2) {
                C1655b.m32745a(C1655b.m32740e());
            }
            if (!(parseInt == EnumC1656c.SUCCEEDED.m32739a() || parseInt == EnumC1656c.PAY_WAITTING.m32739a())) {
                EnumC1656c b = EnumC1656c.m32735b(EnumC1656c.FAILED.m32739a());
                C1655b.m32745a(C1655b.m32746a(b.m32739a(), b.m32736b(), ""));
                activity.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.util.l.1
                    @Override // java.lang.Runnable
                    public void run() {
                        activity.finish();
                    }
                });
                return true;
            }
            if (C1634a.f11114u) {
                StringBuilder sb = new StringBuilder();
                String decode = URLDecoder.decode(str);
                String decode2 = URLDecoder.decode(decode);
                String str3 = decode2.substring(decode2.indexOf(C1634a.f11107n) + 24, decode2.lastIndexOf(C1634a.f11110q)).split(C1634a.f11112s)[0];
                int indexOf = decode.indexOf(C1634a.f11112s) + 12;
                sb.append(str3);
                sb.append(C1634a.f11112s);
                sb.append(decode.substring(indexOf, decode.indexOf(C1685a.f11438b, indexOf)));
                sb.append(decode.substring(decode.indexOf(C1685a.f11438b, indexOf)));
                str2 = sb.toString();
            } else {
                String decode3 = URLDecoder.decode(str);
                str2 = decode3.substring(decode3.indexOf(C1634a.f11107n) + 24, decode3.lastIndexOf(C1634a.f11110q));
            }
            EnumC1656c b2 = EnumC1656c.m32735b(parseInt);
            C1655b.m32745a(C1655b.m32746a(b2.m32739a(), b2.m32736b(), str2));
            activity.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.util.l.1
                @Override // java.lang.Runnable
                public void run() {
                    activity.finish();
                }
            });
            return true;
        }
    }

    /* renamed from: a */
    public static String m32486a(C1685a aVar, Context context) {
        return m32485a(aVar, context, context.getPackageName());
    }

    /* renamed from: a */
    private static String m32485a(C1685a aVar, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            C1648a.m32785a(aVar, C1654b.f11265b, C1654b.f11276m, th);
            return "";
        }
    }

    /* renamed from: e */
    public static String m32459e(String str) {
        try {
            Uri parse = Uri.parse(str);
            return String.format("%s%s", parse.getAuthority(), parse.getPath());
        } catch (Throwable th) {
            C1699e.m32533a(th);
            return "-";
        }
    }

    /* renamed from: f */
    public static String m32456f(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(str.getBytes());
            return m32476a(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m32476a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(Character.forDigit((b & 240) >> 4, 16));
            sb.append(Character.forDigit(b & 15, 16));
        }
        return sb.toString();
    }

    /* renamed from: d */
    public static int m32464d() {
        try {
            return Process.myUid();
        } catch (Throwable th) {
            C1699e.m32533a(th);
            return -200;
        }
    }

    /* renamed from: h */
    public static ActivityInfo m32454h(Context context) {
        ActivityInfo[] activityInfoArr;
        try {
            if (!(context instanceof Activity)) {
                return null;
            }
            Activity activity = (Activity) context;
            for (ActivityInfo activityInfo : context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities) {
                if (TextUtils.equals(activityInfo.name, activity.getClass().getName())) {
                    return activityInfo;
                }
            }
            return null;
        } catch (Throwable th) {
            C1699e.m32533a(th);
            return null;
        }
    }

    /* renamed from: b */
    public static int m32474b(int i) {
        return i / DefaultOggSeeker.f15881b;
    }

    /* renamed from: e */
    public static boolean m32461e() {
        try {
            String[] split = C1658a.m32711p().m32717j().split("\\|");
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
            C1699e.m32533a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static String m32487a(C1685a aVar) {
        return m32466c(aVar, "ro.build.fingerprint");
    }

    /* renamed from: c */
    public static String m32466c(C1685a aVar, String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            C1648a.m32786a(aVar, C1654b.f11265b, "rflex", e.getClass().getSimpleName());
            return null;
        }
    }
}
