package com.slzhibo.library.ui.view.dialog;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.webkit.JavascriptInterface;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.LogUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.db.ActivityBagDBEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.Html5WebView.BaseWebViewClient;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class GiftBagWebViewDialog extends BaseDialogFragment {
    private final int CONTENT_TYPE_CONTENT = 2;
    private final int CONTENT_TYPE_FAIL = 3;
    private final int CONTENT_TYPE_LOADING = 1;
    private final String JsMsgAc = "action";
    private final String JsMsgActivityId = "bagId";
    private final String JsMsgClick = "click";
    private final String JsMsgClose = "close";
    private final String JsMsgCommon = "common";
    private final String JsMsgHandlerName = "messageHandlers";
    private final String JsMsgHide = "hide";
    private final String JsMsgOpenPage = "openPage";
    private final String JsMsgParams = "params";
    private final String JsMsgReady = "ready";
    private final String JsMsgType = "type";
    private final String JsMsgUrl = "url";
    private ActivityListEntity activityEntity;
    private volatile boolean isLoadError = false;
    private View llFailContentView;
    private View llFailLoadingBg;
    private View loadingView;
    private String mUrl = "";
    private Html5WebView mWebView;

    private class Html5WebViewClient extends BaseWebViewClient {
        private Html5WebViewClient() {
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith("http") && !str.startsWith("https")) {
                return true;
            }
            if (VERSION.SDK_INT >= 26) {
                return null;
            }
            webView.loadUrl(str);
            return true;
        }

        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (VERSION.SDK_INT < 23) {
                GiftBagWebViewDialog.this.loadErrorView();
            }
        }

        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame() != null) {
                GiftBagWebViewDialog.this.loadErrorView();
            }
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame() != null) {
                GiftBagWebViewDialog.this.loadErrorView();
            }
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (GiftBagWebViewDialog.this.isLoadError != null) {
                GiftBagWebViewDialog.this.loadErrorView();
                return;
            }
            GiftBagWebViewDialog.this.isLoadError = null;
            GiftBagWebViewDialog.this.initContentView(2);
        }
    }

    static /* synthetic */ void lambda$null$0(String str) {
    }

    static /* synthetic */ void lambda$null$2(String str) {
    }

    public float getDimAmount() {
        return 0.0f;
    }

    public double getHeightScale() {
        return 1.0d;
    }

    public double getWidthScale() {
        return 1.0d;
    }

    public static GiftBagWebViewDialog newInstance(ActivityListEntity activityListEntity) {
        Bundle bundle = new Bundle();
        Fragment giftBagWebViewDialog = new GiftBagWebViewDialog();
        bundle.putSerializable(ConstantUtils.RESULT_ITEM, activityListEntity);
        giftBagWebViewDialog.setArguments(bundle);
        return giftBagWebViewDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.activityEntity = (ActivityListEntity) bundle.getSerializable(ConstantUtils.RESULT_ITEM);
        bundle = this.activityEntity;
        this.mUrl = bundle != null ? bundle.urlLink : "";
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_bottom_webview_gift_bag;
    }

    protected void initView(View view) {
        this.mWebView = (Html5WebView) view.findViewById(R.id.web_view);
        this.llFailContentView = view.findViewById(R.id.ll_fail_content_view);
        this.loadingView = view.findViewById(R.id.tv_loading_view);
        this.llFailLoadingBg = view.findViewById(R.id.ll_fail_loading_bg);
        initContentView(1);
        initWebView();
    }

    public void initListener(View view) {
        this.mWebView.setOnTouchListener(new OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                motionEvent = motionEvent.getAction();
                if (motionEvent == null || motionEvent == 1) {
                    if (view.hasFocus() == null) {
                        view.requestFocus();
                    }
                }
                return null;
            }
        });
        view.findViewById(R.id.iv_close).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                GiftBagWebViewDialog.this.dismiss();
            }
        });
    }

    private void initWebView() {
        this.mWebView.setBackgroundColor(0);
        this.mWebView.getSettings().setSupportZoom(false);
        this.mWebView.getSettings().setBuiltInZoomControls(false);
        this.mWebView.setWebViewClient(new Html5WebViewClient());
        this.mWebView.addJavascriptInterface(this, "messageHandlers");
        if (!TextUtils.isEmpty(this.mUrl)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.mUrl);
            stringBuilder.append("?");
            stringBuilder.append(AopConstants.TIME_KEY);
            stringBuilder.append("=");
            stringBuilder.append(System.currentTimeMillis());
            this.mUrl = stringBuilder.toString();
            this.mWebView.loadUrl(this.mUrl);
        }
    }

    public void onDestroy() {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.clearHistory();
            this.mWebView.destroy();
            this.mWebView = null;
        }
        super.onDestroy();
    }

    private void initContentView(int i) {
        int i2 = 0;
        this.loadingView.setVisibility(i == 1 ? 0 : 4);
        this.llFailContentView.setVisibility(i == 3 ? 0 : 4);
        this.llFailLoadingBg.setVisibility(i == 2 ? 4 : 0);
        WebView webView = this.mWebView;
        if (webView != null) {
            if (i != 2) {
                i2 = 4;
            }
            webView.setVisibility(i2);
        }
    }

    @JavascriptInterface
    @RequiresApi(api = 19)
    public void receiveMessageFromJS(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            str = jSONObject.getString("action");
            jSONObject = jSONObject.getJSONObject("params");
            int i = -1;
            switch (str.hashCode()) {
                case -1354814997:
                    if (str.equals("common") != null) {
                        i = 1;
                        break;
                    }
                    break;
                case -504772615:
                    if (str.equals("openPage") != null) {
                        i = 4;
                        break;
                    }
                    break;
                case 3202370:
                    if (str.equals("hide") != null) {
                        i = 3;
                        break;
                    }
                    break;
                case 94750088:
                    if (str.equals("click") != null) {
                        i = 5;
                        break;
                    }
                    break;
                case 94756344:
                    if (str.equals("close") != null) {
                        i = 2;
                        break;
                    }
                    break;
                case 108386723:
                    if (str.equals("ready") != null) {
                        i = 0;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (i != 0) {
                str = "bagId";
                if (i != 1) {
                    if (i == 2) {
                        dismiss();
                    } else if (i == 3) {
                        DBUtils.updateActivityOfTodayRemindStatus(this.activityEntity, "1");
                    } else if (i == 4) {
                        AppUtils.onSysWebView(this.mContext, jSONObject.getString("url"));
                    } else if (i == 5) {
                        SLLiveSDK.getSingleton().clickBannerReport(this.mContext, jSONObject.getString(str));
                    }
                } else if (AppUtils.isConsumptionPermissionUser(this.mContext)) {
                    sendBuyRequest(jSONObject.getString(str));
                }
            } else if (TextUtils.isEmpty(jSONObject.getString("type")) != null) {
                sendReadyJS(getReadJson());
            } else {
                sendReadyJS(AppUtils.getH5ReadConfigInfoJson());
            }
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    @RequiresApi(api = 19)
    public void sendReadyJS(String str) {
        this.mWebView.post(new -$$Lambda$GiftBagWebViewDialog$D9etf1iSpzEXHLpcGXpEz0a4R4s(this, str));
    }

    public /* synthetic */ void lambda$sendReadyJS$1$GiftBagWebViewDialog(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("javascript:");
            stringBuilder.append("postData");
            stringBuilder.append("(");
            stringBuilder.append(str);
            stringBuilder.append(")");
            LogUtils.i(new Object[]{stringBuilder.toString()});
            WebView webView = this.mWebView;
            if (webView != null) {
                webView.evaluateJavascript(str, -$$Lambda$GiftBagWebViewDialog$e_fwGSWG1XnHFJwh-DJvQyXj678.INSTANCE);
            }
        }
    }

    @RequiresApi(api = 19)
    public void sendBuyJS(String str, String str2) {
        this.mWebView.post(new -$$Lambda$GiftBagWebViewDialog$ZPXXhKYT_7KiX0fgHjlvg2T0Vig(this, str, str2));
    }

    public /* synthetic */ void lambda$sendBuyJS$3$GiftBagWebViewDialog(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("javascript:");
        stringBuilder.append("postData");
        stringBuilder.append("(");
        stringBuilder.append(getBuyJson(str, str2));
        stringBuilder.append(")");
        LogUtils.i(new Object[]{stringBuilder.toString()});
        str2 = this.mWebView;
        if (str2 != null) {
            str2.evaluateJavascript(str, -$$Lambda$GiftBagWebViewDialog$i5_PZGlzxuNwxYjMDhfDHIUc5LM.INSTANCE);
        }
    }

    private void sendBuyRequest(final String str) {
        ApiRetrofit.getInstance().getApiService().getGiftBagService(new RequestParams().getBagIdParams(str)).map(new ServerResultFunction<ActivityListEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<ActivityListEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                GiftBagWebViewDialog.this.showLoadingDialog(true, false);
            }

            @RequiresApi(api = 19)
            public void accept(ActivityListEntity activityListEntity) {
                GiftBagWebViewDialog.this.dismissLoadingDialog();
                if (activityListEntity != null) {
                    GiftBagWebViewDialog.this.sendBuyJS(str, activityListEntity.repetition);
                    DBUtils.saveActivityBagItemInfo(GiftBagWebViewDialog.this.activityEntity, str, activityListEntity.repetition);
                    GiftBagWebViewDialog.this.showToast(R.string.fq_buy_success_tips);
                    GiftBagWebViewDialog.this.dismiss();
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                GiftBagWebViewDialog.this.dismissLoadingDialog();
            }

            public void onError(int i, String str) {
                super.onError(i, str);
                GiftBagWebViewDialog.this.dismissLoadingDialog();
                if (i == ConstantUtils.USER_BALANCE_NOT_ENOUGH_ERROR_CODE) {
                    AppUtils.onRechargeListener(GiftBagWebViewDialog.this.mContext);
                }
            }
        });
    }

    private String getBuyJson(String str, String str2) {
        Map hashMap = new HashMap();
        hashMap.put("type", "common");
        Map hashMap2 = new HashMap();
        hashMap2.put("bagId", Integer.valueOf(NumberUtils.string2int(str)));
        hashMap2.put("repetition", Integer.valueOf(NumberUtils.string2int(str2)));
        hashMap.put("data", hashMap2);
        return GsonUtils.toJson(hashMap);
    }

    private String getReadJson() {
        if (this.activityEntity == null) {
            return null;
        }
        Map hashMap = new HashMap();
        hashMap.put("type", "ready");
        List arrayList = new ArrayList();
        List<ActivityBagDBEntity> activityBagList = DBUtils.getActivityBagList(this.activityEntity.id);
        if (!(activityBagList == null || activityBagList.isEmpty())) {
            for (ActivityBagDBEntity activityBagDBEntity : activityBagList) {
                Map hashMap2 = new HashMap();
                hashMap2.put("bagId", Integer.valueOf(NumberUtils.string2int(activityBagDBEntity.bagId)));
                hashMap2.put("repetition", Integer.valueOf(NumberUtils.string2int(activityBagDBEntity.buyStatus)));
                arrayList.add(hashMap2);
            }
        }
        hashMap.put("data", arrayList);
        return GsonUtils.toJson(hashMap);
    }

    private void loadErrorView() {
        this.isLoadError = true;
        initContentView(3);
    }
}
