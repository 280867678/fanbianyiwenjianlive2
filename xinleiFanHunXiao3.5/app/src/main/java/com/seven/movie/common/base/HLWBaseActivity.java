package com.seven.movie.common.base;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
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
import com.seven.movie.common.C3954R;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.EditUitls;
import com.seven.movie.common.utils.ShowToast;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.utils.ChangeIconUtils;
import com.seven.movie.commonres.widget.TitleBarView;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.ReflectUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.service.NoticeBizService;
import com.seven.movie.commonservice.p069ad.service.NoticeMessageBizService;
import com.seven.movie.commonservice.p069ad.service.NoticePopManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import org.simple.eventbus.Subscriber;

/* loaded from: classes.dex */
public abstract class HLWBaseActivity<P extends IPresenter> extends BaseActivity<P> implements IView {
    protected View contentLayout;
    protected LinearLayout llBaseContains;
    protected Gloading.C4088Holder mGloadingHolder;
    protected LoadingDialog mLoadingDialog;
    protected NoticeBizService mNoticeBizService;
    protected NoticeMessageBizService mNoticeMessageBizService;
    protected TitleTheme mTitleBarView;
    protected boolean noticeShowed = false;
    protected View titleView;
    private Unbinder unbinder;

    @Override // com.jess.arms.mvp.IView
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
        IView.CC.$default$killMyself(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onLoadRetry() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onRightTitleClick() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onRightTitleClick(View view) {
    }

    protected int providerPageId() {
        return -1;
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showDefaultView() {
        IView.CC.$default$showDefaultView(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showEmptyView(String str) {
        IView.CC.$default$showEmptyView(this, str);
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public int initView(@Nullable Bundle bundle) {
        if (bundle != null) {
            startActivity(new Intent(this, ReflectUtils.forName(ChangeIconUtils.getLauncherClass())));
            AppManager.getAppManager().appExit();
            return 0;
        }
        isSupportScreenRecord();
        this.mTitleBarView = new TitleBarView(this);
        setContentView(C3954R.C3961layout.activity_base);
        ImmersionBar.with(this).init();
        initTitleBarView();
        initBaseView();
        initWidget();
        P p = this.mPresenter;
        if (p != null) {
            p.init(getIntent());
        }
        return 0;
    }

    private void initBaseView() {
        this.llBaseContains = (LinearLayout) findViewById(C3954R.C3959id.ll_base_contains);
        this.titleView = this.mTitleBarView.provideTitleBarView();
        View view = this.titleView;
        if (view != null) {
            this.llBaseContains.addView(view);
            this.mTitleBarView.setTitleThemeClick(new TitleTheme.TitleThemeClick() { // from class: com.seven.movie.common.base.HLWBaseActivity.1
                @Override // com.seven.movie.commonres.widget.TitleTheme.TitleThemeClick
                public void onLeftClick() {
                    HLWBaseActivity.this.onLeftTitleClick();
                }

                @Override // com.seven.movie.commonres.widget.TitleTheme.TitleThemeClick
                public void onRightClick() {
                    HLWBaseActivity.this.onRightTitleClick();
                }

                @Override // com.seven.movie.commonres.widget.TitleTheme.TitleThemeClick
                public void onRightClick(View view2) {
                    HLWBaseActivity.this.onRightTitleClick(view2);
                }
            });
        }
        try {
            int layoutId = getLayoutId();
            if (layoutId != 0) {
                this.contentLayout = LayoutInflater.from(this).inflate(layoutId, (ViewGroup) null);
                this.llBaseContains.addView(this.contentLayout, new ViewGroup.LayoutParams(-1, -1));
                this.unbinder = ButterKnife.bind(this);
            }
        } catch (Exception e) {
            if (!(e instanceof InflateException)) {
                e.printStackTrace();
                return;
            }
            throw e;
        }
    }

    public void initLoading() {
        this.mLoadingDialog = new LoadingDialog(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initWidget() {
        if (immersionBarEnabled()) {
            initImmersionBar();
        }
        this.mNoticeBizService = (NoticeBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_NOTICE_SERVICE);
        this.mNoticeMessageBizService = (NoticeMessageBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_NOTICE_MESSAGE_SERVICE);
    }

    protected void isSupportScreenRecord() {
        if (ChannelInfoMgr.getChannelInfo().disableScreenRecord()) {
            getWindow().addFlags(8192);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initNoticePop();
    }

    protected void initImmersionBar() {
        ImmersionBar.with(this).init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onLeftTitleClick() {
        onBackPressed();
    }

    @Override // com.jess.arms.mvp.IView
    public void showMessage(@NonNull String str) {
        ShowToast.showShort(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(this).withRetry(new Runnable() { // from class: com.seven.movie.common.base.HLWBaseActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    HLWBaseActivity.this.onLoadRetry();
                }
            });
        }
    }

    protected void initLoadingStatusViewIfNeed(View view) {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(view).withRetry(new Runnable() { // from class: com.seven.movie.common.base.HLWBaseActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    HLWBaseActivity.this.onLoadRetry();
                }
            });
        }
    }

    public void showLoadingView() {
        initLoadingStatusViewIfNeed();
        this.mGloadingHolder.showLoading();
    }

    @Override // com.jess.arms.mvp.IView
    public void showEmptyView() {
        initLoadingStatusViewIfNeed();
        this.mGloadingHolder.showEmpty();
    }

    @Override // com.jess.arms.mvp.IView
    public void showErrorView() {
        initLoadingStatusViewIfNeed();
        if (SessionManager.getDefault().isSystemStartup()) {
            this.mGloadingHolder.showLoadFailed();
        } else {
            this.mGloadingHolder.showGoDownload();
        }
    }

    @Override // com.jess.arms.mvp.IView
    public void showNoNetworkView() {
        initLoadingStatusViewIfNeed();
        this.mGloadingHolder.showNoNetwork();
    }

    public void hiddenLoading() {
        initLoadingStatusViewIfNeed();
        this.mGloadingHolder.hiddenView();
    }

    public void initNoticePop() {
        NoticeBizService noticeBizService;
        int providerPageId = providerPageId();
        if (providerPageId != -1 && (noticeBizService = this.mNoticeBizService) != null && !this.noticeShowed) {
            this.noticeShowed = true;
            noticeBizService.funcPagePop(providerPageId);
            NoticePopManager.getInstance().nextNewGroupPop(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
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

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && EditUitls.isShouldHideKeyboard(getCurrentFocus(), motionEvent)) {
            KeyboardUtils.hideSoftInput(this);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Subscriber(tag = EventBusHub.NOTICE_MESSAGE)
    public void showNoticeView(boolean z) {
        this.mNoticeMessageBizService.popNoticeMessage();
    }
}
