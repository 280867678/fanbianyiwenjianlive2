package com.tencent.smtt.sdk.stat;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.iceteck.silicompressorr.FileUtils;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.utils.FileProvider;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class MttLoader {
    public static final String CHANNEL_ID = "ChannelID";
    public static final String ENTRY_ID = "entryId";
    @Deprecated
    public static final String KEY_ACTIVITY_NAME = "KEY_ACT";
    @Deprecated
    public static final String KEY_APP_NAME = "KEY_APPNAME";
    public static final String KEY_EUSESTAT = "KEY_EUSESTAT";
    @Deprecated
    public static final String KEY_PACKAGE = "KEY_PKG";
    public static final String KEY_PID = "KEY_PID";
    public static final String MTT_ACTION = "com.tencent.QQBrowser.action.VIEW";
    public static final String MTT_ACTION_SP = "com.tencent.QQBrowser.action.VIEWSP";
    public static final String PID_ARTICLE_NEWS = "21272";
    public static final String PID_MOBILE_QQ = "50079";
    public static final String PID_QQPIM = "50190";
    public static final String PID_QZONE = "10494";
    public static final String PID_WECHAT = "10318";
    public static final String POS_ID = "PosID";
    public static final String QQBROWSER_DIRECT_DOWNLOAD_URL = "https://mdc.html5.qq.com/d/directdown.jsp?channel_id=50079";
    public static final String QQBROWSER_DOWNLOAD_URL = "https://mdc.html5.qq.com/mh?channel_id=50079&u=";
    public static final String QQBROWSER_PARAMS_FROME = ",from=";
    public static final String QQBROWSER_PARAMS_PACKAGENAME = ",packagename=";
    public static final String QQBROWSER_PARAMS_PD = ",product=";
    public static final String QQBROWSER_PARAMS_VERSION = ",version=";
    public static final String QQBROWSER_SCHEME = "mttbrowser://url=";
    public static final int RESULT_INVALID_CONTEXT = 3;
    public static final int RESULT_INVALID_URL = 2;
    public static final int RESULT_NOT_INSTALL_QQBROWSER = 4;
    public static final int RESULT_OK = 0;
    public static final int RESULT_QQBROWSER_LOW = 5;
    public static final int RESULT_UNKNOWN = 1;
    public static final String STAT_KEY = "StatKey";

    public static class BrowserInfo {
        public int browserType = -1;
        public String packageName = null;
        public String quahead = "";
        public int ver = -1;

        /* renamed from: vn */
        public String f2578vn = "0";
    }

    /* access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.stat.MttLoader$a */
    public static class C4694a {

        /* renamed from: a */
        public String f2579a;

        /* renamed from: b */
        public String f2580b;

        private C4694a() {
            this.f2579a = "";
            this.f2580b = "";
        }
    }

    /* renamed from: a */
    private static int m2735a(Context context) {
        String str = context.getApplicationInfo().processName;
        if (str.equals(TbsConfig.APP_QQ)) {
            return 13;
        }
        if (str.equals(TbsConfig.APP_QZONE)) {
            return 14;
        }
        if (str.equals("com.tencent.WBlog")) {
            return 15;
        }
        return str.equals(TbsConfig.APP_WX) ? 24 : 26;
    }

    /* renamed from: a */
    private static Uri m2736a(Context context, String str) {
        return FileProvider.m2920a(context, str);
    }

    /* renamed from: a */
    private static C4694a m2737a(Context context, Uri uri) {
        Intent intent = new Intent(MTT_ACTION);
        intent.setData(uri);
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities.size() <= 0) {
            return null;
        }
        C4694a aVar = new C4694a();
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            String str = resolveInfo.activityInfo.packageName;
            if (str.contains(TbsConfig.APP_QB)) {
                aVar.f2579a = resolveInfo.activityInfo.name;
                aVar.f2580b = resolveInfo.activityInfo.packageName;
                return aVar;
            } else if (str.contains("com.tencent.qbx")) {
                aVar.f2579a = resolveInfo.activityInfo.name;
                aVar.f2580b = resolveInfo.activityInfo.packageName;
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private static String m2738a(Certificate certificate) throws CertificateEncodingException {
        byte[] encoded = certificate.getEncoded();
        int length = encoded.length;
        char[] cArr = new char[(length * 2)];
        for (int i = 0; i < length; i++) {
            byte b = encoded[i];
            int i2 = (b >> 4) & 15;
            int i3 = i * 2;
            cArr[i3] = (char) (i2 >= 10 ? (i2 + 97) - 10 : i2 + 48);
            int i4 = b & 15;
            cArr[i3 + 1] = (char) (i4 >= 10 ? (i4 + 97) - 10 : i4 + 48);
        }
        return new String(cArr);
    }

    /* renamed from: a */
    private static boolean m2739a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String trim = str.trim();
        int indexOf = trim.toLowerCase().indexOf("://");
        int indexOf2 = trim.toLowerCase().indexOf(46);
        if (indexOf <= 0 || indexOf2 <= 0 || indexOf <= indexOf2) {
            return trim.toLowerCase().contains("://");
        }
        return false;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(15:3|4|5|6|7|(2:11|12)|13|14|15|16|17|18|19|20|(1:35)) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r14 = m2737a(r14, android.net.Uri.parse(com.tencent.smtt.sdk.stat.MttLoader.QQBROWSER_DOWNLOAD_URL));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00b7, code lost:
        r0 = r7.getPackageInfo(r14.f2580b, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r9.packageName = r14.f2580b;
        r9.browserType = 2;
        r9.quahead = "ADRQB_";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00c5, code lost:
        r10 = r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x006f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x007d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x008c */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0097 */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ca  */
    public static BrowserInfo getBrowserInfo(Context context) {
        boolean z = context.getApplicationContext().getSharedPreferences("x5_proxy_setting", 0).getBoolean("qb_install_status", false);
        BrowserInfo browserInfo = new BrowserInfo();
        if (z) {
            return browserInfo;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = null;
            packageInfo = packageManager.getPackageInfo(TbsConfig.APP_QB, 0);
            browserInfo.browserType = 2;
            browserInfo.packageName = TbsConfig.APP_QB;
            browserInfo.quahead = "ADRQB_";
            if (packageInfo != null && packageInfo.versionCode > 420000) {
                browserInfo.ver = packageInfo.versionCode;
                browserInfo.quahead += packageInfo.versionName.replaceAll("\\.", "");
                browserInfo.f2578vn = packageInfo.versionName.replaceAll("\\.", "");
                return browserInfo;
            }
            packageInfo = packageManager.getPackageInfo("com.tencent.qbx", 0);
            browserInfo.browserType = 0;
            browserInfo.packageName = "com.tencent.qbx";
            browserInfo.quahead = "ADRQBX_";
            packageInfo = packageManager.getPackageInfo("com.tencent.qbx5", 0);
            browserInfo.browserType = 1;
            browserInfo.packageName = "com.tencent.qbx5";
            browserInfo.quahead = "ADRQBX5_";
            packageInfo = packageManager.getPackageInfo(TbsConfig.APP_QB, 0);
            browserInfo.packageName = TbsConfig.APP_QB;
            browserInfo.browserType = 2;
            browserInfo.quahead = "ADRQB_";
            packageInfo = packageManager.getPackageInfo("com.tencent.mtt.x86", 0);
            browserInfo.packageName = "com.tencent.mtt.x86";
            browserInfo.browserType = 2;
            browserInfo.quahead = "ADRQB_";
            if (packageInfo != null) {
                browserInfo.ver = packageInfo.versionCode;
                browserInfo.quahead += packageInfo.versionName.replaceAll("\\.", "");
                browserInfo.f2578vn = packageInfo.versionName.replaceAll("\\.", "");
            }
        } catch (Exception unused) {
        }
        return browserInfo;
    }

    public static String getDownloadUrlWithQb(String str) {
        try {
            return QQBROWSER_DOWNLOAD_URL + URLEncoder.encode(str, Key.STRING_CHARSET_NAME);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return QQBROWSER_DOWNLOAD_URL;
        }
    }

    public static String getValidQBUrl(Context context, String str) {
        if (str.toLowerCase().startsWith("qb://")) {
            BrowserInfo browserInfo = getBrowserInfo(context);
            int i = browserInfo.browserType;
            boolean z = true;
            if (i != -1 && (i != 2 || browserInfo.ver >= 33)) {
                z = false;
            }
            if (z) {
                return getDownloadUrlWithQb(str);
            }
        }
        return str;
    }

    public static boolean isBrowserInstalled(Context context) {
        return getBrowserInfo(context).browserType != -1;
    }

    public static boolean isBrowserInstalledEx(Context context) {
        BrowserInfo browserInfo = getBrowserInfo(context);
        boolean z = false;
        try {
            if (Long.valueOf(browserInfo.f2578vn).longValue() >= 6001500) {
                z = true;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        if (browserInfo.ver >= 601500) {
            return true;
        }
        return z;
    }

    public static boolean isGreatBrowserVer(Context context, long j, long j2) {
        BrowserInfo browserInfo = getBrowserInfo(context);
        boolean z = false;
        try {
            if (Long.valueOf(browserInfo.f2578vn).longValue() >= j) {
                z = true;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        if (((long) browserInfo.ver) >= j2) {
            return true;
        }
        return z;
    }

    public static boolean isSupportQBScheme(Context context) {
        BrowserInfo browserInfo = getBrowserInfo(context);
        int i = browserInfo.browserType;
        if (i == -1) {
            return false;
        }
        return i != 2 || browserInfo.ver >= 42;
    }

    public static boolean isSupportingTbsTips(Context context) {
        BrowserInfo browserInfo = getBrowserInfo(context);
        return browserInfo.browserType == 2 && browserInfo.ver >= 580000;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007c, code lost:
        if (android.text.TextUtils.isEmpty(r0.f2579a) == false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00c5, code lost:
        if (android.text.TextUtils.isEmpty(r0.f2579a) == false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00d9, code lost:
        if (android.text.TextUtils.isEmpty(r0.f2579a) == false) goto L_0x007e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0118 A[Catch:{ ActivityNotFoundException -> 0x0143 }] */
    public static int loadUrl(Context context, String str, HashMap<String, String> hashMap, WebView webView) {
        Set<String> keySet;
        String str2;
        String str3;
        C4694a a;
        if (context == null) {
            return 3;
        }
        if (!m2739a(str)) {
            str = "http://" + str;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return 2;
            }
            BrowserInfo browserInfo = getBrowserInfo(context);
            int i = browserInfo.browserType;
            if (i == -1) {
                return 4;
            }
            if (i == 2 && browserInfo.ver < 33) {
                return 5;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            int i2 = browserInfo.browserType;
            if (i2 == 2) {
                int i3 = browserInfo.ver;
                str2 = TbsConfig.APP_QB;
                if (i3 < 33 || i3 > 39) {
                    int i4 = browserInfo.ver;
                    if (i4 < 40 || i4 > 45) {
                        if (browserInfo.ver >= 46) {
                            intent = new Intent(MTT_ACTION);
                            a = m2737a(context, parse);
                            if (a != null) {
                            }
                        }
                        intent.setData(parse);
                        if (!(hashMap == null || (keySet = hashMap.keySet()) == null)) {
                            for (String str4 : keySet) {
                                String str5 = hashMap.get(str4);
                                if (!TextUtils.isEmpty(str5)) {
                                    intent.putExtra(str4, str5);
                                }
                            }
                        }
                        intent.putExtra("loginType", m2735a(context));
                        intent.addFlags(268435456);
                        if (webView != null) {
                            intent.putExtra("AnchorPoint", new Point(webView.getScrollX(), webView.getScrollY()));
                            intent.putExtra("ContentSize", new Point(webView.getContentWidth(), webView.getContentHeight()));
                        }
                        context.startActivity(intent);
                        return 0;
                    }
                    str3 = "com.tencent.mtt.SplashActivity";
                    intent.setClassName(str2, str3);
                    intent.setData(parse);
                    while (r8.hasNext()) {
                    }
                    intent.putExtra("loginType", m2735a(context));
                    intent.addFlags(268435456);
                    if (webView != null) {
                    }
                    context.startActivity(intent);
                    return 0;
                }
                str3 = "com.tencent.mtt.MainActivity";
                intent.setClassName(str2, str3);
                intent.setData(parse);
                while (r8.hasNext()) {
                }
                intent.putExtra("loginType", m2735a(context));
                intent.addFlags(268435456);
                if (webView != null) {
                }
                context.startActivity(intent);
                return 0;
            }
            if (i2 == 1) {
                int i5 = browserInfo.ver;
                str2 = "com.tencent.qbx5";
                if (i5 == 1) {
                    str3 = "com.tencent.qbx5.MainActivity";
                } else if (i5 == 2) {
                    str3 = "com.tencent.qbx5.SplashActivity";
                }
                intent.setClassName(str2, str3);
            } else if (i2 == 0) {
                int i6 = browserInfo.ver;
                if (i6 >= 4 && i6 <= 6) {
                    intent.setClassName("com.tencent.qbx", "com.tencent.qbx.SplashActivity");
                } else if (browserInfo.ver > 6) {
                    intent = new Intent(MTT_ACTION);
                    a = m2737a(context, parse);
                    if (a != null) {
                    }
                }
            } else {
                intent = new Intent(MTT_ACTION);
                a = m2737a(context, parse);
                if (a != null) {
                }
            }
            intent.setData(parse);
            while (r8.hasNext()) {
            }
            intent.putExtra("loginType", m2735a(context));
            intent.addFlags(268435456);
            if (webView != null) {
            }
            context.startActivity(intent);
            return 0;
            intent.setClassName(a.f2580b, a.f2579a);
            intent.setData(parse);
            while (r8.hasNext()) {
            }
            try {
                intent.putExtra("loginType", m2735a(context));
                intent.addFlags(268435456);
                if (webView != null) {
                }
                context.startActivity(intent);
                return 0;
            } catch (ActivityNotFoundException unused) {
                return 4;
            }
        } catch (Exception unused2) {
            return 2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0032  */
    public static int loadUrl(Context context, String str, HashMap<String, String> hashMap, String str2, WebView webView) {
        boolean z;
        PackageInfo packageInfo;
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (!(packageManager == null || (packageInfo = packageManager.getPackageInfo(TbsConfig.APP_QB, 0)) == null || packageInfo.versionCode <= 601000)) {
                z = true;
                String encode = URLEncoder.encode(str, Key.STRING_CHARSET_NAME);
                if (z) {
                    str = encode;
                }
                z2 = z;
                String str3 = !z2 ? ",encoded=1" : "";
                sb.append(QQBROWSER_SCHEME);
                sb.append(str);
                sb.append(QQBROWSER_PARAMS_PD);
                sb.append("TBS");
                sb.append(QQBROWSER_PARAMS_PACKAGENAME);
                sb.append(context.getPackageName());
                sb.append(QQBROWSER_PARAMS_FROME);
                sb.append(str2);
                sb.append(QQBROWSER_PARAMS_VERSION);
                sb.append(TbsConfig.TBS_SDK_VERSIONNAME);
                sb.append(str3);
                return loadUrl(context, sb.toString(), hashMap, webView);
            }
        } catch (Throwable unused) {
        }
        z = false;
        try {
            String encode2 = URLEncoder.encode(str, Key.STRING_CHARSET_NAME);
            if (z) {
            }
            z2 = z;
        } catch (Exception unused2) {
        }
        if (!z2) {
        }
        sb.append(QQBROWSER_SCHEME);
        sb.append(str);
        sb.append(QQBROWSER_PARAMS_PD);
        sb.append("TBS");
        sb.append(QQBROWSER_PARAMS_PACKAGENAME);
        sb.append(context.getPackageName());
        sb.append(QQBROWSER_PARAMS_FROME);
        sb.append(str2);
        sb.append(QQBROWSER_PARAMS_VERSION);
        sb.append(TbsConfig.TBS_SDK_VERSIONNAME);
        sb.append(str3);
        return loadUrl(context, sb.toString(), hashMap, webView);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0083 A[Catch:{ Exception -> 0x00b3 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0084 A[Catch:{ Exception -> 0x00b3 }] */
    public static boolean openDocWithQb(Context context, String str, int i, String str2, String str3, HashMap<String, String> hashMap, Bundle bundle) {
        Uri a;
        String str4;
        Set<String> keySet;
        try {
            Intent intent = new Intent("com.tencent.QQBrowser.action.sdk.document");
            if (!(hashMap == null || (keySet = hashMap.keySet()) == null)) {
                for (String str5 : keySet) {
                    String str6 = hashMap.get(str5);
                    if (!TextUtils.isEmpty(str6)) {
                        intent.putExtra(str5, str6);
                    }
                }
            }
            new File(str);
            intent.putExtra("key_reader_sdk_id", 3);
            intent.putExtra("key_reader_sdk_type", i);
            if (!TextUtils.isEmpty(str3)) {
                intent.putExtra("big_brother_source_key", str3);
            }
            if (i == 0) {
                str4 = "key_reader_sdk_path";
            } else {
                if (i == 1) {
                    str4 = "key_reader_sdk_url";
                }
                intent.putExtra("key_reader_sdk_format", str2);
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                intent.addFlags(268435456);
                a = m2736a(context, str);
                if (a != null) {
                    return false;
                }
                intent.setDataAndType(a, "mtt/" + str2);
                intent.putExtra("loginType", m2735a(context.getApplicationContext()));
                if (bundle != null) {
                    intent.putExtra("key_reader_sdk_extrals", bundle);
                }
                context.startActivity(intent);
                return true;
            }
            intent.putExtra(str4, str);
            intent.putExtra("key_reader_sdk_format", str2);
            intent.addFlags(1);
            intent.addFlags(268435456);
            a = m2736a(context, str);
            if (a != null) {
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean openDocWithQb(Context context, String str, int i, String str2, HashMap<String, String> hashMap) {
        return openDocWithQb(context, str, i, str2, hashMap, null);
    }

    public static boolean openDocWithQb(Context context, String str, int i, String str2, HashMap<String, String> hashMap, Bundle bundle) {
        return openDocWithQb(context, str, i, str2, "", hashMap, null);
    }

    public static boolean openVideoWithQb(Context context, String str, HashMap<String, String> hashMap) {
        boolean z;
        Set<String> keySet;
        Uri parse = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        intent.setDataAndType(parse, FileUtils.MIME_TYPE_VIDEO);
        if (!(hashMap == null || (keySet = hashMap.keySet()) == null)) {
            for (String str2 : keySet) {
                String str3 = hashMap.get(str2);
                if (!TextUtils.isEmpty(str3)) {
                    intent.putExtra(str2, str3);
                }
            }
        }
        try {
            intent.putExtra("loginType", m2735a(context));
            intent.setComponent(new ComponentName(TbsConfig.APP_QB, "com.tencent.mtt.browser.video.H5VideoThrdcallActivity"));
            context.startActivity(intent);
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        if (!z) {
            try {
                intent.setComponent(null);
                context.startActivity(intent);
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:(2:17|18)|19|20|21) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:(2:28|29)|30|31|32) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:(2:35|36)|37|38|47) */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0064, code lost:
        if (r2 != null) goto L_0x0058;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0035 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x004f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0058 */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x005f A[SYNTHETIC, Splitter:B:43:0x005f] */
    public static boolean verifySignature(File file) {
        JarFile jarFile;
        InputStream inputStream = null;
        try {
            jarFile = new JarFile(file);
            try {
                JarEntry jarEntry = jarFile.getJarEntry("AndroidManifest.xml");
                if (jarEntry == null) {
                    try {
                        jarFile.close();
                    } catch (IOException unused) {
                    }
                    return false;
                }
                byte[] bArr = new byte[8192];
                InputStream inputStream2 = jarFile.getInputStream(jarEntry);
                do {
                } while (inputStream2.read(bArr, 0, bArr.length) != -1);
                inputStream2.close();
                Certificate[] certificates = jarEntry.getCertificates();
                if (certificates.length < 1) {
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    jarFile.close();
                    return false;
                }
                String a = m2738a(certificates[0]);
                if (a == null || !a.equals("3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a")) {
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    jarFile.close();
                    return false;
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                jarFile.close();
                return true;
            } catch (Throwable unused2) {
                if (0 != 0) {
                }
            }
        } catch (Throwable unused3) {
            jarFile = null;
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException unused4) {
                }
            }
        }
    }
}
