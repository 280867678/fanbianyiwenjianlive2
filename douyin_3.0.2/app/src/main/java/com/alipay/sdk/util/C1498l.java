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
import com.alipay.sdk.app.C1435a;
import com.alipay.sdk.app.C1443b;
import com.alipay.sdk.app.EnumC1444c;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p108b.C1446a;
import com.alipay.sdk.p114g.C1473a;
import com.google.android.exoplayer2.extractor.p165b.DefaultOggSeeker;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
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
public class C1498l {

    /* renamed from: a */
    static final String f10020a = "com.eg.android.AlipayGphone";

    /* renamed from: b */
    static final int f10021b = 125;

    /* renamed from: c */
    private static final String f10022c = "com.alipay.android.app";

    /* renamed from: d */
    private static final String f10023d = "com.eg.android.AlipayGphoneRC";

    /* renamed from: e */
    private static final int f10024e = 99;

    /* renamed from: f */
    private static final String[] f10025f = {"10.1.5.1013151", "10.1.5.1013148"};

    /* renamed from: g */
    public static String m28611g(Context context) {
        return "-1;-1";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m28649a() {
        if (EnvUtils.m28986b()) {
            return f10023d;
        }
        try {
            return C1435a.f9678a.get(0).f9844a;
        } catch (Throwable unused) {
            return f10020a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m28634a(String str) {
        return (!EnvUtils.m28986b() || !TextUtils.equals(str, f10023d)) ? "com.eg.android.AlipayGphone.IAlixPay" : "com.eg.android.AlipayGphoneRC.IAlixPay";
    }

    /* renamed from: b */
    public static Map<String, String> m28625b(String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(C1473a.f9908b)) {
            int indexOf = str2.indexOf("=", 1);
            if (-1 != indexOf) {
                hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m28637a(C1473a aVar, String str) {
        String[] split;
        HashMap hashMap = new HashMap(4);
        int indexOf = str.indexOf(63);
        if (indexOf != -1 && indexOf < str.length() - 1) {
            for (String str2 : str.substring(indexOf + 1).split(C1473a.f9908b)) {
                int indexOf2 = str2.indexOf(61, 1);
                if (indexOf2 != -1 && indexOf2 < str2.length() - 1) {
                    hashMap.put(str2.substring(0, indexOf2), m28626b(aVar, str2.substring(indexOf2 + 1)));
                }
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    public static JSONObject m28621c(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: b */
    public static String m28626b(C1473a aVar, String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            C1436a.m28941a(aVar, C1442b.f9735b, C1442b.f9755v, e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m28633a(String str, String str2, String str3) {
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
    public static String m28635a(C1473a aVar, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e) {
            C1436a.m28941a(aVar, C1442b.f9737d, C1442b.f9749p, e);
            return null;
        }
    }

    /* renamed from: a */
    public static C1500a m28639a(C1473a aVar, Context context, List<C1446a.C1448a> list) {
        C1500a a;
        if (list == null) {
            return null;
        }
        for (C1446a.C1448a aVar2 : list) {
            if (aVar2 != null && (a = m28640a(aVar, context, aVar2.f9844a, aVar2.f9845b, aVar2.f9846c)) != null && !a.m28607a(aVar) && !a.m28608a()) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static C1500a m28640a(C1473a aVar, Context context, String str, int i, String str2) {
        PackageInfo packageInfo;
        if (EnvUtils.m28986b() && f10020a.equals(str)) {
            str = f10023d;
        }
        try {
            packageInfo = m28628b(context, str);
        } catch (Throwable th) {
            C1436a.m28942a(aVar, C1442b.f9737d, C1442b.f9746m, th.getMessage());
            packageInfo = null;
        }
        if (!m28638a(aVar, packageInfo)) {
            return null;
        }
        return m28644a(packageInfo, i, str2);
    }

    /* renamed from: a */
    private static boolean m28638a(C1473a aVar, PackageInfo packageInfo) {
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
            C1436a.m28942a(aVar, C1442b.f9737d, C1442b.f9747n, str);
        }
        return z;
    }

    /* renamed from: b */
    private static PackageInfo m28628b(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, PsExtractor.f15100f);
    }

    /* renamed from: a */
    private static C1500a m28644a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new C1500a(packageInfo, i, str);
    }

    /* renamed from: com.alipay.sdk.util.l$a */
    /* loaded from: classes.dex */
    public static final class C1500a {

        /* renamed from: a */
        public final PackageInfo f10027a;

        /* renamed from: b */
        public final int f10028b;

        /* renamed from: c */
        public final String f10029c;

        public C1500a(PackageInfo packageInfo, int i, String str) {
            this.f10027a = packageInfo;
            this.f10028b = i;
            this.f10029c = str;
        }

        /* renamed from: a */
        public boolean m28607a(C1473a aVar) {
            Signature[] signatureArr = this.f10027a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String a = C1498l.m28635a(aVar, signature.toByteArray());
                if (a != null && !TextUtils.equals(a, this.f10029c)) {
                    C1436a.m28942a(aVar, C1442b.f9735b, C1442b.f9757x, String.format("Got %s, expected %s", a, this.f10029c));
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        public boolean m28608a() {
            return this.f10027a.versionCode < this.f10028b;
        }
    }

    /* renamed from: a */
    public static boolean m28647a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f10022c, 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m28627b(C1473a aVar, Context context, List<C1446a.C1448a> list) {
        try {
            for (C1446a.C1448a aVar2 : list) {
                if (aVar2 != null) {
                    String str = aVar2.f9844a;
                    if (EnvUtils.m28986b() && f10020a.equals(str)) {
                        str = f10023d;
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
            C1436a.m28941a(aVar, C1442b.f9735b, C1442b.f9712Y, th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m28645a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            if (!TextUtils.equals(str, f10025f[0])) {
                if (!TextUtils.equals(str, f10025f[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m28629b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m28649a(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable th) {
            C1487e.m28689a(th);
            return false;
        }
    }

    /* renamed from: c */
    public static String m28623c(Context context) {
        String b = m28631b();
        String c = m28624c();
        String d = m28619d(context);
        String e = m28616e(context);
        return " (" + b + C1493g.f10006b + c + C1493g.f10006b + d + C1493g.f10006b + C1493g.f10006b + e + ")(sdk android)";
    }

    /* renamed from: b */
    public static String m28631b() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* renamed from: c */
    public static String m28624c() {
        String f = m28614f();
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
    private static String m28614f() {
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
    public static String m28619d(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* renamed from: e */
    public static String m28616e(Context context) {
        DisplayMetrics i = m28609i(context);
        return i.widthPixels + "*" + i.heightPixels;
    }

    /* renamed from: i */
    private static DisplayMetrics m28609i(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: f */
    public static String m28613f(Context context) {
        String a = C1497k.m28651a(context);
        return a.substring(0, a.indexOf("://"));
    }

    /* renamed from: a */
    public static String m28648a(int i) {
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
    public static boolean m28618d(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m28646a(Context context, String str) {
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
    public static boolean m28636a(C1473a aVar, String str, final Activity activity) {
        C1500a a;
        int parseInt;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith(C1422a.f9575l.toLowerCase()) || str.toLowerCase().startsWith(C1422a.f9576m.toLowerCase())) {
            try {
                a = m28639a(aVar, activity, C1435a.f9678a);
            } catch (Throwable unused) {
            }
            if (a != null && !a.m28608a() && !a.m28607a(aVar)) {
                if (str.startsWith("intent://platformapi/startapp")) {
                    str = str.replaceFirst("intent://platformapi/startapp\\?", C1422a.f9575l);
                }
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            }
            return true;
        } else if (TextUtils.equals(str, C1422a.f9578o) || TextUtils.equals(str, C1422a.f9579p)) {
            C1443b.m28901a(C1443b.m28898c());
            activity.finish();
            return true;
        } else if (!str.startsWith(C1422a.f9577n)) {
            return false;
        } else {
            try {
                String substring = str.substring(str.indexOf(C1422a.f9577n) + 24);
                parseInt = Integer.parseInt(substring.substring(substring.lastIndexOf(C1422a.f9580q) + 10));
            } catch (Exception unused2) {
                C1443b.m28901a(C1443b.m28896e());
            }
            if (!(parseInt == EnumC1444c.SUCCEEDED.m28895a() || parseInt == EnumC1444c.PAY_WAITTING.m28895a())) {
                EnumC1444c b = EnumC1444c.m28891b(EnumC1444c.FAILED.m28895a());
                C1443b.m28901a(C1443b.m28902a(b.m28895a(), b.m28892b(), ""));
                activity.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.util.l.1
                    @Override // java.lang.Runnable
                    public void run() {
                        activity.finish();
                    }
                });
                return true;
            }
            if (C1422a.f9584u) {
                StringBuilder sb = new StringBuilder();
                String decode = URLDecoder.decode(str);
                String decode2 = URLDecoder.decode(decode);
                String str3 = decode2.substring(decode2.indexOf(C1422a.f9577n) + 24, decode2.lastIndexOf(C1422a.f9580q)).split(C1422a.f9582s)[0];
                int indexOf = decode.indexOf(C1422a.f9582s) + 12;
                sb.append(str3);
                sb.append(C1422a.f9582s);
                sb.append(decode.substring(indexOf, decode.indexOf(C1473a.f9908b, indexOf)));
                sb.append(decode.substring(decode.indexOf(C1473a.f9908b, indexOf)));
                str2 = sb.toString();
            } else {
                String decode3 = URLDecoder.decode(str);
                str2 = decode3.substring(decode3.indexOf(C1422a.f9577n) + 24, decode3.lastIndexOf(C1422a.f9580q));
            }
            EnumC1444c b2 = EnumC1444c.m28891b(parseInt);
            C1443b.m28901a(C1443b.m28902a(b2.m28895a(), b2.m28892b(), str2));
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
    public static String m28642a(C1473a aVar, Context context) {
        return m28641a(aVar, context, context.getPackageName());
    }

    /* renamed from: a */
    private static String m28641a(C1473a aVar, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            C1436a.m28941a(aVar, C1442b.f9735b, C1442b.f9746m, th);
            return "";
        }
    }

    /* renamed from: e */
    public static String m28615e(String str) {
        try {
            Uri parse = Uri.parse(str);
            return String.format("%s%s", parse.getAuthority(), parse.getPath());
        } catch (Throwable th) {
            C1487e.m28689a(th);
            return "-";
        }
    }

    /* renamed from: f */
    public static String m28612f(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(str.getBytes());
            return m28632a(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m28632a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(Character.forDigit((b & 240) >> 4, 16));
            sb.append(Character.forDigit(b & 15, 16));
        }
        return sb.toString();
    }

    /* renamed from: d */
    public static int m28620d() {
        try {
            return Process.myUid();
        } catch (Throwable th) {
            C1487e.m28689a(th);
            return -200;
        }
    }

    /* renamed from: h */
    public static ActivityInfo m28610h(Context context) {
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
            C1487e.m28689a(th);
            return null;
        }
    }

    /* renamed from: b */
    public static int m28630b(int i) {
        return i / DefaultOggSeeker.f13855b;
    }

    /* renamed from: e */
    public static boolean m28617e() {
        try {
            String[] split = C1446a.m28867p().m28873j().split("\\|");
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
            C1487e.m28689a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static String m28643a(C1473a aVar) {
        return m28622c(aVar, "ro.build.fingerprint");
    }

    /* renamed from: c */
    public static String m28622c(C1473a aVar, String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            C1436a.m28942a(aVar, C1442b.f9735b, "rflex", e.getClass().getSimpleName());
            return null;
        }
    }
}
