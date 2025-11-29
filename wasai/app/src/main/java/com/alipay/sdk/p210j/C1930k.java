package com.alipay.sdk.p210j;

import android.annotation.SuppressLint;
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
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import com.alipay.sdk.app.C1867a;
import com.alipay.sdk.app.C1880j;
import com.alipay.sdk.app.EnumC1881k;
import com.alipay.sdk.app.p200a.C1869a;
import com.alipay.sdk.p201b.C1892a;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Marker;

@SuppressLint({"SetJavaScriptEnabled", "DefaultLocale"})
/* renamed from: com.alipay.sdk.j.k */
/* loaded from: classes.dex */
public final class C1930k {

    /* renamed from: a */
    public static final String[] f8332a = {"10.1.5.1013151", "10.1.5.1013148"};

    /* renamed from: d */
    public static String m16349d() {
        return "-1;-1";
    }

    /* renamed from: a */
    public static String m16365a() {
        return C1867a.m16490a() ? "com.eg.android.AlipayGphoneRC" : "com.eg.android.AlipayGphone";
    }

    /* renamed from: a */
    public static Map<String, String> m16359a(String str) {
        String[] split;
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(ContainerUtils.FIELD_DELIMITER)) {
            int indexOf = str2.indexOf(ContainerUtils.KEY_VALUE_DELIMITER, 1);
            hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
        }
        return hashMap;
    }

    /* renamed from: a */
    public static String m16358a(String str, String str2, String str3) {
        try {
            int indexOf = str3.indexOf(str) + str.length();
            if (indexOf <= str.length()) {
                return "";
            }
            int i = 0;
            if (!TextUtils.isEmpty(str2)) {
                i = str3.indexOf(str2, indexOf);
            }
            if (i <= 0) {
                return str3.substring(indexOf);
            }
            return str3.substring(indexOf, i);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m16352b(String str, String str2, String str3) {
        try {
            int indexOf = str3.indexOf(str) + str.length();
            int i = 0;
            if (!TextUtils.isEmpty(str2)) {
                i = str3.indexOf(str2, indexOf);
            }
            if (i <= 0) {
                return str3.substring(indexOf);
            }
            return str3.substring(indexOf, i);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m16357a(byte[] bArr) {
        try {
            String obj = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey().toString();
            if (obj.indexOf("modulus") != -1) {
                return obj.substring(obj.indexOf("modulus") + 8, obj.lastIndexOf(",")).trim();
            }
            return null;
        } catch (Exception e) {
            C1869a.m16486a("auth", "GetPublicKeyFromSignEx", e);
            return null;
        }
    }

    /* renamed from: a */
    public static C1931a m16363a(Context context) {
        return m16362a(context, m16365a());
    }

    /* renamed from: a */
    private static boolean m16361a(PackageInfo packageInfo) {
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
            C1869a.m16487a("auth", "NotIncludeSignatures", str);
        }
        return z;
    }

    /* renamed from: b */
    private static PackageInfo m16354b(Context context, String str) {
        for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(192)) {
            if (packageInfo.packageName.equals(str)) {
                return packageInfo;
            }
        }
        return null;
    }

    /* renamed from: com.alipay.sdk.j.k$a */
    /* loaded from: classes.dex */
    public static class C1931a {

        /* renamed from: a */
        public Signature[] f8333a;

        /* renamed from: b */
        public int f8334b;

        /* renamed from: a */
        public final boolean m16338a() {
            Signature[] signatureArr = this.f8333a;
            if (signatureArr == null || signatureArr.length <= 0) {
                return false;
            }
            int i = 0;
            while (true) {
                Signature[] signatureArr2 = this.f8333a;
                if (i >= signatureArr2.length) {
                    return false;
                }
                String a = C1930k.m16357a(signatureArr2[i].toByteArray());
                if (a == null || TextUtils.equals(a, "b6cbad6cbd5ed0d209afc69ad3b7a617efaae9b3c47eabe0be42d924936fa78c8001b1fd74b079e5ff9690061dacfa4768e981a526b9ca77156ca36251cf2f906d105481374998a7e6e6e18f75ca98b8ed2eaf86ff402c874cca0a263053f22237858206867d210020daa38c48b20cc9dfd82b44a51aeb5db459b22794e2d649")) {
                    i++;
                } else {
                    C1869a.m16487a("biz", "PublicKeyUnmatch", a);
                    return true;
                }
            }
        }
    }

    /* renamed from: b */
    public static boolean m16355b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.alipay.android.app", 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m16350c(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m16365a(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode > 73;
        } catch (Throwable th) {
            C1869a.m16486a("biz", "CheckClientExistEx", th);
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m16348d(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m16365a(), 128);
            if (packageInfo == null) {
                return false;
            }
            String str = packageInfo.versionName;
            if (!TextUtils.equals(str, f8332a[0])) {
                if (!TextUtils.equals(str, f8332a[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m16346e(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m16365a(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static String m16344f(Context context) {
        String b = m16356b();
        String c = m16351c();
        String g = m16343g(context);
        String h = m16342h(context);
        return " (" + b + ";" + c + ";" + g + ";;" + h + ")(sdk android)";
    }

    /* renamed from: b */
    public static String m16356b() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* renamed from: a */
    public static WebView m16364a(Activity activity, String str, String str2) {
        Context applicationContext = activity.getApplicationContext();
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(applicationContext).sync();
            CookieManager.getInstance().setCookie(str, str2);
            CookieSyncManager.getInstance().sync();
        }
        LinearLayout linearLayout = new LinearLayout(applicationContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        activity.setContentView(linearLayout, layoutParams);
        WebView webView = new WebView(applicationContext);
        layoutParams.weight = 1.0f;
        webView.setVisibility(0);
        linearLayout.addView(webView, layoutParams);
        WebSettings settings = webView.getSettings();
        settings.setUserAgentString(settings.getUserAgentString() + m16344f(applicationContext));
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setMinimumFontSize(settings.getMinimumFontSize() + 8);
        settings.setAllowFileAccess(false);
        settings.setTextSize(WebSettings.TextSize.NORMAL);
        webView.setVerticalScrollbarOverlay(true);
        webView.setDownloadListener(new C1932l(applicationContext));
        if (Build.VERSION.SDK_INT >= 7) {
            try {
                Method method = webView.getSettings().getClass().getMethod("setDomStorageEnabled", Boolean.TYPE);
                if (method != null) {
                    method.invoke(webView.getSettings(), true);
                }
            } catch (Exception unused) {
            }
        }
        try {
            try {
                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                webView.removeJavascriptInterface("accessibility");
                webView.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            Method method2 = webView.getClass().getMethod("removeJavascriptInterface", new Class[0]);
            if (method2 != null) {
                method2.invoke(webView, "searchBoxJavaBridge_");
                method2.invoke(webView, "accessibility");
                method2.invoke(webView, "accessibilityTraversal");
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            webView.getSettings().setCacheMode(2);
        }
        webView.loadUrl(str);
        return webView;
    }

    /* renamed from: c */
    public static String m16351c() {
        String f = m16345f();
        int indexOf = f.indexOf("-");
        if (indexOf != -1) {
            f = f.substring(0, indexOf);
        }
        int indexOf2 = f.indexOf(IOUtils.LINE_SEPARATOR_UNIX);
        if (indexOf2 != -1) {
            f = f.substring(0, indexOf2);
        }
        return "Linux " + f;
    }

    /* renamed from: f */
    private static String m16345f() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(readLine);
            if (!matcher.matches() || matcher.groupCount() < 4) {
                return "Unavailable";
            }
            return matcher.group(1) + IOUtils.LINE_SEPARATOR_UNIX + matcher.group(2) + " " + matcher.group(3) + IOUtils.LINE_SEPARATOR_UNIX + matcher.group(4);
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    /* renamed from: g */
    public static String m16343g(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* renamed from: i */
    public static String m16341i(Context context) {
        String a = C1929j.m16366a(context);
        return a.substring(0, a.indexOf("://"));
    }

    /* renamed from: e */
    public static String m16347e() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 24; i++) {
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

    /* renamed from: b */
    public static boolean m16353b(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* renamed from: j */
    public static String m16340j(Context context) {
        String str = "";
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(m16365a())) {
                    str = str + "#M";
                } else {
                    if (runningAppProcessInfo.processName.startsWith(m16365a() + ":")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append("#");
                        sb.append(runningAppProcessInfo.processName.replace(m16365a() + ":", ""));
                        str = sb.toString();
                    }
                }
            }
        } catch (Throwable unused) {
            str = "";
        }
        if (str.length() > 0) {
            str = str.substring(1);
        }
        return str.length() == 0 ? "N" : str;
    }

    /* renamed from: k */
    public static String m16339k(Context context) {
        try {
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < installedPackages.size(); i++) {
                PackageInfo packageInfo = installedPackages.get(i);
                int i2 = packageInfo.applicationInfo.flags;
                if ((i2 & 1) == 0 && (i2 & 128) == 0) {
                    if (packageInfo.packageName.equals(m16365a())) {
                        sb.append(packageInfo.packageName);
                        sb.append(packageInfo.versionCode);
                        sb.append("-");
                    } else if (!packageInfo.packageName.contains("theme") && !packageInfo.packageName.startsWith("com.google.") && !packageInfo.packageName.startsWith("com.android.")) {
                        sb.append(packageInfo.packageName);
                        sb.append("-");
                    }
                }
            }
            return sb.toString();
        } catch (Throwable th) {
            C1869a.m16486a("biz", "GetInstalledAppEx", th);
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m16360a(WebView webView, String str, Activity activity) {
        C1931a a;
        int parseInt;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (str.toLowerCase().startsWith("alipays://platformapi/startApp?".toLowerCase()) || str.toLowerCase().startsWith("intent://platformapi/startapp?".toLowerCase())) {
            try {
                a = m16363a(activity);
            } catch (Throwable unused) {
            }
            if (a != null && !a.m16338a()) {
                if (str.startsWith("intent://platformapi/startapp")) {
                    str = str.replaceFirst("intent://platformapi/startapp\\?", "alipays://platformapi/startApp?");
                }
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            }
            return true;
        } else if (TextUtils.equals(str, "sdklite://h5quit") || TextUtils.equals(str, "http://m.alipay.com/?action=h5quit")) {
            C1880j.f8219a = C1880j.m16474a();
            activity.finish();
            return true;
        } else if (str.startsWith("sdklite://h5quit?result=")) {
            try {
                String substring = str.substring(str.indexOf("sdklite://h5quit?result=") + 24);
                parseInt = Integer.parseInt(substring.substring(substring.lastIndexOf("&end_code=") + 10));
            } catch (Exception unused2) {
                EnumC1881k a2 = EnumC1881k.m16472a(EnumC1881k.PARAMS_ERROR.f8228h);
                C1880j.f8219a = C1880j.m16473a(a2.f8228h, a2.f8229i, "");
            }
            if (!(parseInt == EnumC1881k.SUCCEEDED.f8228h || parseInt == EnumC1881k.PAY_WAITTING.f8228h)) {
                EnumC1881k a3 = EnumC1881k.m16472a(EnumC1881k.FAILED.f8228h);
                C1880j.f8219a = C1880j.m16473a(a3.f8228h, a3.f8229i, "");
                activity.runOnUiThread(new RunnableC1933m(activity));
                return true;
            }
            if (C1892a.f8252c) {
                StringBuilder sb = new StringBuilder();
                String decode = URLDecoder.decode(str);
                String decode2 = URLDecoder.decode(decode);
                String str3 = decode2.substring(decode2.indexOf("sdklite://h5quit?result=") + 24, decode2.lastIndexOf("&end_code=")).split("&return_url=")[0];
                int indexOf = decode.indexOf("&return_url=") + 12;
                sb.append(str3);
                sb.append("&return_url=");
                sb.append(decode.substring(indexOf, decode.indexOf(ContainerUtils.FIELD_DELIMITER, indexOf)));
                sb.append(decode.substring(decode.indexOf(ContainerUtils.FIELD_DELIMITER, indexOf)));
                str2 = sb.toString();
            } else {
                String decode3 = URLDecoder.decode(str);
                str2 = decode3.substring(decode3.indexOf("sdklite://h5quit?result=") + 24, decode3.lastIndexOf("&end_code="));
            }
            EnumC1881k a4 = EnumC1881k.m16472a(parseInt);
            C1880j.f8219a = C1880j.m16473a(a4.f8228h, a4.f8229i, str2);
            activity.runOnUiThread(new RunnableC1933m(activity));
            return true;
        } else {
            webView.loadUrl(str);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045 A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.alipay.sdk.p210j.C1930k.C1931a m16362a(android.content.Context r4, java.lang.String r5) {
        /*
            r0 = 0
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: Throwable -> 0x0022
            r2 = 192(0xc0, float:2.69E-43)
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r5, r2)     // Catch: Throwable -> 0x0022
            boolean r2 = m16361a(r1)
            if (r2 != 0) goto L_0x001e
            android.content.pm.PackageInfo r4 = m16354b(r4, r5)     // Catch: Throwable -> 0x0016
            goto L_0x003e
        L_0x0016:
            r4 = move-exception
            java.lang.String r5 = "auth"
            java.lang.String r2 = "GetInstalledPackagesEx"
            com.alipay.sdk.app.p200a.C1869a.m16486a(r5, r2, r4)
        L_0x001e:
            r4 = r1
            goto L_0x003e
        L_0x0020:
            r1 = move-exception
            goto L_0x0056
        L_0x0022:
            r1 = move-exception
            java.lang.String r2 = "auth"
            java.lang.String r3 = "GetPackageInfoEx"
            com.alipay.sdk.app.p200a.C1869a.m16486a(r2, r3, r1)     // Catch: all -> 0x0020
            boolean r1 = m16361a(r0)
            if (r1 != 0) goto L_0x003d
            android.content.pm.PackageInfo r4 = m16354b(r4, r5)     // Catch: Throwable -> 0x0035
            goto L_0x003e
        L_0x0035:
            r4 = move-exception
            java.lang.String r5 = "auth"
            java.lang.String r1 = "GetInstalledPackagesEx"
            com.alipay.sdk.app.p200a.C1869a.m16486a(r5, r1, r4)
        L_0x003d:
            r4 = r0
        L_0x003e:
            boolean r5 = m16361a(r4)
            if (r5 != 0) goto L_0x0045
            return r0
        L_0x0045:
            if (r4 != 0) goto L_0x0048
            return r0
        L_0x0048:
            com.alipay.sdk.j.k$a r5 = new com.alipay.sdk.j.k$a
            r5.<init>()
            android.content.pm.Signature[] r0 = r4.signatures
            r5.f8333a = r0
            int r4 = r4.versionCode
            r5.f8334b = r4
            return r5
        L_0x0056:
            boolean r0 = m16361a(r0)
            if (r0 != 0) goto L_0x0068
            m16354b(r4, r5)     // Catch: Throwable -> 0x0060
            goto L_0x0068
        L_0x0060:
            r4 = move-exception
            java.lang.String r5 = "auth"
            java.lang.String r0 = "GetInstalledPackagesEx"
            com.alipay.sdk.app.p200a.C1869a.m16486a(r5, r0, r4)
        L_0x0068:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p210j.C1930k.m16362a(android.content.Context, java.lang.String):com.alipay.sdk.j.k$a");
    }

    /* renamed from: h */
    public static String m16342h(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels + Marker.ANY_MARKER + displayMetrics.heightPixels;
    }
}
