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
import c.a.b.d.a;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.app.c;
import com.google.android.exoplayer2.extractor.ts.p;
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

/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3204a = "com.alipay.android.app";

    /* renamed from: b  reason: collision with root package name */
    static final String f3205b = "com.eg.android.AlipayGphone";

    /* renamed from: c  reason: collision with root package name */
    private static final String f3206c = "com.eg.android.AlipayGphoneRC";

    /* renamed from: d  reason: collision with root package name */
    private static final int f3207d = 99;
    private static final String[] e = {"10.1.5.1013151", "10.1.5.1013148"};
    static final int f = 125;

    /* loaded from: classes.dex */
    static class a implements Runnable {
        final /* synthetic */ Activity o0;

        a(Activity activity) {
            this.o0 = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a() {
        if (EnvUtils.b()) {
            return f3206c;
        }
        try {
            return com.alipay.sdk.app.a.f3152d.get(0).f2594a;
        } catch (Throwable unused) {
            return f3205b;
        }
    }

    public static Map<String, String> b(String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(c.a.b.i.a.k)) {
            int indexOf = str2.indexOf("=", 1);
            if (-1 != indexOf) {
                hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
            }
        }
        return hashMap;
    }

    public static JSONObject c(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static String d(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    public static String e(Context context) {
        DisplayMetrics i = i(context);
        return i.widthPixels + "*" + i.heightPixels;
    }

    private static String f() {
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

    public static String g(Context context) {
        return "-1;-1";
    }

    public static ActivityInfo h(Context context) {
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
            e.a(th);
            return null;
        }
    }

    private static DisplayMetrics i(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str) {
        return (!EnvUtils.b() || !TextUtils.equals(str, f3206c)) ? "com.eg.android.AlipayGphone.IAlixPay" : "com.eg.android.AlipayGphoneRC.IAlixPay";
    }

    public static String c(Context context) {
        String b2 = b();
        String c2 = c();
        String d2 = d(context);
        String e2 = e(context);
        return " (" + b2 + g.f3193b + c2 + g.f3193b + d2 + g.f3193b + g.f3193b + e2 + ")(sdk android)";
    }

    public static Map<String, String> a(c.a.b.i.a aVar, String str) {
        String[] split;
        HashMap hashMap = new HashMap(4);
        int indexOf = str.indexOf(63);
        if (indexOf != -1 && indexOf < str.length() - 1) {
            for (String str2 : str.substring(indexOf + 1).split(c.a.b.i.a.k)) {
                int indexOf2 = str2.indexOf(61, 1);
                if (indexOf2 != -1 && indexOf2 < str2.length() - 1) {
                    hashMap.put(str2.substring(0, indexOf2), b(aVar, str2.substring(indexOf2 + 1)));
                }
            }
        }
        return hashMap;
    }

    public static boolean d(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final PackageInfo f3208a;

        /* renamed from: b  reason: collision with root package name */
        public final int f3209b;

        /* renamed from: c  reason: collision with root package name */
        public final String f3210c;

        public b(PackageInfo packageInfo, int i, String str) {
            this.f3208a = packageInfo;
            this.f3209b = i;
            this.f3210c = str;
        }

        public boolean a(c.a.b.i.a aVar) {
            Signature[] signatureArr = this.f3208a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String a2 = l.a(aVar, signature.toByteArray());
                if (a2 != null && !TextUtils.equals(a2, this.f3210c)) {
                    com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.H, String.format("Got %s, expected %s", a2, this.f3210c));
                    return true;
                }
            }
            return false;
        }

        public boolean a() {
            return this.f3208a.versionCode < this.f3209b;
        }
    }

    public static String e(String str) {
        try {
            Uri parse = Uri.parse(str);
            return String.format("%s%s", parse.getAuthority(), parse.getPath());
        } catch (Throwable th) {
            e.a(th);
            return "-";
        }
    }

    public static String b(c.a.b.i.a aVar, String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e2) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.F, e2);
            return "";
        }
    }

    public static int d() {
        try {
            return Process.myUid();
        } catch (Throwable th) {
            e.a(th);
            return -200;
        }
    }

    private static PackageInfo b(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, p.u);
    }

    public static String c() {
        String f2 = f();
        int indexOf = f2.indexOf("-");
        if (indexOf != -1) {
            f2 = f2.substring(0, indexOf);
        }
        int indexOf2 = f2.indexOf("\n");
        if (indexOf2 != -1) {
            f2 = f2.substring(0, indexOf2);
        }
        return "Linux " + f2;
    }

    public static boolean b(c.a.b.i.a aVar, Context context, List<a.b> list) {
        try {
            for (a.b bVar : list) {
                if (bVar != null) {
                    String str = bVar.f2594a;
                    if (EnvUtils.b() && f3205b.equals(str)) {
                        str = f3206c;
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
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.i0, th);
            return false;
        }
    }

    public static boolean e() {
        try {
            String[] split = c.a.b.d.a.p().j().split("\\|");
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
            e.a(th);
            return false;
        }
    }

    public static String f(Context context) {
        String a2 = k.a(context);
        return a2.substring(0, a2.indexOf("://"));
    }

    public static String f(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(str.getBytes());
            return a(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static String a(String str, String str2, String str3) {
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

    public static String c(c.a.b.i.a aVar, String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e2) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, "rflex", e2.getClass().getSimpleName());
            return null;
        }
    }

    public static boolean b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(a(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable th) {
            e.a(th);
            return false;
        }
    }

    public static String a(c.a.b.i.a aVar, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e2) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.n, com.alipay.sdk.app.c.b.z, e2);
            return null;
        }
    }

    public static String b() {
        return "Android " + Build.VERSION.RELEASE;
    }

    public static int b(int i) {
        return i / com.google.android.exoplayer2.e0.q.a.q;
    }

    public static b a(c.a.b.i.a aVar, Context context, List<a.b> list) {
        b a2;
        if (list == null) {
            return null;
        }
        for (a.b bVar : list) {
            if (bVar != null && (a2 = a(aVar, context, bVar.f2594a, bVar.f2595b, bVar.f2596c)) != null && !a2.a(aVar) && !a2.a()) {
                return a2;
            }
        }
        return null;
    }

    private static b a(c.a.b.i.a aVar, Context context, String str, int i, String str2) {
        PackageInfo packageInfo;
        if (EnvUtils.b() && f3205b.equals(str)) {
            str = f3206c;
        }
        try {
            packageInfo = b(context, str);
        } catch (Throwable th) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.n, com.alipay.sdk.app.c.b.w, th.getMessage());
            packageInfo = null;
        }
        if (!a(aVar, packageInfo)) {
            return null;
        }
        return a(packageInfo, i, str2);
    }

    private static boolean a(c.a.b.i.a aVar, PackageInfo packageInfo) {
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
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.n, com.alipay.sdk.app.c.b.x, str);
        }
        return z;
    }

    private static b a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new b(packageInfo, i, str);
    }

    public static boolean a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f3204a, 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            if (!TextUtils.equals(str, e[0])) {
                if (!TextUtils.equals(str, e[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(int i) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, String str) {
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

    public static boolean a(c.a.b.i.a aVar, String str, Activity activity) {
        int parseInt;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith(c.a.b.c.a.l.toLowerCase()) || str.toLowerCase().startsWith(c.a.b.c.a.m.toLowerCase())) {
            try {
                b a2 = a(aVar, activity, com.alipay.sdk.app.a.f3152d);
                if (a2 != null && !a2.a() && !a2.a(aVar)) {
                    if (str.startsWith("intent://platformapi/startapp")) {
                        str = str.replaceFirst("intent://platformapi/startapp\\?", c.a.b.c.a.l);
                    }
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                }
            } catch (Throwable unused) {
            }
            return true;
        } else if (TextUtils.equals(str, c.a.b.c.a.o) || TextUtils.equals(str, c.a.b.c.a.p)) {
            com.alipay.sdk.app.b.a(com.alipay.sdk.app.b.c());
            activity.finish();
            return true;
        } else if (!str.startsWith(c.a.b.c.a.n)) {
            return false;
        } else {
            try {
                String substring = str.substring(str.indexOf(c.a.b.c.a.n) + 24);
                parseInt = Integer.parseInt(substring.substring(substring.lastIndexOf(c.a.b.c.a.q) + 10));
            } catch (Exception unused2) {
                com.alipay.sdk.app.b.a(com.alipay.sdk.app.b.e());
            }
            if (!(parseInt == c.SUCCEEDED.a() || parseInt == c.PAY_WAITTING.a())) {
                c b2 = c.b(c.FAILED.a());
                com.alipay.sdk.app.b.a(com.alipay.sdk.app.b.a(b2.a(), b2.b(), ""));
                activity.runOnUiThread(new a(activity));
                return true;
            }
            if (c.a.b.c.a.u) {
                StringBuilder sb = new StringBuilder();
                String decode = URLDecoder.decode(str);
                String decode2 = URLDecoder.decode(decode);
                String str3 = decode2.substring(decode2.indexOf(c.a.b.c.a.n) + 24, decode2.lastIndexOf(c.a.b.c.a.q)).split(c.a.b.c.a.s)[0];
                int indexOf = decode.indexOf(c.a.b.c.a.s) + 12;
                sb.append(str3);
                sb.append(c.a.b.c.a.s);
                sb.append(decode.substring(indexOf, decode.indexOf(c.a.b.i.a.k, indexOf)));
                sb.append(decode.substring(decode.indexOf(c.a.b.i.a.k, indexOf)));
                str2 = sb.toString();
            } else {
                String decode3 = URLDecoder.decode(str);
                str2 = decode3.substring(decode3.indexOf(c.a.b.c.a.n) + 24, decode3.lastIndexOf(c.a.b.c.a.q));
            }
            c b3 = c.b(parseInt);
            com.alipay.sdk.app.b.a(com.alipay.sdk.app.b.a(b3.a(), b3.b(), str2));
            activity.runOnUiThread(new a(activity));
            return true;
        }
    }

    public static String a(c.a.b.i.a aVar, Context context) {
        return a(aVar, context, context.getPackageName());
    }

    private static String a(c.a.b.i.a aVar, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.w, th);
            return "";
        }
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(Character.forDigit((b2 & 240) >> 4, 16));
            sb.append(Character.forDigit(b2 & 15, 16));
        }
        return sb.toString();
    }

    public static String a(c.a.b.i.a aVar) {
        return c(aVar, "ro.build.fingerprint");
    }
}
