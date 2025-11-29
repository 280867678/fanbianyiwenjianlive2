package com.tomatolive.library.p400ui.view.dialog;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0213ak;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3616af;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.ActivityListEntity;
import com.tomatolive.library.model.p399db.ActivityBagDBEntity;
import com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment;
import com.tomatolive.library.p400ui.view.widget.Html5WebView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.DBUtils;
import com.tomatolive.library.utils.GsonUtils;
import com.tomatolive.library.utils.LogManager;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.nanohttpd.protocols.http.C21421b;

/* renamed from: com.tomatolive.library.ui.view.dialog.GiftBagWebViewDialog */
/* loaded from: classes5.dex */
public class GiftBagWebViewDialog extends BaseDialogFragment {
    private ActivityListEntity activityEntity;
    private LinearLayout llFailContentView;
    private View llFailLoadingBg;
    private Html5WebView mWebView;
    private TextView tvLoadingView;
    private final String JsMsgHandlerName = "messageHandlers";
    private final String JsMsgAc = "action";
    private final String JsMsgParams = "params";
    private final String JsMsgReady = "ready";
    private final String JsMsgCommon = "common";
    private final String JsMsgOpenPage = "openPage";
    private final String JsMsgHide = "hide";
    private final String JsMsgClose = "close";
    private final String JsMsgActivityId = "bagId";
    private final String JsMsgUrl = "url";
    private final String JsMsgClick = "click";
    private final int CONTENT_TYPE_LOADING = 1;
    private final int CONTENT_TYPE_CONTENT = 2;
    private final int CONTENT_TYPE_FAIL = 3;
    private volatile boolean isLoadError = false;
    private String mUrl = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$null$0(String str) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$null$2(String str) {
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 1.0d;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 1.0d;
    }

    public static GiftBagWebViewDialog newInstance(ActivityListEntity activityListEntity) {
        Bundle bundle = new Bundle();
        GiftBagWebViewDialog giftBagWebViewDialog = new GiftBagWebViewDialog();
        bundle.putSerializable(ConstantUtils.RESULT_ITEM, activityListEntity);
        giftBagWebViewDialog.setArguments(bundle);
        return giftBagWebViewDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.activityEntity = (ActivityListEntity) bundle.getSerializable(ConstantUtils.RESULT_ITEM);
        ActivityListEntity activityListEntity = this.activityEntity;
        this.mUrl = activityListEntity != null ? activityListEntity.urlLink : "";
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    protected int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_bottom_webview_gift_bag;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    protected void initView(View view) {
        this.mWebView = (Html5WebView) view.findViewById(C14375R.C14378id.web_view);
        this.llFailContentView = (LinearLayout) view.findViewById(C14375R.C14378id.ll_fail_content_view);
        this.tvLoadingView = (TextView) view.findViewById(C14375R.C14378id.tv_loading_view);
        this.llFailLoadingBg = view.findViewById(C14375R.C14378id.ll_fail_loading_bg);
        initContentView(1);
        initWebView();
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        this.mWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tomatolive.library.ui.view.dialog.GiftBagWebViewDialog.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if ((action != 0 && action != 1) || view2.hasFocus()) {
                    return false;
                }
                view2.requestFocus();
                return false;
            }
        });
        view.findViewById(C14375R.C14378id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.GiftBagWebViewDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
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
            this.mUrl += "?" + AopConstants.TIME_KEY + "=" + System.currentTimeMillis();
            this.mWebView.loadUrl(this.mUrl);
            LogManager.m25258i("mUrl>>>" + this.mUrl);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.clearHistory();
            this.mWebView.destroy();
            this.mWebView = null;
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initContentView(int i) {
        int i2 = 0;
        this.tvLoadingView.setVisibility(i == 1 ? 0 : 4);
        this.llFailContentView.setVisibility(i == 3 ? 0 : 4);
        this.llFailLoadingBg.setVisibility(i == 2 ? 4 : 0);
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            if (i != 2) {
                i2 = 4;
            }
            html5WebView.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tomatolive.library.ui.view.dialog.GiftBagWebViewDialog$Html5WebViewClient */
    /* loaded from: classes5.dex */
    public class Html5WebViewClient extends Html5WebView.BaseWebViewClient {
        private Html5WebViewClient() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // com.tomatolive.library.p400ui.view.widget.Html5WebView.BaseWebViewClient, com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith("http") && !str.startsWith("https")) {
                return true;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                return false;
            }
            webView.loadUrl(str);
            return true;
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            LogManager.m25258i("onReceivedError>>errorCode");
            if (Build.VERSION.SDK_INT < 23) {
                GiftBagWebViewDialog.this.loadErrorView();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            LogManager.m25258i("onReceivedError>>");
            if (webResourceRequest.isForMainFrame()) {
                GiftBagWebViewDialog.this.loadErrorView();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            LogManager.m25258i("onReceivedHttpError" + webResourceResponse.getStatusCode());
            if (webResourceRequest.isForMainFrame()) {
                GiftBagWebViewDialog.this.loadErrorView();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            LogManager.m25258i("onPageFinished");
            if (GiftBagWebViewDialog.this.isLoadError) {
                GiftBagWebViewDialog.this.loadErrorView();
                return;
            }
            GiftBagWebViewDialog.this.isLoadError = false;
            GiftBagWebViewDialog.this.initContentView(2);
        }
    }

    @AbstractC0213ak(m72228b = 19)
    @JavascriptInterface
    public void receiveMessageFromJS(String str) {
        LogManager.m25258i("receiveMessageFromJS >>>" + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("action");
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            char c = 65535;
            switch (string.hashCode()) {
                case -1354814997:
                    if (string.equals("common")) {
                        c = 1;
                        break;
                    }
                    break;
                case -504772615:
                    if (string.equals("openPage")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3202370:
                    if (string.equals("hide")) {
                        c = 3;
                        break;
                    }
                    break;
                case 94750088:
                    if (string.equals("click")) {
                        c = 5;
                        break;
                    }
                    break;
                case 94756344:
                    if (string.equals("close")) {
                        c = 2;
                        break;
                    }
                    break;
                case 108386723:
                    if (string.equals("ready")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                sendReadyJS();
            } else if (c != 1) {
                if (c == 2) {
                    dismiss();
                } else if (c == 3) {
                    DBUtils.updateActivityOfTodayRemindStatus(this.activityEntity, "1");
                } else if (c == 4) {
                    AppUtils.onSysWebView(this.mContext, jSONObject2.getString("url"));
                } else if (c == 5) {
                    TomatoLiveSDK.getSingleton().clickBannerReport(this.mContext, jSONObject2.getString("bagId"));
                }
            } else if (AppUtils.isConsumptionPermissionUser(this.mContext)) {
                sendBuyRequest(jSONObject2.getString("bagId"));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @AbstractC0213ak(m72228b = 19)
    public void sendReadyJS() {
        this.mWebView.post(new Runnable() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GiftBagWebViewDialog$J_zpn-QAZ5qw5CGkLxTIfJbTqOQ
            @Override // java.lang.Runnable
            public final void run() {
                GiftBagWebViewDialog.this.lambda$sendReadyJS$1$GiftBagWebViewDialog();
            }
        });
    }

    public /* synthetic */ void lambda$sendReadyJS$1$GiftBagWebViewDialog() {
        String readJson = getReadJson();
        if (!TextUtils.isEmpty(readJson)) {
            String str = "javascript:" + C21421b.f66197a + "(" + readJson + ")";
            C3616af.m59414c(str);
            Html5WebView html5WebView = this.mWebView;
            if (html5WebView != null) {
                html5WebView.evaluateJavascript(str, $$Lambda$GiftBagWebViewDialog$dhVnYGwyZTMUoD6nBxrILF_2M08.INSTANCE);
            }
        }
    }

    @AbstractC0213ak(m72228b = 19)
    public void sendBuyJS(final String str, final String str2) {
        this.mWebView.post(new Runnable() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GiftBagWebViewDialog$Al-UEm-VlSt5r9jBajED0P4dTNY
            @Override // java.lang.Runnable
            public final void run() {
                GiftBagWebViewDialog.this.lambda$sendBuyJS$3$GiftBagWebViewDialog(str, str2);
            }
        });
    }

    public /* synthetic */ void lambda$sendBuyJS$3$GiftBagWebViewDialog(String str, String str2) {
        String str3 = "javascript:" + C21421b.f66197a + "(" + getBuyJson(str, str2) + ")";
        C3616af.m59414c(str3);
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.evaluateJavascript(str3, $$Lambda$GiftBagWebViewDialog$5MB5Zc1kkS0nk3zEqtRqlrdZrdY.INSTANCE);
        }
    }

    private void sendBuyRequest(final String str) {
        ApiRetrofit.getInstance().getApiService().getGiftBagService(new RequestParams().getBagIdParams(str)).m15073u(new ServerResultFunction<ActivityListEntity>() { // from class: com.tomatolive.library.ui.view.dialog.GiftBagWebViewDialog.4
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<ActivityListEntity>() { // from class: com.tomatolive.library.ui.view.dialog.GiftBagWebViewDialog.3
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
                GiftBagWebViewDialog.this.showLoadingDialog(true, false);
            }

            @AbstractC0213ak(m72228b = 19)
            public void accept(ActivityListEntity activityListEntity) {
                GiftBagWebViewDialog.this.dismissLoadingDialog();
                if (activityListEntity != null) {
                    GiftBagWebViewDialog.this.sendBuyJS(str, activityListEntity.repetition);
                    DBUtils.saveActivityBagItemInfo(GiftBagWebViewDialog.this.activityEntity, str, activityListEntity.repetition);
                    GiftBagWebViewDialog.this.showToast(C14375R.string.fq_buy_success_tips);
                    GiftBagWebViewDialog.this.dismiss();
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                GiftBagWebViewDialog.this.dismissLoadingDialog();
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str2) {
                super.onError(i, str2);
                GiftBagWebViewDialog.this.dismissLoadingDialog();
                if (i == 102001) {
                    AppUtils.onRechargeListener(GiftBagWebViewDialog.this.mContext);
                }
            }
        });
    }

    private String getBuyJson(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", "common");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bagId", Integer.valueOf(NumberUtils.string2int(str)));
        hashMap2.put("repetition", Integer.valueOf(NumberUtils.string2int(str2)));
        hashMap.put("data", hashMap2);
        return GsonUtils.toJson(hashMap);
    }

    private String getReadJson() {
        if (this.activityEntity == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("type", "ready");
        ArrayList arrayList = new ArrayList();
        List<ActivityBagDBEntity> activityBagList = DBUtils.getActivityBagList(this.activityEntity.f48978id);
        if (activityBagList != null && !activityBagList.isEmpty()) {
            for (ActivityBagDBEntity activityBagDBEntity : activityBagList) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("bagId", Integer.valueOf(NumberUtils.string2int(activityBagDBEntity.bagId)));
                hashMap2.put("repetition", Integer.valueOf(NumberUtils.string2int(activityBagDBEntity.buyStatus)));
                arrayList.add(hashMap2);
            }
        }
        hashMap.put("data", arrayList);
        return GsonUtils.toJson(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadErrorView() {
        this.isLoadError = true;
        initContentView(3);
    }
}
