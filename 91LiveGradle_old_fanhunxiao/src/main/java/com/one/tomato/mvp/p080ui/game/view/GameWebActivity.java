package com.one.tomato.mvp.p080ui.game.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import com.one.tomato.R$id;
import com.one.tomato.dialog.RechargeExGameDialog;
import com.one.tomato.entity.HtmlConfig;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.entity.RechargeExGame;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.BaseHtmlActivity;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.ImmersionBarUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.RxUtils;
import com.totfq.liverr.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameWebActivity */
public final class GameWebActivity extends BaseHtmlActivity implements RechargeExGameDialog.RechargeExGameListener {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private boolean landscape;
    private boolean openBtn;
    private RechargeAccount rechargeAccount;
    private RechargeExGame rechargeExGame;
    private String url;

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
        return R.layout.activity_game_web;
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    public GameWebActivity() {
        DBUtil.getUserInfo();
    }

    public static final /* synthetic */ void access$requestData(GameWebActivity gameWebActivity) {
        gameWebActivity.requestData();
    }

    /* renamed from: com.one.tomato.mvp.ui.game.view.GameWebActivity$Companion */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context, RechargeExGame rechargeExGame, String str, boolean z) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(rechargeExGame, "rechargeExGame");
            Intrinsics.checkParameterIsNotNull(str, "url");
            Intent intent = new Intent();
            intent.setClass(context, GameWebActivity.class);
            intent.putExtra("rechargeExGame", rechargeExGame);
            intent.putExtra("url", str);
            intent.putExtra("landscape", z);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        ImmersionBarUtil.hideStatusBar(getWindow());
        WebView webView = (WebView) _$_findCachedViewById(R$id.webView);
        Intrinsics.checkExpressionValueIsNotNull(webView, "webView");
        initWebView(webView);
        addListener();
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        setHtmlConfig(new HtmlConfig());
        Serializable serializableExtra = getIntent().getSerializableExtra("rechargeExGame");
        if (serializableExtra != null) {
            this.rechargeExGame = (RechargeExGame) serializableExtra;
            this.url = getIntent().getStringExtra("url");
            LogUtil.m2060i("传递的原始的url = " + this.url);
            this.landscape = getIntent().getBooleanExtra("landscape", false);
            if (this.landscape) {
                setRequestedOrientation(0);
            }
            ((WebView) _$_findCachedViewById(R$id.webView)).loadUrl(this.url);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.RechargeExGame");
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        requestData();
    }

    private final void requestData() {
        getRechargeAccountBalance(false);
        RechargeExGame rechargeExGame2 = this.rechargeExGame;
        if (rechargeExGame2 != null) {
            String str = rechargeExGame2.brandId;
            Intrinsics.checkExpressionValueIsNotNull(str, "rechargeExGame!!.brandId");
            getRechargeExGameBalance(str);
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    private final void addListener() {
        ((ImageView) _$_findCachedViewById(R$id.iv_btn_open)).setOnClickListener(new GameWebActivity$addListener$1(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_close_activity)).setOnClickListener(new GameWebActivity$addListener$2(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_refresh)).setOnClickListener(new GameWebActivity$addListener$3(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_exchange)).setOnClickListener(new GameWebActivity$addListener$4(this));
    }

    /* access modifiers changed from: public */
    private final void switchBtn() {
        if (this.openBtn) {
            ((ImageView) _$_findCachedViewById(R$id.iv_btn_open)).setImageResource(R.drawable.game_web_arrow_open);
            ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_close_activity);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "iv_close_activity");
            imageView.setVisibility(8);
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.iv_refresh);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "iv_refresh");
            imageView2.setVisibility(8);
            ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.iv_exchange);
            Intrinsics.checkExpressionValueIsNotNull(imageView3, "iv_exchange");
            imageView3.setVisibility(8);
            this.openBtn = false;
            return;
        }
        ((ImageView) _$_findCachedViewById(R$id.iv_btn_open)).setImageResource(R.drawable.game_web_arrow_close);
        ImageView imageView4 = (ImageView) _$_findCachedViewById(R$id.iv_close_activity);
        Intrinsics.checkExpressionValueIsNotNull(imageView4, "iv_close_activity");
        imageView4.setVisibility(0);
        ImageView imageView5 = (ImageView) _$_findCachedViewById(R$id.iv_refresh);
        Intrinsics.checkExpressionValueIsNotNull(imageView5, "iv_refresh");
        imageView5.setVisibility(0);
        ImageView imageView6 = (ImageView) _$_findCachedViewById(R$id.iv_exchange);
        Intrinsics.checkExpressionValueIsNotNull(imageView6, "iv_exchange");
        imageView6.setVisibility(0);
        this.openBtn = true;
    }

    private final void getRechargeAccountBalance(boolean z) {
        if (z) {
            showWaitingDialog();
        }
        ApiImplService.Companion.getApiImplService().requestRechargeAccount(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new GameWebActivity$getRechargeAccountBalance$1(this));
    }

    private final void getRechargeExGameBalance(String str) {
        ApiImplService.Companion.getApiImplService().requestGameBalance(DBUtil.getMemberId(), str).compose(RxUtils.schedulersTransformer()).subscribe(new GameWebActivity$getRechargeExGameBalance$1(this));
    }

    /* access modifiers changed from: public */
    private final void showRechargeExGameDialog() {
        new RechargeExGameDialog(this, 2, this.rechargeAccount, this.rechargeExGame, 2, this).setOnDismissListener(new GameWebActivity$showRechargeExGameDialog$1(this));
    }

    @Override // com.one.tomato.dialog.RechargeExGameDialog.RechargeExGameListener
    public void rechargeExGameStart() {
        showWaitingDialog();
    }

    @Override // com.one.tomato.dialog.RechargeExGameDialog.RechargeExGameListener
    public void rechargeExGameSuccess(RechargeExGame rechargeExGame2, int i, String str) {
        Intrinsics.checkParameterIsNotNull(rechargeExGame2, "rechargeExGame");
        Intrinsics.checkParameterIsNotNull(str, "inputStr");
        hideWaitingDialog();
        requestData();
    }

    @Override // com.one.tomato.dialog.RechargeExGameDialog.RechargeExGameListener
    public void rechargeExGameFail() {
        hideWaitingDialog();
    }

    @Override // com.one.tomato.mvp.base.view.BaseHtmlActivity, android.support.p002v4.app.FragmentActivity
    public void onBackPressed() {
        super.onBackPressed();
        if (((WebView) _$_findCachedViewById(R$id.webView)) != null) {
            ((WebView) _$_findCachedViewById(R$id.webView)).destroy();
        }
        finish();
    }
}
