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
import com.alipay.sdk.app.C0991i;
import com.alipay.sdk.app.C0992j;
import com.alipay.sdk.app.EnumC0993k;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.data.C1004a;
import com.alipay.sdk.sys.C1031a;
import com.seven.movie.common.utils.IOUtils;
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
import org.apache.commons.cli.HelpFormatter;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.util.n */
/* loaded from: classes.dex */
public class C1052n {

    /* renamed from: a */
    static final String f663a = "com.eg.android.AlipayGphone";

    /* renamed from: b */
    static final int f664b = 125;

    /* renamed from: c */
    private static final String f665c = "com.alipay.android.app";

    /* renamed from: d */
    private static final String f666d = "com.eg.android.AlipayGphoneRC";

    /* renamed from: e */
    private static final int f667e = 99;

    /* renamed from: f */
    private static final String[] f668f = {"10.1.5.1013151", "10.1.5.1013148"};

    /* renamed from: g */
    public static String m2084g(Context context) {
        return "-1;-1";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m2117a() {
        if (EnvUtils.isSandBox()) {
            return f666d;
        }
        try {
            return C0991i.f306a.get(0).f489a;
        } catch (Throwable unused) {
            return f663a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m2103a(String str) {
        return (!EnvUtils.isSandBox() || !TextUtils.equals(str, f666d)) ? "com.eg.android.AlipayGphone.IAlixPay" : "com.eg.android.AlipayGphoneRC.IAlixPay";
    }

    /* renamed from: b */
    public static Map<String, String> m2095b(String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(C1031a.f565b)) {
            int indexOf = str2.indexOf("=", 1);
            if (-1 != indexOf) {
                hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m2105a(C1031a aVar, String str) {
        String[] split;
        HashMap hashMap = new HashMap(4);
        int indexOf = str.indexOf(63);
        if (indexOf != -1 && indexOf < str.length() - 1) {
            for (String str2 : str.substring(indexOf + 1).split(C1031a.f565b)) {
                int indexOf2 = str2.indexOf(61, 1);
                if (indexOf2 != -1 && indexOf2 < str2.length() - 1) {
                    hashMap.put(str2.substring(0, indexOf2), m2096b(aVar, str2.substring(indexOf2 + 1)));
                }
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    public static JSONObject m2092c(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* renamed from: b */
    public static String m2096b(C1031a aVar, String str) {
        try {
            return URLDecoder.decode(str, EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException e) {
            C0994a.m2373a(aVar, C1000c.f373b, C1000c.f392u, e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m2102a(String str, String str2, String str3) {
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
    public static String m2104a(C1031a aVar, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e) {
            C0994a.m2373a(aVar, "auth", C1000c.f386o, e);
            return null;
        }
    }

    /* renamed from: a */
    public static C1053a m2108a(C1031a aVar, Context context, List<C1004a.C1005a> list) {
        C1053a a;
        if (list == null) {
            return null;
        }
        for (C1004a.C1005a aVar2 : list) {
            if (aVar2 != null && (a = m2109a(aVar, context, aVar2.f489a, aVar2.f490b, aVar2.f491c)) != null && !a.m2081a(aVar) && !a.m2082a()) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static C1053a m2109a(C1031a aVar, Context context, String str, int i, String str2) {
        PackageInfo packageInfo;
        if (EnvUtils.isSandBox() && f663a.equals(str)) {
            str = f666d;
        }
        try {
            packageInfo = m2098b(context, str);
        } catch (Throwable th) {
            C0994a.m2374a(aVar, "auth", C1000c.f383l, th.getMessage());
            packageInfo = null;
        }
        if (!m2107a(aVar, packageInfo)) {
            return null;
        }
        return m2112a(packageInfo, i, str2);
    }

    /* renamed from: a */
    private static boolean m2107a(C1031a aVar, PackageInfo packageInfo) {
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
            C0994a.m2374a(aVar, "auth", C1000c.f384m, str);
        }
        return z;
    }

    /* renamed from: b */
    private static PackageInfo m2098b(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, 192);
    }

    /* renamed from: a */
    private static C1053a m2112a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new C1053a(packageInfo, i, str);
    }

    /* renamed from: com.alipay.sdk.util.n$a */
    /* loaded from: classes.dex */
    public static final class C1053a {

        /* renamed from: a */
        public final PackageInfo f669a;

        /* renamed from: b */
        public final int f670b;

        /* renamed from: c */
        public final String f671c;

        public C1053a(PackageInfo packageInfo, int i, String str) {
            this.f669a = packageInfo;
            this.f670b = i;
            this.f671c = str;
        }

        /* renamed from: a */
        public boolean m2081a(C1031a aVar) {
            Signature[] signatureArr = this.f669a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String a = C1052n.m2104a(aVar, signature.toByteArray());
                if (a != null && !TextUtils.equals(a, this.f671c)) {
                    C0994a.m2374a(aVar, C1000c.f373b, C1000c.f394w, String.format("Got %s, expected %s", a, this.f671c));
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        public boolean m2082a() {
            return this.f669a.versionCode < this.f670b;
        }
    }

    /* renamed from: a */
    public static boolean m2115a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f665c, 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m2097b(C1031a aVar, Context context, List<C1004a.C1005a> list) {
        try {
            for (C1004a.C1005a aVar2 : list) {
                if (aVar2 != null) {
                    String str = aVar2.f489a;
                    if (EnvUtils.isSandBox() && f663a.equals(str)) {
                        str = f666d;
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
            C0994a.m2373a(aVar, C1000c.f373b, C1000c.f350W, th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m2113a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            if (!TextUtils.equals(str, f668f[0])) {
                if (!TextUtils.equals(str, f668f[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m2099b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m2117a(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable th) {
            C1040c.m2158a(th);
            return false;
        }
    }

    /* renamed from: c */
    public static String m2093c(Context context) {
        String b = m2100b();
        String c = m2094c();
        String d = m2090d(context);
        String e = m2088e(context);
        return " (" + b + C1047i.f649b + c + C1047i.f649b + d + C1047i.f649b + C1047i.f649b + e + ")(sdk android)";
    }

    /* renamed from: b */
    public static String m2100b() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* renamed from: c */
    public static String m2094c() {
        String d = m2091d();
        int indexOf = d.indexOf(HelpFormatter.DEFAULT_OPT_PREFIX);
        if (indexOf != -1) {
            d = d.substring(0, indexOf);
        }
        int indexOf2 = d.indexOf(IOUtils.LINE_SEPARATOR_UNIX);
        if (indexOf2 != -1) {
            d = d.substring(0, indexOf2);
        }
        return "Linux " + d;
    }

    /* renamed from: d */
    private static String m2091d() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(readLine);
            if (!matcher.matches() || matcher.groupCount() < 4) {
                return "Unavailable";
            }
            return matcher.group(1) + IOUtils.LINE_SEPARATOR_UNIX + matcher.group(2) + ConstantUtils.PLACEHOLDER_STR_ONE + matcher.group(3) + IOUtils.LINE_SEPARATOR_UNIX + matcher.group(4);
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    /* renamed from: d */
    public static String m2090d(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* renamed from: e */
    public static String m2088e(Context context) {
        DisplayMetrics h = m2083h(context);
        return h.widthPixels + "*" + h.heightPixels;
    }

    /* renamed from: h */
    private static DisplayMetrics m2083h(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: f */
    public static String m2086f(Context context) {
        String a = C1051m.m2119a(context);
        return a.substring(0, a.indexOf("://"));
    }

    /* renamed from: a */
    public static String m2116a(int i) {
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
    public static boolean m2089d(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m2114a(Context context, String str) {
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
    public static boolean m2106a(C1031a aVar, WebView webView, String str, Activity activity) {
        int parseInt;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (str.toLowerCase().startsWith(C1001a.f419l.toLowerCase()) || str.toLowerCase().startsWith(C1001a.f420m.toLowerCase())) {
            try {
                C1053a a = m2108a(aVar, activity, C0991i.f306a);
                if (a != null && !a.m2082a() && !a.m2081a(aVar)) {
                    if (str.startsWith("intent://platformapi/startapp")) {
                        str = str.replaceFirst("intent://platformapi/startapp\\?", C1001a.f419l);
                    }
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                }
            } catch (Throwable unused) {
            }
            return true;
        } else if (TextUtils.equals(str, C1001a.f422o) || TextUtils.equals(str, C1001a.f423p)) {
            C0992j.m2388a(C0992j.m2385c());
            activity.finish();
            return true;
        } else if (!str.startsWith(C1001a.f421n)) {
            return false;
        } else {
            try {
                String substring = str.substring(str.indexOf(C1001a.f421n) + 24);
                parseInt = Integer.parseInt(substring.substring(substring.lastIndexOf(C1001a.f424q) + 10));
            } catch (Exception unused2) {
                C0992j.m2388a(C0992j.m2383e());
            }
            if (!(parseInt == EnumC0993k.SUCCEEDED.m2382a() || parseInt == EnumC0993k.PAY_WAITTING.m2382a())) {
                EnumC0993k b = EnumC0993k.m2378b(EnumC0993k.FAILED.m2382a());
                C0992j.m2388a(C0992j.m2389a(b.m2382a(), b.m2379b(), ""));
                activity.runOnUiThread(new RunnableC1054o(activity));
                return true;
            }
            if (C1001a.f428u) {
                StringBuilder sb = new StringBuilder();
                String decode = URLDecoder.decode(str);
                String decode2 = URLDecoder.decode(decode);
                String str3 = decode2.substring(decode2.indexOf(C1001a.f421n) + 24, decode2.lastIndexOf(C1001a.f424q)).split(C1001a.f426s)[0];
                int indexOf = decode.indexOf(C1001a.f426s) + 12;
                sb.append(str3);
                sb.append(C1001a.f426s);
                sb.append(decode.substring(indexOf, decode.indexOf(C1031a.f565b, indexOf)));
                sb.append(decode.substring(decode.indexOf(C1031a.f565b, indexOf)));
                str2 = sb.toString();
            } else {
                String decode3 = URLDecoder.decode(str);
                str2 = decode3.substring(decode3.indexOf(C1001a.f421n) + 24, decode3.lastIndexOf(C1001a.f424q));
            }
            EnumC0993k b2 = EnumC0993k.m2378b(parseInt);
            C0992j.m2388a(C0992j.m2389a(b2.m2382a(), b2.m2379b(), str2));
            activity.runOnUiThread(new RunnableC1054o(activity));
            return true;
        }
    }

    /* renamed from: a */
    public static String m2111a(C1031a aVar, Context context) {
        return m2110a(aVar, context, context.getPackageName());
    }

    /* renamed from: a */
    private static String m2110a(C1031a aVar, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            C0994a.m2373a(aVar, C1000c.f373b, C1000c.f383l, th);
            return "";
        }
    }

    /* renamed from: e */
    public static String m2087e(String str) {
        try {
            Uri parse = Uri.parse(str);
            return String.format("%s%s", parse.getAuthority(), parse.getPath());
        } catch (Throwable th) {
            C1040c.m2158a(th);
            return HelpFormatter.DEFAULT_OPT_PREFIX;
        }
    }

    /* renamed from: f */
    public static String m2085f(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return m2101a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static String m2101a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(Character.forDigit((b & 240) >> 4, 16));
            sb.append(Character.forDigit(b & 15, 16));
        }
        return sb.toString();
    }
}
