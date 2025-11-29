package com.slzhibo.library.p018ui.view.dialog;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.p017db.ActivityBagDBEntity;
import com.slzhibo.library.p018ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p067e.p099b.p100a.p102b.LogUtils;
import p067e.p304t.p305a.p316h.p328f.p331b.C5579b0;
import p067e.p304t.p305a.p316h.p328f.p331b.C5589c0;
import p067e.p304t.p305a.p432i.DBUtils;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog */
/* loaded from: classes2.dex */
public class GiftBagWebViewDialog extends BaseDialogFragment {

    /* renamed from: b */
    public Html5WebView f6728b;

    /* renamed from: c */
    public View f6729c;

    /* renamed from: d */
    public View f6730d;

    /* renamed from: e */
    public View f6731e;

    /* renamed from: f */
    public volatile boolean f6732f = false;

    /* renamed from: g */
    public String f6733g = "";

    /* renamed from: h */
    public ActivityListEntity f6734h;

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnTouchListenerC2452a implements View.OnTouchListener {
        public View$OnTouchListenerC2452a(GiftBagWebViewDialog giftBagWebViewDialog) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if ((action != 0 && action != 1) || view.hasFocus()) {
                return false;
            }
            view.requestFocus();
            return false;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2453b implements View.OnClickListener {
        public View$OnClickListenerC2453b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GiftBagWebViewDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog$d */
    /* loaded from: classes2.dex */
    public class C2455d extends ServerResultFunction<ActivityListEntity> {
        public C2455d(GiftBagWebViewDialog giftBagWebViewDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog$e */
    /* loaded from: classes2.dex */
    public class C2456e extends Html5WebView.C2840b {
        public C2456e() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (GiftBagWebViewDialog.this.f6732f) {
                GiftBagWebViewDialog.this.m15731t();
                return;
            }
            GiftBagWebViewDialog.this.f6732f = false;
            GiftBagWebViewDialog.this.m15749a(2);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (Build.VERSION.SDK_INT < 23) {
                GiftBagWebViewDialog.this.m15731t();
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                GiftBagWebViewDialog.this.m15731t();
            }
        }

        @Override // com.slzhibo.library.p018ui.view.widget.Html5WebView.C2840b, com.tencent.smtt.sdk.WebViewClient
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

        public /* synthetic */ C2456e(GiftBagWebViewDialog giftBagWebViewDialog, View$OnTouchListenerC2452a aVar) {
            this();
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame()) {
                GiftBagWebViewDialog.this.m15731t();
            }
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m15735f(String str) {
    }

    /* renamed from: g */
    public static /* synthetic */ void m15734g(String str) {
    }

    @RequiresApi(api = 19)
    /* renamed from: e */
    public void m15736e(final String str) {
        this.f6728b.post(new Runnable() { // from class: e.t.a.h.f.b.z
            @Override // java.lang.Runnable
            public final void run() {
                GiftBagWebViewDialog.this.m15744a(str);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6734h = (ActivityListEntity) bundle.getSerializable(ConstantUtils.RESULT_ITEM);
        ActivityListEntity activityListEntity = this.f6734h;
        this.f6733g = activityListEntity != null ? activityListEntity.urlLink : "";
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 1.0d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_bottom_webview_gift_bag;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 1.0d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        this.f6728b.setOnTouchListener(new View$OnTouchListenerC2452a(this));
        view.findViewById(R$id.iv_close).setOnClickListener(new View$OnClickListenerC2453b());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f6728b = (Html5WebView) view.findViewById(R$id.web_view);
        this.f6729c = view.findViewById(R$id.ll_fail_content_view);
        this.f6730d = view.findViewById(R$id.tv_loading_view);
        this.f6731e = view.findViewById(R$id.ll_fail_loading_bg);
        m15749a(1);
        m15732r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        Html5WebView html5WebView = this.f6728b;
        if (html5WebView != null) {
            html5WebView.clearHistory();
            this.f6728b.destroy();
            this.f6728b = null;
        }
        super.onDestroy();
    }

    /* renamed from: q */
    public final String m15733q() {
        if (this.f6734h == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("type", "ready");
        ArrayList arrayList = new ArrayList();
        List<ActivityBagDBEntity> e = DBUtils.m1530e(this.f6734h.f4621id);
        if (e != null && !e.isEmpty()) {
            for (ActivityBagDBEntity activityBagDBEntity : e) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("bagId", Integer.valueOf(NumberUtils.string2int(activityBagDBEntity.bagId)));
                hashMap2.put("repetition", Integer.valueOf(NumberUtils.string2int(activityBagDBEntity.buyStatus)));
                arrayList.add(hashMap2);
            }
        }
        hashMap.put(CacheEntity.DATA, arrayList);
        return GsonUtils.toJson(hashMap);
    }

    /* renamed from: r */
    public final void m15732r() {
        this.f6728b.setBackgroundColor(0);
        this.f6728b.getSettings().setSupportZoom(false);
        this.f6728b.getSettings().setBuiltInZoomControls(false);
        this.f6728b.setWebViewClient(new C2456e(this, null));
        this.f6728b.addJavascriptInterface(this, "messageHandlers");
        if (!TextUtils.isEmpty(this.f6733g)) {
            this.f6733g += "?time=" + System.currentTimeMillis();
            this.f6728b.loadUrl(this.f6733g);
        }
    }

    @RequiresApi(api = 19)
    @JavascriptInterface
    public void receiveMessageFromJS(String str) {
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
                    if (string.equals(HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE)) {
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
            if (c != 0) {
                if (c != 1) {
                    if (c == 2) {
                        dismiss();
                    } else if (c == 3) {
                        DBUtils.m1574a(this.f6734h, "1");
                    } else if (c == 4) {
                        AppUtils.onSysWebView(this.mContext, jSONObject2.getString("url"));
                    } else if (c == 5) {
                        SLLiveSDK.getSingleton().clickBannerReport(this.mContext, jSONObject2.getString("bagId"));
                    }
                } else if (AppUtils.isConsumptionPermissionUser(this.mContext)) {
                    m15741b(jSONObject2.getString("bagId"));
                }
            } else if (TextUtils.isEmpty(jSONObject2.getString("type"))) {
                m15736e(m15733q());
            } else {
                m15736e(AppUtils.getH5ReadConfigInfoJson());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: t */
    public final void m15731t() {
        this.f6732f = true;
        m15749a(3);
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog$c */
    /* loaded from: classes2.dex */
    public class C2454c extends SimpleRxObserver<ActivityListEntity> {

        /* renamed from: b */
        public final /* synthetic */ String f6736b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2454c(Context context, String str) {
            super(context);
            this.f6736b = str;
        }

        @RequiresApi(api = 19)
        /* renamed from: a */
        public void accept(ActivityListEntity activityListEntity) {
            GiftBagWebViewDialog.this.dismissLoadingDialog();
            if (activityListEntity != null) {
                GiftBagWebViewDialog.this.m15738c(this.f6736b, activityListEntity.repetition);
                DBUtils.m1573a(GiftBagWebViewDialog.this.f6734h, this.f6736b, activityListEntity.repetition);
                GiftBagWebViewDialog.this.showToast(R$string.fq_buy_success_tips);
                GiftBagWebViewDialog.this.dismiss();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            GiftBagWebViewDialog.this.dismissLoadingDialog();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            GiftBagWebViewDialog.this.showLoadingDialog(true, false);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
            GiftBagWebViewDialog.this.dismissLoadingDialog();
            if (i == 102001) {
                AppUtils.onRechargeListener(GiftBagWebViewDialog.this.mContext);
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m15740b(String str, String str2) {
        String str3 = "javascript:postData(" + m15743a(str, str2) + ")";
        LogUtils.m10305b(str3);
        Html5WebView html5WebView = this.f6728b;
        if (html5WebView != null) {
            html5WebView.evaluateJavascript(str3, C5589c0.f18638a);
        }
    }

    @RequiresApi(api = 19)
    /* renamed from: c */
    public void m15738c(final String str, final String str2) {
        this.f6728b.post(new Runnable() { // from class: e.t.a.h.f.b.a0
            @Override // java.lang.Runnable
            public final void run() {
                GiftBagWebViewDialog.this.m15740b(str, str2);
            }
        });
    }

    /* renamed from: a */
    public static GiftBagWebViewDialog m15748a(ActivityListEntity activityListEntity) {
        Bundle bundle = new Bundle();
        GiftBagWebViewDialog giftBagWebViewDialog = new GiftBagWebViewDialog();
        bundle.putSerializable(ConstantUtils.RESULT_ITEM, activityListEntity);
        giftBagWebViewDialog.setArguments(bundle);
        return giftBagWebViewDialog;
    }

    /* renamed from: a */
    public final void m15749a(int i) {
        int i2 = 0;
        this.f6730d.setVisibility(i == 1 ? 0 : 4);
        this.f6729c.setVisibility(i == 3 ? 0 : 4);
        this.f6731e.setVisibility(i == 2 ? 4 : 0);
        Html5WebView html5WebView = this.f6728b;
        if (html5WebView != null) {
            if (i != 2) {
                i2 = 4;
            }
            html5WebView.setVisibility(i2);
        }
    }

    /* renamed from: b */
    public final void m15741b(String str) {
        ApiRetrofit.getInstance().getApiService().getGiftBagService(new RequestParams().getBagIdParams(str)).m484c(new C2455d(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C2454c(this.mContext, str));
    }

    /* renamed from: a */
    public /* synthetic */ void m15744a(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = "javascript:postData(" + str + ")";
            LogUtils.m10305b(str2);
            Html5WebView html5WebView = this.f6728b;
            if (html5WebView != null) {
                html5WebView.evaluateJavascript(str2, C5579b0.f18628a);
            }
        }
    }

    /* renamed from: a */
    public final String m15743a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", "common");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bagId", Integer.valueOf(NumberUtils.string2int(str)));
        hashMap2.put("repetition", Integer.valueOf(NumberUtils.string2int(str2)));
        hashMap.put(CacheEntity.DATA, hashMap2);
        return GsonUtils.toJson(hashMap);
    }
}
