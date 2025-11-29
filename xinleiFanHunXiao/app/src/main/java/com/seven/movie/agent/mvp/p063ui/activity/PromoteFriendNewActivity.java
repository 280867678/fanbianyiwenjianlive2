package com.seven.movie.agent.mvp.p063ui.activity;

import androidx.annotation.NonNull;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.C3727R;
import com.seven.movie.agent.mvp.contract.PromoteFriendNewContract;
import com.seven.movie.agent.mvp.presenter.PromoteFriendNewPresenter;
import com.seven.movie.agent.p062di.component.DaggerPromoteFriendNewComponent;
import com.seven.movie.common.base.HLWBasePageActivity;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.PromoteFriendNewActivity */
/* loaded from: classes9.dex */
public class PromoteFriendNewActivity extends HLWBasePageActivity<PromoteFriendNewPresenter> implements PromoteFriendNewContract.View {
    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerPromoteFriendNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3727R.C3734layout.activity_promote_friend_new;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("待推广好友");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.agent.mvp.contract.PromoteFriendNewContract.View
    public void setSuccess(int i) {
        if (((PromoteFriendNewPresenter) this.mPresenter).getPromoteFriendAdapter() != null) {
            ((PromoteFriendNewPresenter) this.mPresenter).getPromoteFriendAdapter().getData().get(i).setPromotionAgent(true);
            ((PromoteFriendNewPresenter) this.mPresenter).getPromoteFriendAdapter().notifyItemChanged(i);
        }
    }
}
