package com.one.tomato.mvp.ui.agent.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.HtmlConfig;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.BaseHtmlActivity;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.ui.mine.MyShareActivity;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgentHtmlActivity.kt */
/* loaded from: classes3.dex */
public final class AgentHtmlActivity extends BaseHtmlActivity {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_agent_html;
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* compiled from: AgentHtmlActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(Context context) {
            Intent intent = new Intent(context, AgentHtmlActivity.class);
            HtmlConfig htmlConfig = new HtmlConfig();
            BaseApplication application = BaseApplication.getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
            if (Intrinsics.areEqual(application.getApkChannelId(), "018")) {
                StringBuilder sb = new StringBuilder();
                DomainServer domainServer = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
                sb.append(domainServer.getH5Url());
                sb.append("/h5/Proxy");
                sb.append("/018");
                htmlConfig.setUrl(sb.toString());
            } else {
                StringBuilder sb2 = new StringBuilder();
                DomainServer domainServer2 = DomainServer.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(domainServer2, "DomainServer.getInstance()");
                sb2.append(domainServer2.getH5Url());
                sb2.append("/h5/Proxy");
                htmlConfig.setUrl(sb2.toString());
            }
            intent.putExtra("html_config", htmlConfig);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(getString(R.string.agent_money));
        }
        WebView mWebView = (WebView) _$_findCachedViewById(R$id.mWebView);
        Intrinsics.checkExpressionValueIsNotNull(mWebView, "mWebView");
        initWebView(mWebView);
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        WebView mWebView = (WebView) _$_findCachedViewById(R$id.mWebView);
        Intrinsics.checkExpressionValueIsNotNull(mWebView, "mWebView");
        loadUrl(mWebView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity
    public void initWebView(WebView webView) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        super.initWebView(webView);
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_share);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.agent.view.AgentHtmlActivity$initWebView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context mContext;
                    mContext = AgentHtmlActivity.this.getMContext();
                    MyShareActivity.startActivity(mContext);
                }
            });
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_promote_more);
        if (textView2 != null) {
            textView2.setOnClickListener(AgentHtmlActivity$initWebView$2.INSTANCE);
        }
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}
