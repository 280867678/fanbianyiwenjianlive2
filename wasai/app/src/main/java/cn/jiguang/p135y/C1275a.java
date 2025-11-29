package cn.jiguang.p135y;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p136z.C1290a;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jiguang.y.a */
/* loaded from: classes.dex */
public class C1275a {

    /* renamed from: a */
    public static String f6412a = "";

    /* renamed from: b */
    private static String f6413b = "";

    /* renamed from: c */
    private static C1275a f6414c;

    /* renamed from: d */
    private static final String f6415d = C1290a.m18826b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 86, 67, 120, 120, Byte.MAX_VALUE, 63, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 80, 108, 123, 126, 63, 83, 78, 54, 126, 39, 62, 66, 69, 104, 124, Byte.MAX_VALUE, 124, 85});

    /* renamed from: cn.jiguang.y.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1278a {
        /* renamed from: a */
        void mo18907a(Map<String, String> map);
    }

    /* renamed from: cn.jiguang.y.a$b */
    /* loaded from: classes.dex */
    private class C1279b {

        /* renamed from: b */
        private List<Map<String, String>> f6423b;

        /* renamed from: c */
        private AbstractC1278a f6424c;

        C1279b(List<Map<String, String>> list, AbstractC1278a aVar) {
            this.f6423b = list;
            this.f6424c = aVar;
        }

        @JavascriptInterface
        public void parse(String str) {
            if (!(TextUtils.isEmpty(str) || this.f6423b == null)) {
                HashMap hashMap = new HashMap();
                for (Map<String, String> map : this.f6423b) {
                    for (String str2 : map.keySet()) {
                        String str3 = map.get(str2);
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                            String a = C1275a.this.m18915a(str, str3);
                            if (!TextUtils.isEmpty(a)) {
                                hashMap.put(str2, a);
                            }
                        }
                    }
                }
                if (this.f6424c != null && hashMap.size() > 0) {
                    this.f6424c.mo18907a(hashMap);
                }
            }
        }
    }

    /* renamed from: cn.jiguang.y.a$c */
    /* loaded from: classes.dex */
    private class C1280c extends WebChromeClient {
        private C1280c() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }
    }

    /* renamed from: cn.jiguang.y.a$d */
    /* loaded from: classes.dex */
    private class C1281d extends WebViewClient {

        /* renamed from: b */
        private boolean f6427b;

        private C1281d() {
            this.f6427b = false;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (!this.f6427b) {
                webView.loadUrl("javascript:window.htmlparser.parse(document.body.innerHTML);");
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            this.f6427b = false;
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            C0972a.m20678b("JDeviceCallHelper", "onReceivedError  ");
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            C0972a.m20678b("JDeviceCallHelper", "onReceivedSslError  ");
            sslErrorHandler.proceed();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.f6427b = true;
            webView.loadUrl(str);
            return true;
        }
    }

    /* renamed from: a */
    public static C1275a m18922a() {
        if (f6414c == null) {
            synchronized (C1275a.class) {
                if (f6414c == null) {
                    f6414c = new C1275a();
                }
            }
        }
        return f6414c;
    }

    /* renamed from: a */
    private static String m18916a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (str.startsWith("46000") || str.startsWith("46002") || str.startsWith("46007") || str.startsWith("46008") || str.startsWith("46004")) ? "CM" : (str.startsWith("46001") || str.startsWith("46006") || str.startsWith("46009")) ? "CU" : (str.startsWith("46003") || str.startsWith("46005") || str.startsWith("46011")) ? "CT" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m18915a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                Matcher matcher = Pattern.compile(str2).matcher(str);
                if (matcher.find()) {
                    String group = matcher.group(1);
                    C0972a.m20678b("JDeviceCallHelper", "result:" + group);
                    return group;
                }
            } catch (Throwable th) {
                C0972a.m20675e("JDeviceCallHelper", "matchRegexResult error:" + th);
            }
        }
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:60:0x01fe
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private java.lang.String m18914a(java.lang.String r16, java.lang.String r17, int r18, java.lang.String r19, java.util.Map<java.lang.String, java.lang.String> r20, java.util.Map<java.lang.String, java.lang.String> r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p135y.C1275a.m18914a(java.lang.String, java.lang.String, int, java.lang.String, java.util.Map, java.util.Map, boolean):java.lang.String");
    }

    /* renamed from: a */
    public static void m18918a(final WebView webView) {
        try {
            if (Build.VERSION.SDK_INT >= 11) {
                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                webView.removeJavascriptInterface("accessibility");
                webView.removeJavascriptInterface("accessibilityTraversal");
            }
            if (Build.VERSION.SDK_INT >= 21) {
                webView.getSettings().setMixedContentMode(0);
            }
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceCallHelper", "fixSecure failed, error:" + th);
            if (Build.VERSION.SDK_INT >= 12) {
                webView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: cn.jiguang.y.a.2
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view) {
                        WebSettings settings = webView.getSettings();
                        if (settings != null) {
                            try {
                                Method declaredMethod = settings.getClass().getDeclaredMethod("removeJavascriptInterface", String.class);
                                if (declaredMethod != null) {
                                    declaredMethod.invoke(webView, "searchBoxJavaBridge_");
                                    declaredMethod.invoke(webView, "accessibility");
                                    declaredMethod.invoke(webView, "accessibilityTraversal");
                                }
                            } catch (Throwable th2) {
                                C0972a.m20675e("JDeviceCallHelper", "removeJavascriptInterface failed, error:" + th2);
                            }
                        }
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view) {
                    }
                });
            }
        }
    }

    /* renamed from: b */
    public static boolean m18913b(Context context) {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity"), new Object[0])).booleanValue();
        } catch (Throwable th) {
            C0972a.m20679a("JDeviceCallHelper", "isMobileEnableReflex " + th.getMessage(), th);
            return true;
        }
    }

    /* renamed from: c */
    public static boolean m18912c(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.getType() == 0;
            }
            return false;
        } catch (Throwable th) {
            C0972a.m20672h("JDeviceCallHelper", "isMobileNetwork error:" + th);
            return false;
        }
    }

    /* renamed from: d */
    public static Integer m18911d(Context context) {
        Integer num = -1;
        try {
            if (Build.VERSION.SDK_INT >= 22) {
                SubscriptionManager from = SubscriptionManager.from(context.getApplicationContext());
                Method method = from.getClass().getMethod("getDefaultDataSubscrptionId", new Class[0]);
                if (method != null) {
                    num = Integer.valueOf(((Integer) method.invoke(from, new Object[0])).intValue());
                }
            }
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceCallHelper", "getDefaultDataSubId error e3:" + th);
        }
        try {
            if (Build.VERSION.SDK_INT >= 22) {
                SubscriptionManager from2 = SubscriptionManager.from(context.getApplicationContext());
                Method method2 = from2.getClass().getMethod("getDefaultDataPhoneId", new Class[0]);
                if (method2 != null && num.intValue() == -1) {
                    num = Integer.valueOf(((Integer) method2.invoke(from2, new Object[0])).intValue());
                    C0972a.m20680a("JDeviceCallHelper", "subId is :" + ((Integer) method2.invoke(from2, new Object[0])).intValue() + "");
                }
            }
        } catch (Throwable th2) {
            C0972a.m20675e("JDeviceCallHelper", "getDefaultDataSubId error e2:" + th2);
        }
        C0972a.m20678b("JDeviceCallHelper", "getDefaultDataSubId is :" + num);
        return num;
    }

    /* renamed from: e */
    public static boolean m18910e(Context context) {
        String str;
        int i;
        try {
            if (Build.VERSION.SDK_INT >= 14) {
                str = System.getProperty("http.proxyHost");
                String property = System.getProperty("http.proxyPort");
                if (property == null) {
                    property = "-1";
                }
                i = Integer.parseInt(property);
            } else {
                str = Proxy.getHost(context);
                i = Proxy.getPort(context);
            }
            return !TextUtils.isEmpty(str) && i != -1;
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceCallHelper", "check proxy failed:" + th);
            return false;
        }
    }

    /* renamed from: g */
    private String m18908g(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Integer d = m18911d(context);
            if (telephonyManager == null || d.intValue() == -1) {
                return null;
            }
            Method declaredMethod = Class.forName("android.telephony.TelephonyManager").getDeclaredMethod("getNetworkOperatorForPhone", Integer.TYPE);
            declaredMethod.setAccessible(true);
            return m18916a((String) declaredMethod.invoke(telephonyManager, d));
        } catch (Throwable th) {
            C0972a.m20672h("JDeviceCallHelper", "getNetOperatorReflex error:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public String m18921a(Context context) {
        String g = m18908g(context);
        if (g != null) {
            return g;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                return m18916a(telephonyManager.getNetworkOperator());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0089 A[Catch: Throwable -> 0x020c, TryCatch #0 {Throwable -> 0x020c, blocks: (B:13:0x0060, B:15:0x0068, B:16:0x0071, B:18:0x0079, B:21:0x0089, B:23:0x0091, B:24:0x00c2, B:26:0x00c8, B:29:0x00d7, B:30:0x0113, B:32:0x0119, B:34:0x0127, B:37:0x014c, B:38:0x0152, B:40:0x0158, B:42:0x0166, B:44:0x0188, B:47:0x019d, B:48:0x01a1, B:50:0x01a7, B:51:0x01b5, B:53:0x01bb, B:55:0x01eb), top: B:69:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8 A[Catch: Throwable -> 0x020c, TryCatch #0 {Throwable -> 0x020c, blocks: (B:13:0x0060, B:15:0x0068, B:16:0x0071, B:18:0x0079, B:21:0x0089, B:23:0x0091, B:24:0x00c2, B:26:0x00c8, B:29:0x00d7, B:30:0x0113, B:32:0x0119, B:34:0x0127, B:37:0x014c, B:38:0x0152, B:40:0x0158, B:42:0x0166, B:44:0x0188, B:47:0x019d, B:48:0x01a1, B:50:0x01a7, B:51:0x01b5, B:53:0x01bb, B:55:0x01eb), top: B:69:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a7 A[Catch: Throwable -> 0x020c, TryCatch #0 {Throwable -> 0x020c, blocks: (B:13:0x0060, B:15:0x0068, B:16:0x0071, B:18:0x0079, B:21:0x0089, B:23:0x0091, B:24:0x00c2, B:26:0x00c8, B:29:0x00d7, B:30:0x0113, B:32:0x0119, B:34:0x0127, B:37:0x014c, B:38:0x0152, B:40:0x0158, B:42:0x0166, B:44:0x0188, B:47:0x019d, B:48:0x01a1, B:50:0x01a7, B:51:0x01b5, B:53:0x01bb, B:55:0x01eb), top: B:69:0x0060 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m18920a(android.content.Context r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22, java.util.Map<java.lang.String, java.lang.String> r23, java.util.Map<java.lang.String, java.lang.String> r24, java.util.List<java.util.Map<java.lang.String, java.lang.String>> r25, java.util.Map<java.lang.String, java.lang.String> r26) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p135y.C1275a.m18920a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.util.Map, java.util.Map, java.util.List, java.util.Map):void");
    }

    /* renamed from: a */
    public void m18919a(final Context context, final String str, final List<Map<String, String>> list, final AbstractC1278a aVar) {
        try {
            new Handler(Looper.getMainLooper()).post(new AbstractRunnableC1233e() { // from class: cn.jiguang.y.a.1
                @Override // cn.jiguang.p125o.AbstractRunnableC1233e
                /* renamed from: a */
                public void mo18816a() {
                    try {
                        C0972a.m20678b("JDeviceCallHelper", "start 11");
                        WebView webView = new WebView(context);
                        webView.setWebChromeClient(new C1280c());
                        webView.setWebViewClient(new C1281d());
                        WebSettings settings = webView.getSettings();
                        settings.setJavaScriptEnabled(true);
                        webView.addJavascriptInterface(new C1279b(list, aVar), "htmlparser");
                        settings.setCacheMode(2);
                        settings.setUseWideViewPort(true);
                        settings.setLoadWithOverviewMode(true);
                        settings.setDomStorageEnabled(true);
                        settings.setSupportZoom(true);
                        settings.setBuiltInZoomControls(true);
                        if (Build.VERSION.SDK_INT >= 11) {
                            settings.setDisplayZoomControls(false);
                        }
                        settings.setCacheMode(2);
                        settings.setSaveFormData(false);
                        settings.setSavePassword(false);
                        C1275a.m18918a(webView);
                        webView.loadUrl(str);
                    } catch (Throwable th) {
                        C0972a.m20675e("JDeviceCallHelper", "getMDataByWeb handler  error:" + th);
                        AbstractC1278a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.mo18907a(null);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceCallHelper", "getMDataByWeb error:" + th);
            if (aVar != null) {
                aVar.mo18907a(null);
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:63:0x026c in {1, 4, 8, 12, 16, 20, 25, 28, 31, 37, 44, 45, 46, 51, 53, 55, 56, 58, 60, 61, 62, 65, 67, 70, 72, 73, 74, 75, 80, 82, 84, 85} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: f */
    public org.json.JSONObject m18909f(android.content.Context r17) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p135y.C1275a.m18909f(android.content.Context):org.json.JSONObject");
    }
}
