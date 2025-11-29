package com.seven.movie.agent.mvp.p063ui.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.github.piasy.biv.view.BigImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract;
import com.seven.movie.agent.mvp.presenter.AgentMakeMoneyIntroPresenter;
import com.seven.movie.agent.mvp.presenter.PromoteFriendNewPresenter;
import com.seven.movie.agent.p062di.component.DaggerAgentMakeMoneyIntroComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.core.RouterHub;

@Route(path = RouterHub.AGENT_MAKE_MONEY)
/* renamed from: com.seven.movie.agent.mvp.ui.activity.AgentMakeMoneyIntroActivity */
/* loaded from: classes9.dex */
public class AgentMakeMoneyIntroActivity extends HLWBaseActivity<AgentMakeMoneyIntroPresenter> implements AgentMakeMoneyIntroContract.View {
    private static final int MAX_HEIGHT = 64;
    @BindView(2131427432)
    BigImageView bivAgentIntroTips;
    @BindView(2131427815)
    NestedScrollView nsvScroll;
    @BindView(2131428206)
    TextView tvTitle;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerAgentMakeMoneyIntroComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3715R.C3722layout.activity_agent_make_money_intro;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
        ImmersionBar.with(this).init();
    }

    @OnClick({2131428115, 2131427606})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C3715R.C3720id.tv_friend) {
            PromoteFriendNewPresenter.startActivity(this);
        } else if (id == C3715R.C3720id.iv_back) {
            killMyself();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.tvTitle.setAlpha(0.0f);
        this.nsvScroll.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: com.seven.movie.agent.mvp.ui.activity.-$$Lambda$AgentMakeMoneyIntroActivity$Xz44MrkzgwlMFuWqJiliT1zp8ZA
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                AgentMakeMoneyIntroActivity.this.lambda$initWidget$0$AgentMakeMoneyIntroActivity(nestedScrollView, i, i2, i3, i4);
            }
        });
    }

    public /* synthetic */ void lambda$initWidget$0$AgentMakeMoneyIntroActivity(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        int dpToPixel = (int) DeviceUtils.dpToPixel(getHActivity(), 64.0f);
        if (nestedScrollView.getScrollY() > 0 && nestedScrollView.getScrollY() < dpToPixel) {
            float scrollY = nestedScrollView.getScrollY() / dpToPixel;
            this.tvTitle.setBackgroundColor(ContextCompat.getColor(getHActivity(), C3715R.C3718color.make_money_tittle_bg));
            this.tvTitle.setAlpha(scrollY);
        } else if (nestedScrollView.getScrollY() >= dpToPixel) {
            this.tvTitle.setAlpha(1.0f);
        } else if (nestedScrollView.getScrollY() == 0) {
            this.tvTitle.setBackgroundColor(ContextCompat.getColor(getHActivity(), C3715R.C3718color.public_color_transparent));
            this.tvTitle.setAlpha(0.0f);
        } else {
            this.tvTitle.setBackgroundColor(ContextCompat.getColor(getHActivity(), C3715R.C3718color.public_color_transparent));
            this.tvTitle.setAlpha(0.0f);
        }
    }

    @Override // com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract.View
    public void setImageView(String str) {
        if (!TextUtils.isEmpty(str)) {
            new HImageConfig(getApplicationContext()).loadLargeImg(this.bivAgentIntroTips, str);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
