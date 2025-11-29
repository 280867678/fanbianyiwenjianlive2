package com.limit.cache.p342ui.fragment.web;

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
import com.download.library.AbstractC4028m;
import com.download.library.AbstractC4038q;
import com.download.library.C4007e;
import com.download.library.C4009g;
import com.download.library.C4042t;
import com.gyf.immersionbar.C5087h;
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
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p340h.C5535l;
import com.limit.cache.p340h.C5545s;
import com.limit.cache.p340h.C5546t;
import com.limit.cache.p342ui.fragment.p345t0.C5724a;
import com.limit.cache.p342ui.fragment.p345t0.C5725b;
import com.limit.cache.p342ui.fragment.p345t0.C5726c;
import com.limit.cache.p342ui.fragment.p345t0.C5727d;
import com.limit.cache.p342ui.page.main.MainActivity;
import com.limit.cache.p342ui.page.web.C6114c;
import com.p391yw.game.floatmenu.FloatMenuView;
import com.p481cw.p482x173d658.R;
import java.util.HashMap;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p118i.p187c.C2783f;

/* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment */
/* loaded from: classes.dex */
public class AppWebFragment extends BaseFragment {

    /* renamed from: c */
    public static final String f23690c = AppWebFragment.class.getSimpleName();

    /* renamed from: d */
    private boolean f23691d;

    /* renamed from: e */
    private boolean f23692e;

    /* renamed from: f */
    private String f23693f;

    /* renamed from: g */
    private View f23694g;

    /* renamed from: h */
    public AgentWeb f23695h;

    /* renamed from: i */
    private final C2783f f23696i;

    /* renamed from: j */
    protected PermissionInterceptor f23697j;

    /* renamed from: k */
    protected WebViewClient f23698k;

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$a */
    /* loaded from: classes.dex */
    public class C5731a implements FloatMenuView.AbstractC6890d {
        C5731a() {
            AppWebFragment.this = r1;
        }

        @Override // com.p391yw.game.floatmenu.FloatMenuView.AbstractC6890d
        /* renamed from: a */
        public void mo2492a(int i, String str) {
            if (C5535l.f23197c.equals(str)) {
                Activity activity = AppWebFragment.this.f13549b;
                if (activity instanceof MainActivity) {
                    ((MainActivity) activity).m6251L0();
                    ((MainActivity) AppWebFragment.this.f13549b).m6249N0(false);
                } else if (activity != null) {
                    activity.finish();
                }
                C5535l.m6976a();
            } else if (C5535l.f23198d.equals(str)) {
                C5535l.m6976a();
                C5535l.m6975b();
                AppWebFragment.this.f23695h.getWebCreator().getWebView().loadUrl(AppWebFragment.this.f23693f);
            } else if (!C5535l.f23199e.equals(str)) {
            } else {
                C5535l.m6976a();
                C5535l.m6975b();
                C5377i.m7517U(AppWebFragment.this.getContext());
            }
        }

        @Override // com.p391yw.game.floatmenu.FloatMenuView.AbstractC6890d
        public void dismiss() {
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$b */
    /* loaded from: classes.dex */
    public class C5732b extends AbsAgentWebSettings {

        /* renamed from: a */
        private AgentWeb f23700a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$b$a */
        /* loaded from: classes.dex */
        public class C5733a extends DefaultDownloadImpl {

            /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$b$a$a */
            /* loaded from: classes.dex */
            class C5734a extends C4009g {
                C5734a() {
                    C5733a.this = r1;
                }

                @Override // com.download.library.C4009g, com.download.library.AbstractC4028m
                @AbstractC4028m.AbstractC4029a
                public void onProgress(String str, long j, long j2, long j3) {
                    super.onProgress(str, j, j2, j3);
                }

                @Override // com.download.library.C4009g, com.download.library.AbstractC4008f
                public boolean onResult(Throwable th, Uri uri, String str, AbstractC4038q abstractC4038q) {
                    return super.onResult(th, uri, str, abstractC4038q);
                }

                @Override // com.download.library.C4009g, com.download.library.AbstractC4008f
                public void onStart(String str, String str2, String str3, String str4, long j, AbstractC4038q abstractC4038q) {
                    super.onStart(str, str2, str3, str4, j, abstractC4038q);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5733a(Activity activity, WebView webView, PermissionInterceptor permissionInterceptor) {
                super(activity, webView, permissionInterceptor);
                C5732b.this = r1;
            }

            @Override // com.just.agentweb.DefaultDownloadImpl
            protected C4042t createResourceRequest(String str) {
                return C4007e.m12897d().m12894g(AppWebFragment.this.requireActivity().getApplicationContext()).m12736e().m12730k(str).m12733h(true).m12739b().m12731j(5).m12735f(100000L);
            }

            @Override // com.just.agentweb.DefaultDownloadImpl
            protected void taskEnqueue(C4042t c4042t) {
                c4042t.m12738c(new C5734a());
            }
        }

        C5732b() {
            AppWebFragment.this = r1;
        }

        @Override // com.just.agentweb.AbsAgentWebSettings
        protected void bindAgentWebSupport(AgentWeb agentWeb) {
            this.f23700a = agentWeb;
        }

        @Override // com.just.agentweb.AbsAgentWebSettings, com.just.agentweb.WebListenerManager
        public WebListenerManager setDownloader(WebView webView, DownloadListener downloadListener) {
            return super.setDownloader(webView, new C5733a(AppWebFragment.this.requireActivity(), webView, this.f23700a.getPermissionInterceptor()));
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
    public class C5735c extends WebViewClient {

        /* renamed from: a */
        private final HashMap<String, Long> f23704a = new HashMap<>();

        C5735c() {
            AppWebFragment.this = r1;
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            str.contains("ob");
            if (this.f23704a.get(str) != null) {
                long currentTimeMillis = System.currentTimeMillis();
                String str2 = AppWebFragment.f23690c;
                C1459g.m20684d(str2, "  page mUrl:" + str + "  used time:" + (currentTimeMillis - this.f23704a.get(str).longValue()));
            }
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            String str2 = AppWebFragment.f23690c;
            C1459g.m20684d(str2, "mUrl:" + str + " onPageStarted  target:" + AppWebFragment.this.f23693f);
            this.f23704a.put(str, Long.valueOf(System.currentTimeMillis()));
            if (str.contains(".apk")) {
                C5546t.m6948c(AppWebFragment.this.getActivity());
                C5545s.m6954d(AppWebFragment.this.getActivity());
            } else if (!str.contains("https://www.obao22.com/?i_code=")) {
            } else {
                C5377i.m7499o(AppWebFragment.this.getActivity(), str);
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
            String str2 = AppWebFragment.f23690c;
            C1459g.m20684d(str2, "view:" + new C2783f().m16034r(webView.getHitTestResult()));
            C1459g.m20684d(str2, "mWebViewClient shouldOverrideUrlLoading:" + str);
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$d */
    /* loaded from: classes.dex */
    public class C5736d extends C5726c {
        C5736d() {
            AppWebFragment.this = r1;
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (!webResourceRequest.isForMainFrame() || webResourceError.getErrorCode() == -1) {
                return;
            }
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // com.limit.cache.p342ui.fragment.p345t0.C5726c, com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String str = AppWebFragment.f23690c;
            C1459g.m20685c(str, "MiddlewareWebClientBase#shouldOverrideUrlLoading request url:" + webResourceRequest.getUrl().toString());
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // com.limit.cache.p342ui.fragment.p345t0.C5726c, com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String str2 = AppWebFragment.f23690c;
            C1459g.m20685c(str2, "MiddlewareWebClientBase#shouldOverrideUrlLoading url:" + str);
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.web.AppWebFragment$e */
    /* loaded from: classes.dex */
    public class C5737e extends C5725b {
        C5737e() {
            AppWebFragment.this = r1;
        }
    }

    public AppWebFragment() {
        this.f23691d = true;
        this.f23692e = true;
        this.f23696i = new C2783f();
        this.f23697j = new PermissionInterceptor() { // from class: com.limit.cache.ui.fragment.web.a
            {
                AppWebFragment.this = this;
            }

            @Override // com.just.agentweb.PermissionInterceptor
            public final boolean intercept(String str, String[] strArr, String str2) {
                return AppWebFragment.this.m6401P(str, strArr, str2);
            }
        };
        this.f23698k = new C5735c();
    }

    public AppWebFragment(String str, boolean z, boolean z2) {
        this.f23691d = true;
        this.f23692e = true;
        this.f23696i = new C2783f();
        this.f23697j = new PermissionInterceptor() { // from class: com.limit.cache.ui.fragment.web.a
            {
                AppWebFragment.this = this;
            }

            @Override // com.just.agentweb.PermissionInterceptor
            public final boolean intercept(String str2, String[] strArr, String str22) {
                return AppWebFragment.this.m6401P(str2, strArr, str22);
            }
        };
        this.f23698k = new C5735c();
        this.f23693f = str;
        this.f23691d = z;
        this.f23692e = z2;
        C1459g.m20686b("AppWebFragment", "mUrl=" + this.f23693f);
    }

    /* renamed from: N */
    private IAgentWebSettings m6403N() {
        return new C5732b();
    }

    /* renamed from: O */
    public /* synthetic */ boolean m6401P(String str, String[] strArr, String str2) {
        String str3 = f23690c;
        C1459g.m20684d(str3, "mUrl:" + str + "  permission:" + this.f23696i.m16034r(strArr) + " action:" + str2);
        return false;
    }

    /* renamed from: R */
    private void m6399R() {
        if (this.f23692e) {
            C5535l.m6974c(requireActivity(), new C5731a());
        }
    }

    /* renamed from: L */
    protected MiddlewareWebChromeBase m6405L() {
        return new C5737e();
    }

    /* renamed from: M */
    protected MiddlewareWebClientBase m6404M() {
        return new C5736d();
    }

    /* renamed from: Q */
    public boolean m6400Q() {
        return this.f23695h.back();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_web, viewGroup, false);
        this.f23694g = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f23695h.getWebLifeCycle().onDestroy();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            C5535l.m6976a();
        } else {
            m6399R();
        }
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.f23695h.getWebLifeCycle().onPause();
        super.onPause();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        this.f23695h.getWebLifeCycle().onResume();
        super.onResume();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        AgentWeb m7912go = AgentWeb.with(this).setAgentWebParent((FrameLayout) view, -1, new FrameLayout.LayoutParams(-1, -1)).useDefaultIndicator(requireActivity().getResources().getColor(R.color.color_F29B3B), 2).setAgentWebWebSettings(m6403N()).setWebViewClient(this.f23698k).setWebChromeClient(new C5724a()).setPermissionInterceptor(this.f23697j).setSecurityType(AgentWeb.SecurityType.STRICT_CHECK).setAgentWebUIController(new C5727d(getActivity())).setMainFrameErrorView(R.layout.layout_error, -1).useMiddlewareWebChrome(m6405L()).useMiddlewareWebClient(m6404M()).setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.DERECT).interceptUnkownUrl().createAgentWeb().ready().m7912go(this.f23693f);
        this.f23695h = m7912go;
        m7912go.getWebCreator().getWebView().setOverScrollMode(2);
        C6114c.f24444a.m5334a(requireActivity());
        int m8380z = C5087h.m8380z(this);
        View findViewById = this.f23694g.findViewById(R.id.linearLayout);
        if (!this.f23691d) {
            m8380z = 0;
        }
        findViewById.setPadding(0, m8380z, 0, 0);
        m6399R();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            C5535l.m6976a();
            AgentWeb agentWeb = this.f23695h;
            if (agentWeb == null || agentWeb.getWebLifeCycle() == null) {
                return;
            }
            this.f23695h.getWebLifeCycle().onPause();
            return;
        }
        m6399R();
        AgentWeb agentWeb2 = this.f23695h;
        if (agentWeb2 == null || agentWeb2.getWebLifeCycle() == null) {
            return;
        }
        this.f23695h.getWebLifeCycle().onResume();
    }
}
