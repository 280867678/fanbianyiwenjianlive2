package com.tencent.smtt.sdk.stat;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.utils.FileProvider;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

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
        public String vn = "0";
    }

    private static class a {
        public String a;
        public String b;

        private a() {
            String str = "";
            this.a = str;
            this.b = str;
        }
    }

    private static int a(Context context) {
        String str = context.getApplicationInfo().processName;
        return str.equals(TbsConfig.APP_QQ) ? 13 : str.equals(TbsConfig.APP_QZONE) ? 14 : str.equals("com.tencent.WBlog") ? 15 : str.equals(TbsConfig.APP_WX) ? 24 : 26;
    }

    private static Uri a(Context context, String str) {
        return FileProvider.a(context, str);
    }

    private static a a(Context context, Uri uri) {
        Intent intent = new Intent(MTT_ACTION);
        intent.setData(uri);
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities.size() <= 0) {
            return null;
        }
        a aVar = new a();
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            String str = resolveInfo.activityInfo.packageName;
            if (str.contains(TbsConfig.APP_QB)) {
                aVar.a = resolveInfo.activityInfo.name;
                aVar.b = resolveInfo.activityInfo.packageName;
                return aVar;
            } else if (str.contains("com.tencent.qbx")) {
                aVar.a = resolveInfo.activityInfo.name;
                aVar.b = resolveInfo.activityInfo.packageName;
            }
        }
        return aVar;
    }

    private static String a(Certificate certificate) throws CertificateEncodingException {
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

    private static boolean a(String str) {
        if (str != null) {
            if (str.length() != 0) {
                str = str.trim();
                CharSequence charSequence = "://";
                int indexOf = str.toLowerCase().indexOf(charSequence);
                int indexOf2 = str.toLowerCase().indexOf(46);
                return (indexOf <= 0 || indexOf2 <= 0 || indexOf <= indexOf2) ? str.toLowerCase().contains(charSequence) : false;
            }
        }
        return false;
    }

    public static com.tencent.smtt.sdk.stat.MttLoader.BrowserInfo getBrowserInfo(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.stat.MttLoader.getBrowserInfo(android.content.Context):com.tencent.smtt.sdk.stat.MttLoader$BrowserInfo
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = "com.tencent.mtt.x86";
        r1 = "com.tencent.qbx5";
        r2 = "com.tencent.qbx";
        r3 = "";
        r4 = "\\.";
        r5 = "ADRQB_";
        r6 = "com.tencent.mtt";
        r7 = r14.getApplicationContext();
        r8 = 0;
        r9 = "x5_proxy_setting";
        r7 = r7.getSharedPreferences(r9, r8);
        r9 = "qb_install_status";
        r7 = r7.getBoolean(r9, r8);
        r9 = new com.tencent.smtt.sdk.stat.MttLoader$BrowserInfo;
        r9.<init>();
        if (r7 == 0) goto L_0x0027;
        return r9;
        r7 = r14.getPackageManager();
        r10 = 0;
        r11 = 2;
        r10 = r7.getPackageInfo(r6, r8);
        r9.browserType = r11;
        r9.packageName = r6;
        r9.quahead = r5;
        if (r10 == 0) goto L_0x0066;
        r12 = r10.versionCode;
        r13 = 420000; // 0x668a0 float:5.88545E-40 double:2.075076E-318;
        if (r12 <= r13) goto L_0x0066;
        r12 = r10.versionCode;
        r9.ver = r12;
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r13 = r9.quahead;
        r12.append(r13);
        r13 = r10.versionName;
        r13 = r13.replaceAll(r4, r3);
        r12.append(r13);
        r12 = r12.toString();
        r9.quahead = r12;
        r12 = r10.versionName;
        r12 = r12.replaceAll(r4, r3);
        r9.vn = r12;
        return r9;
    L_0x0066:
        r10 = r7.getPackageInfo(r2, r8);
        r9.browserType = r8;
        r9.packageName = r2;
        r2 = "ADRQBX_";
        r9.quahead = r2;
        goto L_0x00bc;
    L_0x0073:
        r10 = r7.getPackageInfo(r1, r8);
        r2 = 1;
        r9.browserType = r2;
        r9.packageName = r1;
        r1 = "ADRQBX5_";
        r9.quahead = r1;
        goto L_0x00bc;
    L_0x0081:
        r10 = r7.getPackageInfo(r6, r8);
        r9.packageName = r6;
        r9.browserType = r11;
        r9.quahead = r5;
        goto L_0x00bc;
    L_0x008c:
        r10 = r7.getPackageInfo(r0, r8);
        r9.packageName = r0;
        r9.browserType = r11;
        r9.quahead = r5;
        goto L_0x00bc;
    L_0x0097:
        r0 = "https://mdc.html5.qq.com/mh?channel_id=50079&u=";
        r0 = android.net.Uri.parse(r0);
        r14 = a(r14, r0);
        if (r14 == 0) goto L_0x00bc;
        r0 = r14.b;
        r0 = android.text.TextUtils.isEmpty(r0);
        if (r0 != 0) goto L_0x00bc;
        r0 = r14.b;
        r0 = r7.getPackageInfo(r0, r8);
        r14 = r14.b;
        r9.packageName = r14;
        r9.browserType = r11;
        r9.quahead = r5;
        r10 = r0;
        goto L_0x00bc;
        if (r10 == 0) goto L_0x00e3;
        r14 = r10.versionCode;
        r9.ver = r14;
        r14 = new java.lang.StringBuilder;
        r14.<init>();
        r0 = r9.quahead;
        r14.append(r0);
        r0 = r10.versionName;
        r0 = r0.replaceAll(r4, r3);
        r14.append(r0);
        r14 = r14.toString();
        r9.quahead = r14;
        r14 = r10.versionName;
        r14 = r14.replaceAll(r4, r3);
        r9.vn = r14;
    L_0x00e3:
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.MttLoader.getBrowserInfo(android.content.Context):com.tencent.smtt.sdk.stat.MttLoader$BrowserInfo");
    }

    public static String getDownloadUrlWithQb(String str) {
        String str2 = QQBROWSER_DOWNLOAD_URL;
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(URLEncoder.encode(str, "UTF-8"));
            return stringBuilder.toString();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return str2;
        }
    }

    public static String getValidQBUrl(Context context, String str) {
        if (str.toLowerCase().startsWith("qb://")) {
            BrowserInfo browserInfo = getBrowserInfo(context);
            int i = browserInfo.browserType;
            Object obj = 1;
            if (i != -1) {
                if (i != 2 || browserInfo.ver >= 33) {
                    obj = null;
                }
            }
            if (obj != null) {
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
            if (Long.valueOf(browserInfo.vn).longValue() >= 6001500) {
                z = true;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return browserInfo.ver >= 601500 ? true : z;
    }

    public static boolean isGreatBrowserVer(Context context, long j, long j2) {
        BrowserInfo browserInfo = getBrowserInfo(context);
        boolean z = false;
        try {
            if (Long.valueOf(browserInfo.vn).longValue() >= j) {
                z = true;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return ((long) browserInfo.ver) >= j2 ? true : z;
    }

    public static boolean isSupportQBScheme(Context context) {
        BrowserInfo browserInfo = getBrowserInfo(context);
        int i = browserInfo.browserType;
        return i == -1 ? false : i != 2 || browserInfo.ver >= 42;
    }

    public static boolean isSupportingTbsTips(Context context) {
        BrowserInfo browserInfo = getBrowserInfo(context);
        return browserInfo.browserType == 2 && browserInfo.ver >= 580000;
    }

    public static int loadUrl(android.content.Context r7, java.lang.String r8, java.util.HashMap<java.lang.String, java.lang.String> r9, com.tencent.smtt.sdk.WebView r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r7 != 0) goto L_0x0004;
    L_0x0002:
        r7 = 3;
        return r7;
    L_0x0004:
        r0 = a(r8);
        if (r0 != 0) goto L_0x001b;
    L_0x000a:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "http://";
        r0.append(r1);
        r0.append(r8);
        r8 = r0.toString();
    L_0x001b:
        r0 = 2;
        r8 = android.net.Uri.parse(r8);	 Catch:{ Exception -> 0x0136 }
        if (r8 != 0) goto L_0x0023;
    L_0x0022:
        return r0;
    L_0x0023:
        r1 = getBrowserInfo(r7);
        r2 = r1.browserType;
        r3 = -1;
        r4 = 4;
        if (r2 != r3) goto L_0x002e;
    L_0x002d:
        return r4;
    L_0x002e:
        r3 = 33;
        if (r2 != r0) goto L_0x0038;
    L_0x0032:
        r2 = r1.ver;
        if (r2 >= r3) goto L_0x0038;
    L_0x0036:
        r7 = 5;
        return r7;
    L_0x0038:
        r2 = new android.content.Intent;
        r5 = "android.intent.action.VIEW";
        r2.<init>(r5);
        r5 = r1.browserType;
        r6 = "com.tencent.QQBrowser.action.VIEW";
        if (r5 != r0) goto L_0x0080;
    L_0x0045:
        r0 = r1.ver;
        r5 = "com.tencent.mtt";
        if (r0 < r3) goto L_0x0052;
    L_0x004b:
        r3 = 39;
        if (r0 > r3) goto L_0x0052;
    L_0x004f:
        r0 = "com.tencent.mtt.MainActivity";
        goto L_0x008b;
    L_0x0052:
        r0 = r1.ver;
        r3 = 40;
        if (r0 < r3) goto L_0x005f;
    L_0x0058:
        r3 = 45;
        if (r0 > r3) goto L_0x005f;
    L_0x005c:
        r0 = "com.tencent.mtt.SplashActivity";
        goto L_0x008b;
    L_0x005f:
        r0 = r1.ver;
        r1 = 46;
        if (r0 < r1) goto L_0x00d1;
    L_0x0065:
        r2 = new android.content.Intent;
        r2.<init>(r6);
        r0 = a(r7, r8);
        if (r0 == 0) goto L_0x00d1;
    L_0x0070:
        r1 = r0.a;
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x00d1;
    L_0x0078:
        r1 = r0.b;
        r0 = r0.a;
        r2.setClassName(r1, r0);
        goto L_0x00d1;
    L_0x0080:
        r3 = 1;
        if (r5 != r3) goto L_0x0094;
    L_0x0083:
        r1 = r1.ver;
        r5 = "com.tencent.qbx5";
        if (r1 != r3) goto L_0x008f;
    L_0x0089:
        r0 = "com.tencent.qbx5.MainActivity";
    L_0x008b:
        r2.setClassName(r5, r0);
        goto L_0x00d1;
    L_0x008f:
        if (r1 != r0) goto L_0x00d1;
    L_0x0091:
        r0 = "com.tencent.qbx5.SplashActivity";
        goto L_0x008b;
    L_0x0094:
        if (r5 != 0) goto L_0x00bd;
    L_0x0096:
        r0 = r1.ver;
        r3 = 6;
        if (r0 < r4) goto L_0x00a5;
    L_0x009b:
        if (r0 > r3) goto L_0x00a5;
    L_0x009d:
        r0 = "com.tencent.qbx";
        r1 = "com.tencent.qbx.SplashActivity";
        r2.setClassName(r0, r1);
        goto L_0x00d1;
    L_0x00a5:
        r0 = r1.ver;
        if (r0 <= r3) goto L_0x00d1;
    L_0x00a9:
        r2 = new android.content.Intent;
        r2.<init>(r6);
        r0 = a(r7, r8);
        if (r0 == 0) goto L_0x00d1;
    L_0x00b4:
        r1 = r0.a;
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x00d1;
    L_0x00bc:
        goto L_0x0078;
    L_0x00bd:
        r2 = new android.content.Intent;
        r2.<init>(r6);
        r0 = a(r7, r8);
        if (r0 == 0) goto L_0x00d1;
    L_0x00c8:
        r1 = r0.a;
        r1 = android.text.TextUtils.isEmpty(r1);
        if (r1 != 0) goto L_0x00d1;
    L_0x00d0:
        goto L_0x0078;
    L_0x00d1:
        r2.setData(r8);
        if (r9 == 0) goto L_0x00fc;
    L_0x00d6:
        r8 = r9.keySet();
        if (r8 == 0) goto L_0x00fc;
    L_0x00dc:
        r8 = r8.iterator();
    L_0x00e0:
        r0 = r8.hasNext();
        if (r0 == 0) goto L_0x00fc;
    L_0x00e6:
        r0 = r8.next();
        r0 = (java.lang.String) r0;
        r1 = r9.get(r0);
        r1 = (java.lang.String) r1;
        r3 = android.text.TextUtils.isEmpty(r1);
        if (r3 != 0) goto L_0x00e0;
    L_0x00f8:
        r2.putExtra(r0, r1);
        goto L_0x00e0;
    L_0x00fc:
        r8 = "loginType";	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r9 = a(r7);	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r2.putExtra(r8, r9);	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r8 = 268435456; // 0x10000000 float:2.5243549E-29 double:1.32624737E-315;	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r2.addFlags(r8);	 Catch:{ ActivityNotFoundException -> 0x0135 }
        if (r10 == 0) goto L_0x0130;	 Catch:{ ActivityNotFoundException -> 0x0135 }
    L_0x010c:
        r8 = new android.graphics.Point;	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r9 = r10.getScrollX();	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r0 = r10.getScrollY();	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r8.<init>(r9, r0);	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r9 = "AnchorPoint";	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r2.putExtra(r9, r8);	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r8 = new android.graphics.Point;	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r9 = r10.getContentWidth();	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r10 = r10.getContentHeight();	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r8.<init>(r9, r10);	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r9 = "ContentSize";	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r2.putExtra(r9, r8);	 Catch:{ ActivityNotFoundException -> 0x0135 }
    L_0x0130:
        r7.startActivity(r2);	 Catch:{ ActivityNotFoundException -> 0x0135 }
        r7 = 0;
        return r7;
    L_0x0135:
        return r4;
    L_0x0136:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.MttLoader.loadUrl(android.content.Context, java.lang.String, java.util.HashMap, com.tencent.smtt.sdk.WebView):int");
    }

    public static int loadUrl(android.content.Context r1, java.lang.String r2, java.util.HashMap<java.lang.String, java.lang.String> r3, java.lang.String r4, com.tencent.smtt.sdk.WebView r5) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.stat.MttLoader.loadUrl(android.content.Context, java.lang.String, java.util.HashMap, java.lang.String, com.tencent.smtt.sdk.WebView):int
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = 0;
        r2 = r4.getPackageManager();
        if (r2 == 0) goto L_0x001d;
        r3 = "com.tencent.mtt";
        r2 = r2.getPackageInfo(r3, r1);
        if (r2 == 0) goto L_0x001d;
        r2 = r2.versionCode;
        r3 = 601000; // 0x92ba8 float:8.4218E-40 double:2.969335E-318;
        if (r2 <= r3) goto L_0x001d;
        r2 = 1;
        goto L_0x001e;
    L_0x001d:
        r2 = 0;
        r3 = "UTF-8";
        r1 = java.net.URLEncoder.encode(r5, r3);
        if (r2 == 0) goto L_0x0027;
        r5 = r1;
        r1 = r2;
        goto L_0x002a;
        if (r1 == 0) goto L_0x002f;
        r1 = ",encoded=1";
        goto L_0x0031;
        r1 = "";
        r2 = "mttbrowser://url=";
        r0.append(r2);
        r0.append(r5);
        r5 = ",product=";
        r0.append(r5);
        r5 = "TBS";
        r0.append(r5);
        r5 = ",packagename=";
        r0.append(r5);
        r5 = r4.getPackageName();
        r0.append(r5);
        r5 = ",from=";
        r0.append(r5);
        r0.append(r7);
        r5 = ",version=";
        r0.append(r5);
        r5 = "4.3.0.67";
        r0.append(r5);
        r0.append(r1);
        r5 = r0.toString();
        r4 = loadUrl(r4, r5, r6, r8);
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.MttLoader.loadUrl(android.content.Context, java.lang.String, java.util.HashMap, java.lang.String, com.tencent.smtt.sdk.WebView):int");
    }

    public static boolean openDocWithQb(Context context, String str, int i, String str2, String str3, HashMap<String, String> hashMap, Bundle bundle) {
        try {
            String str4;
            Uri a;
            StringBuilder stringBuilder;
            Intent intent = new Intent("com.tencent.QQBrowser.action.sdk.document");
            if (hashMap != null) {
                Set<String> keySet = hashMap.keySet();
                if (keySet != null) {
                    for (String str5 : keySet) {
                        String str6 = (String) hashMap.get(str5);
                        if (!TextUtils.isEmpty(str6)) {
                            intent.putExtra(str5, str6);
                        }
                    }
                }
            }
            File file = new File(str);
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
                if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && VERSION.SDK_INT >= 24) {
                    intent.addFlags(1);
                }
                intent.addFlags(268435456);
                a = a(context, str);
                if (a == null) {
                    return false;
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("mtt/");
                stringBuilder.append(str2);
                intent.setDataAndType(a, stringBuilder.toString());
                intent.putExtra("loginType", a(context.getApplicationContext()));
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
            a = a(context, str);
            if (a == null) {
                return false;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("mtt/");
            stringBuilder.append(str2);
            intent.setDataAndType(a, stringBuilder.toString());
            intent.putExtra("loginType", a(context.getApplicationContext()));
            if (bundle != null) {
                intent.putExtra("key_reader_sdk_extrals", bundle);
            }
            context.startActivity(intent);
            return true;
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

    public static boolean openVideoWithQb(android.content.Context r4, java.lang.String r5, java.util.HashMap<java.lang.String, java.lang.String> r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = android.net.Uri.parse(r5);
        r0 = new android.content.Intent;
        r1 = "android.intent.action.VIEW";
        r0.<init>(r1);
        r1 = 268435456; // 0x10000000 float:2.5243549E-29 double:1.32624737E-315;
        r0.setFlags(r1);
        r1 = "video/*";
        r0.setDataAndType(r5, r1);
        if (r6 == 0) goto L_0x003d;
    L_0x0017:
        r5 = r6.keySet();
        if (r5 == 0) goto L_0x003d;
    L_0x001d:
        r5 = r5.iterator();
    L_0x0021:
        r1 = r5.hasNext();
        if (r1 == 0) goto L_0x003d;
    L_0x0027:
        r1 = r5.next();
        r1 = (java.lang.String) r1;
        r2 = r6.get(r1);
        r2 = (java.lang.String) r2;
        r3 = android.text.TextUtils.isEmpty(r2);
        if (r3 != 0) goto L_0x0021;
    L_0x0039:
        r0.putExtra(r1, r2);
        goto L_0x0021;
    L_0x003d:
        r5 = 1;
        r6 = 0;
        r1 = "loginType";	 Catch:{ all -> 0x0059 }
        r2 = a(r4);	 Catch:{ all -> 0x0059 }
        r0.putExtra(r1, r2);	 Catch:{ all -> 0x0059 }
        r1 = new android.content.ComponentName;	 Catch:{ all -> 0x0059 }
        r2 = "com.tencent.mtt";	 Catch:{ all -> 0x0059 }
        r3 = "com.tencent.mtt.browser.video.H5VideoThrdcallActivity";	 Catch:{ all -> 0x0059 }
        r1.<init>(r2, r3);	 Catch:{ all -> 0x0059 }
        r0.setComponent(r1);	 Catch:{ all -> 0x0059 }
        r4.startActivity(r0);	 Catch:{ all -> 0x0059 }
        r1 = 1;
        goto L_0x005a;
    L_0x0059:
        r1 = 0;
    L_0x005a:
        if (r1 != 0) goto L_0x0069;
    L_0x005c:
        r1 = 0;
        r0.setComponent(r1);	 Catch:{ all -> 0x0064 }
        r4.startActivity(r0);	 Catch:{ all -> 0x0064 }
        goto L_0x0069;
    L_0x0064:
        r4 = move-exception;
        r4.printStackTrace();
        return r6;
    L_0x0069:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.MttLoader.openVideoWithQb(android.content.Context, java.lang.String, java.util.HashMap):boolean");
    }

    public static boolean verifySignature(java.io.File r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.stat.MttLoader.verifySignature(java.io.File):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = 0;
        r2 = new java.util.jar.JarFile;
        r2.<init>(r6);
        r6 = "AndroidManifest.xml";
        r6 = r2.getJarEntry(r6);
        if (r6 != 0) goto L_0x0013;
        r2.close();
    L_0x0012:
        return r1;
        r3 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r3 = new byte[r3];
        r0 = r2.getInputStream(r6);
        r4 = r3.length;
        r4 = r0.read(r3, r1, r4);
        r5 = -1;
        if (r4 == r5) goto L_0x0024;
        goto L_0x001b;
        r0.close();
        r6 = r6.getCertificates();
        r3 = r6.length;
        r4 = 1;
        if (r3 >= r4) goto L_0x0038;
        if (r0 == 0) goto L_0x0034;
        r0.close();
    L_0x0034:
        r2.close();
    L_0x0037:
        return r1;
        r6 = r6[r1];
        r6 = a(r6);
        if (r6 == 0) goto L_0x0051;
        r3 = "3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a";
        r6 = r6.equals(r3);
        if (r6 == 0) goto L_0x0051;
        if (r0 == 0) goto L_0x004d;
        r0.close();
    L_0x004d:
        r2.close();
    L_0x0050:
        return r4;
        if (r0 == 0) goto L_0x0056;
        r0.close();
    L_0x0056:
        r2.close();
        goto L_0x0065;
    L_0x005a:
        r2 = r0;
    L_0x005b:
        if (r0 == 0) goto L_0x0062;
        r0.close();
        goto L_0x0062;
        if (r2 == 0) goto L_0x0065;
        goto L_0x0056;
    L_0x0065:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.MttLoader.verifySignature(java.io.File):boolean");
    }
}
