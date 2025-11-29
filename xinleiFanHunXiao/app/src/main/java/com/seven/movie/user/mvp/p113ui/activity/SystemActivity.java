package com.seven.movie.user.mvp.p113ui.activity;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.SystemContract;
import com.seven.movie.user.mvp.presenter.SystemPresenter;
import com.seven.movie.user.p112di.component.DaggerSystemComponent;
import java.util.List;

@Route(path = RouterHub.USER_SYSTEM_ACTIVITY)
/* renamed from: com.seven.movie.user.mvp.ui.activity.SystemActivity */
/* loaded from: classes6.dex */
public class SystemActivity extends HLWBasePageActivity<SystemPresenter> implements SystemContract.View {
    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSystemComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5749R.C5756layout.activity_system;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        int intExtra = getIntent().getIntExtra("type", 1);
        if (((SystemPresenter) this.mPresenter).isFeedBack(intExtra)) {
            this.mTitleBarView.hasBackAndTitleAndRTxt(((SystemPresenter) this.mPresenter).getTitle(intExtra), "我要反馈");
        } else {
            this.mTitleBarView.hasBackAndTitle(((SystemPresenter) this.mPresenter).getTitle(intExtra));
        }
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        StartActivityUtils.feedbackDetail();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onLeftTitleClick() {
        if (((SystemPresenter) this.mPresenter).fromType == 1) {
            goMyHome();
        } else {
            super.onLeftTitleClick();
        }
    }

    private void goMyHome() {
        List<Activity> activityList = AppManager.getAppManager().getActivityList();
        if (activityList.size() >= 2) {
            for (int i = 0; i < activityList.size() - 1; i++) {
                activityList.get(i).finish();
            }
        }
        ARouter.getInstance().build(RouterHub.APP_MAIN_ACTIVITY).withBoolean(RouterHub.APP_MAIN_ACTIVITY_ARGS_IS_NEW_USER, true).navigation(this);
        killMyself();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ((SystemPresenter) this.mPresenter).onRefresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        int intExtra = getIntent().getIntExtra("type", 1);
        Gloading.C4089Holder holder = this.mGloadingHolder;
        if (holder == null) {
            return;
        }
        if (intExtra == 1 || intExtra == 2 || intExtra == 3) {
            this.mGloadingHolder.withData(new LoadEntity("沒有消息"));
        } else if (intExtra == 6) {
            holder.withData(new LoadEntity("还没有粉丝"));
        } else if (intExtra == 4) {
            holder.withData(new LoadEntity("还没有点赞"));
        } else if (intExtra == 5) {
            holder.withData(new LoadEntity("还没有评论"));
        } else if (intExtra == 7) {
            holder.withData(new LoadEntity("还没有打赏"));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    @Override // com.seven.movie.user.mvp.contract.SystemContract.View
    public void showNewDialog() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.user.mvp.contract.SystemContract.View
    public void hiddenDialog() {
        this.mLoadingDialog.hiddenDialog();
    }
}
