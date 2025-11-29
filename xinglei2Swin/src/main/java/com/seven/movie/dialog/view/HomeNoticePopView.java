package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebSettings.PluginState;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.common.use.util.ArrayUtils;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundTextView;
import com.google.gson.reflect.TypeToken;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonservice.cache.bean.NoticeButtonInfo;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.dialog.R;
import java.util.List;

public class HomeNoticePopView extends CenterPopupView {
    private String buttonConfig;
    private String htmlText;
    private boolean isOutLink;
    private boolean isParamsSwitch;
    private NormalListener listener;
    private LinearLayout llNoticeHasButton;
    private ImageView mClose;
    private Context mContext;
    private RoundTextView rtvBtnNoticeOne;
    private RoundTextView rtvBtnNoticeTwo;
    private View vNoticeDivide;
    private View vNoticeNoButton;
    private PMWebview webview;

    public HomeNoticePopView(@NonNull Context context) {
        super(context);
        this.mContext = context;
    }

    protected int getImplLayoutId() {
        return R.layout.m_home_notice_pop;
    }

    public HomeNoticePopView setUrl(String str) {
        this.htmlText = str;
        return this;
    }

    public HomeNoticePopView setIsOutLink(boolean z) {
        this.isOutLink = z;
        return this;
    }

    public HomeNoticePopView setButtonConfig(String str) {
        this.buttonConfig = str;
        return this;
    }

    public HomeNoticePopView setOnClickListener(NormalListener normalListener) {
        this.listener = normalListener;
        return this;
    }

    public HomeNoticePopView isParamsSwitch(boolean z) {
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
        if (!TextUtils.isEmpty(this.htmlText)) {
            loadHtmlText(this.htmlText);
        }
        this.mClose.setOnClickListener(new -$$Lambda$HomeNoticePopView$OHUWJ-LXijkP-hiA_jG4WEot3zo(this));
    }

    public /* synthetic */ void lambda$init$0$HomeNoticePopView(View view) {
        dismiss();
        view = this.listener;
        if (view != null) {
            view.onClick();
        }
    }

    private void checkNoticeButton() {
        if (StringUtils.isEmpty(this.buttonConfig)) {
            showNoticeNoButton();
            return;
        }
        List list = null;
        try {
            list = (List) GsonUtils.fromJson(this.buttonConfig, new TypeToken<List<NoticeButtonInfo>>() {
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (ArrayUtils.isEmpty(list)) {
            showNoticeNoButton();
            return;
        }
        if (list.size() == 1) {
            showNoticeHasOneButton((NoticeButtonInfo) list.get(0));
        } else if (list.size() == 2) {
            showNoticeHasTwoButton((NoticeButtonInfo) list.get(0), (NoticeButtonInfo) list.get(1));
        }
    }

    private void showNoticeNoButton() {
        this.vNoticeNoButton.setVisibility(0);
        this.llNoticeHasButton.setVisibility(8);
    }

    private void setBtnOnClick(RoundTextView roundTextView, NoticeButtonInfo noticeButtonInfo) {
        roundTextView.setOnClickListener(new HomeNoticePopView$2(this, noticeButtonInfo));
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
        settings.setUseWideViewPort(false);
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
        this.webview.setWebViewClient(new HomeNoticePopView$3(this));
    }

    public void loadHtmlText(String str) {
        str = StringUtils.emptyString(str);
        if (!str.startsWith("http")) {
            if (!str.startsWith("https")) {
                this.webview.loadDataWithBaseURL(null, str.replace("\r\n", ""), "text/html", "UTF-8", null);
                return;
            }
        }
        this.webview.loadUrl(str);
    }
}
