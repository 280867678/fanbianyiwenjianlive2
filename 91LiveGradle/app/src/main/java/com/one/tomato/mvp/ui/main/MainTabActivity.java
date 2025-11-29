package com.one.tomato.mvp.ui.main;

import android.content.Context;
import android.content.Intent;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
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
import com.one.tomato.entity.Ad;
import com.one.tomato.entity.db.AdPage;
import com.one.tomato.entity.db.SystemParam;
import com.one.tomato.entity.event.GameTabCilckEvent;
import com.one.tomato.mvp.base.AppManager;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.cinema.view.CinemaHomeFragment;
import com.one.tomato.mvp.ui.game.view.GameTaskTabFragment;
import com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment;
import com.one.tomato.mvp.ui.mine.view.MineTabFragment;
import com.one.tomato.ui.recharge.RechargeTabFragment;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DataUploadUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.UpdateManager;
import com.one.tomato.utils.ad.AdUtil;
import com.slzhibo.library.ui.fragment.LiveHomeFragment;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: MainTabActivity.kt */
/* loaded from: classes3.dex */
public final class MainTabActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    private HashMap _$_findViewCache;
    private CinemaHomeFragment cinemaHomeFragment;
    private boolean exitApp;
    private GameTypeScrollTabFragment gameScrollFragment;
    private GameTaskTabFragment gameTaskTabFragment;
    private boolean isRefreshLive;
    private Fragment liveTabFragment;
    private MineTabFragment mineTabFragment;
    private RechargeTabFragment rechargeTabFragment;
    private Animation tabAnimation;
    public static final Companion Companion = new Companion(null);
    private static final String INTENT_KEY_TABITEM = INTENT_KEY_TABITEM;
    private static final String INTENT_KEY_TABITEM = INTENT_KEY_TABITEM;
    private static final String TAB_ITEM_LIVE = TAB_ITEM_LIVE;
    private static final String TAB_ITEM_LIVE = TAB_ITEM_LIVE;
    private static final String TAB_ITEM_RECHARGE = TAB_ITEM_RECHARGE;
    private static final String TAB_ITEM_RECHARGE = TAB_ITEM_RECHARGE;
    private static final String TAB_ITEM_CINEMA = TAB_ITEM_CINEMA;
    private static final String TAB_ITEM_CINEMA = TAB_ITEM_CINEMA;
    private static final String TAB_ITEM_TASK = TAB_ITEM_TASK;
    private static final String TAB_ITEM_TASK = TAB_ITEM_TASK;
    private static final String TAB_ITEM_GAME = TAB_ITEM_GAME;
    private static final String TAB_ITEM_GAME = TAB_ITEM_GAME;
    private static final String TAB_ITEM_MINE = TAB_ITEM_MINE;
    private static final String TAB_ITEM_MINE = TAB_ITEM_MINE;
    private AdPage page = new AdPage();
    private AdUtil adUtil = new AdUtil(this);
    private String tabItem = TAB_ITEM_LIVE;
    private String checkedTab = "";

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

    /* compiled from: MainTabActivity.kt */
    /* loaded from: classes3.dex */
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

        /* JADX WARN: Failed to extract var names
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.getConstString(ProcessKotlinInternals.java:162)
        	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processInvoke(ProcessKotlinInternals.java:121)
        	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:96)
        	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:83)
         */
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initData() {
        boolean z;
        BaseApplication application;
        RelativeLayout relativeLayout;
        String str;
        boolean contains$default;
        String str2;
        boolean contains$default2;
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
            String apkChannelId = application2.getApkChannelId();
            Intrinsics.checkExpressionValueIsNotNull(apkChannelId, "BaseApplication.getApplication().apkChannelId");
            contains$default2 = StringsKt__StringsKt.contains$default(str2, apkChannelId, false, 2, null);
            if (!contains$default2) {
                LinearLayout ll_cinema = (LinearLayout) _$_findCachedViewById(R$id.ll_cinema);
                Intrinsics.checkExpressionValueIsNotNull(ll_cinema, "ll_cinema");
                ll_cinema.setVisibility(0);
                z = false;
                if (!(TextUtils.isEmpty(systemParam == null ? systemParam.hideTreasure : null) || systemParam == null || (str = systemParam.hideTreasure) == null)) {
                    BaseApplication application3 = BaseApplication.getApplication();
                    Intrinsics.checkExpressionValueIsNotNull(application3, "BaseApplication.getApplication()");
                    String apkChannelId2 = application3.getApkChannelId();
                    Intrinsics.checkExpressionValueIsNotNull(apkChannelId2, "BaseApplication.getApplication().apkChannelId");
                    contains$default = StringsKt__StringsKt.contains$default(str, apkChannelId2, false, 2, null);
                    if (!contains$default) {
                        LinearLayout ll_task = (LinearLayout) _$_findCachedViewById(R$id.ll_task);
                        Intrinsics.checkExpressionValueIsNotNull(ll_task, "ll_task");
                        ll_task.setVisibility(0);
                        z2 = false;
                    }
                }
                if (!z2 || z) {
                    LinearLayout ll_recharge = (LinearLayout) _$_findCachedViewById(R$id.ll_recharge);
                    Intrinsics.checkExpressionValueIsNotNull(ll_recharge, "ll_recharge");
                    ll_recharge.setVisibility(0);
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
        if (TextUtils.isEmpty(systemParam == null ? systemParam.hideTreasure : null)) {
            BaseApplication application32 = BaseApplication.getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application32, "BaseApplication.getApplication()");
            String apkChannelId22 = application32.getApkChannelId();
            Intrinsics.checkExpressionValueIsNotNull(apkChannelId22, "BaseApplication.getApplication().apkChannelId");
            contains$default = StringsKt__StringsKt.contains$default(str, apkChannelId22, false, 2, null);
            if (!contains$default) {
            }
        }
        if (!z2) {
        }
        LinearLayout ll_recharge2 = (LinearLayout) _$_findCachedViewById(R$id.ll_recharge);
        Intrinsics.checkExpressionValueIsNotNull(ll_recharge2, "ll_recharge");
        ll_recharge2.setVisibility(0);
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
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_ad)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainTabActivity.this.clickAD();
            }
        });
        ((LinearLayout) _$_findCachedViewById(R$id.ll_live)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainTabActivity.this.selectTab(MainTabActivity.Companion.getTAB_ITEM_LIVE());
            }
        });
        ((LinearLayout) _$_findCachedViewById(R$id.ll_recharge)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainTabActivity.this.selectTab(MainTabActivity.Companion.getTAB_ITEM_RECHARGE());
            }
        });
        ((LinearLayout) _$_findCachedViewById(R$id.ll_cinema)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainTabActivity.this.selectTab(MainTabActivity.Companion.getTAB_ITEM_CINEMA());
            }
        });
        ((LinearLayout) _$_findCachedViewById(R$id.ll_task)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainTabActivity.this.selectTab(MainTabActivity.Companion.getTAB_ITEM_TASK());
            }
        });
        ((RelativeLayout) _$_findCachedViewById(R$id.ll_game)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainTabActivity.this.selectTab(MainTabActivity.Companion.getTAB_ITEM_GAME());
                RxBus.getDefault().post(new GameTabCilckEvent());
            }
        });
        ((FrameLayout) _$_findCachedViewById(R$id.ll_mine)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                View main_red_point = MainTabActivity.this._$_findCachedViewById(R$id.main_red_point);
                Intrinsics.checkExpressionValueIsNotNull(main_red_point, "main_red_point");
                main_red_point.setVisibility(8);
                MainTabActivity.this.selectTab(MainTabActivity.Companion.getTAB_ITEM_MINE());
            }
        });
    }

    /* JADX WARN: Failed to extract var names
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.getConstString(ProcessKotlinInternals.java:162)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processInvoke(ProcessKotlinInternals.java:121)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:96)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:83)
     */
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
                RechargeTabFragment rechargeTabFragment = this.rechargeTabFragment;
                if (rechargeTabFragment == null) {
                    this.rechargeTabFragment = new RechargeTabFragment();
                    RechargeTabFragment rechargeTabFragment2 = this.rechargeTabFragment;
                    if (rechargeTabFragment2 != null) {
                        beginTransaction.add(R.id.fl_content, rechargeTabFragment2);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (rechargeTabFragment != null) {
                    beginTransaction.show(rechargeTabFragment);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            } else if (Intrinsics.areEqual(str, TAB_ITEM_CINEMA)) {
                CinemaHomeFragment cinemaHomeFragment = this.cinemaHomeFragment;
                if (cinemaHomeFragment == null) {
                    this.cinemaHomeFragment = new CinemaHomeFragment();
                    CinemaHomeFragment cinemaHomeFragment2 = this.cinemaHomeFragment;
                    if (cinemaHomeFragment2 != null) {
                        beginTransaction.add(R.id.fl_content, cinemaHomeFragment2);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (cinemaHomeFragment != null) {
                    beginTransaction.show(cinemaHomeFragment);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            } else if (Intrinsics.areEqual(str, TAB_ITEM_TASK)) {
                GameTaskTabFragment gameTaskTabFragment = this.gameTaskTabFragment;
                if (gameTaskTabFragment == null) {
                    this.gameTaskTabFragment = new GameTaskTabFragment();
                    GameTaskTabFragment gameTaskTabFragment2 = this.gameTaskTabFragment;
                    if (gameTaskTabFragment2 != null) {
                        beginTransaction.add(R.id.fl_content, gameTaskTabFragment2);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (gameTaskTabFragment != null) {
                    beginTransaction.show(gameTaskTabFragment);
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
                MineTabFragment mineTabFragment = this.mineTabFragment;
                if (mineTabFragment == null) {
                    this.mineTabFragment = new MineTabFragment();
                    MineTabFragment mineTabFragment2 = this.mineTabFragment;
                    if (mineTabFragment2 != null) {
                        beginTransaction.add(R.id.fl_content, mineTabFragment2);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else if (mineTabFragment != null) {
                    beginTransaction.show(mineTabFragment);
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
            ImageView iv_live = (ImageView) _$_findCachedViewById(R$id.iv_live);
            Intrinsics.checkExpressionValueIsNotNull(iv_live, "iv_live");
            iv_live.setSelected(true);
            TextView tv_live = (TextView) _$_findCachedViewById(R$id.tv_live);
            Intrinsics.checkExpressionValueIsNotNull(tv_live, "tv_live");
            tv_live.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_live)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_RECHARGE)) {
            ImageView iv_recharge = (ImageView) _$_findCachedViewById(R$id.iv_recharge);
            Intrinsics.checkExpressionValueIsNotNull(iv_recharge, "iv_recharge");
            iv_recharge.setSelected(true);
            TextView tv_recharge = (TextView) _$_findCachedViewById(R$id.tv_recharge);
            Intrinsics.checkExpressionValueIsNotNull(tv_recharge, "tv_recharge");
            tv_recharge.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_recharge)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_CINEMA)) {
            ImageView iv_cinema = (ImageView) _$_findCachedViewById(R$id.iv_cinema);
            Intrinsics.checkExpressionValueIsNotNull(iv_cinema, "iv_cinema");
            iv_cinema.setSelected(true);
            TextView tv_cinema = (TextView) _$_findCachedViewById(R$id.tv_cinema);
            Intrinsics.checkExpressionValueIsNotNull(tv_cinema, "tv_cinema");
            tv_cinema.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_cinema)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_TASK)) {
            ImageView iv_task = (ImageView) _$_findCachedViewById(R$id.iv_task);
            Intrinsics.checkExpressionValueIsNotNull(iv_task, "iv_task");
            iv_task.setSelected(true);
            TextView tv_task = (TextView) _$_findCachedViewById(R$id.tv_task);
            Intrinsics.checkExpressionValueIsNotNull(tv_task, "tv_task");
            tv_task.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_task)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_GAME)) {
            ImageView iv_game = (ImageView) _$_findCachedViewById(R$id.iv_game);
            Intrinsics.checkExpressionValueIsNotNull(iv_game, "iv_game");
            iv_game.setSelected(true);
            TextView tv_game = (TextView) _$_findCachedViewById(R$id.tv_game);
            Intrinsics.checkExpressionValueIsNotNull(tv_game, "tv_game");
            tv_game.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_game)).startAnimation(this.tabAnimation);
        } else if (Intrinsics.areEqual(str, TAB_ITEM_MINE)) {
            ImageView iv_mine = (ImageView) _$_findCachedViewById(R$id.iv_mine);
            Intrinsics.checkExpressionValueIsNotNull(iv_mine, "iv_mine");
            iv_mine.setSelected(true);
            TextView tv_mine = (TextView) _$_findCachedViewById(R$id.tv_mine);
            Intrinsics.checkExpressionValueIsNotNull(tv_mine, "tv_mine");
            tv_mine.setSelected(true);
            ((ImageView) _$_findCachedViewById(R$id.iv_mine)).startAnimation(this.tabAnimation);
        }
    }

    private final void clearTabStatus() {
        ImageView iv_live = (ImageView) _$_findCachedViewById(R$id.iv_live);
        Intrinsics.checkExpressionValueIsNotNull(iv_live, "iv_live");
        iv_live.setSelected(false);
        TextView tv_live = (TextView) _$_findCachedViewById(R$id.tv_live);
        Intrinsics.checkExpressionValueIsNotNull(tv_live, "tv_live");
        tv_live.setSelected(false);
        ImageView iv_recharge = (ImageView) _$_findCachedViewById(R$id.iv_recharge);
        Intrinsics.checkExpressionValueIsNotNull(iv_recharge, "iv_recharge");
        iv_recharge.setSelected(false);
        TextView tv_recharge = (TextView) _$_findCachedViewById(R$id.tv_recharge);
        Intrinsics.checkExpressionValueIsNotNull(tv_recharge, "tv_recharge");
        tv_recharge.setSelected(false);
        ImageView iv_cinema = (ImageView) _$_findCachedViewById(R$id.iv_cinema);
        Intrinsics.checkExpressionValueIsNotNull(iv_cinema, "iv_cinema");
        iv_cinema.setSelected(false);
        TextView tv_cinema = (TextView) _$_findCachedViewById(R$id.tv_cinema);
        Intrinsics.checkExpressionValueIsNotNull(tv_cinema, "tv_cinema");
        tv_cinema.setSelected(false);
        ImageView iv_task = (ImageView) _$_findCachedViewById(R$id.iv_task);
        Intrinsics.checkExpressionValueIsNotNull(iv_task, "iv_task");
        iv_task.setSelected(false);
        TextView tv_task = (TextView) _$_findCachedViewById(R$id.tv_task);
        Intrinsics.checkExpressionValueIsNotNull(tv_task, "tv_task");
        tv_task.setSelected(false);
        ImageView iv_game = (ImageView) _$_findCachedViewById(R$id.iv_game);
        Intrinsics.checkExpressionValueIsNotNull(iv_game, "iv_game");
        iv_game.setSelected(false);
        TextView tv_game = (TextView) _$_findCachedViewById(R$id.tv_game);
        Intrinsics.checkExpressionValueIsNotNull(tv_game, "tv_game");
        tv_game.setSelected(false);
        ImageView iv_mine = (ImageView) _$_findCachedViewById(R$id.iv_mine);
        Intrinsics.checkExpressionValueIsNotNull(iv_mine, "iv_mine");
        iv_mine.setSelected(false);
        TextView tv_mine = (TextView) _$_findCachedViewById(R$id.tv_mine);
        Intrinsics.checkExpressionValueIsNotNull(tv_mine, "tv_mine");
        tv_mine.setSelected(false);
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
        RechargeTabFragment rechargeTabFragment = this.rechargeTabFragment;
        if (rechargeTabFragment != null) {
            if (rechargeTabFragment == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (rechargeTabFragment.isVisible()) {
                RechargeTabFragment rechargeTabFragment2 = this.rechargeTabFragment;
                if (rechargeTabFragment2 != null) {
                    beginTransaction.hide(rechargeTabFragment2);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
        CinemaHomeFragment cinemaHomeFragment = this.cinemaHomeFragment;
        if (cinemaHomeFragment != null) {
            if (cinemaHomeFragment == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (cinemaHomeFragment.isVisible()) {
                CinemaHomeFragment cinemaHomeFragment2 = this.cinemaHomeFragment;
                if (cinemaHomeFragment2 != null) {
                    beginTransaction.hide(cinemaHomeFragment2);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        }
        GameTaskTabFragment gameTaskTabFragment = this.gameTaskTabFragment;
        if (gameTaskTabFragment != null) {
            if (gameTaskTabFragment == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (gameTaskTabFragment.isVisible()) {
                GameTaskTabFragment gameTaskTabFragment2 = this.gameTaskTabFragment;
                if (gameTaskTabFragment2 != null) {
                    beginTransaction.hide(gameTaskTabFragment2);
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
        MineTabFragment mineTabFragment = this.mineTabFragment;
        if (mineTabFragment != null) {
            if (mineTabFragment == null) {
                Intrinsics.throwNpe();
                throw null;
            } else if (mineTabFragment.isVisible()) {
                MineTabFragment mineTabFragment2 = this.mineTabFragment;
                if (mineTabFragment2 != null) {
                    beginTransaction.hide(mineTabFragment2);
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        TimerTaskUtil.getInstance().onStop();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.exitApp) {
            AppManager.getAppManager().exitApp();
            return;
        }
        ToastUtil.showCenterToast((int) R.string.app_exit);
        this.exitApp = true;
        DataUploadUtil.uploadUseTime();
        TimerTaskUtil.getInstance().onStart(2, new TimerTaskUtil.TimeTask() { // from class: com.one.tomato.mvp.ui.main.MainTabActivity$onBackPressed$1
            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void position(int i) {
            }

            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void stop() {
                MainTabActivity.this.exitApp = false;
            }
        });
    }

    private final void queryMyMessage() {
        ApiImplService.Companion.getApiImplService().queryMyMessage(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).subscribe(new ApiDisposableObserver<String>() { // from class: com.one.tomato.mvp.ui.main.MainTabActivity$queryMyMessage$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(String str) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int i = jSONObject.getInt("1");
                    int i2 = jSONObject.getInt("2");
                    int i3 = jSONObject.getInt("4");
                    int i4 = jSONObject.getInt("6");
                    int i5 = jSONObject.getInt("8");
                    int i6 = jSONObject.getInt("9");
                    int i7 = i + i2 + i3 + i4 + i5 + i6 + jSONObject.getInt("10") + jSONObject.getInt("3");
                    if (i7 != 0) {
                        BaseApplication.setIsMyMessageHave(i7);
                        View main_red_point = MainTabActivity.this._$_findCachedViewById(R$id.main_red_point);
                        Intrinsics.checkExpressionValueIsNotNull(main_red_point, "main_red_point");
                        main_red_point.setVisibility(0);
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    private final void showForceAdNoticeDialog() {
        ArrayList<AdPage> adPage;
        if (!PreferencesUtil.getInstance().getBoolean("need_upgrade") && (adPage = DBUtil.getAdPage(Ad.TYPE_FORCE)) != null && (!adPage.isEmpty())) {
            new MainImgNoticeDialog(getMContext(), adPage.get(0));
        }
    }

    public final void clickAD() {
        this.adUtil.clickAd(this.page);
    }
}
