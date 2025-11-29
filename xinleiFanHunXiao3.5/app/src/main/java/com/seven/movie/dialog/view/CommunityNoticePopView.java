package com.seven.movie.dialog.view;

import android.content.Context;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundTextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.bean.NoticeButtonInfo;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class CommunityNoticePopView extends CenterPopupView {
    private String buttonConfig;
    private boolean isOutLink;
    private boolean isParamsSwitch;
    private NormalListener listener;
    private LinearLayout llNoticeHasButton;
    private ImageView mClose;
    private Context mContext;
    private RoundTextView rtvBtnNoticeOne;
    private RoundTextView rtvBtnNoticeTwo;
    private String url;
    private View vNoticeDivide;
    private View vNoticeNoButton;
    private PMWebview webview;

    public CommunityNoticePopView(@NonNull Context context) {
        super(context);
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_community_notice_pop;
    }

    public CommunityNoticePopView setUrl(String str) {
        this.url = str;
        return this;
    }

    public CommunityNoticePopView setIsOutLink(boolean z) {
        this.isOutLink = z;
        return this;
    }

    public CommunityNoticePopView setButtonConfig(String str) {
        this.buttonConfig = str;
        return this;
    }

    public CommunityNoticePopView setOnClickListener(NormalListener normalListener) {
        this.listener = normalListener;
        return this;
    }

    public CommunityNoticePopView isParamsSwitch(boolean z) {
        this.isParamsSwitch = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.mClose = (ImageView) findViewById(C4417R.C4422id.iv_close);
        this.webview = (PMWebview) findViewById(C4417R.C4422id.wv_notice);
        this.vNoticeNoButton = findViewById(C4417R.C4422id.v_notice_no_button);
        this.llNoticeHasButton = (LinearLayout) findViewById(C4417R.C4422id.ll_notice_has_button);
        this.rtvBtnNoticeOne = (RoundTextView) findViewById(C4417R.C4422id.rtv_notice_btn_one);
        this.vNoticeDivide = findViewById(C4417R.C4422id.v_notice_divide);
        this.rtvBtnNoticeTwo = (RoundTextView) findViewById(C4417R.C4422id.rtv_notice_btn_two);
        initWebview();
        checkNoticeButton();
        if (!TextUtils.isEmpty(this.url)) {
            this.webview.loadUrl(this.url);
        }
        this.mClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.-$$Lambda$CommunityNoticePopView$Xk3M5dswfDg0xYP6uSkTfujCh_I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommunityNoticePopView.this.lambda$init$0$CommunityNoticePopView(view);
            }
        });
    }

    public /* synthetic */ void lambda$init$0$CommunityNoticePopView(View view) {
        dismiss();
        NormalListener normalListener = this.listener;
        if (normalListener != null) {
            normalListener.onClick();
        }
    }

    private void checkNoticeButton() {
        NoticeButtonInfo noticeButtonInfo = new NoticeButtonInfo();
        noticeButtonInfo.setTitle("关闭");
        showNoticeHasOneButton(noticeButtonInfo);
    }

    private void showNoticeNoButton() {
        this.vNoticeNoButton.setVisibility(0);
        this.llNoticeHasButton.setVisibility(8);
    }

    private void setBtnOnClick(RoundTextView roundTextView, NoticeButtonInfo noticeButtonInfo) {
        roundTextView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.CommunityNoticePopView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CommunityNoticePopView.this.dismiss();
            }
        });
    }

    private void showNoticeHasOneButton(NoticeButtonInfo noticeButtonInfo) {
        if (noticeButtonInfo == null) {
            showNoticeNoButton();
            return;
        }
        String title = noticeButtonInfo.getTitle();
        if (StringUtils.isEmpty(title)) {
            showNoticeNoButton();
            return;
        }
        this.vNoticeNoButton.setVisibility(8);
        this.llNoticeHasButton.setVisibility(0);
        this.vNoticeDivide.setVisibility(8);
        this.rtvBtnNoticeTwo.setVisibility(8);
        this.rtvBtnNoticeOne.setVisibility(0);
        this.rtvBtnNoticeOne.setText(title);
        setBtnOnClick(this.rtvBtnNoticeOne, noticeButtonInfo);
    }

    private void showNoticeHasTwoButton(NoticeButtonInfo noticeButtonInfo, NoticeButtonInfo noticeButtonInfo2) {
        if (noticeButtonInfo == null && noticeButtonInfo2 == null) {
            showNoticeNoButton();
            return;
        }
        String title = noticeButtonInfo.getTitle();
        String title2 = noticeButtonInfo2.getTitle();
        if (StringUtils.isEmpty(title) && StringUtils.isEmpty(title2)) {
            showNoticeNoButton();
        } else if (!StringUtils.isEmpty(title) && !StringUtils.isEmpty(title2)) {
            this.vNoticeNoButton.setVisibility(8);
            this.llNoticeHasButton.setVisibility(0);
            this.vNoticeDivide.setVisibility(0);
            this.rtvBtnNoticeOne.setVisibility(0);
            this.rtvBtnNoticeTwo.setVisibility(0);
            this.rtvBtnNoticeOne.setText(title);
            this.rtvBtnNoticeTwo.setText(title2);
            setBtnOnClick(this.rtvBtnNoticeOne, noticeButtonInfo);
            setBtnOnClick(this.rtvBtnNoticeTwo, noticeButtonInfo2);
        } else if (StringUtils.isNotEmpty(title)) {
            showNoticeHasOneButton(noticeButtonInfo);
        } else {
            showNoticeHasOneButton(noticeButtonInfo2);
        }
    }

    public void initWebview() {
        WebSettings settings = this.webview.getSettings();
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(false);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setCacheMode(1);
        this.webview.setLayerType(1, null);
        this.webview.setScrollBarStyle(0);
        this.webview.setVerticalScrollBarEnabled(true);
        this.webview.setHorizontalScrollBarEnabled(false);
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.seven.movie.dialog.view.CommunityNoticePopView.2
            @Override // android.webkit.WebViewClient
            public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
                super.doUpdateVisitedHistory(webView, str, z);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (!str.startsWith("http") && !str.startsWith("https")) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                if (!CommunityNoticePopView.this.isOutLink) {
                    Bundle bundle = new Bundle();
                    bundle.putString(ApiConstant.WEB_URL, str);
                    if (CommunityNoticePopView.this.isParamsSwitch) {
                        bundle.putSerializable(ApiConstant.PARAMETER_MAP, HLWurlUtils.getParameterMap());
                    }
                    Utils.navigation(CommunityNoticePopView.this.mContext, RouterHub.SHARE_NORMAL_ACTIVITY_WEB, bundle);
                } else if (CommunityNoticePopView.this.isParamsSwitch) {
                    WebViewUtils.startWebViewActivity(CommunityNoticePopView.this.getContext(), StringUtils.emptyString(str), "链接地址错误");
                } else {
                    WebViewUtils.startNoParamsWebViewActivity(CommunityNoticePopView.this.getContext(), StringUtils.emptyString(str), "链接地址错误");
                }
                CommunityNoticePopView.this.dismiss();
                if (CommunityNoticePopView.this.listener == null) {
                    return true;
                }
                CommunityNoticePopView.this.listener.onClick();
                return true;
            }
        });
    }
}
