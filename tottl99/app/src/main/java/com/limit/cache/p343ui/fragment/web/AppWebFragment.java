package com.limit.cache.p343ui.fragment.web;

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
import com.download.library.AbstractC4007m;
import com.download.library.AbstractC4017q;
import com.download.library.C3986e;
import com.download.library.C3988g;
import com.download.library.C4021t;
import com.gyf.immersionbar.C5062h;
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
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p341h.C5509l;
import com.limit.cache.p341h.C5519s;
import com.limit.cache.p341h.C5520t;
import com.limit.cache.p343ui.fragment.p346t0.C5698a;
import com.limit.cache.p343ui.fragment.p346t0.C5699b;
import com.limit.cache.p343ui.fragment.p346t0.C5700c;
import com.limit.cache.p343ui.fragment.p346t0.C5701d;
import com.limit.cache.p343ui.page.main.MainActivity;
import com.limit.cache.p343ui.page.web.C6087c;
import com.p392yw.game.floatmenu.FloatMenuView;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.HashMap;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p118i.p187c.C2765f;

/* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment */
/* loaded from: classes.dex */
public class AppWebFragment extends BaseFragment {

    /* renamed from: c */
    public static final String f21538c = AppWebFragment.class.getSimpleName();

    /* renamed from: d */
    private boolean f21539d;

    /* renamed from: e */
    private boolean f21540e;

    /* renamed from: f */
    private String f21541f;

    /* renamed from: g */
    private View f21542g;

    /* renamed from: h */
    public AgentWeb f21543h;

    /* renamed from: i */
    private final C2765f f21544i;

    /* renamed from: j */
    protected PermissionInterceptor f21545j;

    /* renamed from: k */
    protected WebViewClient f21546k;

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$a */
    /* loaded from: classes.dex */
    public class C5705a implements FloatMenuView.AbstractC6863d {
        C5705a() {
            AppWebFragment.this = r1;
        }

        @Override // com.p392yw.game.floatmenu.FloatMenuView.AbstractC6863d
        /* renamed from: a */
        public void mo21394a(int i, String str) {
            if (C5509l.f21045c.equals(str)) {
                Activity activity = AppWebFragment.this.f13543b;
                if (activity instanceof MainActivity) {
                    ((MainActivity) activity).mo21455L0();
                    ((MainActivity) AppWebFragment.this.f13543b).mo21456N0(false);
                } else if (activity != null) {
                    activity.finish();
                }
                C5509l.m24465a();
            } else if (C5509l.f21046d.equals(str)) {
                C5509l.m24465a();
                C5509l.m24466b();
                AppWebFragment.this.f21543h.getWebCreator().getWebView().loadUrl(AppWebFragment.this.f21541f);
            } else if (!C5509l.f21047e.equals(str)) {
            } else {
                C5509l.m24465a();
                C5509l.m24466b();
                C5352i.m23819U(AppWebFragment.this.getContext());
            }
        }

        @Override // com.p392yw.game.floatmenu.FloatMenuView.AbstractC6863d
        public void dismiss() {
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$b */
    /* loaded from: classes.dex */
    public class C5706b extends AbsAgentWebSettings {

        /* renamed from: a */
        private AgentWeb f21548a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$b$a */
        /* loaded from: classes.dex */
        public class C5707a extends DefaultDownloadImpl {

            /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$b$a$a */
            /* loaded from: classes.dex */
            class C5708a extends C3988g {
                C5708a() {
                    C5707a.this = r1;
                }

                @Override // com.download.library.C3988g, com.download.library.AbstractC4007m
                @AbstractC4007m.AbstractC4008a
                public void onProgress(String str, long j, long j2, long j3) {
                    super.onProgress(str, j, j2, j3);
                }

                @Override // com.download.library.C3988g, com.download.library.AbstractC3987f
                public boolean onResult(Throwable th, Uri uri, String str, AbstractC4017q abstractC4017q) {
                    return super.onResult(th, uri, str, abstractC4017q);
                }

                @Override // com.download.library.C3988g, com.download.library.AbstractC3987f
                public void onStart(String str, String str2, String str3, String str4, long j, AbstractC4017q abstractC4017q) {
                    super.onStart(str, str2, str3, str4, j, abstractC4017q);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5707a(Activity activity, WebView webView, PermissionInterceptor permissionInterceptor) {
                super(activity, webView, permissionInterceptor);
                C5706b.this = r1;
            }

            @Override // com.just.agentweb.DefaultDownloadImpl
            protected C4021t createResourceRequest(String str) {
                return C3986e.m17513d().mo14217g(AppWebFragment.this.requireActivity().getApplicationContext()).mo14343e().mo14349k(str).mo14346h(true).mo14340b().mo14348j(5).mo14344f(100000L);
            }

            @Override // com.just.agentweb.DefaultDownloadImpl
            protected void taskEnqueue(C4021t c4021t) {
                c4021t.mo14341c(new C5708a());
            }
        }

        C5706b() {
            AppWebFragment.this = r1;
        }

        @Override // com.just.agentweb.AbsAgentWebSettings
        protected void bindAgentWebSupport(AgentWeb agentWeb) {
            this.f21548a = agentWeb;
        }

        @Override // com.just.agentweb.AbsAgentWebSettings, com.just.agentweb.WebListenerManager
        public WebListenerManager setDownloader(WebView webView, DownloadListener downloadListener) {
            return super.setDownloader(webView, new C5707a(AppWebFragment.this.requireActivity(), webView, this.f21548a.getPermissionInterceptor()));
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
    public class C5709c extends WebViewClient {

        /* renamed from: a */
        private final HashMap<String, Long> f21552a = new HashMap<>();

        C5709c() {
            AppWebFragment.this = r1;
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            str.contains("ob");
            if (this.f21552a.get(str) != null) {
                long currentTimeMillis = System.currentTimeMillis();
                String str2 = AppWebFragment.f21538c;
                C1441g.m7356d(str2, "  page mUrl:" + str + "  used time:" + (currentTimeMillis - this.f21552a.get(str).longValue()));
            }
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            String str2 = AppWebFragment.f21538c;
            C1441g.m7356d(str2, "mUrl:" + str + " onPageStarted  target:" + AppWebFragment.this.f21541f);
            this.f21552a.put(str, Long.valueOf(System.currentTimeMillis()));
            if (str.contains(".apk")) {
                C5520t.m24496c(AppWebFragment.this.getActivity());
                C5519s.m24490d(AppWebFragment.this.getActivity());
            } else if (!str.contains("https://www.obao22.com/?i_code=")) {
            } else {
                C5352i.m23837o(AppWebFragment.this.getActivity(), str);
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
            String str2 = AppWebFragment.f21538c;
            C1441g.m7356d(str2, "view:" + new C2765f().mo9876r(webView.getHitTestResult()));
            C1441g.m7356d(str2, "mWebViewClient shouldOverrideUrlLoading:" + str);
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$d */
    /* loaded from: classes.dex */
    public class C5710d extends C5700c {
        C5710d() {
            AppWebFragment.this = r1;
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (!webResourceRequest.isForMainFrame() || webResourceError.getErrorCode() == -1) {
                return;
            }
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // com.limit.cache.p343ui.fragment.p346t0.C5700c, com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String str = AppWebFragment.f21538c;
            C1441g.m7355c(str, "MiddlewareWebClientBase#shouldOverrideUrlLoading request url:" + webResourceRequest.getUrl().toString());
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // com.limit.cache.p343ui.fragment.p346t0.C5700c, com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2 = AppWebFragment.f21538c;
            C1441g.m7355c(str2, "MiddlewareWebClientBase#shouldOverrideUrlLoading url:" + str);
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$e */
    /* loaded from: classes.dex */
    public class C5711e extends C5699b {
        C5711e() {
            AppWebFragment.this = r1;
        }
    }

    public AppWebFragment() {
        this.f21539d = true;
        this.f21540e = true;
        this.f21544i = new C2765f();
        this.f21545j = new PermissionInterceptor() { // from class: com.limit.cache.ui.fragment.web.a
            {
                AppWebFragment.this = this;
            }

            @Override // com.just.agentweb.PermissionInterceptor
            public final boolean intercept(String str, String[] strArr, String str2) {
                return AppWebFragment.this.mo21392P(str, strArr, str2);
            }
        };
        this.f21546k = new C5709c();
    }

    public AppWebFragment(String str, boolean z, boolean z2) {
        this.f21539d = true;
        this.f21540e = true;
        this.f21544i = new C2765f();
        this.f21545j = new PermissionInterceptor() { // from class: com.limit.cache.ui.fragment.web.a
            {
                AppWebFragment.this = this;
            }

            @Override // com.just.agentweb.PermissionInterceptor
            public final boolean intercept(String str2, String[] strArr, String str22) {
                return AppWebFragment.this.mo21392P(str2, strArr, str22);
            }
        };
        this.f21546k = new C5709c();
        this.f21541f = str;
        this.f21539d = z;
        this.f21540e = z2;
        C1441g.m7354b("AppWebFragment", "mUrl=" + this.f21541f);
    }

    /* renamed from: N */
    private IAgentWebSettings m25261N() {
        return new C5706b();
    }

    /* renamed from: O */
    public /* synthetic */ boolean mo21392P(String str, String[] strArr, String str2) {
        String str3 = f21538c;
        C1441g.m7356d(str3, "mUrl:" + str + "  permission:" + this.f21544i.mo9876r(strArr) + " action:" + str2);
        return false;
    }

    /* renamed from: R */
    private void m25263R() {
        if (this.f21540e) {
            C5509l.m24467c(requireActivity(), new C5705a());
        }
    }

    /* renamed from: L */
    protected MiddlewareWebChromeBase mo21390L() {
        return new C5711e();
    }

    /* renamed from: M */
    protected MiddlewareWebClientBase mo21391M() {
        return new C5710d();
    }

    /* renamed from: Q */
    public boolean mo21393Q() {
        return this.f21543h.back();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_web, viewGroup, false);
        this.f21542g = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f21543h.getWebLifeCycle().onDestroy();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            C5509l.m24465a();
        } else {
            m25263R();
        }
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.f21543h.getWebLifeCycle().onPause();
        super.onPause();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        this.f21543h.getWebLifeCycle().onResume();
        super.onResume();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        AgentWeb mo18844go = AgentWeb.with(this).setAgentWebParent((FrameLayout) view, -1, new FrameLayout.LayoutParams(-1, -1)).useDefaultIndicator(requireActivity().getResources().getColor(R.color.color_F29B3B), 2).setAgentWebWebSettings(m25261N()).setWebViewClient(this.f21546k).setWebChromeClient(new C5698a()).setPermissionInterceptor(this.f21545j).setSecurityType(AgentWeb.SecurityType.STRICT_CHECK).setAgentWebUIController(new C5701d(getActivity())).setMainFrameErrorView(R.layout.layout_error, -1).useMiddlewareWebChrome(mo21390L()).useMiddlewareWebClient(mo21391M()).setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.DERECT).interceptUnkownUrl().createAgentWeb().ready().mo18844go(this.f21541f);
        this.f21543h = mo18844go;
        mo18844go.getWebCreator().getWebView().setOverScrollMode(2);
        C6087c.f22292a.mo21766a(requireActivity());
        int m22691z = C5062h.m22691z(this);
        View findViewById = this.f21542g.findViewById(R.id.linearLayout);
        if (!this.f21539d) {
            m22691z = 0;
        }
        findViewById.setPadding(0, m22691z, 0, 0);
        m25263R();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            C5509l.m24465a();
            AgentWeb agentWeb = this.f21543h;
            if (agentWeb == null || agentWeb.getWebLifeCycle() == null) {
                return;
            }
            this.f21543h.getWebLifeCycle().onPause();
            return;
        }
        m25263R();
        AgentWeb agentWeb2 = this.f21543h;
        if (agentWeb2 == null || agentWeb2.getWebLifeCycle() == null) {
            return;
        }
        this.f21543h.getWebLifeCycle().onResume();
    }
}
