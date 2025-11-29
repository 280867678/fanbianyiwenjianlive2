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
import com.alipay.sdk.app.C2742i;
import com.alipay.sdk.app.C2743j;
import com.alipay.sdk.app.EnumC2744k;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p080b.C2746a;
import com.alipay.sdk.p086g.C2773a;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.proguard.C16075n;
import com.xiaomi.mipush.sdk.C16737c;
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

/* renamed from: com.alipay.sdk.util.o */
/* loaded from: classes2.dex */
public class C2799o {

    /* renamed from: a */
    static final String f5778a = "com.eg.android.AlipayGphone";

    /* renamed from: b */
    static final int f5779b = 125;

    /* renamed from: c */
    private static final String f5780c = "com.alipay.android.app";

    /* renamed from: d */
    private static final String f5781d = "com.eg.android.AlipayGphoneRC";

    /* renamed from: e */
    private static final int f5782e = 99;

    /* renamed from: f */
    private static final String[] f5783f = {"10.1.5.1013151", "10.1.5.1013148"};

    /* renamed from: g */
    public static String m66506g(Context context) {
        return "-1;-1";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m66539a() {
        if (EnvUtils.m66876b()) {
            return f5781d;
        }
        try {
            return C2742i.f5542a.get(0).f5599a;
        } catch (Throwable unused) {
            return "com.eg.android.AlipayGphone";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m66525a(String str) {
        return (!EnvUtils.m66876b() || !TextUtils.equals(str, f5781d)) ? "com.eg.android.AlipayGphone.IAlixPay" : "com.eg.android.AlipayGphoneRC.IAlixPay";
    }

    /* renamed from: b */
    public static Map<String, String> m66517b(String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(C2773a.f5664b)) {
            int indexOf = str2.indexOf("=", 1);
            if (-1 != indexOf) {
                hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m66527a(C2773a aVar, String str) {
        String[] split;
        HashMap hashMap = new HashMap(4);
        int indexOf = str.indexOf(63);
        if (indexOf != -1 && indexOf < str.length() - 1) {
            for (String str2 : str.substring(indexOf + 1).split(C2773a.f5664b)) {
                int indexOf2 = str2.indexOf(61, 1);
                if (indexOf2 != -1 && indexOf2 < str2.length() - 1) {
                    hashMap.put(str2.substring(0, indexOf2), m66518b(aVar, str2.substring(indexOf2 + 1)));
                }
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    public static JSONObject m66514c(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: b */
    public static String m66518b(C2773a aVar, String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            C2728a.m66835a(aVar, C2734c.f5493b, C2734c.f5512u, e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m66524a(String str, String str2, String str3) {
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
    public static String m66526a(C2773a aVar, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e) {
            C2728a.m66835a(aVar, "auth", C2734c.f5506o, e);
            return null;
        }
    }

    /* renamed from: a */
    public static C2800a m66530a(C2773a aVar, Context context, List<C2746a.C2747a> list) {
        C2800a a;
        if (list == null) {
            return null;
        }
        for (C2746a.C2747a aVar2 : list) {
            if (aVar2 != null && (a = m66531a(aVar, context, aVar2.f5599a, aVar2.f5600b, aVar2.f5601c)) != null && !a.m66503a(aVar) && !a.m66504a()) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static C2800a m66531a(C2773a aVar, Context context, String str, int i, String str2) {
        PackageInfo packageInfo;
        if (EnvUtils.m66876b() && "com.eg.android.AlipayGphone".equals(str)) {
            str = f5781d;
        }
        try {
            packageInfo = m66520b(context, str);
        } catch (Throwable th) {
            C2728a.m66836a(aVar, "auth", C2734c.f5503l, th.getMessage());
            packageInfo = null;
        }
        if (!m66529a(aVar, packageInfo)) {
            return null;
        }
        return m66534a(packageInfo, i, str2);
    }

    /* renamed from: a */
    private static boolean m66529a(C2773a aVar, PackageInfo packageInfo) {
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
            C2728a.m66836a(aVar, "auth", C2734c.f5504m, str);
        }
        return z;
    }

    /* renamed from: b */
    private static PackageInfo m66520b(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, 192);
    }

    /* renamed from: a */
    private static C2800a m66534a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new C2800a(packageInfo, i, str);
    }

    /* renamed from: com.alipay.sdk.util.o$a */
    /* loaded from: classes2.dex */
    public static final class C2800a {

        /* renamed from: a */
        public final PackageInfo f5784a;

        /* renamed from: b */
        public final int f5785b;

        /* renamed from: c */
        public final String f5786c;

        public C2800a(PackageInfo packageInfo, int i, String str) {
            this.f5784a = packageInfo;
            this.f5785b = i;
            this.f5786c = str;
        }

        /* renamed from: a */
        public boolean m66503a(C2773a aVar) {
            Signature[] signatureArr = this.f5784a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String a = C2799o.m66526a(aVar, signature.toByteArray());
                if (a != null && !TextUtils.equals(a, this.f5786c)) {
                    C2728a.m66836a(aVar, C2734c.f5493b, C2734c.f5514w, String.format("Got %s, expected %s", a, this.f5786c));
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        public boolean m66504a() {
            return this.f5784a.versionCode < this.f5785b;
        }
    }

    /* renamed from: a */
    public static boolean m66537a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f5780c, 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m66519b(C2773a aVar, Context context, List<C2746a.C2747a> list) {
        try {
            for (C2746a.C2747a aVar2 : list) {
                if (aVar2 != null) {
                    String str = aVar2.f5599a;
                    if (EnvUtils.m66876b() && "com.eg.android.AlipayGphone".equals(str)) {
                        str = f5781d;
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
            C2728a.m66835a(aVar, C2734c.f5493b, C2734c.f5470W, th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m66535a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            if (!TextUtils.equals(str, f5783f[0])) {
                if (!TextUtils.equals(str, f5783f[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m66521b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m66539a(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable th) {
            C2788e.m66577a(th);
            return false;
        }
    }

    /* renamed from: c */
    public static String m66515c(Context context) {
        String b = m66522b();
        String c = m66516c();
        String d = m66512d(context);
        String e = m66510e(context);
        return " (" + b + C2794j.f5764b + c + C2794j.f5764b + d + C2794j.f5764b + C2794j.f5764b + e + ")(sdk android)";
    }

    /* renamed from: b */
    public static String m66522b() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* renamed from: c */
    public static String m66516c() {
        String d = m66513d();
        int indexOf = d.indexOf(C16737c.f52603s);
        if (indexOf != -1) {
            d = d.substring(0, indexOf);
        }
        int indexOf2 = d.indexOf("\n");
        if (indexOf2 != -1) {
            d = d.substring(0, indexOf2);
        }
        return "Linux " + d;
    }

    /* renamed from: d */
    private static String m66513d() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(readLine);
            if (!matcher.matches() || matcher.groupCount() < 4) {
                return "Unavailable";
            }
            return matcher.group(1) + "\n" + matcher.group(2) + ConstantUtils.PLACEHOLDER_STR_ONE + matcher.group(3) + "\n" + matcher.group(4);
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    /* renamed from: d */
    public static String m66512d(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* renamed from: e */
    public static String m66510e(Context context) {
        DisplayMetrics h = m66505h(context);
        return h.widthPixels + "*" + h.heightPixels;
    }

    /* renamed from: h */
    private static DisplayMetrics m66505h(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: f */
    public static String m66508f(Context context) {
        String a = C2798n.m66541a(context);
        return a.substring(0, a.indexOf("://"));
    }

    /* renamed from: a */
    public static String m66538a(int i) {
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

    /* renamed from: d */
    public static boolean m66511d(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m66536a(Context context, String str) {
        String str2 = "";
        try {
            String str3 = str2;
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    str3 = str3 + "#M";
                } else {
                    if (runningAppProcessInfo.processName.startsWith(str + C16737c.f52579I)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str3);
                        sb.append("#");
                        sb.append(runningAppProcessInfo.processName.replace(str + C16737c.f52579I, str2));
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
    public static boolean m66528a(C2773a aVar, WebView webView, String str, Activity activity) {
        int parseInt;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith(C2719a.f5347l.toLowerCase()) || str.toLowerCase().startsWith(C2719a.f5348m.toLowerCase())) {
            try {
                C2800a a = m66530a(aVar, activity, C2742i.f5542a);
                if (a != null && !a.m66504a() && !a.m66503a(aVar)) {
                    if (str.startsWith("intent://platformapi/startapp")) {
                        str = str.replaceFirst("intent://platformapi/startapp\\?", C2719a.f5347l);
                    }
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                }
            } catch (Throwable unused) {
            }
            return true;
        } else if (TextUtils.equals(str, C2719a.f5350o) || TextUtils.equals(str, C2719a.f5351p)) {
            C2743j.m66790a(C2743j.m66787c());
            activity.finish();
            return true;
        } else if (!str.startsWith(C2719a.f5349n)) {
            return false;
        } else {
            try {
                String substring = str.substring(str.indexOf(C2719a.f5349n) + 24);
                parseInt = Integer.parseInt(substring.substring(substring.lastIndexOf(C2719a.f5352q) + 10));
            } catch (Exception unused2) {
                C2743j.m66790a(C2743j.m66785e());
            }
            if (!(parseInt == EnumC2744k.SUCCEEDED.m66784a() || parseInt == EnumC2744k.PAY_WAITTING.m66784a())) {
                EnumC2744k b = EnumC2744k.m66780b(EnumC2744k.FAILED.m66784a());
                C2743j.m66790a(C2743j.m66791a(b.m66784a(), b.m66781b(), ""));
                activity.runOnUiThread(new RunnableC2801p(activity));
                return true;
            }
            if (C2719a.f5356u) {
                StringBuilder sb = new StringBuilder();
                String decode = URLDecoder.decode(str);
                String decode2 = URLDecoder.decode(decode);
                String str3 = decode2.substring(decode2.indexOf(C2719a.f5349n) + 24, decode2.lastIndexOf(C2719a.f5352q)).split(C2719a.f5354s)[0];
                int indexOf = decode.indexOf(C2719a.f5354s) + 12;
                sb.append(str3);
                sb.append(C2719a.f5354s);
                sb.append(decode.substring(indexOf, decode.indexOf(C2773a.f5664b, indexOf)));
                sb.append(decode.substring(decode.indexOf(C2773a.f5664b, indexOf)));
                str2 = sb.toString();
            } else {
                String decode3 = URLDecoder.decode(str);
                str2 = decode3.substring(decode3.indexOf(C2719a.f5349n) + 24, decode3.lastIndexOf(C2719a.f5352q));
            }
            EnumC2744k b2 = EnumC2744k.m66780b(parseInt);
            C2743j.m66790a(C2743j.m66791a(b2.m66784a(), b2.m66781b(), str2));
            activity.runOnUiThread(new RunnableC2801p(activity));
            return true;
        }
    }

    /* renamed from: a */
    public static String m66533a(C2773a aVar, Context context) {
        return m66532a(aVar, context, context.getPackageName());
    }

    /* renamed from: a */
    private static String m66532a(C2773a aVar, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            C2728a.m66835a(aVar, C2734c.f5493b, C2734c.f5503l, th);
            return "";
        }
    }

    /* renamed from: e */
    public static String m66509e(String str) {
        try {
            Uri parse = Uri.parse(str);
            return String.format("%s%s", parse.getAuthority(), parse.getPath());
        } catch (Throwable th) {
            C2788e.m66577a(th);
            return C16737c.f52603s;
        }
    }

    /* renamed from: f */
    public static String m66507f(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return m66523a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m66523a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(Character.forDigit((b & 240) >> 4, 16));
            sb.append(Character.forDigit(b & C16075n.f50006m, 16));
        }
        return sb.toString();
    }
}
