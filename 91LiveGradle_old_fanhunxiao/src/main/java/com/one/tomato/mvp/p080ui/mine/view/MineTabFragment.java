package com.one.tomato.mvp.p080ui.mine.view;

import android.content.Context;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.design.widget.AppBarLayout;
import android.support.p005v7.widget.RecyclerView;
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
import com.one.tomato.entity.event.LookTimeBeanEvent;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.p080ui.mine.adapter.MineGridAdapter;
import com.one.tomato.thirdpart.pictureselector.FullyGridLayoutManager;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.ViewUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.utils.post.VideoPlayCountUtils;
import com.one.tomato.widget.MineCustomItemLayout;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment */
/* compiled from: MineTabFragment.kt */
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ MineGridAdapter access$getMineGridAdapter$p(MineTabFragment mineTabFragment) {
        MineGridAdapter mineGridAdapter2 = mineTabFragment.mineGridAdapter;
        if (mineGridAdapter2 != null) {
            return mineGridAdapter2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mineGridAdapter");
        throw null;
    }

    /* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$Companion */
    /* compiled from: MineTabFragment.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.p002v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(layoutInflater, "inflater");
        return super.onCreateView(layoutInflater, viewGroup, bundle);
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
        ((ImageView) _$_findCachedViewById(R$id.iv_setting)).setOnClickListener(new MineTabFragment$addListener$1(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_head)).setOnClickListener(new MineTabFragment$addListener$2(this));
        ((TextView) _$_findCachedViewById(R$id.tv_nick)).setOnClickListener(new MineTabFragment$addListener$3(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_edit)).setOnClickListener(new MineTabFragment$addListener$4(this));
        ((TextView) _$_findCachedViewById(R$id.tv_login)).setOnClickListener(new MineTabFragment$addListener$5(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_message)).setOnClickListener(new MineTabFragment$addListener$6(this));
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_collect)).setOnClickListener(new MineTabFragment$addListener$7(this));
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_opinion)).setOnClickListener(new MineTabFragment$addListener$8(this));
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_potato)).setOnClickListener(MineTabFragment$addListener$9.INSTANCE);
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_tomato)).setOnClickListener(new MineTabFragment$addListener$10(this));
        ((MineCustomItemLayout) _$_findCachedViewById(R$id.rl_exchange)).setOnClickListener(new MineTabFragment$addListener$11(this));
        ((ConstraintLayout) _$_findCachedViewById(R$id.cl_vip)).setOnClickListener(new MineTabFragment$addListener$12(this));
        ((RelativeLayout) _$_findCachedViewById(R$id.rl_share_app)).setOnClickListener(new MineTabFragment$addListener$13(this));
        ((RelativeLayout) _$_findCachedViewById(R$id.rl_market_center)).setOnClickListener(new MineTabFragment$addListener$14(this));
        ((AppBarLayout) _$_findCachedViewById(R$id.appbar_layout)).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new MineTabFragment$addListener$15(this));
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
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_my);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView_my");
        recyclerView.setLayoutManager(fullyGridLayoutManager);
        Context mContext = getMContext();
        if (mContext != null) {
            RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_my);
            Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView_my");
            this.mineGridAdapter = new MineGridAdapter(mContext, arrayList, recyclerView2);
            RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView_my);
            Intrinsics.checkExpressionValueIsNotNull(recyclerView3, "recyclerView_my");
            MineGridAdapter mineGridAdapter2 = this.mineGridAdapter;
            if (mineGridAdapter2 != null) {
                recyclerView3.setAdapter(mineGridAdapter2);
                MineGridAdapter mineGridAdapter3 = this.mineGridAdapter;
                if (mineGridAdapter3 != null) {
                    mineGridAdapter3.setEnableLoadMore(false);
                    MineGridAdapter mineGridAdapter4 = this.mineGridAdapter;
                    if (mineGridAdapter4 != null) {
                        mineGridAdapter4.setOnMineGridAdapterListener(new MineTabFragment$initMineGridAdapter$1(this));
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (!isHidden()) {
            initUserInfo();
        }
    }

    @Override // android.support.p002v4.app.Fragment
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
        UserInfo userInfo2 = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "DBUtil.getUserInfo()");
        this.userInfo = userInfo2;
        ViewGroup.LayoutParams layoutParams = null;
        if (isLogin()) {
            TextView textView = (TextView) _$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView, "tv_login");
            textView.setVisibility(8);
            ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_edit);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "iv_edit");
            imageView.setVisibility(0);
            TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_nick);
            UserInfo userInfo3 = this.userInfo;
            if (userInfo3 != null) {
                textView2.setText(userInfo3.getName());
                UserInfo userInfo4 = this.userInfo;
                if (userInfo4 != null) {
                    if (userInfo4 == null) {
                        str = "";
                    } else if (userInfo4 != null) {
                        str = userInfo4.getAvatar();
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
            TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView3, "tv_login");
            textView3.setVisibility(0);
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.iv_edit);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "iv_edit");
            imageView2.setVisibility(8);
            ((TextView) _$_findCachedViewById(R$id.tv_nick)).setText(R.string.user_tourist);
            ((ImageView) _$_findCachedViewById(R$id.iv_head)).setImageResource(R.drawable.default_img_head);
        }
        if (Intrinsics.compare(BaseApplication.isMyMessageHave(), 0) == 1) {
            TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_message_tip);
            Intrinsics.checkExpressionValueIsNotNull(textView4, "tv_message_tip");
            textView4.setVisibility(0);
        }
        if (!this.isHide018) {
            TextView textView5 = (TextView) _$_findCachedViewById(R$id.tv_look_times);
            if (textView5 != null) {
                textView5.setVisibility(0);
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
                TextView textView6 = (TextView) _$_findCachedViewById(R$id.tv_desc);
                if (textView6 != null) {
                    textView6.setVisibility(8);
                }
                ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_vip);
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
            }
        } else {
            TextView textView7 = (TextView) _$_findCachedViewById(R$id.tv_share_title);
            if (textView7 != null) {
                textView7.setText(AppUtil.getString(R.string.my_share018_title));
            }
            TextView textView8 = (TextView) _$_findCachedViewById(R$id.tv_share_app_des);
            if (textView8 != null) {
                textView8.setText(AppUtil.getString(R.string.my_share018_sub_title));
            }
            TextView textView9 = (TextView) _$_findCachedViewById(R$id.tv_desc);
            if (textView9 != null) {
                textView9.setVisibility(0);
            }
            UserInfo userInfo5 = this.userInfo;
            if (userInfo5 != null) {
                String signature = userInfo5.getSignature();
                if (TextUtils.isEmpty(signature)) {
                    signature = "这个家伙很懒，什么都没留下～";
                }
                TextView textView10 = (TextView) _$_findCachedViewById(R$id.tv_desc);
                if (textView10 != null) {
                    textView10.setText(signature);
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            }
        }
        updateLookTimes();
        updateVipInfo();
    }

    /* access modifiers changed from: private */
    public final void updateLookTimes() {
        String string = AppUtil.getString(R.string.my_free_look_time);
        VideoPlayCountUtils instance = VideoPlayCountUtils.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "VideoPlayCountUtils.getInstance()");
        if (instance.isFreePlay()) {
            String[] strArr = {string, AppUtil.getString(R.string.my_free_look_mo_limit)};
            ViewUtil.initTextViewWithSpannableString((TextView) _$_findCachedViewById(R$id.tv_look_times), strArr, new String[]{String.valueOf(getResources().getColor(R.color.text_dark)) + "", String.valueOf(getResources().getColor(R.color.colorAccent)) + ""}, new String[]{"12", "12"});
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        VideoPlayCountUtils instance2 = VideoPlayCountUtils.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance2, "VideoPlayCountUtils.getInstance()");
        sb.append(instance2.getRemainTimes());
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("/");
        VideoPlayCountUtils instance3 = VideoPlayCountUtils.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance3, "VideoPlayCountUtils.getInstance()");
        sb3.append(instance3.getFreeTimes());
        String[] strArr2 = {string, sb2, sb3.toString()};
        ViewUtil.initTextViewWithSpannableString((TextView) _$_findCachedViewById(R$id.tv_look_times), strArr2, new String[]{String.valueOf(getResources().getColor(R.color.text_dark)) + "", String.valueOf(getResources().getColor(R.color.colorAccent)) + "", String.valueOf(getResources().getColor(R.color.text_dark)) + ""}, new String[]{"12", "12", "12"});
    }

    private final void updateVipInfo() {
        UserInfo userInfo2 = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "DBUtil.getUserInfo()");
        this.userInfo = userInfo2;
        UserInfo userInfo3 = this.userInfo;
        if (userInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userInfo");
            throw null;
        } else if (Intrinsics.compare(userInfo3.getVipType(), 0) == 1) {
            UserInfo userInfo4 = this.userInfo;
            if (userInfo4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userInfo");
                throw null;
            } else if (userInfo4.getVipType() == 1) {
                ((TextView) _$_findCachedViewById(R$id.tv_vip_open_status)).setText(R.string.vip_package_agent);
            } else {
                TextView textView = (TextView) _$_findCachedViewById(R$id.tv_vip_open_status);
                Object[] objArr = new Object[1];
                UserInfo userInfo5 = this.userInfo;
                if (userInfo5 != null) {
                    objArr[0] = userInfo5.getExpireTime();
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
        this.lookTimeDisposable = RxBus.getDefault().toObservable(LookTimeBeanEvent.class).subscribe(new MineTabFragment$registerRxBus$1(this));
        RxSubscriptions.add(this.lookTimeDisposable);
    }

    private final void unRegisterRxBus() {
        RxSubscriptions.remove(this.lookTimeDisposable);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        unRegisterRxBus();
    }
}
