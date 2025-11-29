package com.seven.movie.common.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.common.use.util.KeyboardUtils;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.base.BaseActivity;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.mvp.IView;
import com.jess.arms.mvp.IView$-CC;
import com.seven.movie.common.R;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.EditUitls;
import com.seven.movie.common.utils.ShowToast;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.utils.ChangeIconUtils;
import com.seven.movie.commonres.widget.TitleBarView;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.utils.ReflectUtils;
import com.seven.movie.commonservice.ad.service.NoticeBizService;
import com.seven.movie.commonservice.ad.service.NoticeMessageBizService;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import org.simple.eventbus.Subscriber;

public abstract class HLWBaseActivity<P extends IPresenter> extends BaseActivity<P> implements IView {
    protected View contentLayout;
    protected LinearLayout llBaseContains;
    protected Holder mGloadingHolder;
    protected LoadingDialog mLoadingDialog;
    protected NoticeBizService mNoticeBizService;
    protected NoticeMessageBizService mNoticeMessageBizService;
    protected TitleTheme mTitleBarView;
    protected boolean noticeShowed = false;
    protected View titleView;
    private Unbinder unbinder;

    public Activity getHActivity() {
        return this;
    }

    protected abstract int getLayoutId();

    protected boolean immersionBarEnabled() {
        return true;
    }

    protected abstract void initTitleBarView();

    public boolean isChatActivity() {
        return false;
    }

    public boolean isOrderChatActivity() {
        return false;
    }

    public boolean isWebview() {
        return false;
    }

    public /* synthetic */ void killMyself() {
        IView$-CC.$default$killMyself(this);
    }

    protected void onLoadRetry() {
    }

    protected void onRightTitleClick() {
    }

    protected void onRightTitleClick(View view) {
    }

    protected int providerPageId() {
        return -1;
    }

    public /* synthetic */ void showDefaultView() {
        IView$-CC.$default$showDefaultView(this);
    }

    public /* synthetic */ void showEmptyView(String str) {
        IView$-CC.$default$showEmptyView(this, str);
    }

    public int initView(@Nullable Bundle bundle) {
        if (bundle != null) {
            startActivity(new Intent(this, ReflectUtils.forName(ChangeIconUtils.getLauncherClass())));
            AppManager.getAppManager().appExit();
            return 0;
        }
        isSupportScreenRecord();
        this.mTitleBarView = new TitleBarView(this);
        setContentView(R.layout.activity_base);
        ImmersionBar.with(this).init();
        initTitleBarView();
        initBaseView();
        initWidget();
        bundle = this.mPresenter;
        if (bundle != null) {
            bundle.init(getIntent());
        }
        return 0;
    }

    private void initBaseView() {
        this.llBaseContains = (LinearLayout) findViewById(R.id.ll_base_contains);
        this.titleView = this.mTitleBarView.provideTitleBarView();
        View view = this.titleView;
        if (view != null) {
            this.llBaseContains.addView(view);
            this.mTitleBarView.setTitleThemeClick(new HLWBaseActivity$1(this));
        }
        try {
            int layoutId = getLayoutId();
            if (layoutId != 0) {
                this.contentLayout = LayoutInflater.from(this).inflate(layoutId, null);
                this.llBaseContains.addView(this.contentLayout, new LayoutParams(-1, -1));
                this.unbinder = ButterKnife.bind((Activity) this);
            }
        } catch (Exception e) {
            if (e instanceof InflateException) {
                throw e;
            }
            e.printStackTrace();
        }
    }

    public void initLoading() {
        this.mLoadingDialog = new LoadingDialog(this);
    }

    protected void initWidget() {
        if (immersionBarEnabled()) {
            initImmersionBar();
        }
        this.mNoticeBizService = (NoticeBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_NOTICE_SERVICE);
        this.mNoticeMessageBizService = (NoticeMessageBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_NOTICE_MESSAGE_SERVICE);
    }

    protected void isSupportScreenRecord() {
        if (ChannelInfoMgr.getChannelInfo().disableScreenRecord()) {
            getWindow().addFlags(8192);
        }
    }

    protected void onResume() {
        super.onResume();
        initNoticePop();
    }

    protected void initImmersionBar() {
        ImmersionBar.with(this).init();
    }

    protected void onLeftTitleClick() {
        onBackPressed();
    }

    public void showMessage(@NonNull String str) {
        ShowToast.showShort(str);
    }

    protected void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(this).withRetry(new HLWBaseActivity$2(this));
        }
    }

    protected void initLoadingStatusViewIfNeed(View view) {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(view).withRetry(new HLWBaseActivity$3(this));
        }
    }

    public void showLoadingView() {
        initLoadingStatusViewIfNeed();
        this.mGloadingHolder.showLoading();
    }

    public void showEmptyView() {
        initLoadingStatusViewIfNeed();
        this.mGloadingHolder.showEmpty();
    }

    public void showErrorView() {
        initLoadingStatusViewIfNeed();
        if (SessionManager.getDefault().isSystemStartup()) {
            this.mGloadingHolder.showLoadFailed();
        } else {
            this.mGloadingHolder.showGoDownload();
        }
    }

    public void showNoNetworkView() {
        initLoadingStatusViewIfNeed();
        this.mGloadingHolder.showNoNetwork();
    }

    public void hiddenLoading() {
        initLoadingStatusViewIfNeed();
        this.mGloadingHolder.hiddenView();
    }

    public void initNoticePop() {
        int providerPageId = providerPageId();
        if (providerPageId != -1) {
            NoticeBizService noticeBizService = this.mNoticeBizService;
            if (noticeBizService != null) {
                if (!this.noticeShowed) {
                    this.noticeShowed = true;
                    noticeBizService.funcPagePop(providerPageId);
                    NoticePopManager.getInstance().nextNewGroupPop(this);
                }
            }
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        Unbinder unbinder = this.unbinder;
        if (!(unbinder == null || unbinder == Unbinder.EMPTY)) {
            unbinder.unbind();
        }
        this.unbinder = null;
        NoticeMessageBizService noticeMessageBizService = this.mNoticeMessageBizService;
        if (noticeMessageBizService != null) {
            noticeMessageBizService.destoryNoticeMessage();
            this.mNoticeMessageBizService.showNoticeMessaging(false);
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && EditUitls.isShouldHideKeyboard(getCurrentFocus(), motionEvent)) {
            KeyboardUtils.hideSoftInput(this);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Subscriber(tag = "notice_message")
    public void showNoticeView(boolean z) {
        this.mNoticeMessageBizService.popNoticeMessage();
    }
}
