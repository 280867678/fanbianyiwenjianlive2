package com.one.tomato.mvp.p080ui.main;

import android.content.Context;
import android.content.Intent;
import android.support.constraint.ConstraintLayout;
import android.support.p002v4.app.Fragment;
import android.support.p002v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.dialog.MainImgNoticeDialog;
import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.p079db.AdPage;
import com.one.tomato.entity.p079db.SystemParam;
import com.one.tomato.mvp.base.AppManager;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.cinema.view.CinemaHomeFragment;
import com.one.tomato.mvp.p080ui.game.view.GameTaskTabFragment;
import com.one.tomato.mvp.p080ui.game.view.GameTypeScrollTabFragment;
import com.one.tomato.mvp.p080ui.mine.view.MineTabFragment;
import com.one.tomato.p083ui.recharge.RechargeTabFragment;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DataUploadUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.UpdateManager;
import com.one.tomato.utils.p085ad.AdUtil;
import com.slzhibo.library.p095ui.fragment.LiveHomeFragment;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: com.one.tomato.mvp.ui.main.MainTabActivity */
/* compiled from: MainTabActivity.kt */
public final class MainTabActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private static final String INTENT_KEY_TABITEM = INTENT_KEY_TABITEM;
    private static final String TAB_ITEM_CINEMA = TAB_ITEM_CINEMA;
    private static final String TAB_ITEM_GAME = TAB_ITEM_GAME;
    private static final String TAB_ITEM_LIVE = TAB_ITEM_LIVE;
    private static final String TAB_ITEM_MINE = TAB_ITEM_MINE;
    private static final String TAB_ITEM_RECHARGE = TAB_ITEM_RECHARGE;
    private static final String TAB_ITEM_TASK = TAB_ITEM_TASK;
    private HashMap _$_findViewCache;
    private AdUtil adUtil = new AdUtil(this);
    private String checkedTab = "";
    private CinemaHomeFragment cinemaHomeFragment;
    private boolean exitApp;
    private GameTypeScrollTabFragment gameScrollFragment;
    private GameTaskTabFragment gameTaskTabFragment;
    private boolean isRefreshLive;
    private Fragment liveTabFragment;
    private MineTabFragment mineTabFragment;
    private AdPage page = new AdPage();
    private RechargeTabFragment rechargeTabFragment;
    private Animation tabAnimation;
    private String tabItem = TAB_ITEM_LIVE;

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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_main_tab;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* renamed from: com.one.tomato.mvp.ui.main.MainTabActivity$Companion */
    /* compiled from: MainTabActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getINTENT_KEY_TABITEM() {
            return MainTabActivity.INTENT_KEY_TABITEM;
        }

        public final String getTAB_ITEM_LIVE() {
            return MainTabActivity.TAB_ITEM_LIVE;
        }

        public final String getTAB_ITEM_RECHARGE() {
            return MainTabActivity.TAB_ITEM_RECHARGE;
        }

        public final String getTAB_ITEM_CINEMA() {
            return MainTabActivity.TAB_ITEM_CINEMA;
        }

        public final String getTAB_ITEM_TASK() {
            return MainTabActivity.TAB_ITEM_TASK;
        }

        public final String getTAB_ITEM_GAME() {
            return MainTabActivity.TAB_ITEM_GAME;
        }

        public final String getTAB_ITEM_MINE() {
            return MainTabActivity.TAB_ITEM_MINE;
        }

        public final void startActivity(Context context, String str) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(str, MainTabActivity.INTENT_KEY_TABITEM);
            Intent intent = new Intent();
            intent.setClass(context, MainTabActivity.class);
            intent.putExtra(getINTENT_KEY_TABITEM(), str);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        addListener();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a5  */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        boolean z;
        BaseApplication application;
        RelativeLayout relativeLayout;
        String str;
        String apkChannelId;
        String str2;
        if (getIntent() != null) {
            Intent intent = getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
            if (intent.getExtras() != null) {
                Intent intent2 = getIntent();
                Intrinsics.checkExpressionValueIsNotNull(intent2, "intent");
                String string = intent2.getExtras().getString(INTENT_KEY_TABITEM);
                Intrinsics.checkExpressionValueIsNotNull(string, "intent.extras.getString(INTENT_KEY_TABITEM)");
                this.tabItem = string;
            }
        }
        selectTab(this.tabItem);
        lateInitData();
        SystemParam systemParam = DBUtil.getSystemParam();
        boolean z2 = true;
        if (!(TextUtils.isEmpty(systemParam != null ? systemParam.hideMovieChannel : null) || systemParam == null || (str2 = systemParam.hideMovieChannel) == null)) {
            BaseApplication application2 = BaseApplication.getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application2, "BaseApplication.getApplication()");
            String apkChannelId2 = application2.getApkChannelId();
            Intrinsics.checkExpressionValueIsNotNull(apkChannelId2, "BaseApplication.getApplication().apkChannelId");
            if (!(StringsKt__StringsKt.contains$default(str2, apkChannelId2, false, 2, null))) {
                LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_cinema);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_cinema");
                linearLayout.setVisibility(0);
                z = false;
                if (!(TextUtils.isEmpty(systemParam == null ? systemParam.hideTreasure : null) || systemParam == null || (str = systemParam.hideTreasure) == null)) {
                    BaseApplication application3 = BaseApplication.getApplication();
                    Intrinsics.checkExpressionValueIsNotNull(application3, "BaseApplication.getApplication()");
                    apkChannelId = application3.getApkChannelId();
                    Intrinsics.checkExpressionValueIsNotNull(apkChannelId, "BaseApplication.getApplication().apkChannelId");
                    if (!(StringsKt__StringsKt.contains$default(str, apkChannelId, false, 2, null))) {
                        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R$id.ll_task);
                        Intrinsics.checkExpressionValueIsNotNull(linearLayout2, "ll_task");
                        linearLayout2.setVisibility(0);
                        z2 = false;
                    }
                }
                if (z2 || z) {
                    LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R$id.ll_recharge);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout3, "ll_recharge");
                    linearLayout3.setVisibility(0);
                }
                application = BaseApplication.getApplication();
                Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
                if (Intrinsics.areEqual(application.getApkChannelId(), "018") && (relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.ll_game)) != null) {
                    relativeLayout.setVisibility(8);
                    return;
                }
            }
        }
        z = true;
        BaseApplication application32 = BaseApplication.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application32, "BaseApplication.getApplication()");
        apkChannelId = application32.getApkChannelId();
        Intrinsics.checkExpressionValueIsNotNull(apkChannelId, "BaseApplication.getApplication().apkChannelId");
        if (!(StringsKt__StringsKt.contains$default(str, apkChannelId, false, 2, null))) {
        }
        LinearLayout linearLayout32 = (LinearLayout) _$_findCachedViewById(R$id.ll_recharge);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout32, "ll_recharge");
        linearLayout32.setVisibility(0);
        application = BaseApplication.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
        if (Intrinsics.areEqual(application.getApkChannelId(), "018")) {
        }
    }

    private final void lateInitData() {
        UpdateManager.getUpdateManager().checkAppUpdate(this, false);
        queryMyMessage();
        showForceAdNoticeDialog();
    }

    private final void addListener() {
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_ad)).setOnClickListener(new MainTabActivity$addListener$1(this));
        ((LinearLayout) _$_findCachedViewById(R$id.ll_live)).setOnClickListener(new MainTabActivity$addListener$2(this));
        ((LinearLayout) _$_findCachedViewById(R$id.ll_recharge)).setOnClickListener(new MainTabActivity$addListener$3(this));
        ((LinearLayout) _$_findCachedViewById(R$id.ll_cinema)).setOnClickListener(new MainTabActivity$addListener$4(this));
        ((LinearLayout) _$_findCachedViewById(R$id.ll_task)).setOnClickListener(new MainTabActivity$addListener$5(this));
        ((RelativeLayout) _$_findCachedViewById(R$id.ll_game)).setOnClickListener(new MainTabActivity$addListener$6(this));
        ((FrameLayout) _$_findCachedViewById(R$id.ll_mine)).setOnClickListener(new MainTabActivity$addListener$7(this));
    }

    public final void selectTab(String str) {
        Intrinsics.checkParameterIsNotNull(str, INTENT_KEY_TABITEM);
        if (!Intrinsics.areEqual(this.checkedTab, str)) {
            hideAllFragment();
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            Intrinsics.checkExpressionValueIsNotNull(beginTransaction, "supportFragmentManager.beginTransaction()");
            changeTabStatus(str);
            if (Intrinsics.areEqual(str, TAB_ITEM_LIVE)) {
                Fragment fragment = this.liveTabFragment;
                if (fragment == null) {
                    this.liveTabFragment = LiveHomeFragment.newInstance();
                    Fragment fragment2 = this.liveTabFragment;
                    if (fragment2 != null) {
                        beginTransaction.add(R.id.fl_content, fragment2);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (fragment != null) {
                    beginTransaction.show(fragment);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            } else if (Intrinsics.areEqual(str, TAB_ITEM_RECHARGE)) {
                RechargeTabFragment rechargeTabFragment2 = this.rechargeTabFragment;
                if (rechargeTabFragment2 == null) {
                    this.rechargeTabFragment = new RechargeTabFragment();
                    RechargeTabFragment rechargeTabFragment3 = this.rechargeTabFragment;
                    if (rechargeTabFragment3 != null) {
                        beginTransaction.add(R.id.fl_content, rechargeTabFragment3);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (rechargeTabFragment2 != null) {
                    beginTransaction.show(rechargeTabFragment2);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            } else if (Intrinsics.areEqual(str, TAB_ITEM_CINEMA)) {
                CinemaHomeFragment cinemaHomeFragment2 = this.cinemaHomeFragment;
                if (cinemaHomeFragment2 == null) {
                    this.cinemaHomeFragment = new CinemaHomeFragment();
                    CinemaHomeFragment cinemaHomeFragment3 = this.cinemaHomeFragment;
                    if (cinemaHomeFragment3 != null) {
                        beginTransaction.add(R.id.fl_content, cinemaHomeFragment3);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (cinemaHomeFragment2 != null) {
                    beginTransaction.show(cinemaHomeFragment2);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            } else if (Intrinsics.areEqual(str, TAB_ITEM_TASK)) {
                GameTaskTabFragment gameTaskTabFragment2 = this.gameTaskTabFragment;
                if (gameTaskTabFragment2 == null) {
                    this.gameTaskTabFragment = new GameTaskTabFragment();
                    GameTaskTabFragment gameTaskTabFragment3 = this.gameTaskTabFragment;
                    if (gameTaskTabFragment3 != null) {
                        beginTransaction.add(R.id.fl_content, gameTaskTabFragment3);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (gameTaskTabFragment2 != null) {
                    beginTransaction.show(gameTaskTabFragment2);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            } else if (Intrinsics.areEqual(str, TAB_ITEM_GAME)) {
                GameTypeScrollTabFragment gameTypeScrollTabFragment = this.gameScrollFragment;
                if (gameTypeScrollTabFragment == null) {
                    this.gameScrollFragment = new GameTypeScrollTabFragment();
                    GameTypeScrollTabFragment gameTypeScrollTabFragment2 = this.gameScrollFragment;
                    if (gameTypeScrollTabFragment2 != null) {
                        beginTransaction.add(R.id.fl_content, gameTypeScrollTabFragment2);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (gameTypeScrollTabFragment != null) {
                    beginTransaction.show(gameTypeScrollTabFragment);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            } else if (Intrinsics.areEqual(str, TAB_ITEM_MINE)) {
                MineTabFragment mineTabFragment2 = this.mineTabFragment;
                if (mineTabFragment2 == null) {
                    this.mineTabFragment = new MineTabFragment();
                    MineTabFragment mineTabFragment3 = this.mineTabFragment;
                    if (mineTabFragment3 != null) {
                        beginTransaction.add(R.id.fl_content, mineTabFragment3);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (mineTabFragment2 != null) {
                    beginTransaction.show(mineTabFragment2);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
            beginTransaction.commitAllowingStateLoss();
            this.checkedTab = str;
        }
    }

    private final void changeTabStatus(String str) {
        clearTabStatus();
        if (this.tabAnimation == null) {
            this.tabAnimation = AnimationUtils.loadAnimation(getMContext(), R.anim.main_tab);
        }
        if (Intrinsics.areEqual(str, TAB_ITEM_LIVE)) {
            ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_live);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "iv_live");
            imageView.setSelected(true);
            TextView textView = (TextView) _$_findCachedViewById(R$id.tv_live);
            Intrinsics.checkExpressionValueIsNotNull(textView, "tv_live");
            textView.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_live)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_RECHARGE)) {
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.iv_recharge);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "iv_recharge");
            imageView2.setSelected(true);
            TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_recharge);
            Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_recharge");
            textView2.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_recharge)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_CINEMA)) {
            ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.iv_cinema);
            Intrinsics.checkExpressionValueIsNotNull(imageView3, "iv_cinema");
            imageView3.setSelected(true);
            TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_cinema);
            Intrinsics.checkExpressionValueIsNotNull(textView3, "tv_cinema");
            textView3.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_cinema)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_TASK)) {
            ImageView imageView4 = (ImageView) _$_findCachedViewById(R$id.iv_task);
            Intrinsics.checkExpressionValueIsNotNull(imageView4, "iv_task");
            imageView4.setSelected(true);
            TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_task);
            Intrinsics.checkExpressionValueIsNotNull(textView4, "tv_task");
            textView4.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_task)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_GAME)) {
            ImageView imageView5 = (ImageView) _$_findCachedViewById(R$id.iv_game);
            Intrinsics.checkExpressionValueIsNotNull(imageView5, "iv_game");
            imageView5.setSelected(true);
            TextView textView5 = (TextView) _$_findCachedViewById(R$id.tv_game);
            Intrinsics.checkExpressionValueIsNotNull(textView5, "tv_game");
            textView5.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_game)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_MINE)) {
            ImageView imageView6 = (ImageView) _$_findCachedViewById(R$id.iv_mine);
            Intrinsics.checkExpressionValueIsNotNull(imageView6, "iv_mine");
            imageView6.setSelected(true);
            TextView textView6 = (TextView) _$_findCachedViewById(R$id.tv_mine);
            Intrinsics.checkExpressionValueIsNotNull(textView6, "tv_mine");
            textView6.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_mine)).startAnimation(this.tabAnimation);
        }
    }

    private final void clearTabStatus() {
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_live);
        Intrinsics.checkExpressionValueIsNotNull(imageView, "iv_live");
        imageView.setSelected(false);
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_live);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_live");
        textView.setSelected(false);
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.iv_recharge);
        Intrinsics.checkExpressionValueIsNotNull(imageView2, "iv_recharge");
        imageView2.setSelected(false);
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_recharge);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_recharge");
        textView2.setSelected(false);
        ImageView imageView3 = (ImageView) _$_findCachedViewById(R$id.iv_cinema);
        Intrinsics.checkExpressionValueIsNotNull(imageView3, "iv_cinema");
        imageView3.setSelected(false);
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_cinema);
        Intrinsics.checkExpressionValueIsNotNull(textView3, "tv_cinema");
        textView3.setSelected(false);
        ImageView imageView4 = (ImageView) _$_findCachedViewById(R$id.iv_task);
        Intrinsics.checkExpressionValueIsNotNull(imageView4, "iv_task");
        imageView4.setSelected(false);
        TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_task);
        Intrinsics.checkExpressionValueIsNotNull(textView4, "tv_task");
        textView4.setSelected(false);
        ImageView imageView5 = (ImageView) _$_findCachedViewById(R$id.iv_game);
        Intrinsics.checkExpressionValueIsNotNull(imageView5, "iv_game");
        imageView5.setSelected(false);
        TextView textView5 = (TextView) _$_findCachedViewById(R$id.tv_game);
        Intrinsics.checkExpressionValueIsNotNull(textView5, "tv_game");
        textView5.setSelected(false);
        ImageView imageView6 = (ImageView) _$_findCachedViewById(R$id.iv_mine);
        Intrinsics.checkExpressionValueIsNotNull(imageView6, "iv_mine");
        imageView6.setSelected(false);
        TextView textView6 = (TextView) _$_findCachedViewById(R$id.tv_mine);
        Intrinsics.checkExpressionValueIsNotNull(textView6, "tv_mine");
        textView6.setSelected(false);
    }

    private final void hideAllFragment() {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkExpressionValueIsNotNull(beginTransaction, "supportFragmentManager.beginTransaction()");
        Fragment fragment = this.liveTabFragment;
        if (fragment != null) {
            if (fragment == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (fragment.isVisible()) {
                Fragment fragment2 = this.liveTabFragment;
                if (fragment2 != null) {
                    beginTransaction.hide(fragment2);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
        RechargeTabFragment rechargeTabFragment2 = this.rechargeTabFragment;
        if (rechargeTabFragment2 != null) {
            if (rechargeTabFragment2 == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (rechargeTabFragment2.isVisible()) {
                RechargeTabFragment rechargeTabFragment3 = this.rechargeTabFragment;
                if (rechargeTabFragment3 != null) {
                    beginTransaction.hide(rechargeTabFragment3);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
        CinemaHomeFragment cinemaHomeFragment2 = this.cinemaHomeFragment;
        if (cinemaHomeFragment2 != null) {
            if (cinemaHomeFragment2 == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (cinemaHomeFragment2.isVisible()) {
                CinemaHomeFragment cinemaHomeFragment3 = this.cinemaHomeFragment;
                if (cinemaHomeFragment3 != null) {
                    beginTransaction.hide(cinemaHomeFragment3);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
        GameTaskTabFragment gameTaskTabFragment2 = this.gameTaskTabFragment;
        if (gameTaskTabFragment2 != null) {
            if (gameTaskTabFragment2 == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (gameTaskTabFragment2.isVisible()) {
                GameTaskTabFragment gameTaskTabFragment3 = this.gameTaskTabFragment;
                if (gameTaskTabFragment3 != null) {
                    beginTransaction.hide(gameTaskTabFragment3);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
        GameTypeScrollTabFragment gameTypeScrollTabFragment = this.gameScrollFragment;
        if (gameTypeScrollTabFragment != null) {
            if (gameTypeScrollTabFragment == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (gameTypeScrollTabFragment.isVisible()) {
                GameTypeScrollTabFragment gameTypeScrollTabFragment2 = this.gameScrollFragment;
                if (gameTypeScrollTabFragment2 != null) {
                    beginTransaction.hide(gameTypeScrollTabFragment2);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
        MineTabFragment mineTabFragment2 = this.mineTabFragment;
        if (mineTabFragment2 != null) {
            if (mineTabFragment2 == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (mineTabFragment2.isVisible()) {
                MineTabFragment mineTabFragment3 = this.mineTabFragment;
                if (mineTabFragment3 != null) {
                    beginTransaction.hide(mineTabFragment3);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
        beginTransaction.commitAllowingStateLoss();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        this.isRefreshLive = true;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginCancel() {
        super.onLoginCancel();
        this.isRefreshLive = true;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onResume() {
        Fragment fragment;
        super.onResume();
        if (this.isRefreshLive && (fragment = this.liveTabFragment) != null) {
            if (fragment == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (!fragment.isHidden()) {
                if (Intrinsics.areEqual(this.checkedTab, TAB_ITEM_LIVE)) {
                    selectTab(TAB_ITEM_LIVE);
                }
                this.isRefreshLive = false;
            }
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        TimerTaskUtil.getInstance().onStop();
    }

    @Override // android.support.p002v4.app.FragmentActivity
    public void onBackPressed() {
        if (this.exitApp) {
            AppManager.getAppManager().exitApp();
            return;
        }
        ToastUtil.showCenterToast((int) R.string.app_exit);
        this.exitApp = true;
        DataUploadUtil.uploadUseTime();
        TimerTaskUtil.getInstance().onStart(2, new MainTabActivity$onBackPressed$1(this));
    }

    private final void queryMyMessage() {
        ApiImplService.Companion.getApiImplService().queryMyMessage(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).subscribe(new MainTabActivity$queryMyMessage$1(this));
    }

    private final void showForceAdNoticeDialog() {
        ArrayList<AdPage> adPage;
        if (!PreferencesUtil.getInstance().getBoolean("need_upgrade") && (adPage = DBUtil.getAdPage(C2388Ad.TYPE_FORCE)) != null && (!adPage.isEmpty())) {
            new MainImgNoticeDialog(getMContext(), adPage.get(0));
        }
    }

    /* access modifiers changed from: private */
    public final void clickAD() {
        this.adUtil.clickAd(this.page);
    }
}
