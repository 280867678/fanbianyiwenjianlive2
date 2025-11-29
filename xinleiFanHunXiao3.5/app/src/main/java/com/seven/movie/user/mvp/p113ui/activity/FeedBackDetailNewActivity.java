package com.seven.movie.user.mvp.p113ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.FeedBackDetailNewContract;
import com.seven.movie.user.mvp.p113ui.fragment.FeedBackNewFragment;
import com.seven.movie.user.mvp.presenter.FeedBackDetailNewPresenter;
import com.seven.movie.user.p112di.component.DaggerFeedBackDetailNewComponent;
import com.seven.movie.user.p112di.module.FeedBackDetailNewModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.USER_FEEDBACK_DETAIL)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u000eH\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0014J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/activity/FeedBackDetailNewActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/user/mvp/presenter/FeedBackDetailNewPresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackDetailNewContract$View;", "()V", "feedBackNewFragment", "Lcom/seven/movie/user/mvp/ui/fragment/FeedBackNewFragment;", "getFeedBackNewFragment", "()Lcom/seven/movie/user/mvp/ui/fragment/FeedBackNewFragment;", "setFeedBackNewFragment", "(Lcom/seven/movie/user/mvp/ui/fragment/FeedBackNewFragment;)V", "getLayoutId", "", "initTitleBarView", "", "initView", "initWidget", "killMyself", "onRightTitleClick", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.activity.FeedBackDetailNewActivity */
/* loaded from: classes6.dex */
public final class FeedBackDetailNewActivity extends HLWBaseActivity<FeedBackDetailNewPresenter> implements FeedBackDetailNewContract.View {
    private HashMap _$_findViewCache;
    @NotNull
    public FeedBackNewFragment feedBackNewFragment;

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

    @NotNull
    public final FeedBackNewFragment getFeedBackNewFragment() {
        FeedBackNewFragment feedBackNewFragment = this.feedBackNewFragment;
        if (feedBackNewFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedBackNewFragment");
        }
        return feedBackNewFragment;
    }

    public final void setFeedBackNewFragment(@NotNull FeedBackNewFragment feedBackNewFragment) {
        Intrinsics.checkNotNullParameter(feedBackNewFragment, "<set-?>");
        this.feedBackNewFragment = feedBackNewFragment;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerFeedBackDetailNewComponent.builder().appComponent(appComponent).feedBackDetailNewModule(new FeedBackDetailNewModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_feed_back_detail_new;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    public final void initView() {
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        Bundle extras = intent.getExtras();
        this.feedBackNewFragment = new FeedBackNewFragment();
        Intrinsics.checkNotNull(extras);
        extras.putBoolean(ApiConstant.IS_ACTIVITY, true);
        FeedBackNewFragment feedBackNewFragment = this.feedBackNewFragment;
        if (feedBackNewFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedBackNewFragment");
        }
        feedBackNewFragment.setArguments(extras);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "mFragmentManager.beginTransaction()");
        int i = C5753R.C5758id.ll_fragment;
        FeedBackNewFragment feedBackNewFragment2 = this.feedBackNewFragment;
        if (feedBackNewFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedBackNewFragment");
        }
        beginTransaction.add(i, feedBackNewFragment2);
        FeedBackNewFragment feedBackNewFragment3 = this.feedBackNewFragment;
        if (feedBackNewFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedBackNewFragment");
        }
        beginTransaction.show(feedBackNewFragment3);
        beginTransaction.commitAllowingStateLoss();
    }
}
