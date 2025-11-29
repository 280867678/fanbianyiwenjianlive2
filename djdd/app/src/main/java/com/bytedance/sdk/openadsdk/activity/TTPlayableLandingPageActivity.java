package com.bytedance.sdk.openadsdk.activity;

import a.b.a.h0;
import a.b.a.l0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.c.j;
import com.bytedance.sdk.openadsdk.core.a.d;
import com.bytedance.sdk.openadsdk.core.ac;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.t;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import com.bytedance.sdk.openadsdk.core.widget.webview.b;
import com.bytedance.sdk.openadsdk.core.widget.webview.c;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.p;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TTPlayableLandingPageActivity extends Activity implements d, ai.a {

    /* renamed from: a  reason: collision with root package name */
    RelativeLayout f1639a;

    /* renamed from: b  reason: collision with root package name */
    ai f1640b;

    /* renamed from: c  reason: collision with root package name */
    private SSWebView f1641c;

    /* renamed from: d  reason: collision with root package name */
    private SSWebView f1642d;

    /* renamed from: g  reason: collision with root package name */
    private Context f1645g;

    /* renamed from: h  reason: collision with root package name */
    private int f1646h;

    /* renamed from: i  reason: collision with root package name */
    private ProgressBar f1647i;

    /* renamed from: j  reason: collision with root package name */
    private String f1648j;

    /* renamed from: k  reason: collision with root package name */
    private String f1649k;
    private w l;
    private w m;
    private int n;
    private String o;
    private String p;
    private String q;
    private k r;
    private boolean s;
    private boolean t;
    private a u;
    private int w;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1643e = true;

    /* renamed from: f  reason: collision with root package name */
    private boolean f1644f = true;
    private AtomicBoolean v = new AtomicBoolean(false);

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity$2  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass2 extends b {
        AnonymousClass2(w wVar, j jVar) {
            super(wVar, jVar);
        }

        /* renamed from: ًٌٌٍٍٍُُُُُّّّّْْْْٖٜٖٕٟٗ٘ٗٔٛٚٞٝٛٗٗ٘ٛٓ٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m999(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19607));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36488));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34455));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍٍَُِِِِّّٖٜٜٟٕٟٞٚٞٔٚٛٗٙٗٓٚٓٓٛٚٙٓ٘ٓٝٞٙ  reason: not valid java name and contains not printable characters */
        private static int m1000(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 621221525;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.webview.b, android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i2) {
            super.onProgressChanged(webView, i2);
            if (TTPlayableLandingPageActivity.this.f1647i != null && !TTPlayableLandingPageActivity.this.isFinishing()) {
                if (i2 != 100 || !TTPlayableLandingPageActivity.this.f1647i.isShown()) {
                    TTPlayableLandingPageActivity.this.f1647i.setProgress(i2);
                    return;
                }
                TTPlayableLandingPageActivity.this.f1647i.setVisibility(8);
                TTPlayableLandingPageActivity.this.b();
            }
        }
    }

    static {
        StubApp.interface11(4011);
    }

    private void f() {
        this.l = new w(this);
        this.l.a(this.f1641c).a(this.r).a(this.f1648j).b(this.f1649k).a(this.n).a(this).c(af.g(this.r));
        this.m = new w(this);
        this.m.a(this.f1642d).a(this.r).a(this.f1648j).b(this.f1649k).a(this).a(this.n).c(false).c(af.g(this.r));
    }

    /* renamed from: ًًًٌٌٍََُِّّْْْٜٟٖٖٖٔٞٙٗ٘ٚٙٚٔٔٛٗٝٗٗٗٞٞٓٔ  reason: not valid java name and contains not printable characters */
    private static String m995(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 60241));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48620));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63456));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍٍٍَُِِِّّْْٕٟٖٟٖٜٝٝٔٓٚٙٙٞٞٝٛٚٚٚٙٚٚ  reason: not valid java name and contains not printable characters */
    private static int m996(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1971773737;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    protected native void onCreate(@h0 Bundle bundle);

    @Override // android.app.Activity
    protected void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        try {
            if (!(getWindow() == null || (viewGroup = (ViewGroup) getWindow().getDecorView()) == null)) {
                viewGroup.removeAllViews();
            }
        } catch (Throwable unused) {
        }
        ac.a(this.f1645g, this.f1641c);
        ac.a(this.f1641c);
        this.f1641c = null;
        w wVar = this.l;
        if (wVar != null) {
            wVar.d();
        }
        w wVar2 = this.m;
        if (wVar2 != null) {
            wVar2.d();
        }
        e();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        t.a().b(true);
        w wVar = this.l;
        if (wVar != null) {
            wVar.c();
        }
        w wVar2 = this.m;
        if (wVar2 != null) {
            wVar2.c();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        w wVar = this.l;
        if (wVar != null) {
            wVar.b();
        }
        w wVar2 = this.m;
        if (wVar2 != null) {
            wVar2.b();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putString(m995("\ueb3c붍\uf794ﾚ\ueb23붅\uf781ﾓ\ueb0e북\uf785ﾋ\ueb30").intern(), this.r != null ? this.r.X().toString() : null);
            bundle.putInt(m995("\ueb22불\uf78bﾠ\ueb27붉\uf792ﾌ\ueb38붃\uf78e").intern(), this.f1646h);
            bundle.putString(m995("\ueb30불\uf789ﾛ").intern(), this.f1648j);
            bundle.putString(m995("\ueb3d붃\uf787ﾠ\ueb34붔\uf794ﾍ\ueb30").intern(), this.f1649k);
            bundle.putInt(m995("\ueb22붃\uf795ﾍ\ueb32붉").intern(), this.n);
            bundle.putBoolean(m995("\ueb30불\uf7bfﾏ\ueb34붂\uf784ﾖ\ueb3f붋\uf7bfﾛ\ueb3e붛\uf78eﾓ\ueb3e붍\uf784").intern(), this.s);
            bundle.putString(m995("\ueb24붞\uf78c").intern(), this.o);
            bundle.putString(m995("\ueb26붉\uf782ﾠ\ueb25붅\uf794ﾓ\ueb34").intern(), this.p);
            bundle.putString(m995("\ueb34붚\uf785ﾑ\ueb25붳\uf794ﾞ\ueb36").intern(), this.q);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 extends c {
        AnonymousClass1(Context context, w wVar, String str, j jVar) {
            super(context, wVar, str, jVar);
        }

        /* renamed from: ًًًٌٍٍُُِِّّْْٖٜٟٜٙٙ٘ٙٛٓٞٙٗٔ٘٘ٛٞٙٔٛٓٔٝ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m997(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23060));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19623));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51484));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٍَُُِِِّْْْْْْٜٕٕٖٖٕٜٖٟٟٛٝٝٗٔٝٙٞٓٗ  reason: not valid java name and contains not printable characters */
        private static int m998(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1146446997;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                if (TTPlayableLandingPageActivity.this.f1647i != null && !TTPlayableLandingPageActivity.this.isFinishing()) {
                    TTPlayableLandingPageActivity.this.f1647i.setVisibility(8);
                }
                if (TTPlayableLandingPageActivity.this.f1643e) {
                    TTPlayableLandingPageActivity.this.b();
                    TTPlayableLandingPageActivity.this.a(m997("婤䳞쥃ﾓ婻䳆쥸ﾖ婺䳀쥃ﾌ婡䳄쥿ﾚ婧䳔").intern());
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            TTPlayableLandingPageActivity.this.f1643e = false;
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
        @l0(api = 21)
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            if (!(TTPlayableLandingPageActivity.this.o == null || webResourceRequest == null || webResourceRequest.getUrl() == null || !TTPlayableLandingPageActivity.this.o.equals(webResourceRequest.getUrl().toString()))) {
                TTPlayableLandingPageActivity.this.f1643e = false;
            }
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
            TTPlayableLandingPageActivity.this.f1643e = false;
        }
    }

    private boolean c() {
        if (this.f1642d == null) {
            return false;
        }
        String d2 = d();
        if (TextUtils.isEmpty(d2)) {
            return false;
        }
        this.f1642d.setWebViewClient(new c(this.f1645g, this.m, this.f1648j, null) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
            /* renamed from: ًًًٌٌٌَََُُُِّّّّٕٟٖٟٕٟٖٜٟٔٛٚٞٛٔ٘ٝٝ٘٘ٙ٘٘  reason: not valid java name and contains not printable characters */
            private static int m1003(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-932365636);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٍََُُُِٜٟٖٟٖٖٕٖٖٖٕٖ٘ٛٓٝٗٞٚٙٝٔ٘٘٘ٙٔٔٞٞ  reason: not valid java name and contains not printable characters */
            private static String m1004(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 30766));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 35441));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 22822));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (TTPlayableLandingPageActivity.this.f1644f) {
                    TTPlayableLandingPageActivity.this.a(m1004("硂訞奇ﾛ硇訟奁ﾠ硆詄她ﾌ硛訒奅ﾚ硝訂").intern());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                TTPlayableLandingPageActivity.this.f1644f = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                TTPlayableLandingPageActivity.this.f1644f = false;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                super.onReceivedError(webView, i2, str, str2);
                TTPlayableLandingPageActivity.this.f1644f = false;
            }
        });
        this.f1642d.loadUrl(d2);
        return true;
    }

    private String d() {
        k kVar;
        String l = n.h().l();
        if (TextUtils.isEmpty(l) || (kVar = this.r) == null || kVar.H() == null) {
            return l;
        }
        String c2 = this.r.H().c();
        int e2 = this.r.H().e();
        int f2 = this.r.H().f();
        String a2 = this.r.w().a();
        String G = this.r.G();
        String d2 = this.r.H().d();
        String b2 = this.r.H().b();
        String c3 = this.r.H().c();
        StringBuffer stringBuffer = new StringBuffer(l);
        stringBuffer.append(m995("\ueb6e붍\uf790ﾏ\ueb3f붍\uf78dﾚ\ueb6c").intern());
        stringBuffer.append(c2);
        stringBuffer.append(m995("\ueb77붟\uf794ﾞ\ueb23붟\uf7dd").intern());
        stringBuffer.append(e2);
        stringBuffer.append(m995("\ueb77붏\uf78fﾒ\ueb3c붉\uf78eﾋ\ueb22뷑").intern());
        stringBuffer.append(f2);
        stringBuffer.append(m995("\ueb77붅\uf783ﾐ\ueb3f뷑").intern());
        stringBuffer.append(a2);
        stringBuffer.append(m995("\ueb77불\uf78fﾈ\ueb3f부\uf78fﾞ\ueb35붅\uf78eﾘ\ueb6c").intern());
        stringBuffer.append(false);
        stringBuffer.append(m995("\ueb77붅\uf784ￂ").intern());
        stringBuffer.append(G);
        stringBuffer.append(m995("\ueb77붜\uf78bﾘ\ueb0e붂\uf781ﾒ\ueb34뷑").intern());
        stringBuffer.append(d2);
        stringBuffer.append(m995("\ueb77불\uf78fﾈ\ueb3f부\uf78fﾞ\ueb35붳\uf795ﾍ\ueb3d뷑").intern());
        stringBuffer.append(b2);
        stringBuffer.append(m995("\ueb77붂\uf781ﾒ\ueb34뷑").intern());
        stringBuffer.append(c3);
        return stringBuffer.toString();
    }

    private void e() {
        a aVar;
        if (!this.t && this.s && (aVar = this.u) != null) {
            aVar.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        SSWebView sSWebView;
        if (!this.v.getAndSet(true) && (sSWebView = this.f1641c) != null && this.f1642d != null) {
            ag.a(sSWebView, 0);
            ag.a(this.f1642d, 8);
            int i2 = n.h().p(String.valueOf(af.d(this.r.J()))).s;
            if (i2 >= 0) {
                this.f1640b.sendEmptyMessageDelayed(1, i2 * 1000);
            } else {
                ag.a(this.f1639a, 0);
            }
        }
    }

    private void a(Bundle bundle) {
        Intent intent = getIntent();
        String intern = m995("\ueb22불\uf78bﾠ\ueb27붉\uf792ﾌ\ueb38붃\uf78e").intern();
        this.f1646h = intent.getIntExtra(intern, 1);
        String intern2 = m995("\ueb30불\uf789ﾛ").intern();
        this.f1648j = intent.getStringExtra(intern2);
        String intern3 = m995("\ueb3d붃\uf787ﾠ\ueb34붔\uf794ﾍ\ueb30").intern();
        this.f1649k = intent.getStringExtra(intern3);
        String intern4 = m995("\ueb22붃\uf795ﾍ\ueb32붉").intern();
        this.n = intent.getIntExtra(intern4, -1);
        String intern5 = m995("\ueb30불\uf7bfﾏ\ueb34붂\uf784ﾖ\ueb3f붋\uf7bfﾛ\ueb3e붛\uf78eﾓ\ueb3e붍\uf784").intern();
        this.s = intent.getBooleanExtra(intern5, false);
        String intern6 = m995("\ueb24붞\uf78c").intern();
        this.o = intent.getStringExtra(intern6);
        String intern7 = m995("\ueb26붉\uf782ﾠ\ueb25붅\uf794ﾓ\ueb34").intern();
        this.p = intent.getStringExtra(intern7);
        String intern8 = m995("\ueb34붚\uf785ﾑ\ueb25붳\uf794ﾞ\ueb36").intern();
        this.q = intent.getStringExtra(intern8);
        boolean b2 = com.bytedance.sdk.openadsdk.multipro.b.b();
        String intern9 = m995("\ueb05붸\uf7b0ﾓ\ueb30붕\uf781ﾝ\ueb3d붉\uf7acﾞ\ueb3f불\uf789ﾑ\ueb36붼\uf781ﾘ\ueb34붭\uf783ﾋ\ueb38붚\uf789ﾋ\ueb28").intern();
        if (b2) {
            String stringExtra = intent.getStringExtra(m995("\ueb3c붙\uf78cﾋ\ueb38붳\uf790ﾍ\ueb3e붏\uf785ﾌ\ueb22붳\uf78dﾞ\ueb25붉\uf792ﾖ\ueb30부\uf78dﾚ\ueb25붍").intern());
            if (stringExtra != null) {
                try {
                    this.r = com.bytedance.sdk.openadsdk.core.c.a(new JSONObject(stringExtra));
                } catch (Exception e2) {
                    s.c(intern9, m995("\ueb05붸\uf7b0ﾓ\ueb30붕\uf781ﾝ\ueb3d붉\uf7acﾞ\ueb3f불\uf789ﾑ\ueb36붼\uf781ﾘ\ueb34붭\uf783ﾋ\ueb38붚\uf789ﾋ\ueb28뷌\uf7cd\uffdf\ueb3e붂\uf7a3ﾍ\ueb34붍\uf794ﾚ\ueb71붡\uf795ﾓ\ueb25붅\uf7a7ﾓ\ueb3e붎\uf781ﾓ\ueb18붂\uf786ﾐ\ueb71뷖\uf7c0").intern(), e2);
                }
            }
        } else {
            this.r = t.a().c();
            t.a().g();
        }
        if (bundle != null) {
            try {
                this.f1646h = bundle.getInt(intern, 1);
                this.f1648j = bundle.getString(intern2);
                this.f1649k = bundle.getString(intern3);
                this.n = bundle.getInt(intern4, -1);
                this.s = bundle.getBoolean(intern5, false);
                this.o = bundle.getString(intern6);
                this.p = bundle.getString(intern7);
                this.q = bundle.getString(intern8);
                String string = bundle.getString(m995("\ueb3c붍\uf794ﾚ\ueb23붅\uf781ﾓ\ueb0e북\uf785ﾋ\ueb30").intern(), null);
                if (!TextUtils.isEmpty(string)) {
                    this.r = com.bytedance.sdk.openadsdk.core.c.a(new JSONObject(string));
                }
            } catch (Throwable unused) {
            }
        }
        if (this.r == null) {
            s.e(intern9, m995("\ueb3c붍\uf794ﾚ\ueb23붅\uf781ﾓ\ueb71붅\uf793\uffdf\ueb3f붙\uf78cﾓ\ueb7d뷌\uf78eﾐ\ueb71불\uf781ﾋ\ueb30뷌\uf794ﾐ\ueb71불\uf789ﾌ\ueb21부\uf781ﾆ").intern());
            finish();
        }
    }

    private void a() {
        this.f1641c = (SSWebView) findViewById(z.e(this, m995("\ueb25붘\uf7bfﾝ\ueb23붃\uf797ﾌ\ueb34붞\uf7bfﾈ\ueb34붎\uf796ﾖ\ueb34붛").intern()));
        this.f1642d = (SSWebView) findViewById(z.e(this, m995("\ueb25붘\uf7bfﾝ\ueb23붃\uf797ﾌ\ueb34붞\uf7bfﾈ\ueb34붎\uf796ﾖ\ueb34붛\uf7bfﾓ\ueb3e붍\uf784ﾖ\ueb3f붋").intern()));
        this.f1639a = (RelativeLayout) findViewById(z.e(this, m995("\ueb25붘\uf7bfﾏ\ueb3d붍\uf799ﾞ\ueb33부\uf785ﾠ\ueb30불\uf7bfﾜ\ueb3d붃\uf793ﾚ\ueb0e부\uf781ﾆ\ueb3e붙\uf794").intern()));
        RelativeLayout relativeLayout = this.f1639a;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.3
                /* renamed from: ًًًٌٍٍُُِِِّّّْٖٟٕٖٕٟٕٟٟٜٜٖٕٗٙٔٝٛ٘ٓٓٔٛ٘ٙ  reason: not valid java name and contains not printable characters */
                private static int m1001(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1016408009;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌَََِِِِِّّّّْْْْٜٕٕٕٜٖٟٜٗٓٞٔ٘ٗٔٝٞٔٗٚ  reason: not valid java name and contains not printable characters */
                private static String m1002(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 5030));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 52872));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 57005));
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
                    TTPlayableLandingPageActivity.this.a(m1002("Ꮦ커\udeccﾆᏇ컪\udec1ﾚ\u13f9컫\udec1ﾐᏕ컭").intern());
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        this.f1647i = (ProgressBar) findViewById(z.e(this, m995("\ueb25붘\uf7bfﾝ\ueb23붃\uf797ﾌ\ueb34붞\uf7bfﾏ\ueb23붃\uf787ﾍ\ueb34붟\uf793").intern()));
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView != null) {
            com.bytedance.sdk.openadsdk.core.widget.webview.a.a(this.f1645g).a(false).b(false).a(sSWebView);
            sSWebView.getSettings().setUserAgentString(p.a(sSWebView, this.f1646h));
            if (Build.VERSION.SDK_INT >= 21) {
                sSWebView.getSettings().setMixedContentMode(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        com.bytedance.sdk.openadsdk.c.d.b(this, this.r, this.q, str, (JSONObject) null);
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message.what == 1) {
            ag.a(this.f1639a, 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.a.d
    public void a(boolean z) {
        a aVar;
        this.s = true;
        this.t = z;
        if (!z) {
            Toast.makeText(this.f1645g, m995("酜\ue9e2꣠\ua634ꕚ㊑").intern(), 0).show();
        }
        if (this.t && (aVar = this.u) != null) {
            aVar.h();
        }
    }
}
