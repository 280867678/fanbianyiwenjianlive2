package com.one.tomato.mvp.ui.mine.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.design.widget.AppBarLayout;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.MineItem;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.entity.event.LookTimeBeanEvent;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.ui.agent.view.AgentHtmlActivity;
import com.one.tomato.mvp.ui.cinema.view.MyCinnemaCollectActivity;
import com.one.tomato.mvp.ui.download.view.VideoDownloadActivity;
import com.one.tomato.mvp.ui.feedback.view.FeedbackEnterActivity;
import com.one.tomato.mvp.ui.login.view.LoginActivity;
import com.one.tomato.mvp.ui.mine.adapter.MineGridAdapter;
import com.one.tomato.mvp.ui.vip.ui.VipActivity;
import com.one.tomato.thirdpart.pictureselector.FullyGridLayoutManager;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.one.tomato.ui.income.IncomeCenterActivity;
import com.one.tomato.ui.messge.ui.MessageEnterActivity;
import com.one.tomato.ui.mine.MyShareActivity;
import com.one.tomato.ui.mine.PersonInfoActivity;
import com.one.tomato.ui.recharge.RechargeActivity;
import com.one.tomato.ui.recharge.RechargeExGameActivity;
import com.one.tomato.ui.setting.AboutActivity;
import com.one.tomato.ui.setting.SettingActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.ViewUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.utils.post.VideoPlayCountUtils;
import com.one.tomato.widget.MineCustomItemLayout;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MineTabFragment.kt */
/* loaded from: classes3.dex */
public final class MineTabFragment extends MvpBaseFragment<IBaseView, MvpBasePresenter<IBaseView>> {
    private HashMap _$_findViewCache;
    private boolean isHide018;
    private Disposable lookTimeDisposable;
    private MineGridAdapter mineGridAdapter;
    private UserInfo userInfo;

    static {
        new Companion(null);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.fragment_tab_mine;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ MineGridAdapter access$getMineGridAdapter$p(MineTabFragment mineTabFragment) {
        MineGridAdapter mineGridAdapter = mineTabFragment.mineGridAdapter;
        if (mineGridAdapter != null) {
            return mineGridAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mineGridAdapter");
        throw null;
    }

    /* compiled from: MineTabFragment.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        BaseApplication application = BaseApplication.getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "BaseApplication.getApplication()");
        this.isHide018 = Intrinsics.areEqual(application.getApkChannelId(), "018");
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        registerRxBus();
        addListener();
        initMineGridAdapter();
    }

    private final void addListener() {
        ((ImageView) _$_findCachedViewById(R$id.iv_setting)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                mContext = MineTabFragment.this.getMContext();
                SettingActivity.startActivity(mContext);
            }
        });
        ((ImageView) _$_findCachedViewById(R$id.iv_head)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                if (!MineTabFragment.this.startLoginActivity()) {
                    mContext = MineTabFragment.this.getMContext();
                    PersonInfoActivity.startActivity(mContext, "mine");
                }
            }
        });
        ((TextView) _$_findCachedViewById(R$id.tv_nick)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                if (!MineTabFragment.this.startLoginActivity()) {
                    mContext = MineTabFragment.this.getMContext();
                    PersonInfoActivity.startActivity(mContext, "mine");
                }
            }
        });
        ((ImageView) _$_findCachedViewById(R$id.iv_edit)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                if (!MineTabFragment.this.startLoginActivity()) {
                    mContext = MineTabFragment.this.getMContext();
                    PersonInfoActivity.startActivity(mContext, "mine");
                }
            }
        });
        ((TextView) _$_findCachedViewById(R$id.tv_login)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                LoginActivity.Companion companion = LoginActivity.Companion;
                mContext = MineTabFragment.this.getMContext();
                if (mContext != null) {
                    companion.startActivity(mContext);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        });
        ((ImageView) _$_findCachedViewById(R$id.iv_message)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                TextView tv_message_tip = (TextView) MineTabFragment.this._$_findCachedViewById(R$id.tv_message_tip);
                Intrinsics.checkExpressionValueIsNotNull(tv_message_tip, "tv_message_tip");
                tv_message_tip.setVisibility(8);
                BaseApplication.setIsMyMessageHave(0);
                mContext = MineTabFragment.this.getMContext();
                MessageEnterActivity.startActivity(mContext);
            }
        });
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_collect)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                MyCinnemaCollectActivity.Companion companion = MyCinnemaCollectActivity.Companion;
                mContext = MineTabFragment.this.getMContext();
                companion.startAct(mContext);
            }
        });
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_opinion)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                mContext = MineTabFragment.this.getMContext();
                FeedbackEnterActivity.startActivity(mContext);
            }
        });
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_potato)).setOnClickListener(MineTabFragment$addListener$9.INSTANCE);
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_tomato)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                mContext = MineTabFragment.this.getMContext();
                AboutActivity.startActivity(mContext);
            }
        });
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_exchange)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                mContext = MineTabFragment.this.getMContext();
                MyExchangeActivity.startActivity(mContext);
            }
        });
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_vip)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                VipActivity.Companion companion = VipActivity.Companion;
                mContext = MineTabFragment.this.getMContext();
                if (mContext != null) {
                    companion.startActivity(mContext);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        });
        ((RelativeLayout) _$_findCachedViewById(R$id.rl_share_app)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                mContext = MineTabFragment.this.getMContext();
                MyShareActivity.startActivity(mContext);
            }
        });
        ((RelativeLayout) _$_findCachedViewById(R$id.rl_market_center)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Context mContext;
                AgentHtmlActivity.Companion companion = AgentHtmlActivity.Companion;
                mContext = MineTabFragment.this.getMContext();
                if (mContext != null) {
                    companion.startAct(mContext);
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
        });
        ((AppBarLayout) _$_findCachedViewById(R$id.appbar_layout)).addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$15
            @Override // android.support.design.widget.AppBarLayout.OnOffsetChangedListener, android.support.design.widget.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                Intrinsics.checkExpressionValueIsNotNull(appBarLayout, "appBarLayout");
                int totalScrollRange = (int) (255 * ((-i) / appBarLayout.getTotalScrollRange()));
                int argb = Color.argb(totalScrollRange, 255, 255, 255);
                int argb2 = Color.argb(totalScrollRange, 0, 0, 0);
                if (i == 0) {
                    ((ConstraintLayout) MineTabFragment.this._$_findCachedViewById(R$id.cl_title)).setBackgroundColor(MineTabFragment.this.getResources().getColor(R.color.transparent));
                    ((TextView) MineTabFragment.this._$_findCachedViewById(R$id.tv_title)).setTextColor(MineTabFragment.this.getResources().getColor(R.color.transparent));
                    return;
                }
                ((ConstraintLayout) MineTabFragment.this._$_findCachedViewById(R$id.cl_title)).setBackgroundColor(argb);
                ((TextView) MineTabFragment.this._$_findCachedViewById(R$id.tv_title)).setTextColor(argb2);
            }
        });
    }

    private final void initMineGridAdapter() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MineItem(R.drawable.my_live, AppUtil.getString(R.string.my_live), "live"));
        arrayList.add(new MineItem(R.drawable.my_purse, AppUtil.getString(R.string.my_money_beg), "recharge"));
        if (!this.isHide018) {
            arrayList.add(new MineItem(R.drawable.my_income, AppUtil.getString(R.string.my_income), ConstantUtils.RANK_TYPE_INCOME));
            arrayList.add(new MineItem(R.drawable.my_exchange, AppUtil.getString(R.string.recharge_ex), "exchange"));
        }
        FullyGridLayoutManager fullyGridLayoutManager = new FullyGridLayoutManager(getMContext(), 4);
        RecyclerView recyclerView_my = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_my);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView_my, "recyclerView_my");
        recyclerView_my.setLayoutManager(fullyGridLayoutManager);
        Context mContext = getMContext();
        if (mContext != null) {
            RecyclerView recyclerView_my2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_my);
            Intrinsics.checkExpressionValueIsNotNull(recyclerView_my2, "recyclerView_my");
            this.mineGridAdapter = new MineGridAdapter(mContext, arrayList, recyclerView_my2);
            RecyclerView recyclerView_my3 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_my);
            Intrinsics.checkExpressionValueIsNotNull(recyclerView_my3, "recyclerView_my");
            MineGridAdapter mineGridAdapter = this.mineGridAdapter;
            if (mineGridAdapter != null) {
                recyclerView_my3.setAdapter(mineGridAdapter);
                MineGridAdapter mineGridAdapter2 = this.mineGridAdapter;
                if (mineGridAdapter2 != null) {
                    mineGridAdapter2.setEnableLoadMore(false);
                    MineGridAdapter mineGridAdapter3 = this.mineGridAdapter;
                    if (mineGridAdapter3 != null) {
                        mineGridAdapter3.setOnMineGridAdapterListener(new MineGridAdapter.MineGridAdapterListener() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$initMineGridAdapter$1
                            @Override // com.one.tomato.mvp.ui.mine.adapter.MineGridAdapter.MineGridAdapterListener
                            public void onItemClick(int i) {
                                Context mContext2;
                                Context mContext3;
                                Context mContext4;
                                Context mContext5;
                                Context mContext6;
                                MineItem item = MineTabFragment.access$getMineGridAdapter$p(MineTabFragment.this).getItem(i);
                                String str = item != null ? item.tag : null;
                                if (str != null) {
                                    switch (str.hashCode()) {
                                        case -1184259671:
                                            if (str.equals(ConstantUtils.RANK_TYPE_INCOME)) {
                                                IncomeCenterActivity.Companion companion = IncomeCenterActivity.Companion;
                                                mContext2 = MineTabFragment.this.getMContext();
                                                if (mContext2 != null) {
                                                    companion.startActivity(mContext2);
                                                    return;
                                                } else {
                                                    Intrinsics.throwNpe();
                                                    throw null;
                                                }
                                            } else {
                                                return;
                                            }
                                        case -806191449:
                                            if (str.equals("recharge")) {
                                                RechargeActivity.Companion companion2 = RechargeActivity.Companion;
                                                mContext3 = MineTabFragment.this.getMContext();
                                                if (mContext3 != null) {
                                                    companion2.startActivity(mContext3);
                                                    return;
                                                } else {
                                                    Intrinsics.throwNpe();
                                                    throw null;
                                                }
                                            } else {
                                                return;
                                            }
                                        case 3322092:
                                            if (str.equals("live")) {
                                                TomatoLiveSDKUtils singleton = TomatoLiveSDKUtils.getSingleton();
                                                mContext4 = MineTabFragment.this.getMContext();
                                                singleton.startMyLiveActivity(mContext4);
                                                return;
                                            }
                                            return;
                                        case 94416770:
                                            if (str.equals("cache")) {
                                                VideoDownloadActivity.Companion companion3 = VideoDownloadActivity.Companion;
                                                mContext5 = MineTabFragment.this.getMContext();
                                                if (mContext5 != null) {
                                                    companion3.startActivity(mContext5);
                                                    return;
                                                } else {
                                                    Intrinsics.throwNpe();
                                                    throw null;
                                                }
                                            } else {
                                                return;
                                            }
                                        case 1989774883:
                                            if (str.equals("exchange")) {
                                                RechargeExGameActivity.Companion companion4 = RechargeExGameActivity.Companion;
                                                mContext6 = MineTabFragment.this.getMContext();
                                                if (mContext6 != null) {
                                                    companion4.startActivity(mContext6);
                                                    return;
                                                } else {
                                                    Intrinsics.throwNpe();
                                                    throw null;
                                                }
                                            } else {
                                                return;
                                            }
                                        default:
                                            return;
                                    }
                                }
                            }
                        });
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("mineGridAdapter");
                        throw null;
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("mineGridAdapter");
                    throw null;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mineGridAdapter");
                throw null;
            }
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!isHidden()) {
            initUserInfo();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            initUserInfo();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        if (!isHidden()) {
            initUserInfo();
        }
    }

    private final void initUserInfo() {
        String str;
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
        this.userInfo = userInfo;
        ViewGroup.LayoutParams layoutParams = null;
        if (isLogin()) {
            TextView tv_login = (TextView) _$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(tv_login, "tv_login");
            tv_login.setVisibility(8);
            ImageView iv_edit = (ImageView) _$_findCachedViewById(R$id.iv_edit);
            Intrinsics.checkExpressionValueIsNotNull(iv_edit, "iv_edit");
            iv_edit.setVisibility(0);
            TextView textView = (TextView) _$_findCachedViewById(R$id.tv_nick);
            UserInfo userInfo2 = this.userInfo;
            if (userInfo2 != null) {
                textView.setText(userInfo2.getName());
                UserInfo userInfo3 = this.userInfo;
                if (userInfo3 != null) {
                    if (userInfo3 == null) {
                        str = "";
                    } else if (userInfo3 != null) {
                        str = userInfo3.getAvatar();
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                        throw null;
                    }
                    ImageLoaderUtil.loadHeadImage(getMContext(), (ImageView) _$_findCachedViewById(R$id.iv_head), new ImageBean(str), 100, 100);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                    throw null;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            }
        } else {
            TextView tv_login2 = (TextView) _$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(tv_login2, "tv_login");
            tv_login2.setVisibility(0);
            ImageView iv_edit2 = (ImageView) _$_findCachedViewById(R$id.iv_edit);
            Intrinsics.checkExpressionValueIsNotNull(iv_edit2, "iv_edit");
            iv_edit2.setVisibility(8);
            ((TextView) _$_findCachedViewById(R$id.tv_nick)).setText(R.string.user_tourist);
            ((ImageView) _$_findCachedViewById(R$id.iv_head)).setImageResource(R.drawable.default_img_head);
        }
        if (Intrinsics.compare(BaseApplication.isMyMessageHave(), 0) == 1) {
            TextView tv_message_tip = (TextView) _$_findCachedViewById(R$id.tv_message_tip);
            Intrinsics.checkExpressionValueIsNotNull(tv_message_tip, "tv_message_tip");
            tv_message_tip.setVisibility(0);
        }
        if (!this.isHide018) {
            TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_look_times);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.linear_share_agent);
            if (linearLayout != null) {
                layoutParams = linearLayout.getLayoutParams();
            }
            if (layoutParams != null) {
                ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = (int) DisplayMetricsUtils.dp2px(60.0f);
                MineCustomItemLayout mineCustomItemLayout = (MineCustomItemLayout) _$_findCachedViewById(R$id.rl_collect);
                if (mineCustomItemLayout != null) {
                    mineCustomItemLayout.setVisibility(0);
                }
                MineCustomItemLayout mineCustomItemLayout2 = (MineCustomItemLayout) _$_findCachedViewById(R$id.rl_exchange);
                if (mineCustomItemLayout2 != null) {
                    mineCustomItemLayout2.setVisibility(0);
                }
                MineCustomItemLayout mineCustomItemLayout3 = (MineCustomItemLayout) _$_findCachedViewById(R$id.rl_potato);
                if (mineCustomItemLayout3 != null) {
                    mineCustomItemLayout3.setVisibility(0);
                }
                TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_desc);
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_vip);
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
            }
        } else {
            TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_share_title);
            if (textView4 != null) {
                textView4.setText(AppUtil.getString(R.string.my_share018_title));
            }
            TextView textView5 = (TextView) _$_findCachedViewById(R$id.tv_share_app_des);
            if (textView5 != null) {
                textView5.setText(AppUtil.getString(R.string.my_share018_sub_title));
            }
            TextView textView6 = (TextView) _$_findCachedViewById(R$id.tv_desc);
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            UserInfo userInfo4 = this.userInfo;
            if (userInfo4 != null) {
                String signature = userInfo4.getSignature();
                if (TextUtils.isEmpty(signature)) {
                    signature = "这个家伙很懒，什么都没留下～";
                }
                TextView textView7 = (TextView) _$_findCachedViewById(R$id.tv_desc);
                if (textView7 != null) {
                    textView7.setText(signature);
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            }
        }
        updateLookTimes();
        updateVipInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLookTimes() {
        String string = AppUtil.getString(R.string.my_free_look_time);
        VideoPlayCountUtils videoPlayCountUtils = VideoPlayCountUtils.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(videoPlayCountUtils, "VideoPlayCountUtils.getInstance()");
        if (videoPlayCountUtils.isFreePlay()) {
            String[] strArr = {string, AppUtil.getString(R.string.my_free_look_mo_limit)};
            ViewUtil.initTextViewWithSpannableString((TextView) _$_findCachedViewById(R$id.tv_look_times), strArr, new String[]{String.valueOf(getResources().getColor(R.color.text_dark)) + "", String.valueOf(getResources().getColor(R.color.colorAccent)) + ""}, new String[]{"12", "12"});
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        VideoPlayCountUtils videoPlayCountUtils2 = VideoPlayCountUtils.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(videoPlayCountUtils2, "VideoPlayCountUtils.getInstance()");
        sb.append(videoPlayCountUtils2.getRemainTimes());
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("/");
        VideoPlayCountUtils videoPlayCountUtils3 = VideoPlayCountUtils.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(videoPlayCountUtils3, "VideoPlayCountUtils.getInstance()");
        sb3.append(videoPlayCountUtils3.getFreeTimes());
        String[] strArr2 = {string, sb2, sb3.toString()};
        ViewUtil.initTextViewWithSpannableString((TextView) _$_findCachedViewById(R$id.tv_look_times), strArr2, new String[]{String.valueOf(getResources().getColor(R.color.text_dark)) + "", String.valueOf(getResources().getColor(R.color.colorAccent)) + "", String.valueOf(getResources().getColor(R.color.text_dark)) + ""}, new String[]{"12", "12", "12"});
    }

    private final void updateVipInfo() {
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
        this.userInfo = userInfo;
        UserInfo userInfo2 = this.userInfo;
        if (userInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userInfo");
            throw null;
        } else if (Intrinsics.compare(userInfo2.getVipType(), 0) == 1) {
            UserInfo userInfo3 = this.userInfo;
            if (userInfo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            } else if (userInfo3.getVipType() == 1) {
                ((TextView) _$_findCachedViewById(R$id.tv_vip_open_status)).setText(R.string.vip_package_agent);
            } else {
                TextView textView = (TextView) _$_findCachedViewById(R$id.tv_vip_open_status);
                Object[] objArr = new Object[1];
                UserInfo userInfo4 = this.userInfo;
                if (userInfo4 != null) {
                    objArr[0] = userInfo4.getExpireTime();
                    textView.setText(AppUtil.getString(R.string.vip_expire_time, objArr));
                    return;
                }
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            }
        } else {
            ((TextView) _$_findCachedViewById(R$id.tv_vip_open_status)).setText(R.string.vip_open_n);
        }
    }

    private final void registerRxBus() {
        this.lookTimeDisposable = RxBus.getDefault().toObservable(LookTimeBeanEvent.class).subscribe(new Consumer<LookTimeBeanEvent>() { // from class: com.one.tomato.mvp.ui.mine.view.MineTabFragment$registerRxBus$1
            public final void accept(LookTimeBeanEvent lookTimeBeanEvent) {
                MineTabFragment.this.updateLookTimes();
            }
        });
        RxSubscriptions.add(this.lookTimeDisposable);
    }

    private final void unRegisterRxBus() {
        RxSubscriptions.remove(this.lookTimeDisposable);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unRegisterRxBus();
    }
}
