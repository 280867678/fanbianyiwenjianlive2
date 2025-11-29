package com.one.tomato.mvp.ui.cinema.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.one.tomato.R$id;
import com.one.tomato.entity.HtmlConfig;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.BaseHtmlActivity;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.ui.vip.ui.VipActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: LfHtmlActivity.kt */
/* loaded from: classes3.dex */
public final class LfHtmlActivity extends BaseHtmlActivity {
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
        return R.layout.activity_lf_html;
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* compiled from: LfHtmlActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context, HtmlConfig htmlConfig) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(htmlConfig, "htmlConfig");
            Intent intent = new Intent(context, LfHtmlActivity.class);
            intent.putExtra("html_config", htmlConfig);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        WebView mWebView = (WebView) _$_findCachedViewById(R$id.mWebView);
        Intrinsics.checkExpressionValueIsNotNull(mWebView, "mWebView");
        initWebView(mWebView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity
    public void initWebView(WebView webView) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        WebSettings settings = ((WebView) _$_findCachedViewById(R$id.mWebView)).getSettings();
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(2);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setBlockNetworkImage(false);
        settings.setGeolocationEnabled(true);
        settings.setDomStorageEnabled(true);
        ((WebView) _$_findCachedViewById(R$id.mWebView)).addJavascriptInterface(this, "jsBridge");
        ((WebView) _$_findCachedViewById(R$id.mWebView)).setWebChromeClient(getWebChromeClient());
        ((WebView) _$_findCachedViewById(R$id.mWebView)).setWebViewClient(getWebViewClient());
        if (Build.VERSION.SDK_INT >= 21) {
            ((WebView) _$_findCachedViewById(R$id.mWebView)).getSettings().setMixedContentMode(0);
        }
        if (Build.VERSION.SDK_INT >= 11) {
            ((WebView) _$_findCachedViewById(R$id.mWebView)).getSettings().setDisplayZoomControls(false);
        }
        ((WebView) _$_findCachedViewById(R$id.mWebView)).setDownloadListener(new DownloadListener() { // from class: com.one.tomato.mvp.ui.cinema.view.LfHtmlActivity$initWebView$1
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                LfHtmlActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            }
        });
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        WebView mWebView = (WebView) _$_findCachedViewById(R$id.mWebView);
        Intrinsics.checkExpressionValueIsNotNull(mWebView, "mWebView");
        loadUrl(mWebView);
    }

    @JavascriptInterface
    public final String callNative(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1274442605:
                    if (str.equals("finish")) {
                        finish();
                        break;
                    }
                    break;
                case -1263203643:
                    if (str.equals("openUrl")) {
                        AppUtil.startHtmlShowActivity(getMContext(), str2);
                        return "1";
                    }
                    break;
                case -536019135:
                    if (str.equals("checkLogin")) {
                        return "1";
                    }
                    break;
                case 1015345186:
                    if (str.equals("startVipRecharge")) {
                        VipActivity.Companion companion = VipActivity.Companion;
                        Context mContext = getMContext();
                        if (mContext != null) {
                            companion.startActivity(mContext);
                            return "1";
                        }
                        Intrinsics.throwNpe();
                        throw null;
                    }
                    break;
                case 1306583290:
                    if (str.equals("openExternalUrl")) {
                        AppUtil.startBrowseView(str2);
                        return "1";
                    }
                    break;
                case 1811096719:
                    if (str.equals("getUserInfo")) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("isPaidVip", false);
                        jSONObject.put("appKey", "fq");
                        jSONObject.put("userId", DBUtil.getMemberId());
                        jSONObject.put("token", DBUtil.getToken());
                        jSONObject.put("apptext", "开通年度VIP无限查看");
                        UserInfo userInfo = DBUtil.getUserInfo();
                        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
                        jSONObject.put("nickname", userInfo.getName());
                        StringBuilder sb = new StringBuilder();
                        DomainServer domainServer = DomainServer.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
                        sb.append(domainServer.getTtViewPicture());
                        UserInfo userInfo2 = DBUtil.getUserInfo();
                        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "DBUtil.getUserInfo()");
                        sb.append(userInfo2.getAvatar());
                        jSONObject.put("avatar", sb.toString());
                        String jSONObject2 = jSONObject.toString();
                        Intrinsics.checkExpressionValueIsNotNull(jSONObject2, "jsonObject.toString()");
                        return jSONObject2;
                    }
                    break;
                case 2064555103:
                    if (str.equals("isLogin")) {
                        return "1";
                    }
                    break;
            }
        }
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }
}
