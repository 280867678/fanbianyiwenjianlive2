package com.seven.movie.common.base;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.common.use.util.ToastUtils;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.C3954R;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonres.widget.TitleBarView;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.service.NoticeBizService;
import com.seven.movie.commonservice.p069ad.service.NoticePopManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

/* loaded from: classes.dex */
public abstract class HLWBaseFragment<P extends IPresenter> extends BaseFragment<P> implements IView, ImmersionOwner {
    protected View contentLayout;
    protected LinearLayout llBaseContains;
    protected LoadingDialog loadingDialog;
    protected Gloading.C4088Holder mGloadingHolder;
    protected NoticeBizService mNoticeBizService;
    protected TitleTheme mTitleBarView;
    protected View rootView;
    protected View titleView;
    protected Unbinder unbinder;
    protected ImmersionProxy mImmersionProxy = new ImmersionProxy(this);
    protected boolean noticeShowed = false;

    protected boolean asActivity() {
        return false;
    }

    @Override // com.seven.movie.common.base.ImmersionOwner
    public boolean immersionBarEnabled() {
        return true;
    }

    public void initImmersionBar() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initTitleBarView() {
    }

    public /* synthetic */ void killMyself() {
        IView.CC.$default$killMyself(this);
    }

    @Override // com.seven.movie.common.base.ImmersionOwner
    public void onLazyAfterView() {
    }

    @Override // com.seven.movie.common.base.ImmersionOwner
    public void onLazyBeforeView() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onLoadRetry() {
    }

    public void onPagePause() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onRightTitleClick() {
    }

    protected void onRightTitleClick(View view) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int providerPageId() {
        return -1;
    }

    protected boolean providerTabPage() {
        return false;
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showDefaultView() {
        IView.CC.$default$showDefaultView(this);
    }

    protected boolean useEnterNewPage() {
        return false;
    }

    protected boolean useLoadingView() {
        return true;
    }

    @Override // com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.rootView == null) {
            this.rootView = layoutInflater.inflate(C3954R.C3961layout.fragment_base, viewGroup, false);
            this.rootView.setClickable(true);
            this.llBaseContains = (LinearLayout) this.rootView.findViewById(C3954R.C3959id.ll_base_contains);
            if (asActivity()) {
                this.mTitleBarView = new TitleBarView(this.mContext);
                initTitleBarView();
                this.titleView = this.mTitleBarView.provideTitleBarView();
                if (this.titleView != null) {
                    this.llBaseContains.removeAllViews();
                    this.llBaseContains.addView(this.titleView);
                    this.mTitleBarView.setTitleThemeClick(new TitleTheme.TitleThemeClick() { // from class: com.seven.movie.common.base.HLWBaseFragment.1
                        @Override // com.seven.movie.commonres.widget.TitleTheme.TitleThemeClick
                        public void onLeftClick() {
                            HLWBaseFragment.this.onLeftTitleClick();
                        }

                        @Override // com.seven.movie.commonres.widget.TitleTheme.TitleThemeClick
                        public void onRightClick() {
                            HLWBaseFragment.this.onRightTitleClick();
                        }

                        @Override // com.seven.movie.commonres.widget.TitleTheme.TitleThemeClick
                        public void onRightClick(View view) {
                            HLWBaseFragment.this.onRightTitleClick(view);
                        }
                    });
                }
            }
            this.contentLayout = super.onCreateView(layoutInflater, viewGroup, bundle);
            this.contentLayout.setBackgroundColor(getResources().getColor(C3954R.C3957color.bg_color));
            this.contentLayout.setClickable(true);
            this.llBaseContains.addView(this.contentLayout, new ViewGroup.LayoutParams(-1, -1));
            this.unbinder = ButterKnife.bind(this, this.rootView);
        }
        if (!useLoadingView()) {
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

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, final int i2) {
        if (i2 == 0) {
            return super.onCreateAnimation(i, z, i2);
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(getActivity(), i2);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.seven.movie.common.base.HLWBaseFragment.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (i2 == C3954R.C3955anim.public_translate_right_to_center && HLWBaseFragment.this.asActivity() && !HLWBaseFragment.this.isRemoving()) {
                    HLWBaseFragment.this.initWidget();
                    if (((BaseFragment) HLWBaseFragment.this).mPresenter != null) {
                        ((BaseFragment) HLWBaseFragment.this).mPresenter.init(HLWBaseFragment.this.getArguments());
                    }
                }
            }
        });
        return loadAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (hasCreateAnim()) {
            initWidget();
            P p = this.mPresenter;
            if (p != null) {
                p.init(getArguments());
            }
        }
        this.mImmersionProxy.onActivityCreated(bundle);
    }

    public <T extends View> T findViewById(@IdRes int i) {
        return (T) this.rootView.findViewById(i);
    }

    @Override // com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        this.mNoticeBizService = (NoticeBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_NOTICE_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onLeftTitleClick() {
        EventBus.getDefault().post("", EventBusHub.PLAYER_CONTAINER.BACK_ACTIVITY);
    }

    @Override // com.jess.arms.mvp.IView
    public Activity getHActivity() {
        return getActivity();
    }

    protected boolean hasCreateAnim() {
        return !asActivity();
    }

    @Subscriber(tag = EventBusHub.BASE.ENTER_NEW_PAGE)
    protected void enterNewPage(PagerData pagerData) {
        if (useEnterNewPage() && getClass().getName().equals(pagerData.getRouterName()) && getClass().getName().equals(pagerData.getRouterName()) && getTag().equals(pagerData.getTag())) {
            setArguments(pagerData.getBundle());
            this.mPresenter.init(pagerData.getBundle());
        }
    }

    @Override // com.jess.arms.mvp.IView
    public void showMessage(@NonNull String str) {
        ToastUtils.showShort(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(this.rootView).withRetry(new Runnable() { // from class: com.seven.movie.common.base.HLWBaseFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    HLWBaseFragment.this.onLoadRetry();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initLoadingStatusViewIfNeed(View view) {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(view).withRetry(new Runnable() { // from class: com.seven.movie.common.base.HLWBaseFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    HLWBaseFragment.this.onLoadRetry();
                }
            });
        }
    }

    public void showLoadingView() {
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showLoading();
        }
    }

    public void showEmptyView() {
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showEmpty();
        }
    }

    @Override // com.jess.arms.mvp.IView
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

    @Override // com.jess.arms.mvp.IView
    public void showNoNetworkView() {
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.showNoNetwork();
        }
    }

    public void hiddenLoading() {
        this.contentLayout.setVisibility(0);
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.hiddenView();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.mImmersionProxy.setUserVisibleHint(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isFragmentVisible() {
        if (!isVisible()) {
            return false;
        }
        return getUserVisibleHint();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.mImmersionProxy.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mImmersionProxy.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.mImmersionProxy.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.mImmersionProxy.onHiddenChanged(z);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mImmersionProxy.onConfigurationChanged(configuration);
    }

    public void onPageResume() {
        initNoticePop();
    }

    protected void initNoticePop() {
        int providerPageId = providerPageId();
        if (providerPageId != -1 && this.mNoticeBizService != null && !this.noticeShowed) {
            this.noticeShowed = true;
            if (!providerTabPage()) {
                showNoticePop(providerPageId);
            }
            if (providerTabPage() && getUserVisibleHint()) {
                showNoticePop(providerPageId);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showNoticePop(int i) {
        this.mNoticeBizService.funcPagePop(i);
        NoticePopManager.getInstance().nextNewGroupPop(getActivity());
    }

    @Override // com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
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
