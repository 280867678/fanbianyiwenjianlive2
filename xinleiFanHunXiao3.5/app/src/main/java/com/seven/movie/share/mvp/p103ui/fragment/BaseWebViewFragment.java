package com.seven.movie.share.mvp.p103ui.fragment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.common.use.util.EncodeUtils;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.utils.DeviceUtils;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.PayIsInstallUtils;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.lvideo.service.SelectPicCallBack;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.share.C5497R;
import com.slzhibo.library.analytics.AopConstants;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

/* renamed from: com.seven.movie.share.mvp.ui.fragment.BaseWebViewFragment */
/* loaded from: classes.dex */
public abstract class BaseWebViewFragment<P extends IPresenter> extends HLWBaseFragment<P> {
    private Animation anim;
    protected Bundle bundle;
    private boolean isLoufeng;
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
    private boolean isSuccess = true;
    private boolean isHtmlText = false;
    public boolean isShowTitleBar = true;

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    public boolean isWebViewTitle() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.isShowTitleBar = getArguments().getBoolean(ApiConstant.SHOW_TITLE_STATUSBAR, true);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.pbWebview = (ProgressBar) findViewById(C5497R.C5502id.pb_webview);
        this.webview = (PMWebview) findViewById(C5497R.C5502id.webview);
        this.rlLoading = (RelativeLayout) findViewById(C5497R.C5502id.rl_loading);
        this.mIvLoading = (ImageView) findViewById(C5497R.C5502id.iv_loading);
        this.rlError = (RelativeLayout) findViewById(C5497R.C5502id.rl_error);
        this.tvError = (TextView) findViewById(C5497R.C5502id.tv_error);
        this.tvBtnError = (TextView) findViewById(C5497R.C5502id.tv_btn_error);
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
        this.tvBtnError.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.share.mvp.ui.fragment.-$$Lambda$BaseWebViewFragment$9J7ADuVKHJJ-zNQtPOk1iBxKnEM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseWebViewFragment.this.lambda$initWebview$0$BaseWebViewFragment(view);
            }
        });
        this.webview.setWebChromeClient(new WebChromeClient() { // from class: com.seven.movie.share.mvp.ui.fragment.BaseWebViewFragment.1
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (BaseWebViewFragment.this.isWebViewTitle()) {
                    BaseWebViewFragment baseWebViewFragment = BaseWebViewFragment.this;
                    if (baseWebViewFragment.isShowTitleBar) {
                        ((HLWBaseFragment) baseWebViewFragment).mTitleBarView.updateTitle(StringUtils.emptyString(str));
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedIcon(WebView webView, Bitmap bitmap) {
                super.onReceivedIcon(webView, bitmap);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                BaseWebViewFragment.this.pbWebview.setVisibility(0);
                BaseWebViewFragment.this.pbWebview.setProgress(i);
                if (i == 100) {
                    BaseWebViewFragment.this.pbWebview.setVisibility(8);
                }
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback) {
                BaseWebViewFragment.this.setUploadPic();
            }

            public void openFileChooser(ValueCallback valueCallback, String str) {
                BaseWebViewFragment.this.setUploadPic();
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
                BaseWebViewFragment.this.setUploadPic();
            }

            @Override // android.webkit.WebChromeClient
            @RequiresApi(api = 21)
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                BaseWebViewFragment.this.mUploadCallbackAboveL = valueCallback;
                BaseWebViewFragment.this.setUploadPic();
                return true;
            }
        });
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.seven.movie.share.mvp.ui.fragment.BaseWebViewFragment.2
            @Override // android.webkit.WebViewClient
            public void doUpdateVisitedHistory(WebView webView, String str, boolean z2) {
                super.doUpdateVisitedHistory(webView, str, z2);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (Build.VERSION.SDK_INT >= 21 && StringUtils.emptyString(webView.getOriginalUrl()).equals(webResourceRequest.getUrl())) {
                    ToastUtils.showShort("加载地址：" + StringUtils.emptyString(BaseWebViewFragment.this.webUrl));
                    BaseWebViewFragment.this.isSuccess = false;
                    BaseWebViewFragment.this.showErrorView();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                if (Build.VERSION.SDK_INT < 23 && StringUtils.emptyString(webView.getOriginalUrl()).equals(str2)) {
                    ToastUtils.showShort("加载地址：" + StringUtils.emptyString(BaseWebViewFragment.this.webUrl) + " 错误信息：" + str);
                    BaseWebViewFragment.this.isSuccess = false;
                    BaseWebViewFragment.this.showErrorView();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (Build.VERSION.SDK_INT >= 21 && StringUtils.emptyString(webView.getOriginalUrl()).equals(webResourceRequest.getUrl())) {
                    ToastUtils.showShort("加载地址：" + StringUtils.emptyString(BaseWebViewFragment.this.webUrl) + " 错误信息P：" + webResourceResponse.getReasonPhrase());
                    BaseWebViewFragment.this.isSuccess = false;
                    BaseWebViewFragment.this.showErrorView();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (!BaseWebViewFragment.this.isSuccess) {
                    BaseWebViewFragment.this.showErrorView();
                } else {
                    BaseWebViewFragment.this.showData();
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (!str.endsWith(".apk")) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                BaseWebViewFragment.this.downloadByBrowser(str);
                return true;
            }
        });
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

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadByBrowser(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    public Uri buildURI(String str, Map<String, String> map) {
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return buildUpon.build();
    }

    private void loadUrl() {
        Map<String, String> map = this.parameterMap;
        if (map != null) {
            map.put(AopConstants.TIME_KEY, System.currentTimeMillis() + "");
        }
        this.webUrl = buildURI(this.webUrl, this.parameterMap).toString();
        String str = this.TAG;
        Log.i(str, "webUrl---->" + this.webUrl);
        if (DeviceUtils.hasInternet(getActivity())) {
            this.webview.loadUrl(this.webUrl);
        } else {
            ToastUtils.showShort("没有网络");
        }
    }

    public void rotateAnim() {
        this.anim = AnimationUtils.loadAnimation(getContext(), C4053R.C4054anim.dialog_rotate);
    }

    public void showLoading() {
        Animation animation;
        RelativeLayout relativeLayout = this.rlLoading;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        ImageView imageView = this.mIvLoading;
        if (imageView != null && (animation = this.anim) != null) {
            imageView.startAnimation(animation);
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

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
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
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.seven.movie.share.mvp.ui.fragment.BaseWebViewFragment.3
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                if (str2.startsWith("weixin://wap/pay?")) {
                    if (PayIsInstallUtils.isWeixinAvilible(BaseWebViewFragment.this.getActivity())) {
                        PayIsInstallUtils.weixinPay(BaseWebViewFragment.this.getActivity(), str2);
                    } else {
                        BaseWebViewFragment.this.showMessage("未安装微信客户端");
                    }
                    return true;
                } else if (!str2.startsWith("alipays://platformapi/startApp")) {
                    return super.shouldOverrideUrlLoading(webView, str2);
                } else {
                    if (PayIsInstallUtils.checkAliPayInstalled(BaseWebViewFragment.this.getActivity())) {
                        PayIsInstallUtils.aliPay(BaseWebViewFragment.this.getActivity(), str2);
                    } else {
                        BaseWebViewFragment.this.showMessage("未安装支付宝客户端");
                    }
                    return true;
                }
            }
        });
    }

    public void setUploadPic() {
        if (this.selectPicService == null) {
            this.selectPicService = (SelectPicService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SELECT_PIC_SERVICE);
        }
        PermissionUtil.launchCamera(getActivity(), new PermissionUtil.RequestPermission() { // from class: com.seven.movie.share.mvp.ui.fragment.BaseWebViewFragment.4
            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionSuccess() {
                BaseWebViewFragment.this.selectPicService.selectPic(false, true, new SelectPicCallBack() { // from class: com.seven.movie.share.mvp.ui.fragment.BaseWebViewFragment.4.1
                    @Override // com.seven.movie.commonservice.lvideo.service.SelectPicCallBack
                    public void getPicPath(String str) {
                        Uri[] uriArr = {Uri.fromFile(new File(str))};
                        if (BaseWebViewFragment.this.mUploadCallbackAboveL != null) {
                            BaseWebViewFragment.this.mUploadCallbackAboveL.onReceiveValue(uriArr);
                            BaseWebViewFragment.this.mUploadCallbackAboveL = null;
                        }
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.SelectPicCallBack
                    public void cancel() {
                        if (BaseWebViewFragment.this.mUploadCallbackAboveL != null) {
                            BaseWebViewFragment.this.mUploadCallbackAboveL.onReceiveValue(null);
                            BaseWebViewFragment.this.mUploadCallbackAboveL = null;
                        }
                    }
                });
            }

            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionFailure(List<String> list) {
                ToastUtils.showShort("请开启对应权限");
                if (BaseWebViewFragment.this.mUploadCallbackAboveL != null) {
                    BaseWebViewFragment.this.mUploadCallbackAboveL.onReceiveValue(null);
                    BaseWebViewFragment.this.mUploadCallbackAboveL = null;
                }
            }
        });
    }

    @Subscriber(tag = EventBusHub.REFRESH_LF_DATA)
    public void refreshLFData(boolean z) {
        this.webview.lfRefreshData();
    }

    public PMWebview getWebview() {
        return this.webview;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.isLoufeng) {
            EventBus.getDefault().post(5, EventBusHub.REFRESH_USERINFO);
            EventBus.getDefault().post(true, EventBusHub.REFRESH_VIP_BUY_SUCCESS);
        }
    }
}
