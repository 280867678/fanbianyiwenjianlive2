package com.limit.cache.p348ui.fragment.web;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.basics.frame.base.BaseFragment;
import com.download.library.AbstractC4101m;
import com.download.library.AbstractC4111q;
import com.download.library.C4080e;
import com.download.library.C4082g;
import com.download.library.C4115t;
import com.gyf.immersionbar.C5160h;
import com.just.agentweb.AbsAgentWebSettings;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultDownloadImpl;
import com.just.agentweb.DefaultWebClient;
import com.just.agentweb.IAgentWebSettings;
import com.just.agentweb.MiddlewareWebChromeBase;
import com.just.agentweb.MiddlewareWebClientBase;
import com.just.agentweb.PermissionInterceptor;
import com.just.agentweb.WebListenerManager;
import com.just.agentweb.WebViewClient;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p346h.C5678q;
import com.limit.cache.p346h.C5688x;
import com.limit.cache.p346h.C5689y;
import com.limit.cache.p348ui.fragment.game.C5839a;
import com.limit.cache.p348ui.fragment.game.C5840b;
import com.limit.cache.p348ui.fragment.game.C5841c;
import com.limit.cache.p348ui.fragment.game.C5842d;
import com.limit.cache.p348ui.page.main.MainActivity;
import com.limit.cache.p348ui.page.web.C6455c;
import com.p396yw.game.floatmenu.FloatMenuView;
import com.p490wr.p491xf0493707.R;
import java.util.HashMap;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p120j.p189c.C2807f;

/* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment */
/* loaded from: classes.dex */
public class AppWebFragment extends BaseFragment {

    /* renamed from: c */
    public static final String f24212c = AppWebFragment.class.getSimpleName();

    /* renamed from: d */
    private boolean f24213d;

    /* renamed from: e */
    private boolean f24214e;

    /* renamed from: f */
    private String f24215f;

    /* renamed from: g */
    private View f24216g;

    /* renamed from: h */
    public AgentWeb f24217h;

    /* renamed from: i */
    private final C2807f f24218i;

    /* renamed from: j */
    protected PermissionInterceptor f24219j;

    /* renamed from: k */
    protected WebViewClient f24220k;

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$a */
    /* loaded from: classes.dex */
    public class C5959a implements FloatMenuView.AbstractC7232d {
        C5959a() {
            AppWebFragment.this = r1;
        }

        @Override // com.p396yw.game.floatmenu.FloatMenuView.AbstractC7232d
        /* renamed from: a */
        public void mo2621a(int i, String str) {
            if (C5678q.f23542c.equals(str)) {
                Activity activity = AppWebFragment.this.f13691b;
                if (activity instanceof MainActivity) {
                    ((MainActivity) activity).m6558V0();
                    ((MainActivity) AppWebFragment.this.f13691b).m6556X0(false);
                } else if (activity != null) {
                    activity.finish();
                }
                C5678q.m7631a();
            } else if (C5678q.f23543d.equals(str)) {
                C5678q.m7631a();
                C5678q.m7630b();
                AppWebFragment.this.f24217h.getWebCreator().getWebView().loadUrl(AppWebFragment.this.f24215f);
            } else if (!C5678q.f23544e.equals(str)) {
            } else {
                C5678q.m7631a();
                C5678q.m7630b();
                C5477j.m8315a0(AppWebFragment.this.getContext(), -1.0d);
            }
        }

        @Override // com.p396yw.game.floatmenu.FloatMenuView.AbstractC7232d
        public void dismiss() {
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$b */
    /* loaded from: classes.dex */
    public class C5960b extends AbsAgentWebSettings {

        /* renamed from: a */
        private AgentWeb f24222a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$b$a */
        /* loaded from: classes.dex */
        public class C5961a extends DefaultDownloadImpl {

            /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$b$a$a */
            /* loaded from: classes.dex */
            class C5962a extends C4082g {
                C5962a() {
                    C5961a.this = r1;
                }

                @Override // com.download.library.C4082g, com.download.library.AbstractC4101m
                @AbstractC4101m.AbstractC4102a
                public void onProgress(String str, long j, long j2, long j3) {
                    super.onProgress(str, j, j2, j3);
                }

                @Override // com.download.library.C4082g, com.download.library.AbstractC4081f
                public boolean onResult(Throwable th, Uri uri, String str, AbstractC4111q abstractC4111q) {
                    return super.onResult(th, uri, str, abstractC4111q);
                }

                @Override // com.download.library.C4082g, com.download.library.AbstractC4081f
                public void onStart(String str, String str2, String str3, String str4, long j, AbstractC4111q abstractC4111q) {
                    super.onStart(str, str2, str3, str4, j, abstractC4111q);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5961a(Activity activity, WebView webView, PermissionInterceptor permissionInterceptor) {
                super(activity, webView, permissionInterceptor);
                C5960b.this = r1;
            }

            @Override // com.just.agentweb.DefaultDownloadImpl
            protected C4115t createResourceRequest(String str) {
                return C4080e.m13808d().m13805g(AppWebFragment.this.requireActivity().getApplicationContext()).m13647e().m13641k(str).m13644h(true).m13650b().m13642j(5).m13646f(100000L);
            }

            @Override // com.just.agentweb.DefaultDownloadImpl
            protected void taskEnqueue(C4115t c4115t) {
                c4115t.m13649c(new C5962a());
            }
        }

        C5960b() {
            AppWebFragment.this = r1;
        }

        @Override // com.just.agentweb.AbsAgentWebSettings
        protected void bindAgentWebSupport(AgentWeb agentWeb) {
            this.f24222a = agentWeb;
        }

        @Override // com.just.agentweb.AbsAgentWebSettings, com.just.agentweb.WebListenerManager
        public WebListenerManager setDownloader(WebView webView, DownloadListener downloadListener) {
            return super.setDownloader(webView, new C5961a(AppWebFragment.this.requireActivity(), webView, this.f24222a.getPermissionInterceptor()));
        }

        @Override // com.just.agentweb.AbsAgentWebSettings, com.just.agentweb.IAgentWebSettings
        public IAgentWebSettings toSetting(WebView webView) {
            WebSettings settings = webView.getSettings();
            settings.setUserAgentString(settings.getUserAgentString() + "kk_app_hybrid");
            return super.toSetting(webView);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$c */
    /* loaded from: classes.dex */
    public class C5963c extends WebViewClient {

        /* renamed from: a */
        private final HashMap<String, Long> f24226a = new HashMap<>();

        C5963c() {
            AppWebFragment.this = r1;
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            str.contains("ob");
            if (this.f24226a.get(str) != null) {
                long currentTimeMillis = System.currentTimeMillis();
                String str2 = AppWebFragment.f24212c;
                C1474g.m21705d(str2, "  page mUrl:" + str + "  used time:" + (currentTimeMillis - this.f24226a.get(str).longValue()));
            }
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            String str2 = AppWebFragment.f24212c;
            C1474g.m21705d(str2, "mUrl:" + str + " onPageStarted  target:" + AppWebFragment.this.f24215f);
            this.f24226a.put(str, Long.valueOf(System.currentTimeMillis()));
            if (str.contains(".apk")) {
                C5689y.m7603c(AppWebFragment.this.getActivity());
                C5688x.m7609d(AppWebFragment.this.getActivity());
            } else if (!str.contains("https://www.obao22.com/?i_code=")) {
            } else {
                C5477j.m8294s(AppWebFragment.this.getActivity(), str);
            }
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.proceed();
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2 = AppWebFragment.f24212c;
            C1474g.m21705d(str2, "view:" + new C2807f().m17041r(webView.getHitTestResult()));
            C1474g.m21705d(str2, "mWebViewClient shouldOverrideUrlLoading:" + str);
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$d */
    /* loaded from: classes.dex */
    public class C5964d extends C5841c {
        C5964d() {
            AppWebFragment.this = r1;
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (!webResourceRequest.isForMainFrame() || webResourceError.getErrorCode() == -1) {
                return;
            }
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // com.limit.cache.p348ui.fragment.game.C5841c, com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String str = AppWebFragment.f24212c;
            C1474g.m21706c(str, "MiddlewareWebClientBase#shouldOverrideUrlLoading request url:" + webResourceRequest.getUrl().toString());
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // com.limit.cache.p348ui.fragment.game.C5841c, com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2 = AppWebFragment.f24212c;
            C1474g.m21706c(str2, "MiddlewareWebClientBase#shouldOverrideUrlLoading url:" + str);
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$e */
    /* loaded from: classes.dex */
    public class C5965e extends C5840b {
        C5965e() {
            AppWebFragment.this = r1;
        }
    }

    public AppWebFragment() {
        this.f24213d = true;
        this.f24214e = true;
        this.f24218i = new C2807f();
        this.f24219j = new PermissionInterceptor() { // from class: com.limit.cache.ui.fragment.web.a
            {
                AppWebFragment.this = this;
            }

            @Override // com.just.agentweb.PermissionInterceptor
            public final boolean intercept(String str, String[] strArr, String str2) {
                return AppWebFragment.this.m6840U(str, strArr, str2);
            }
        };
        this.f24220k = new C5963c();
    }

    public AppWebFragment(String str, boolean z, boolean z2) {
        this.f24213d = true;
        this.f24214e = true;
        this.f24218i = new C2807f();
        this.f24219j = new PermissionInterceptor() { // from class: com.limit.cache.ui.fragment.web.a
            {
                AppWebFragment.this = this;
            }

            @Override // com.just.agentweb.PermissionInterceptor
            public final boolean intercept(String str2, String[] strArr, String str22) {
                return AppWebFragment.this.m6840U(str2, strArr, str22);
            }
        };
        this.f24220k = new C5963c();
        this.f24215f = str;
        this.f24213d = z;
        this.f24214e = z2;
        C1474g.m21707b("AppWebFragment", "mUrl=" + this.f24215f);
    }

    /* renamed from: S */
    private IAgentWebSettings m6842S() {
        return new C5960b();
    }

    /* renamed from: T */
    public /* synthetic */ boolean m6840U(String str, String[] strArr, String str2) {
        String str3 = f24212c;
        C1474g.m21705d(str3, "mUrl:" + str + "  permission:" + this.f24218i.m17041r(strArr) + " action:" + str2);
        return false;
    }

    /* renamed from: W */
    private void m6838W() {
        if (this.f24214e) {
            C5678q.m7629c(requireActivity(), new C5959a());
        }
    }

    /* renamed from: P */
    protected MiddlewareWebChromeBase m6844P() {
        return new C5965e();
    }

    /* renamed from: Q */
    protected MiddlewareWebClientBase m6843Q() {
        return new C5964d();
    }

    /* renamed from: V */
    public boolean m6839V() {
        return this.f24217h.back();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_web, viewGroup, false);
        this.f24216g = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f24217h.getWebLifeCycle().onDestroy();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            C5678q.m7631a();
        } else {
            m6838W();
        }
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.f24217h.getWebLifeCycle().onPause();
        super.onPause();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        this.f24217h.getWebLifeCycle().onResume();
        super.onResume();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        AgentWeb m8822go = AgentWeb.with(this).setAgentWebParent((FrameLayout) view, -1, new FrameLayout.LayoutParams(-1, -1)).useDefaultIndicator(requireActivity().getResources().getColor(R.color.color_F29B3B), 2).setAgentWebWebSettings(m6842S()).setWebViewClient(this.f24220k).setWebChromeClient(new C5839a()).setPermissionInterceptor(this.f24219j).setSecurityType(AgentWeb.SecurityType.STRICT_CHECK).setAgentWebUIController(new C5842d(getActivity())).setMainFrameErrorView(R.layout.layout_error, -1).useMiddlewareWebChrome(m6844P()).useMiddlewareWebClient(m6843Q()).setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.DERECT).interceptUnkownUrl().createAgentWeb().ready().m8822go(this.f24215f);
        this.f24217h = m8822go;
        m8822go.getWebCreator().getWebView().setOverScrollMode(2);
        C6455c.f25190a.m5465a(requireActivity());
        int m9290z = C5160h.m9290z(this);
        View findViewById = this.f24216g.findViewById(R.id.linearLayout);
        if (!this.f24213d) {
            m9290z = 0;
        }
        findViewById.setPadding(0, m9290z, 0, 0);
        m6838W();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            C5678q.m7631a();
            AgentWeb agentWeb = this.f24217h;
            if (agentWeb == null || agentWeb.getWebLifeCycle() == null) {
                return;
            }
            this.f24217h.getWebLifeCycle().onPause();
            return;
        }
        m6838W();
        AgentWeb agentWeb2 = this.f24217h;
        if (agentWeb2 == null || agentWeb2.getWebLifeCycle() == null) {
            return;
        }
        this.f24217h.getWebLifeCycle().onResume();
    }
}
