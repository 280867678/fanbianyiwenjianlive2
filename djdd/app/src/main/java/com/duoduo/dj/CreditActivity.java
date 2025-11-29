package com.duoduo.dj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import d.e.b.g.q;
import java.util.Stack;

/* loaded from: classes.dex */
public class CreditActivity extends Activity {
    public static final String VERSION = "1.0.7";
    public static h creditsListener = null;
    public static String indexUri = "/chome/index";
    public static CreditActivity instance;
    public static boolean isWakeUpLogin;
    private static String r;
    private static Stack<CreditActivity> s;

    /* renamed from: a  reason: collision with root package name */
    protected String f3808a;

    /* renamed from: b  reason: collision with root package name */
    protected String f3809b;

    /* renamed from: c  reason: collision with root package name */
    protected String f3810c;

    /* renamed from: d  reason: collision with root package name */
    protected String f3811d;

    /* renamed from: e  reason: collision with root package name */
    protected String f3812e;

    /* renamed from: h  reason: collision with root package name */
    protected String f3815h;

    /* renamed from: i  reason: collision with root package name */
    protected String f3816i;

    /* renamed from: j  reason: collision with root package name */
    protected Long f3817j;

    /* renamed from: k  reason: collision with root package name */
    protected WebView f3818k;
    protected LinearLayout l;
    protected RelativeLayout m;
    protected TextView n;
    protected ImageView o;
    protected TextView p;

    /* renamed from: f  reason: collision with root package name */
    protected Boolean f3813f = false;

    /* renamed from: g  reason: collision with root package name */
    protected Boolean f3814g = false;
    private int q = 100;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        /* renamed from: ٌٍٍٍََُُُُُِّّْْْٟٟٕٜٜٟٛ٘ٚٛٔٛٝٝٓٙ٘ٝٛٓٚٛ٘  reason: not valid java name and contains not printable characters */
        private static int m2675(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-831256398);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌََُُّْْْٜٖٜٜٖٜٕٕٕٕٖٗٝٙٔٞٓٝ٘ٙٝٚٝٓٞٔ  reason: not valid java name and contains not printable characters */
        private static String m2676(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59861));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24657));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63451));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CreditActivity.this.e();
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        /* renamed from: ًٌٍٍٍَُُِِِّّّْٖٜٕٟٖٕٕٖٝٚٚٞٞٞٚٙٗٛٙٝٗٔٔٛٙ  reason: not valid java name and contains not printable characters */
        private static String m2677(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 63464));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8908));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35376));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍٍَََُِِِّْٟٜٖٕٜٖٛ٘ٛٙٞٞٙٙٗٞٙٞٓٗٗٗٙ  reason: not valid java name and contains not printable characters */
        private static int m2678(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1095266989;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h hVar = CreditActivity.creditsListener;
            if (hVar != null) {
                CreditActivity creditActivity = CreditActivity.this;
                hVar.onShareClick(creditActivity.f3818k, creditActivity.f3809b, creditActivity.f3810c, creditActivity.f3811d, creditActivity.f3812e);
            }
        }
    }

    /* loaded from: classes.dex */
    class c {

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            /* renamed from: ًٌٌٍَُُُُُِِّْْْْْٕٜٙ٘ٞٔٚٙٚٛٓٔٛٗٛٔٚٛٔٙٗٚ  reason: not valid java name and contains not printable characters */
            private static int m2681(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1700370999;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٍٍَُُِّّّٟٕٖٟٕٟٖٟٓٔ٘ٞ٘ٙٓٛٞٞٝٚٔٝٙٛٞٝٚٗٚٛ  reason: not valid java name and contains not printable characters */
            private static String m2682(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 28418));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 10824));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 61542));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                h hVar = CreditActivity.creditsListener;
                CreditActivity creditActivity = CreditActivity.this;
                WebView webView = creditActivity.f3818k;
                hVar.onLoginClick(creditActivity, webView, webView.getUrl());
            }
        }

        /* loaded from: classes.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f3823a;

            b(String str) {
                this.f3823a = str;
            }

            /* renamed from: ًًًٌٍٍُِٜٖٜٜٟٖٖٟٕٟٕٜٜٜٜٟٞٞٙٞٝٛٓٞٓٗٝ٘٘ٙٓٔ  reason: not valid java name and contains not printable characters */
            private static int m2683(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 409679618;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌٍٍٍَََُُُُّّْْٜٜٜٟٜٖٕٟٜٓٞٙٗٙٚ٘ٙٗٝٝ  reason: not valid java name and contains not printable characters */
            private static String m2684(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 24693));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55276));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 27827));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                CreditActivity.creditsListener.onCopyCode(CreditActivity.this.f3818k, this.f3823a);
            }
        }

        /* renamed from: com.duoduo.dj.CreditActivity$c$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0081c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f3825a;

            RunnableC0081c(String str) {
                this.f3825a = str;
            }

            /* renamed from: ًًٌٌٌٍٍٍٍَِِِّّٕٕٜٟٟٕٟٖٜٟٛٙ٘٘ٞٛ٘ٞٔٗٛ٘ٛٚٙ  reason: not valid java name and contains not printable characters */
            private static String m2685(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 44364));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 59620));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 40500));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٍٍٍََََََُِِّْٖٜٜٜٕٙٙٗٓٗٛٓٚٝٝٙٗٛٔٗٛ  reason: not valid java name and contains not printable characters */
            private static int m2686(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1197043611;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                CreditActivity.creditsListener.onLocalRefresh(CreditActivity.this.f3818k, this.f3825a);
            }
        }

        c() {
        }

        /* renamed from: ًًًًٍٍَُُِِّّّْٟٕٖٖٕٕٖٕٚٛٝٚٞٝٛٓٚٙٛٛ٘ٝٗٛ٘  reason: not valid java name and contains not printable characters */
        private static int m2679(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1774742943;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍٍُِِِِٜٜٖٟٜٜٟٖٕٝٚ٘ٛٔٛٔٔ٘ٛٞٗٔٓٛٔ٘ٞٛٓٞٔ  reason: not valid java name and contains not printable characters */
        private static String m2680(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 50232));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10302));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45536));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @JavascriptInterface
        public void copyCode(String str) {
            if (CreditActivity.creditsListener != null) {
                CreditActivity.this.f3818k.post(new b(str));
            }
        }

        @JavascriptInterface
        public void localRefresh(String str) {
            if (CreditActivity.creditsListener != null) {
                CreditActivity.this.f3818k.post(new RunnableC0081c(str));
            }
        }

        @JavascriptInterface
        public void login() {
            if (CreditActivity.creditsListener != null) {
                CreditActivity.this.f3818k.post(new a());
            }
        }
    }

    /* loaded from: classes.dex */
    class d extends WebChromeClient {
        d() {
        }

        /* renamed from: ًًًٌٌٌٌٍُُْْْٕٟٖٜٜٖٖٟٖٕٖٟٖٛٔٔ٘ٛٙٞ٘ٙٝٓٓٝٗ  reason: not valid java name and contains not printable characters */
        private static int m2687(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1648953062);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍٍٍَُُُُِْْٕٖٟٖٕٟٟٜٟٖٖٜٖٞ٘ٗٔٞٚٔٔٔٝٝ  reason: not valid java name and contains not printable characters */
        private static String m2688(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10242));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 45826));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36331));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            CreditActivity.this.a(webView, str);
        }
    }

    /* loaded from: classes.dex */
    class e extends WebViewClient {
        e() {
        }

        /* renamed from: ًًٌٌٌٌٍََُِْْْْٕٕٖٟٖٖٜٟٟٗٙٓٚٚٞٛٙٔٙٔٓٝ٘ٞ٘  reason: not valid java name and contains not printable characters */
        private static String m2689(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7068));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47040));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19998));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٌٌََُُُِِّٟٟٖٜٜٜٜٜٖٝٙٔٓٝٔ٘٘٘ٚٓ٘ٗٙٛٓٝ  reason: not valid java name and contains not printable characters */
        private static int m2690(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1659504703);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return CreditActivity.this.b(webView, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements Runnable {
        f() {
        }

        /* renamed from: ًٌٍٍَُُُِّْْٜٕٟٜٜٟٖٖٜٕٖٟٓٞٚٗٛٝٚٙٔٞٗٔٝ٘ٗٗ  reason: not valid java name and contains not printable characters */
        private static int m2691(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 40738580;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍَُُِِِِِِّّْْٟٕٟٟٜٖٕٖٝٗ٘ٙٝٞٛٞٗٞٝٗٗ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m2692(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27681));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40449));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24713));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = CreditActivity.creditsListener;
            CreditActivity creditActivity = CreditActivity.this;
            WebView webView = creditActivity.f3818k;
            hVar.onLoginClick(creditActivity, webView, webView.getUrl());
        }
    }

    /* loaded from: classes.dex */
    class g implements ValueCallback<String> {
        g() {
        }

        /* renamed from: ًًًٍٍٍََُُِْْٖٖٜٕٟٕٖٕٔٝٗٛٛ٘ٗٔٞٚٛٓٞٙٞٓٗٚٛ  reason: not valid java name and contains not printable characters */
        private static String m2693(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 776));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56073));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1480));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍُُُِِِْٟٖٖٜٖٖٜٜٕٖٕٗٝٙٛٔٓٙٙٚٗٝٝٝٞٝ  reason: not valid java name and contains not printable characters */
        private static int m2694(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1174906330;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void onReceiveValue(String str) {
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        /* renamed from: ًٌٍٍَُِِّّْْْٜٖٖٟٕٕٖٜٟٖٕٚٛٗٙٞٚ٘٘ٙٛٔٔٓ٘ٝٚ  reason: not valid java name and contains not printable characters */
        private static int m2695(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-732241642);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌََُُِِِِّّّْْٕٜٜٟٖٕٖٟٟٚٙٚٞٛ٘ٚٞٞٚٔٓٝٝٛ  reason: not valid java name and contains not printable characters */
        private static String m2696(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28496));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48096));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20870));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onCopyCode(WebView webView, String str);

        void onLocalRefresh(WebView webView, String str);

        void onLoginClick(Activity activity, WebView webView, String str);

        void onShareClick(WebView webView, String str, String str2, String str3, String str4);
    }

    static {
        StubApp.interface11(4882);
    }

    /* renamed from: ًٌٌٍٍََََُُِّّٜٟٞٓٚ٘ٔ٘ٓٗٓٞٛٚٝٓٞٝٞٛٝٗ٘ٓ٘٘  reason: not valid java name and contains not printable characters */
    private static String m2673(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21798));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32426));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5064));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍٍٍََُُِْْْْْٜٜٜٕٖٜٖٕٝٔ٘٘ٝٙٚٛٗٔٞٞ٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m2674(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2117059371);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected void a(WebView webView, String str) {
        this.n.setText(str);
    }

    protected void b() {
        int a2 = a(this, 200.0f);
        int a3 = a(this, 50.0f);
        int a4 = a(this, 20.0f);
        int a5 = a(this, 10.0f);
        this.m = new RelativeLayout(this);
        this.m.setLayoutParams(new ViewGroup.LayoutParams(-1, a4));
        this.n = new TextView(this);
        this.n.setMaxWidth(a2);
        this.n.setLines(1);
        this.n.setTextSize(20.0f);
        this.m.addView(this.n);
        ((RelativeLayout.LayoutParams) this.n.getLayoutParams()).addRule(13);
        this.o = new ImageView(this);
        this.o.setBackgroundResource(17301580);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(a3, a3);
        layoutParams.addRule(15, -1);
        layoutParams.addRule(9);
        layoutParams.setMargins(a5, 0, 0, 0);
        this.m.addView(this.o, layoutParams);
        this.p = new TextView(this);
        this.p.setLines(1);
        this.p.setTextSize(20.0f);
        this.p.setText(m2673("ܠ、").intern());
        this.p.setPadding(0, 0, a5, 0);
        this.p.setTextColor(this.f3817j.intValue());
        this.m.addView(this.p);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.p.getLayoutParams();
        layoutParams2.addRule(15, -1);
        layoutParams2.addRule(11);
        this.p.setVisibility(4);
        this.p.setClickable(false);
    }

    protected void c() {
        this.l = new LinearLayout(this);
        this.l.setBackgroundColor(-7829368);
        this.l.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.l.setOrientation(1);
        int a2 = a(this, 50.0f);
        b();
        this.l.addView(this.m, new LinearLayout.LayoutParams(-1, a2));
        d();
        this.l.addView(this.f3818k);
    }

    protected void d() {
        this.f3818k = new WebView(this);
        this.f3818k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WebSettings settings = this.f3818k.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSaveFormData(true);
        settings.setDefaultZoom(WebSettings.ZoomDensity.MEDIUM);
        settings.setSupportZoom(true);
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        CookieManager.getInstance().setAcceptCookie(true);
        if (Build.VERSION.SDK_INT > 8) {
            settings.setPluginState(WebSettings.PluginState.ON_DEMAND);
        }
        settings.setSupportMultipleWindows(true);
        this.f3818k.setLongClickable(true);
        this.f3818k.setScrollbarFadingEnabled(true);
        this.f3818k.setScrollBarStyle(0);
        this.f3818k.setDrawingCacheEnabled(true);
        this.f3818k.removeJavascriptInterface(m2673("啇绉Ꭻﾚ啕给Ꭱﾝ問细Ꭱﾋ啟").intern());
        this.f3818k.removeJavascriptInterface(m2673("啇绉Ꭻﾚ啕给Ꭱﾝ問细Ꭱﾋ啟绾Ꮊﾞ啐经Ꮊﾌ啇细").intern());
        settings.setAppCacheEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
    }

    protected void e() {
        setResult(99, new Intent());
        a(this);
    }

    public void f() {
        int size = s.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (s.get(i2) != this) {
                s.get(i2).f3814g = true;
            }
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        if (i3 == 100) {
            String intern = m2673("啓绘Ꭴ").intern();
            if (intent.getStringExtra(intern) != null) {
                this.f3808a = intent.getStringExtra(intern);
                this.f3818k.loadUrl(this.f3808a);
                this.f3813f = false;
                return;
            }
            return;
        }
        q.k().a(i2, i3, intent);
    }

    @Override // android.app.Activity
    protected native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public void onDestroy() {
        instance = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            return super.onKeyDown(i2, keyEvent);
        }
        e();
        return true;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        o0.a((Activity) this);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f3813f.booleanValue()) {
            this.f3808a = getIntent().getStringExtra(m2673("啓绘Ꭴ").intern());
            this.f3818k.loadUrl(this.f3808a);
            this.f3813f = false;
        } else if (isWakeUpLogin) {
            this.f3818k.reload();
            isWakeUpLogin = false;
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.f3818k.evaluateJavascript(m2673("問绌Ꮰﾈ問组Ꭼﾐ啑纄Ꭷﾑ啢绨ᎆﾚ啑绥Ꮈﾚ啈绨Ꭹﾜ啍纃Ꮃﾐ啈绮ᎊﾱ啃绝ᎇﾏ啃组ᎊﾞ啅绁Ꮰￖ啛").intern(), new g());
        } else {
            this.f3818k.loadUrl(m2673("啌绋Ꮎﾞ啕绉Ꮊﾖ啖绞Ᏺﾖ啀纂Ꮏﾖ啈绎Ꭷﾈ唈绅Ꭶﾻ啤绤Ꭽﾈ啩绚Ꭽﾑ啤绋Ꭻﾔ唏绑Ꭷﾑ啢绨ᎆﾚ啑绥Ꮈﾚ啈绨Ꭹﾜ啍纂Ꮱﾂ").intern());
        }
        o0.b(this);
    }

    public void a(String str) {
        isWakeUpLogin = true;
        this.f3818k.loadUrl(str);
    }

    protected void a(String str, String str2, String str3, String str4) {
        this.f3809b = str;
        this.f3810c = str2;
        this.f3812e = str4;
        this.f3811d = str3;
    }

    public void a() {
        int size = s.size();
        for (int i2 = 0; i2 < size - 1; i2++) {
            s.pop().finish();
        }
    }

    public void a(Activity activity) {
        if (activity != null) {
            s.remove(activity);
            activity.finish();
        }
    }

    public static int a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    protected boolean b(WebView webView, String str) {
        Uri parse = Uri.parse(str);
        if (this.f3808a.equals(str)) {
            webView.loadUrl(str);
            return true;
        } else if (str.startsWith(m2673("啒经Ꭴￅ").intern())) {
            startActivity(new Intent(m2673("啇组Ꭼﾍ啉练Ꭼ\uffd1問组Ꮌﾚ啈绞Ꮶﾞ啅绞Ꭱﾐ啈纄ᎌﾶ啧绦").intern(), parse));
            return true;
        } else if (!str.startsWith(m2673("啎绞Ꮌﾏ唜纅Ꮷ").intern()) && !str.startsWith(m2673("啎绞Ꮌﾏ啕纐Ꮷ\uffd0").intern())) {
            return false;
        } else {
            if (m2673("唉绉Ꭴﾖ啃组Ꮌ\uffd0啂终Ꮋﾗ啇绘Ꭽ").intern().equals(parse.getPath())) {
                String queryParameter = parse.getQueryParameter(m2673("啅绅Ꭶﾋ啃组Ꮌ").intern());
                if (!(creditsListener == null || queryParameter == null)) {
                    String[] split = queryParameter.split(m2673("啺绖").intern());
                    if (split.length == 4) {
                        a(split[0], split[1], split[2], split[3]);
                        this.p.setVisibility(0);
                        this.p.setClickable(true);
                    }
                }
                return true;
            }
            if (m2673("唉绉Ꭴﾖ啃组Ꮌ\uffd0啂终Ꭴﾐ啁练Ꭶ").intern().equals(parse.getPath())) {
                if (creditsListener != null) {
                    this.f3818k.post(new f());
                }
                return true;
            }
            String intern = m2673("啂终Ꭶﾚ啑绅Ꮈﾚ啈").intern();
            boolean contains = str.contains(intern);
            String intern2 = m2673("啓绘Ꭴ").intern();
            String intern3 = m2673("啒练Ꮌﾓ啃绩Ꭷﾓ啉绘").intern();
            String intern4 = m2673("啈绋Ꮎﾼ啉细Ꭷﾍ").intern();
            String intern5 = m2673("啈绅Ꭶﾚ").intern();
            if (contains) {
                Intent intent = new Intent();
                intent.setClass(this, CreditActivity.class);
                intent.putExtra(intern4, this.f3815h);
                intent.putExtra(intern3, this.f3816i);
                intent.putExtra(intern2, str.replace(intern, intern5));
                startActivityForResult(intent, this.q);
            } else {
                String intern6 = m2673("啂终Ꭺﾞ啅绁Ꮊﾚ啀绘Ꭽﾌ啎").intern();
                if (str.contains(intern6)) {
                    String replace = str.replace(intern6, intern5);
                    Intent intent2 = new Intent();
                    intent2.putExtra(intern2, replace);
                    intent2.putExtra(intern4, this.f3815h);
                    intent2.putExtra(intern3, this.f3816i);
                    setResult(this.q, intent2);
                    a(this);
                } else {
                    String intern7 = m2673("啂终Ꭺﾞ啅绁Ꮊﾐ啉绞Ꮊﾚ啀绘Ꭽﾌ啎").intern();
                    if (str.contains(intern7)) {
                        str.replace(intern7, intern5);
                        if (s.size() == 1) {
                            a(this);
                        } else {
                            s.get(0).f3813f = true;
                            a();
                        }
                    } else {
                        String intern8 = m2673("啂终Ꭺﾞ啅绁Ꮊﾐ啉绞").intern();
                        if (str.contains(intern8)) {
                            str.replace(intern8, intern5);
                            if (s.size() == 1) {
                                a(this);
                            } else {
                                a();
                            }
                        } else {
                            String intern9 = m2673("啂终Ꭺﾞ啅绁").intern();
                            if (str.contains(intern9)) {
                                str.replace(intern9, intern5);
                                a(this);
                            } else if (str.endsWith(m2673("唈绋Ꮈﾔ").intern()) || str.contains(m2673("唈绋Ꮈﾔ唙").intern())) {
                                startActivity(new Intent(m2673("啇组Ꭼﾍ啉练Ꭼ\uffd1問组Ꮌﾚ啈绞Ꮶﾞ啅绞Ꭱﾐ啈纄\u139eﾶ啣绽").intern(), parse));
                                return true;
                            } else {
                                if (str.contains(m2673("啇统Ꮌﾐ啊绅Ꭿﾖ啈").intern()) && s.size() > 1) {
                                    f();
                                }
                                webView.loadUrl(str);
                            }
                        }
                    }
                }
            }
            return true;
        }
    }
}
