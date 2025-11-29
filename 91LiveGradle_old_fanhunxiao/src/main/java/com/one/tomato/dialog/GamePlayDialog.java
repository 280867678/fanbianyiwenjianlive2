package com.one.tomato.dialog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.one.tomato.R$id;
import com.one.tomato.adapter.GameDialogAdapter;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.mvp.p080ui.login.view.LoginActivity;
import com.one.tomato.p083ui.recharge.RechargeActivity;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.utils.LogUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GamePlayDialog.kt */
public final class GamePlayDialog extends Dialog {
    private final String JSMsgAcOpenLogin = "live_open_login";
    private final String JSMsgAcOpenRecharge = "live_open_recharge";
    private final String JsMsgAc = "action";
    private final String JsMsgAcKey = "change_webview_frame";
    private final String JsMsgAcKeyBalance = "live_money_changed";
    private final String JsMsgAcKeyUrl = "open_url";
    private final String JsMsgAcValueUrl = "url";
    private final String JsMsgHandlerName = "messageHandlers";
    private GameDialogAdapter adapter;
    private SubGamesBean curGameBean;
    private final GamePlayDialog$webChromeClient$1 webChromeClient;
    private final GamePlayDialog$webViewClient$1 webViewClient;

    /* access modifiers changed from: protected */
    public final void webViewPageFinished() {
    }

    /* access modifiers changed from: protected */
    public final void webViewPageStarted() {
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GamePlayDialog(Context context) {
        super(context, R.style.postGameDialogStyle);
        Intrinsics.checkParameterIsNotNull(context, "context");
        setContentView(LayoutInflater.from(context).inflate(R.layout.game_play_dialog, (ViewGroup) null));
        if (context instanceof Activity) {
            setOwnerActivity((Activity) context);
        }
        Window window = getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "window");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        attributes.alpha = 1.0f;
        window.setAttributes(attributes);
        initView();
        this.webChromeClient = new GamePlayDialog$webChromeClient$1();
        this.webViewClient = new GamePlayDialog$webViewClient$1(this);
    }

    private final void initView() {
        initWebView();
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.game_recycler);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        this.adapter = new GameDialogAdapter();
        GameDialogAdapter gameDialogAdapter = this.adapter;
        if (gameDialogAdapter != null) {
            gameDialogAdapter.setGameType(2);
        }
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R$id.game_recycler);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        GameDialogAdapter gameDialogAdapter2 = this.adapter;
        if (gameDialogAdapter2 != null) {
            gameDialogAdapter2.setOnItemClickListener(new GamePlayDialog$initView$1(this));
        }
        ImageView imageView = (ImageView) findViewById(R$id.image_close);
        if (imageView != null) {
            imageView.setOnClickListener(new GamePlayDialog$initView$2(this));
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void initWebView() {
        WebSettings settings = ((WebView) findViewById(R$id.web_view)).getSettings();
        settings.setAllowFileAccess(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        Intrinsics.checkExpressionValueIsNotNull(settings, "webSettings");
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(2);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setBlockNetworkImage(false);
        settings.setGeolocationEnabled(true);
        settings.setDomStorageEnabled(true);
        ((WebView) findViewById(R$id.web_view)).addJavascriptInterface(this, this.JsMsgHandlerName);
        ((WebView) findViewById(R$id.web_view)).setWebChromeClient(this.webChromeClient);
        ((WebView) findViewById(R$id.web_view)).setWebViewClient(this.webViewClient);
        if (Build.VERSION.SDK_INT >= 21) {
            ((WebView) findViewById(R$id.web_view)).getSettings().setMixedContentMode(0);
        }
    }

    public final void showGame(ArrayList<SubGamesBean> arrayList, int i) {
        Intrinsics.checkParameterIsNotNull(arrayList, "listData");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i == i2) {
                Object obj = arrayList2.get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj, "newData[position]");
                ((SubGamesBean) obj).setSelector(true);
            } else {
                Object obj2 = arrayList2.get(i2);
                Intrinsics.checkExpressionValueIsNotNull(obj2, "newData[it]");
                ((SubGamesBean) obj2).setSelector(false);
            }
        }
        GameDialogAdapter gameDialogAdapter = this.adapter;
        if (gameDialogAdapter != null) {
            gameDialogAdapter.setNewData(arrayList2);
        }
        GameDialogAdapter gameDialogAdapter2 = this.adapter;
        if (gameDialogAdapter2 != null) {
            gameDialogAdapter2.setEnableLoadMore(false);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.game_recycler);
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(i);
        }
        Object obj3 = arrayList2.get(i);
        Intrinsics.checkExpressionValueIsNotNull(obj3, "newData[position]");
        loadGame((SubGamesBean) obj3);
        show();
    }

    /* access modifiers changed from: private */
    public final void loadGame(SubGamesBean subGamesBean) {
        String str;
        try {
            String adGameHeight = subGamesBean.getAdGameHeight();
            Intrinsics.checkExpressionValueIsNotNull(adGameHeight, "gamesBean.adGameHeight");
            int parseInt = Integer.parseInt(adGameHeight);
            String adGameWidth = subGamesBean.getAdGameWidth();
            Intrinsics.checkExpressionValueIsNotNull(adGameWidth, "gamesBean.adGameWidth");
            float width = ((float) parseInt) * (DisplayMetricsUtils.getWidth() / ((float) Integer.parseInt(adGameWidth)));
            if (width > DisplayMetricsUtils.getHeight()) {
                width = DisplayMetricsUtils.getHeight();
            }
            WebView webView = (WebView) findViewById(R$id.web_view);
            ViewGroup.LayoutParams layoutParams = null;
            ViewGroup.LayoutParams layoutParams2 = webView != null ? webView.getLayoutParams() : null;
            if (layoutParams2 != null) {
                layoutParams2.height = (int) width;
            }
            if (layoutParams2 != null) {
                layoutParams2.width = -1;
            }
            WebView webView2 = (WebView) findViewById(R$id.web_view);
            if (webView2 != null) {
                webView2.setLayoutParams(layoutParams2);
            }
            LinearLayout linearLayout = (LinearLayout) findViewById(R$id.dialog_bg);
            if (linearLayout != null) {
                layoutParams = linearLayout.getLayoutParams();
            }
            if (layoutParams != null) {
                layoutParams.width = -1;
            }
            int dp2px = ((int) width) + ((int) DisplayMetricsUtils.dp2px(56.0f));
            if (((float) dp2px) > DisplayMetricsUtils.getHeight()) {
                dp2px = (int) DisplayMetricsUtils.getHeight();
            }
            if (layoutParams != null) {
                layoutParams.height = dp2px;
            }
            LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.dialog_bg);
            if (linearLayout2 != null) {
                linearLayout2.setLayoutParams(layoutParams);
            }
        } catch (Exception unused) {
        }
        GameUtils.INSTANCE.getGAME_BINGBING_TOKEN();
        if ("1".equals(subGamesBean.getAdBrandId())) {
            str = GameUtils.INSTANCE.getGAME_BINGBING_TOKEN();
        } else {
            str = GameUtils.INSTANCE.getGAME_DASHENG_H5();
        }
        GameUtils gameUtils = GameUtils.INSTANCE;
        String adBrandId = subGamesBean.getAdBrandId();
        Intrinsics.checkExpressionValueIsNotNull(adBrandId, "gamesBean.adBrandId");
        String adGameId = subGamesBean.getAdGameId();
        Intrinsics.checkExpressionValueIsNotNull(adGameId, "gamesBean.adGameId");
        gameUtils.requestGameResponse(str, adBrandId, adGameId, subGamesBean.getAdType(), new GamePlayDialog$loadGame$1(this, subGamesBean));
    }

    @JavascriptInterface
    public final double receiveMessageFromJS(String str) {
        Intrinsics.checkParameterIsNotNull(str, "jsonStr");
        try {
            LogUtil.m2060i("游戏Dialog，js调取java方法传递的json ：" + str);
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(this.JsMsgAc);
            if (Intrinsics.areEqual(string, this.JsMsgAcKey)) {
                return 0.0d;
            }
            if (TextUtils.equals(string, this.JsMsgAcKeyUrl)) {
                String string2 = jSONObject.getString(this.JsMsgAcValueUrl);
                WebView webView = (WebView) findViewById(R$id.web_view);
                if (webView == null) {
                    return 0.0d;
                }
                webView.post(new GamePlayDialog$receiveMessageFromJS$1(this, string2));
                return 0.0d;
            } else if (TextUtils.equals(string, this.JsMsgAcKeyBalance)) {
                WebView webView2 = (WebView) findViewById(R$id.web_view);
                if (webView2 == null) {
                    return 0.0d;
                }
                webView2.post(GamePlayDialog$receiveMessageFromJS$2.INSTANCE);
                return 0.0d;
            } else if (TextUtils.equals(string, this.JSMsgAcOpenRecharge)) {
                if (getOwnerActivity() != null) {
                    RechargeActivity.Companion companion = RechargeActivity.Companion;
                    Activity ownerActivity = getOwnerActivity();
                    Intrinsics.checkExpressionValueIsNotNull(ownerActivity, "ownerActivity");
                    companion.startActivity(ownerActivity);
                    return 0.0d;
                }
                RechargeActivity.Companion companion2 = RechargeActivity.Companion;
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                companion2.startActivity(context);
                return 0.0d;
            } else if (!TextUtils.equals(string, this.JSMsgAcOpenLogin)) {
                return 0.0d;
            } else {
                if (getOwnerActivity() != null) {
                    LoginActivity.Companion companion3 = LoginActivity.Companion;
                    Activity ownerActivity2 = getOwnerActivity();
                    Intrinsics.checkExpressionValueIsNotNull(ownerActivity2, "ownerActivity");
                    companion3.startActivity(ownerActivity2);
                    return 0.0d;
                }
                LoginActivity.Companion companion4 = LoginActivity.Companion;
                Context context2 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                companion4.startActivity(context2);
                return 0.0d;
            }
        } catch (JSONException e) {
            e.printStackTrace();
            return 0.0d;
        }
    }

    public void dismiss() {
        super.dismiss();
        try {
            WebView webView = (WebView) findViewById(R$id.web_view);
            if (webView != null) {
                webView.clearHistory();
            }
            WebView webView2 = (WebView) findViewById(R$id.web_view);
            if (webView2 != null) {
                webView2.destroy();
            }
        } catch (Exception unused) {
        }
    }
}
