package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.FeedBackHistoryContract;
import com.seven.movie.user.mvp.presenter.FeedBackHistoryPresenter;
import com.seven.movie.user.p112di.component.DaggerFeedBackHistoryComponent;
import com.seven.movie.user.p112di.module.FeedBackHistoryModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.USER_FEEDBACK_HISTORY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0014J\b\u0010\u0011\u001a\u00020\rH\u0014J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/FeedBackHistoryActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/user/mvp/presenter/FeedBackHistoryPresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackHistoryContract$View;", "()V", "isFirst", "", "()Z", "setFirst", "(Z)V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "killMyself", "onLeftTitleClick", "onResume", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.FeedBackHistoryActivity */
/* loaded from: classes6.dex */
public final class FeedBackHistoryActivity extends HLWBasePageActivity<FeedBackHistoryPresenter> implements FeedBackHistoryContract.View {
    private HashMap _$_findViewCache;
    private boolean isFirst = true;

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final boolean isFirst() {
        return this.isFirst;
    }

    public final void setFirst(boolean z) {
        this.isFirst = z;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerFeedBackHistoryComponent.builder().appComponent(appComponent).feedBackHistoryModule(new FeedBackHistoryModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_feedbackhistory;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("历史反馈");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onLeftTitleClick() {
        super.onLeftTitleClick();
        EventBus.getDefault().post(true, EventBusHub.FEEDBACK_HISTORY);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isFirst) {
            this.isFirst = false;
            FeedBackHistoryPresenter feedBackHistoryPresenter = (FeedBackHistoryPresenter) this.mPresenter;
            if (feedBackHistoryPresenter != null) {
                feedBackHistoryPresenter.loadFirstData();
                return;
            }
            return;
        }
        FeedBackHistoryPresenter feedBackHistoryPresenter2 = (FeedBackHistoryPresenter) this.mPresenter;
        if (feedBackHistoryPresenter2 != null) {
            feedBackHistoryPresenter2.onRefresh();
        }
    }
}
