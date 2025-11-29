package com.seven.movie.user.mvp.p113ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.MessageContract;
import com.seven.movie.user.mvp.presenter.MessagePresenter;
import com.seven.movie.user.p112di.component.DaggerMessageComponent;

@Route(path = RouterHub.USER_NEW_MESSAGE)
/* renamed from: com.seven.movie.user.mvp.ui.activity.MessageActivity */
/* loaded from: classes6.dex */
public class MessageActivity extends HLWBaseActivity<MessagePresenter> implements MessageContract.View {
    @BindView(2131428043)
    LinearLayout llUser;
    @BindView(2131428045)
    LinearLayout llUserAmovie;
    @BindView(2131428049)
    LinearLayout llUserComment;
    @BindView(2131428052)
    LinearLayout llUserFans;
    @BindView(2131428059)
    LinearLayout llUserLike;
    @BindView(2131428069)
    LinearLayout llUserSys;
    @BindView(2131428810)
    TextView tvAmovie;
    @BindView(2131428567)
    TextView tvCommentPoint;
    @BindView(2131428808)
    TextView tvUser;
    @BindView(2131428818)
    TextView tvUserComment;
    @BindView(2131428822)
    TextView tvUserFans;
    @BindView(2131428832)
    TextView tvUserLike;
    @BindView(2131428854)
    TextView tvUserSys;
    @BindView(2131428893)
    View vFansPoint;
    @BindView(2131428897)
    View vLikePoint;
    @BindView(2131428907)
    View vSysPoint;
    @BindView(2131428908)
    View vUserPoint;
    @BindView(2131428909)
    View vUserPointAmoive;
    @BindView(2131428910)
    View vUserPointReward;

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int providerPageId() {
        return 14;
    }

    @Override // com.seven.movie.user.mvp.contract.MessageContract.View
    public void showFeedbackRedPoint(boolean z) {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerMessageComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_message;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("我的消息");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }

    @OnClick({2131428069, 2131428052, 2131428059, 2131428049, 2131428043, 2131428067, 2131428045})
    public void onViewClicked(View view) {
        int id = view.getId();
        Bundle bundle = new Bundle();
        if (id == C5753R.C5758id.ll_user_sys) {
            bundle.putInt("type", 1);
        } else if (id == C5753R.C5758id.ll_user_fans) {
            bundle.putInt("type", 6);
        } else if (id == C5753R.C5758id.ll_user_like) {
            bundle.putInt("type", 4);
        } else if (id == C5753R.C5758id.ll_user_comment) {
            bundle.putInt("type", 5);
        } else if (id == C5753R.C5758id.ll_user) {
            bundle.putInt("type", 3);
        } else if (id == C5753R.C5758id.ll_user_reward) {
            bundle.putInt("type", 7);
        } else if (id == C5753R.C5758id.ll_user_apply_movie) {
            bundle.putInt("type", 8);
        }
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_SYSTEM_ACTIVITY, bundle);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageContract.View
    public void showSysRedPoint(boolean z) {
        this.vSysPoint.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageContract.View
    public void showFansRedPoint(boolean z) {
        this.vFansPoint.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageContract.View
    public void showLikeRedPoint(boolean z) {
        this.vLikePoint.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageContract.View
    public void showCommentRedPoint(int i) {
        this.tvCommentPoint.setVisibility(i == 0 ? 8 : 0);
        if (i > 0 && i <= 99) {
            TextView textView = this.tvCommentPoint;
            textView.setText(i + "");
        } else if (i > 99) {
            this.tvCommentPoint.setText("99+");
        }
    }

    @Override // com.seven.movie.user.mvp.contract.MessageContract.View
    public void showUserReaPoint(boolean z) {
        this.vUserPoint.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageContract.View
    public void showRewardRedPoint(boolean z) {
        this.vUserPointReward.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageContract.View
    public void showAmoiveRedPoint(boolean z) {
        this.vUserPointAmoive.setVisibility(z ? 0 : 8);
    }
}
