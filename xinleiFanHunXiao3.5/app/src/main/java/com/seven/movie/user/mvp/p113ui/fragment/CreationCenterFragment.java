package com.seven.movie.user.mvp.p113ui.fragment;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonres.widget.PersonalNewView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.user.bean.CreationInfo;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.CreationCenterContract;
import com.seven.movie.user.mvp.model.entity.rep.MakeMoneyp;
import com.seven.movie.user.mvp.presenter.CreationCenterPresenter;
import com.seven.movie.user.p112di.component.DaggerCreationCenterComponent;
import com.seven.movie.user.p112di.module.CreationCenterModule;
import com.seven.movie.user.widget.CreationListView;
import com.seven.movie.user.widget.CreationStrategyView;
import com.seven.movie.user.widget.MyCreationView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.USER_CREATION_CENTER)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\bH\u0014J\b\u0010\u0012\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0014J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0014H\u0016J\b\u0010 \u001a\u00020\u0014H\u0016J\b\u0010!\u001a\u00020\u0014H\u0014J\b\u0010\"\u001a\u00020\u0014H\u0014J\b\u0010#\u001a\u00020\u0014H\u0016J\b\u0010$\u001a\u00020\u0014H\u0016J\b\u0010%\u001a\u00020\u0014H\u0016J\b\u0010&\u001a\u00020\u0014H\u0016J\b\u0010'\u001a\u00020\u0014H\u0014J\b\u0010(\u001a\u00020)H\u0014J \u0010*\u001a\u00020\u00142\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020-0,j\b\u0012\u0004\u0012\u00020-`.H\u0016J\u0010\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u000201H\u0016J\u0016\u00102\u001a\u00020\u00142\f\u0010+\u001a\b\u0012\u0004\u0012\u00020403H\u0016J\u0012\u00105\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u000106H\u0016J\u0010\u00107\u001a\u00020\u00142\u0006\u00100\u001a\u000201H\u0016J\u0010\u00108\u001a\u00020\u00142\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\bH\u0016J\b\u0010=\u001a\u00020\u0014H\u0016J\b\u0010>\u001a\u00020\u0014H\u0016J\b\u0010?\u001a\u00020\u0014H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006@"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/fragment/CreationCenterFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/user/mvp/presenter/CreationCenterPresenter;", "Lcom/seven/movie/user/mvp/contract/CreationCenterContract$View;", "Lcom/seven/movie/commonres/widget/PersonalNewView$OnCeatorListener;", "Lcom/seven/movie/user/widget/CreationStrategyView$CreationStrategyListener;", "()V", "isActivity", "", "mHandler", "Landroid/os/Handler;", "mRunnable", "Ljava/lang/Runnable;", "getMRunnable", "()Ljava/lang/Runnable;", "setMRunnable", "(Ljava/lang/Runnable;)V", "asActivity", "hasCreateAnim", "initCreatorRank", "", "initCreatorStrategy", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onDestroy", "onLeftTitleClick", "onLoadRetry", "onMostFans", "onMostLocalTycoon", "onMostMakeMoney", "onMostPopuLarity", "onRightTitleClick", "providerPageId", "", "setCreatorData", "datas", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonres/entity/MyListBean;", "Lkotlin/collections/ArrayList;", "setCreatorInfo", "data", "Lcom/seven/movie/commonservice/user/bean/CreationInfo;", "setCreatorList", "", "Lcom/seven/movie/user/mvp/model/entity/rep/MakeMoneyp;", "setData", "", "setNoRankCreationInfo", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showCreatorRank", "show", "showErrorView", "skillOnClick", "toolOnClick", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.fragment.CreationCenterFragment */
/* loaded from: classes6.dex */
public final class CreationCenterFragment extends HLWBaseFragment<CreationCenterPresenter> implements CreationCenterContract.View, PersonalNewView.OnCeatorListener, CreationStrategyView.CreationStrategyListener {
    private HashMap _$_findViewCache;
    private boolean isActivity;
    private Handler mHandler = new Handler();
    @Nullable
    private Runnable mRunnable = new Runnable() { // from class: com.seven.movie.user.mvp.ui.fragment.CreationCenterFragment$mRunnable$1
        @Override // java.lang.Runnable
        public final void run() {
            View contentLayout;
            contentLayout = ((HLWBaseFragment) CreationCenterFragment.this).contentLayout;
            Intrinsics.checkNotNullExpressionValue(contentLayout, "contentLayout");
            contentLayout.setVisibility(0);
            CreationCenterPresenter access$getMPresenter$p = CreationCenterFragment.access$getMPresenter$p(CreationCenterFragment.this);
            Intrinsics.checkNotNull(access$getMPresenter$p);
            access$getMPresenter$p.init(CreationCenterFragment.this.getArguments());
        }
    };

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

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean hasCreateAnim() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        return 13;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static final /* synthetic */ CreationCenterPresenter access$getMPresenter$p(CreationCenterFragment creationCenterFragment) {
        return (CreationCenterPresenter) creationCenterFragment.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCreationCenterComponent.builder().appComponent(appComponent).creationCenterModule(new CreationCenterModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5753R.C5760layout.fragment_creation_center, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…center, container, false)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        super.initTitleBarView();
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Intrinsics.checkNotNull(arguments);
            if (arguments.containsKey(ApiConstant.IS_ACTIVITY)) {
                Bundle arguments2 = getArguments();
                Intrinsics.checkNotNull(arguments2);
                this.isActivity = arguments2.getBoolean(ApiConstant.IS_ACTIVITY);
            }
        }
        if (this.isActivity) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("创作中心", ConstantUtils.PLACEHOLDER_STR_ONE);
        } else {
            this.mTitleBarView.hasTitleAndRTxt("创作中心", ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
        Drawable drawable = ContextCompat.getDrawable(this.mContext, C5753R.mipmap.common_nav_upload_black);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getActivity(), 24.0f);
        Intrinsics.checkNotNull(drawable);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable2(drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        if (StartActivityUtils.isLogin()) {
            StartActivityUtils.upload();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLeftTitleClick() {
        if (this.isActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            activity.finish();
            return;
        }
        super.onLeftTitleClick();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initCreatorRank();
        initCreatorStrategy();
    }

    private final void initCreatorRank() {
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_info)).setBackgroundColor(ContextCompat.getColor(this.mContext, C5753R.C5756color.public_white));
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_info)).setCreatorTitleView();
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_info)).showLine(false);
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_info)).setTvTitle("创作排行榜");
    }

    @Override // com.seven.movie.user.mvp.contract.CreationCenterContract.View
    public void showCreatorRank(boolean z) {
        PersonalNewView pnv_info = (PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_info);
        Intrinsics.checkNotNullExpressionValue(pnv_info, "pnv_info");
        pnv_info.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.CreationCenterContract.View
    public void setNoRankCreationInfo(@NotNull CreationInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((MyCreationView) _$_findCachedViewById(C5753R.C5758id.mcv_info)).setNoRankCreationInfo(data);
        showCreatorRank(false);
    }

    private final void initCreatorStrategy() {
        ((CreationStrategyView) _$_findCachedViewById(C5753R.C5758id.csv_info)).setCreationStrategyOnClick(this);
    }

    @Override // com.seven.movie.user.mvp.contract.CreationCenterContract.View
    public void setCreatorData(@NotNull ArrayList<MyListBean> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_info)).setData(datas);
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_info)).setOnCreatorListener(this);
    }

    @Override // com.seven.movie.user.mvp.contract.CreationCenterContract.View
    public void setCreatorList(@NotNull List<? extends MakeMoneyp> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        ((CreationListView) _$_findCachedViewById(C5753R.C5758id.clv_info)).setData(datas);
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnCeatorListener
    public void onMostMakeMoney() {
        Bundle bundle = new Bundle();
        bundle.putString(RouterHub.UserComponent.ARGS_RANK_TYPE, ApiConstant.CREATOR_RANK_TYPE.MAKE_MONEY);
        Utils.navigation(getActivity(), RouterHub.USER_CREATOR_MOST, bundle);
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnCeatorListener
    public void onMostLocalTycoon() {
        Bundle bundle = new Bundle();
        bundle.putString(RouterHub.UserComponent.ARGS_RANK_TYPE, ApiConstant.CREATOR_RANK_TYPE.CONSUMER);
        Utils.navigation(getActivity(), RouterHub.USER_CREATOR_MOST, bundle);
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnCeatorListener
    public void onMostFans() {
        Bundle bundle = new Bundle();
        bundle.putString(RouterHub.UserComponent.ARGS_RANK_TYPE, ApiConstant.CREATOR_RANK_TYPE.FANS);
        Utils.navigation(getActivity(), RouterHub.USER_CREATOR_MOST, bundle);
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnCeatorListener
    public void onMostPopuLarity() {
        Bundle bundle = new Bundle();
        bundle.putString(RouterHub.UserComponent.ARGS_RANK_TYPE, ApiConstant.CREATOR_RANK_TYPE.POPULARITY);
        Utils.navigation(getActivity(), RouterHub.USER_CREATOR_MOST, bundle);
    }

    @Override // com.seven.movie.user.mvp.contract.CreationCenterContract.View
    public void setCreatorInfo(@NotNull CreationInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((MyCreationView) _$_findCachedViewById(C5753R.C5758id.mcv_info)).setNoRankCreationInfo(data);
        showCreatorRank(true);
    }

    @Override // com.seven.movie.user.widget.CreationStrategyView.CreationStrategyListener
    public void toolOnClick() {
        Utils.navigation(getActivity(), RouterHub.USER_EDITING_TOOLS);
    }

    @Override // com.seven.movie.user.widget.CreationStrategyView.CreationStrategyListener
    public void skillOnClick() {
        Utils.navigation(getActivity(), RouterHub.USER_EDITING_SKILL);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        View contentLayout = this.contentLayout;
        Intrinsics.checkNotNullExpressionValue(contentLayout, "contentLayout");
        contentLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        showLoadingView();
        Handler handler = this.mHandler;
        Runnable runnable = this.mRunnable;
        Intrinsics.checkNotNull(runnable);
        handler.postDelayed(runnable, 1000L);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            Intrinsics.checkNotNull(runnable);
            handler.removeCallbacks(runnable);
        }
    }

    @Nullable
    public final Runnable getMRunnable() {
        return this.mRunnable;
    }

    public final void setMRunnable(@Nullable Runnable runnable) {
        this.mRunnable = runnable;
    }
}
