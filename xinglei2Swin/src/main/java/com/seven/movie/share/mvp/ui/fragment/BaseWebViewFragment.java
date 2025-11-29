package com.seven.movie.share.mvp.ui.fragment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.ValueCallback;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.util.EncodeUtils;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.utils.DeviceUtils;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.R$anim;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.share.R;
import com.slzhibo.library.analytics.AopConstants;
import java.util.Map;
import java.util.Map.Entry;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

public abstract class BaseWebViewFragment<P extends IPresenter> extends HLWBaseFragment<P> {
    private Animation anim;
    protected Bundle bundle;
    private boolean isHtmlText = false;
    private boolean isLoufeng;
    public boolean isShowTitleBar = true;
    private boolean isSuccess = true;
    ImageView mIvLoading;
    private ValueCallback<Uri[]> mUploadCallbackAboveL;
    protected Map<String, String> parameterMap;
    ProgressBar pbWebview;
    private RelativeLayout rlError;
    RelativeLayout rlLoading;
    private SelectPicService selectPicService;
    private String title;
    private TextView tvBtnError;
    private TextView tvError;
    protected String webUrl;
    PMWebview webview;

    protected boolean asActivity() {
        return true;
    }

    public boolean isWebViewTitle() {
        return false;
    }

    protected void initTitleBarView() {
        this.isShowTitleBar = getArguments().getBoolean(ApiConstant.SHOW_TITLE_STATUSBAR, true);
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.pbWebview = (ProgressBar) findViewById(R.id.pb_webview);
        this.webview = (PMWebview) findViewById(R.id.webview);
        this.rlLoading = (RelativeLayout) findViewById(R.id.rl_loading);
        this.mIvLoading = (ImageView) findViewById(R.id.iv_loading);
        this.rlError = (RelativeLayout) findViewById(R.id.rl_error);
        this.tvError = (TextView) findViewById(R.id.tv_error);
        this.tvBtnError = (TextView) findViewById(R.id.tv_btn_error);
        rotateAnim();
        initWebview();
    }

    public void initWebview() {
        initLoadingView();
        this.bundle = getArguments();
        this.webUrl = StringUtils.emptyString(this.bundle.getString(ApiConstant.WEB_URL)).trim();
        this.webUrl = EncodeUtils.urlDecode(this.webUrl);
        this.parameterMap = (Map) this.bundle.getSerializable(ApiConstant.PARAMETER_MAP);
        this.isHtmlText = this.bundle.getBoolean(ApiConstant.HTML_TEXT, false);
        this.title = this.bundle.getString("title");
        boolean z = this.bundle.getBoolean(ApiConstant.WIDE_VIEW_PORT);
        this.isLoufeng = this.bundle.getBoolean(ApiConstant.IS_LOUFENG);
        if (this.isLoufeng) {
            this.webview.initJavaScript(2);
        }
        if (!z) {
            this.webview.setWideViewPort(false);
        }
        if (!TextUtils.isEmpty(this.title) && this.isShowTitleBar) {
            this.mTitleBarView.updateTitle(this.title);
        }
        this.tvBtnError.setOnClickListener(new -$$Lambda$BaseWebViewFragment$9J7ADuVKHJJ-zNQtPOk1iBxKnEM(this));
        this.webview.setWebChromeClient(new BaseWebViewFragment$1(this));
        this.webview.setWebViewClient(new BaseWebViewFragment$2(this));
        if (this.isHtmlText) {
            loadHtmlText(this.webUrl);
        } else {
            loadWebViewUrl();
        }
    }

    public /* synthetic */ void lambda$initWebview$0$BaseWebViewFragment(View view) {
        this.isSuccess = true;
        showData();
        this.pbWebview.setVisibility(0);
        loadWebViewUrl();
    }

    private void downloadByBrowser(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    public Uri buildURI(String str, Map<String, String> map) {
        str = Uri.parse(str).buildUpon();
        if (map != null) {
            map = map.entrySet().iterator();
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                str.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return str.build();
    }

    private void loadUrl() {
        StringBuilder stringBuilder;
        Map map = this.parameterMap;
        if (map != null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append("");
            map.put(AopConstants.TIME_KEY, stringBuilder.toString());
        }
        this.webUrl = buildURI(this.webUrl, this.parameterMap).toString();
        String str = this.TAG;
        stringBuilder = new StringBuilder();
        stringBuilder.append("webUrl---->");
        stringBuilder.append(this.webUrl);
        Log.i(str, stringBuilder.toString());
        if (DeviceUtils.hasInternet(getActivity())) {
            this.webview.loadUrl(this.webUrl);
        } else {
            ToastUtils.showShort("没有网络");
        }
    }

    public void rotateAnim() {
        this.anim = AnimationUtils.loadAnimation(getContext(), R$anim.dialog_rotate);
    }

    public void showLoading() {
        RelativeLayout relativeLayout = this.rlLoading;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ImageView imageView = this.mIvLoading;
        if (imageView != null) {
            Animation animation = this.anim;
            if (animation != null) {
                imageView.startAnimation(animation);
            }
        }
    }

    public void hideLoading() {
        RelativeLayout relativeLayout = this.rlLoading;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        ImageView imageView = this.mIvLoading;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void showErrorView() {
        this.pbWebview.setVisibility(8);
        this.webview.setVisibility(8);
        this.rlError.setVisibility(0);
        this.tvError.setText("页面加载失败");
    }

    public void showData() {
        this.pbWebview.setVisibility(8);
        this.webview.setVisibility(0);
        this.rlError.setVisibility(8);
    }

    public void loadWebViewUrl() {
        if (NetworkUtils.isConnected()) {
            loadUrl();
        } else {
            showErrorView();
        }
    }

    public void loadHtmlText(String str) {
        this.webview.loadDataWithBaseURL(null, str.replace("\r\n", ""), "text/html", "UTF-8", null);
        this.webview.setWebViewClient(new BaseWebViewFragment$3(this));
    }

    public void setUploadPic() {
        if (this.selectPicService == null) {
            this.selectPicService = (SelectPicService) ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SELECT_PIC_SERVICE);
        }
        PermissionUtil.launchCamera(getActivity(), new BaseWebViewFragment$4(this));
    }

    @Subscriber(tag = "refresh_lf_data")
    public void refreshLFData(boolean z) {
        this.webview.lfRefreshData();
    }

    public PMWebview getWebview() {
        return this.webview;
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (this.isLoufeng) {
            EventBus.getDefault().post(Integer.valueOf(5), EventBusHub.REFRESH_USERINFO);
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_VIP_BUY_SUCCESS);
        }
    }
}
