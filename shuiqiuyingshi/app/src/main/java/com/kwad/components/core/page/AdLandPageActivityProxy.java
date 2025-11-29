package com.kwad.components.core.page;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.kwai.a;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.jshandler.f;
import com.kwad.components.core.webview.jshandler.i;
import com.kwad.components.core.webview.jshandler.p;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.R;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.core.ResContext;
import com.kwad.sdk.api.proxy.app.AdWebViewActivity;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ac;
import org.json.JSONObject;

@KsAdSdkDynamicImpl(AdWebViewActivity.class)
@Deprecated
/* loaded from: classes6.dex */
public class AdLandPageActivityProxy extends com.kwad.components.core.h.a {
    private static final String KEY_DIALOG_URL = "key_dialog_url";
    public static final String KEY_TEMPLATE = "key_template_json";
    private static final String TAG = "AdWebViewActivityProxy";
    private static boolean mIsDownloadDialogShowing;
    private AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;
    private String mDialogUrl;
    private com.kwad.sdk.core.webview.b mJsBridgeContext;
    private com.kwad.components.core.webview.a mJsInterface;
    private com.kwad.components.core.kwai.a mTitleBarHelper;
    private ViewGroup mWebContainer;
    private ImageView mWebTipBarCloseBtn;
    private LinearLayout mWebTipBarLayout;
    private TextView mWebTipBarTitle;
    private x webCardRegisterLifecycleListenerHandler;

    private void clearJsInterfaceRegister() {
        com.kwad.components.core.webview.a aVar = this.mJsInterface;
        if (aVar != null) {
            aVar.a();
            this.mJsInterface = null;
        }
    }

    private u.b getClientParams() {
        u.b bVar = new u.b();
        bVar.p = 0;
        return bVar;
    }

    private KsAdWebView.c getOnWebViewScrollChangeListener() {
        return new KsAdWebView.c() { // from class: com.kwad.components.core.page.AdLandPageActivityProxy.5
            @Override // com.kwad.components.core.webview.KsAdWebView.c
            public final void a() {
                if (AdLandPageActivityProxy.this.mWebTipBarLayout.getVisibility() == 0) {
                    AdLandPageActivityProxy.this.mWebTipBarLayout.setVisibility(8);
                }
            }
        };
    }

    private KsAdWebView.d getWebErrorListener() {
        return new KsAdWebView.d() { // from class: com.kwad.components.core.page.AdLandPageActivityProxy.4
            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void a() {
                if (AdLandPageActivityProxy.this.webCardRegisterLifecycleListenerHandler != null) {
                    AdLandPageActivityProxy.this.webCardRegisterLifecycleListenerHandler.c();
                }
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void a(int i, String str) {
            }

            @Override // com.kwad.components.core.webview.KsAdWebView.d
            public final void b() {
                if (AdLandPageActivityProxy.this.webCardRegisterLifecycleListenerHandler != null) {
                    AdLandPageActivityProxy.this.webCardRegisterLifecycleListenerHandler.d();
                }
            }
        };
    }

    private void inflateJsBridgeContext() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.mJsBridgeContext = bVar;
        bVar.a(this.mAdTemplate);
        this.mJsBridgeContext.f3527a = 0;
        this.mJsBridgeContext.e = this.mAdWebView;
        this.mJsBridgeContext.d = this.mWebContainer;
    }

    private void initTipBarView() {
        this.mWebTipBarLayout = (LinearLayout) findViewById(R.id.ksad_web_tip_bar);
        this.mWebTipBarTitle = (TextView) findViewById(R.id.ksad_web_tip_bar_textview);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_web_tip_close_btn);
        this.mWebTipBarCloseBtn = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.AdLandPageActivityProxy.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdLandPageActivityProxy.this.mWebTipBarLayout.setVisibility(8);
            }
        });
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.mAdTemplate);
        boolean aj = com.kwad.sdk.core.response.a.a.aj(i);
        String af = com.kwad.sdk.core.response.a.a.af(i);
        if (!aj) {
            this.mWebTipBarLayout.setVisibility(8);
            return;
        }
        this.mWebTipBarLayout.setVisibility(0);
        this.mWebTipBarTitle.setText(af);
        this.mWebTipBarTitle.setSelected(true);
    }

    private void initView() {
        KsAdWebView ksAdWebView;
        String N;
        KsAdWebView ksAdWebView2 = (KsAdWebView) findViewById(R.id.ksad_video_webview);
        this.mAdWebView = ksAdWebView2;
        this.mAdWebView.setClientConfig(ksAdWebView2.getClientConfig().a(this.mAdTemplate).a(getClientParams()).a(getOnWebViewScrollChangeListener()).a(getWebErrorListener()));
        this.mAdWebView.b();
        findViewById(R.id.ksad_kwad_titlebar_title);
        findViewById(R.id.ksad_kwad_web_navi_back);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_kwad_web_navi_close);
        this.mWebContainer = (ViewGroup) findViewById(R.id.ksad_landing_page_root);
        String aC = (this.mAdTemplate.adInfoList == null || this.mAdTemplate.adInfoList.size() <= 0 || this.mAdTemplate.adInfoList.get(0) == null) ? "详情页面" : com.kwad.sdk.core.response.a.a.aC(com.kwad.sdk.core.response.a.d.i(this.mAdTemplate));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.AdLandPageActivityProxy.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdLandPageActivityProxy.this.finish();
            }
        });
        com.kwad.components.core.kwai.a aVar = new com.kwad.components.core.kwai.a(this.mWebContainer);
        this.mTitleBarHelper = aVar;
        aVar.a(new a.AbstractC0284a() { // from class: com.kwad.components.core.page.AdLandPageActivityProxy.3
            @Override // com.kwad.components.core.kwai.a.AbstractC0284a
            public final void a(View view) {
                AdLandPageActivityProxy.this.onBackPressed();
            }

            @Override // com.kwad.components.core.kwai.a.AbstractC0284a
            public final void b(View view) {
                AdLandPageActivityProxy.this.finish();
            }
        });
        this.mTitleBarHelper.a(new com.kwad.components.core.kwai.b(aC));
        initTipBarView();
        if (this.mDialogUrl != null) {
            inflateJsBridgeContext();
            com.kwad.components.core.c.a.b bVar = new com.kwad.components.core.c.a.b(this.mAdTemplate);
            setupJsBridge(this.mAdWebView, bVar);
            if (com.kwad.sdk.core.config.d.w() && ac.c(getActivity())) {
                bVar.a(new a.C0278a(getActivity()).a(false).b(false).a(this.mAdTemplate).d(false));
            }
            ksAdWebView = this.mAdWebView;
            N = this.mDialogUrl;
        } else {
            ksAdWebView = this.mAdWebView;
            N = com.kwad.sdk.core.response.a.a.N(com.kwad.sdk.core.response.a.d.i(this.mAdTemplate));
        }
        ksAdWebView.loadUrl(N);
    }

    public static boolean isDownloadDialogShowing() {
        return mIsDownloadDialogShowing;
    }

    public static void launch(Context context, AdTemplate adTemplate, String str) {
        if (context == null || adTemplate == null) {
            return;
        }
        KsAdSDKImpl.putComponentProxy(AdWebViewActivity.class, AdLandPageActivityProxy.class);
        Intent intent = new Intent(context, AdWebViewActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("key_template_json", adTemplate.toJson().toString());
        intent.putExtra(KEY_DIALOG_URL, str);
        context.startActivity(intent);
        if (context instanceof ResContext) {
            context = ((ResContext) context).getDelegatedContext();
        }
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
        mIsDownloadDialogShowing = true;
    }

    private void registerWebCardHandler(com.kwad.components.core.webview.a aVar, com.kwad.components.core.c.a.b bVar) {
        aVar.a(new f(this.mJsBridgeContext, bVar, null));
        aVar.a(new com.kwad.components.core.webview.jshandler.d(this.mJsBridgeContext, bVar, (com.kwad.sdk.core.webview.a.kwai.a) null));
        aVar.a(new i(this.mJsBridgeContext));
        aVar.a(new z(this.mJsBridgeContext, bVar));
        aVar.a(new p(this.mJsBridgeContext));
        aVar.a(new com.kwad.components.core.webview.jshandler.u(new u.b() { // from class: com.kwad.components.core.page.AdLandPageActivityProxy.1
            @Override // com.kwad.components.core.webview.jshandler.u.b
            public final void a(u.a aVar2) {
            }
        }, this.mDialogUrl));
        x xVar = new x();
        this.webCardRegisterLifecycleListenerHandler = xVar;
        aVar.a(xVar);
    }

    private void setupJsBridge(KsAdWebView ksAdWebView, com.kwad.components.core.c.a.b bVar) {
        clearJsInterfaceRegister();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(ksAdWebView);
        this.mJsInterface = aVar;
        registerWebCardHandler(aVar, bVar);
        ksAdWebView.addJavascriptInterface(this.mJsInterface, "KwaiAd");
    }

    @Override // com.kwad.components.core.h.a
    public String getPageName() {
        return "AdLandPageActivityProxy";
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        KsAdWebView ksAdWebView = this.mAdWebView;
        if (ksAdWebView == null || !ksAdWebView.canGoBack()) {
            super.onBackPressed();
            return;
        }
        this.mAdWebView.goBack();
        com.kwad.sdk.core.report.a.j(this.mAdTemplate);
    }

    @Override // com.kwad.components.core.h.a, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(Bundle bundle) {
        setContentView(R.layout.ksad_activity_ad_webview);
        String stringExtra = getIntent().getStringExtra("key_template_json");
        this.mDialogUrl = getIntent().getStringExtra(KEY_DIALOG_URL);
        try {
            AdTemplate adTemplate = new AdTemplate();
            adTemplate.parseJson(new JSONObject(stringExtra));
            this.mAdTemplate = adTemplate;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.a(th);
        }
        if (this.mAdTemplate != null) {
            initView();
        } else {
            finish();
        }
    }

    @Override // com.kwad.components.core.h.a, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        x xVar = this.webCardRegisterLifecycleListenerHandler;
        if (xVar != null) {
            xVar.b();
        }
        KsAdWebView ksAdWebView = this.mAdWebView;
        if (ksAdWebView != null) {
            ksAdWebView.c();
            this.mAdWebView = null;
        }
        super.onDestroy();
        mIsDownloadDialogShowing = false;
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        overridePendingTransition(0, 0);
    }

    @Override // com.kwad.components.core.h.a, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onStop() {
        super.onStop();
    }
}
