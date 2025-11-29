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
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.MessageContract;
import com.seven.movie.user.mvp.presenter.MessagePresenter;
import com.seven.movie.user.p112di.component.DaggerMessageComponent;

@Route(path = RouterHub.USER_NEW_MESSAGE)
/* renamed from: com.seven.movie.user.mvp.ui.activity.MessageActivity */
/* loaded from: classes6.dex */
public class MessageActivity extends HLWBaseActivity<MessagePresenter> implements MessageContract.View {
    @BindView(2131428039)
    LinearLayout llUser;
    @BindView(2131428041)
    LinearLayout llUserAmovie;
    @BindView(2131428045)
    LinearLayout llUserComment;
    @BindView(2131428048)
    LinearLayout llUserFans;
    @BindView(2131428055)
    LinearLayout llUserLike;
    @BindView(2131428065)
    LinearLayout llUserSys;
    @BindView(2131428803)
    TextView tvAmovie;
    @BindView(2131428562)
    TextView tvCommentPoint;
    @BindView(2131428801)
    TextView tvUser;
    @BindView(2131428811)
    TextView tvUserComment;
    @BindView(2131428815)
    TextView tvUserFans;
    @BindView(2131428825)
    TextView tvUserLike;
    @BindView(2131428847)
    TextView tvUserSys;
    @BindView(2131428886)
    View vFansPoint;
    @BindView(2131428890)
    View vLikePoint;
    @BindView(2131428900)
    View vSysPoint;
    @BindView(2131428901)
    View vUserPoint;
    @BindView(2131428902)
    View vUserPointAmoive;
    @BindView(2131428903)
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
        return C5749R.C5756layout.activity_message;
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

    @OnClick({2131428065, 2131428048, 2131428055, 2131428045, 2131428039, 2131428063, 2131428041})
    public void onViewClicked(View view) {
        int id = view.getId();
        Bundle bundle = new Bundle();
        if (id == C5749R.C5754id.ll_user_sys) {
            bundle.putInt("type", 1);
        } else if (id == C5749R.C5754id.ll_user_fans) {
            bundle.putInt("type", 6);
        } else if (id == C5749R.C5754id.ll_user_like) {
            bundle.putInt("type", 4);
        } else if (id == C5749R.C5754id.ll_user_comment) {
            bundle.putInt("type", 5);
        } else if (id == C5749R.C5754id.ll_user) {
            bundle.putInt("type", 3);
        } else if (id == C5749R.C5754id.ll_user_reward) {
            bundle.putInt("type", 7);
        } else if (id == C5749R.C5754id.ll_user_apply_movie) {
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
