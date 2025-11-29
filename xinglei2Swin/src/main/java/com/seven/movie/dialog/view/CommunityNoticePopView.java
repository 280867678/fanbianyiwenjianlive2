package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebSettings.PluginState;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundTextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonservice.cache.bean.NoticeButtonInfo;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.dialog.R;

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

    protected int getImplLayoutId() {
        return R.layout.m_community_notice_pop;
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

    protected void init() {
        super.init();
        this.mClose = (ImageView) findViewById(R.id.iv_close);
        this.webview = (PMWebview) findViewById(R.id.wv_notice);
        this.vNoticeNoButton = findViewById(R.id.v_notice_no_button);
        this.llNoticeHasButton = (LinearLayout) findViewById(R.id.ll_notice_has_button);
        this.rtvBtnNoticeOne = (RoundTextView) findViewById(R.id.rtv_notice_btn_one);
        this.vNoticeDivide = findViewById(R.id.v_notice_divide);
        this.rtvBtnNoticeTwo = (RoundTextView) findViewById(R.id.rtv_notice_btn_two);
        initWebview();
        checkNoticeButton();
        if (!TextUtils.isEmpty(this.url)) {
            this.webview.loadUrl(this.url);
        }
        this.mClose.setOnClickListener(new -$$Lambda$CommunityNoticePopView$Xk3M5dswfDg0xYP6uSkTfujCh_I(this));
    }

    public /* synthetic */ void lambda$init$0$CommunityNoticePopView(View view) {
        dismiss();
        view = this.listener;
        if (view != null) {
            view.onClick();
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
        roundTextView.setOnClickListener(new CommunityNoticePopView$1(this));
    }

    private void showNoticeHasOneButton(NoticeButtonInfo noticeButtonInfo) {
        if (noticeButtonInfo == null) {
            showNoticeNoButton();
            return;
        }
        CharSequence title = noticeButtonInfo.getTitle();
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
        CharSequence title = noticeButtonInfo.getTitle();
        CharSequence title2 = noticeButtonInfo2.getTitle();
        if (StringUtils.isEmpty(title) && StringUtils.isEmpty(title2)) {
            showNoticeNoButton();
            return;
        }
        if (!StringUtils.isEmpty(title)) {
            if (!StringUtils.isEmpty(title2)) {
                this.vNoticeNoButton.setVisibility(8);
                this.llNoticeHasButton.setVisibility(0);
                this.vNoticeDivide.setVisibility(0);
                this.rtvBtnNoticeOne.setVisibility(0);
                this.rtvBtnNoticeTwo.setVisibility(0);
                this.rtvBtnNoticeOne.setText(title);
                this.rtvBtnNoticeTwo.setText(title2);
                setBtnOnClick(this.rtvBtnNoticeOne, noticeButtonInfo);
                setBtnOnClick(this.rtvBtnNoticeTwo, noticeButtonInfo2);
                return;
            }
        }
        if (StringUtils.isNotEmpty(title)) {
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
        settings.setPluginState(PluginState.ON);
        settings.setCacheMode(1);
        this.webview.setLayerType(1, null);
        this.webview.setScrollBarStyle(0);
        this.webview.setVerticalScrollBarEnabled(true);
        this.webview.setHorizontalScrollBarEnabled(false);
        this.webview.setWebViewClient(new CommunityNoticePopView$2(this));
    }
}
