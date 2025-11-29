package com.seven.movie.common.base;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.mvp.IView;
import com.jess.arms.mvp.IView$-CC;
import com.seven.movie.common.R;
import com.seven.movie.common.utils.ShowToast;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.widget.TitleBarView;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonservice.ad.service.NoticeBizService;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

public abstract class HLWBaseFragment<P extends IPresenter> extends BaseFragment<P> implements IView, ImmersionOwner {
    protected View contentLayout;
    protected LinearLayout llBaseContains;
    protected LoadingDialog loadingDialog;
    protected Holder mGloadingHolder;
    protected ImmersionProxy mImmersionProxy = new ImmersionProxy(this);
    protected NoticeBizService mNoticeBizService;
    protected TitleTheme mTitleBarView;
    protected boolean noticeShowed = false;
    protected View rootView;
    protected View titleView;
    protected Unbinder unbinder;

    protected boolean asActivity() {
        return false;
    }

    public boolean immersionBarEnabled() {
        return true;
    }

    public void initImmersionBar() {
    }

    protected void initTitleBarView() {
    }

    public /* synthetic */ void killMyself() {
        IView$-CC.$default$killMyself(this);
    }

    public void onLazyAfterView() {
    }

    public void onLazyBeforeView() {
    }

    protected void onLoadRetry() {
    }

    public void onPagePause() {
    }

    protected void onRightTitleClick() {
    }

    protected void onRightTitleClick(View view) {
    }

    protected int providerPageId() {
        return -1;
    }

    protected boolean providerTabPage() {
        return false;
    }

    public /* synthetic */ void showDefaultView() {
        IView$-CC.$default$showDefaultView(this);
    }

    protected boolean useEnterNewPage() {
        return false;
    }

    protected boolean useLoadingView() {
        return true;
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.rootView == null) {
            this.rootView = layoutInflater.inflate(R.layout.fragment_base, viewGroup, false);
            this.rootView.setClickable(true);
            this.llBaseContains = (LinearLayout) this.rootView.findViewById(R.id.ll_base_contains);
            if (asActivity()) {
                this.mTitleBarView = new TitleBarView(this.mContext);
                initTitleBarView();
                this.titleView = this.mTitleBarView.provideTitleBarView();
                if (this.titleView != null) {
                    this.llBaseContains.removeAllViews();
                    this.llBaseContains.addView(this.titleView);
                    this.mTitleBarView.setTitleThemeClick(new HLWBaseFragment$1(this));
                }
            }
            this.contentLayout = super.onCreateView(layoutInflater, viewGroup, bundle);
            this.contentLayout.setBackgroundColor(getResources().getColor(R.color.bg_color));
            this.contentLayout.setClickable(true);
            this.llBaseContains.addView(this.contentLayout, new LayoutParams(-1, -1));
            this.unbinder = ButterKnife.bind((Object) this, this.rootView);
        }
        if (useLoadingView() == null) {
            return this.rootView;
        }
        initLoadingStatusViewIfNeed();
        if (this.mGloadingHolder.getmViewType() == 2) {
            return this.rootView;
        }
        return this.mGloadingHolder.getWrapper();
    }

    public void initLoadingView() {
        this.loadingDialog = new LoadingDialog(getActivity());
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        if (i2 == 0) {
            return super.onCreateAnimation(i, z, i2);
        }
        i = AnimationUtils.loadAnimation(getActivity(), i2);
        i.setAnimationListener(new HLWBaseFragment$2(this, i2));
        return i;
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (hasCreateAnim()) {
            initWidget();
            IPresenter iPresenter = this.mPresenter;
            if (iPresenter != null) {
                iPresenter.init(getArguments());
            }
        }
        this.mImmersionProxy.onActivityCreated(bundle);
    }

    public <T extends View> T findViewById(@IdRes int i) {
        return this.rootView.findViewById(i);
    }

    public void initWidget() {
        this.mNoticeBizService = (NoticeBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_NOTICE_SERVICE);
    }

    protected void onLeftTitleClick() {
        EventBus.getDefault().post("", PLAYER_CONTAINER.BACK_ACTIVITY);
    }

    public Activity getHActivity() {
        return getActivity();
    }

    protected boolean hasCreateAnim() {
        return !asActivity();
    }

    @Subscriber(tag = "enter_new_page")
    protected void enterNewPage(PagerData pagerData) {
        if (useEnterNewPage() && getClass().getName().equals(pagerData.getRouterName()) && getClass().getName().equals(pagerData.getRouterName()) && getTag().equals(pagerData.getTag())) {
            setArguments(pagerData.getBundle());
            this.mPresenter.init(pagerData.getBundle());
        }
    }

    public void showMessage(@NonNull String str) {
        ShowToast.showShort(str);
    }

    protected void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(this.rootView).withRetry(new HLWBaseFragment$3(this));
        }
    }

    protected void initLoadingStatusViewIfNeed(View view) {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(view).withRetry(new HLWBaseFragment$4(this));
        }
    }

    public void showLoadingView() {
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showLoading();
        }
    }

    public void showEmptyView() {
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showEmpty();
        }
    }

    public void showEmptyView(String str) {
        if (this.mGloadingHolder != null) {
            LoadEntity loadEntity = new LoadEntity();
            loadEntity.emptyStr = str;
            this.mGloadingHolder.withData(loadEntity);
            showEmptyView();
        }
    }

    public void showErrorView() {
        if (this.mGloadingHolder == null) {
            return;
        }
        if (SessionManager.getDefault().isSystemStartup()) {
            this.mGloadingHolder.showLoadFailed();
        } else if (SessionManager.getDefault().getSessionUser().isYellowState()) {
            this.mGloadingHolder.showGoDownload();
        } else {
            this.mGloadingHolder.showLoadFailed();
        }
    }

    public void showNoNetworkView() {
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showNoNetwork();
        }
    }

    public void hiddenLoading() {
        this.contentLayout.setVisibility(0);
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.hiddenView();
        }
    }

    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.mImmersionProxy.setUserVisibleHint(z);
    }

    protected boolean isFragmentVisible() {
        if (isVisible()) {
            return getUserVisibleHint();
        }
        return false;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.mImmersionProxy.onCreate(bundle);
    }

    public void onResume() {
        super.onResume();
        this.mImmersionProxy.onResume();
    }

    public void onPause() {
        super.onPause();
        this.mImmersionProxy.onPause();
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.mImmersionProxy.onHiddenChanged(z);
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mImmersionProxy.onConfigurationChanged(configuration);
    }

    public void onPageResume() {
        initNoticePop();
    }

    protected void initNoticePop() {
        int providerPageId = providerPageId();
        if (providerPageId != -1) {
            if (this.mNoticeBizService != null) {
                if (!this.noticeShowed) {
                    this.noticeShowed = true;
                    if (!providerTabPage()) {
                        showNoticePop(providerPageId);
                    }
                    if (providerTabPage() && getUserVisibleHint()) {
                        showNoticePop(providerPageId);
                    }
                }
            }
        }
    }

    protected void showNoticePop(int i) {
        this.mNoticeBizService.funcPagePop(i);
        NoticePopManager.getInstance().nextNewGroupPop(getActivity());
    }

    public void onDestroy() {
        super.onDestroy();
        ImmersionProxy immersionProxy = this.mImmersionProxy;
        if (immersionProxy != null) {
            immersionProxy.onDestroy();
        }
        Unbinder unbinder = this.unbinder;
        if (unbinder != null && unbinder != Unbinder.EMPTY) {
            unbinder.unbind();
        }
    }
}
