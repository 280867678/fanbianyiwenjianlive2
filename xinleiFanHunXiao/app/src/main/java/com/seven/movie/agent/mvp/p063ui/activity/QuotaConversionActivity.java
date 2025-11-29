package com.seven.movie.agent.mvp.p063ui.activity;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.agent.C3727R;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract;
import com.seven.movie.agent.mvp.presenter.QuotaConversionPresenter;
import com.seven.movie.agent.p062di.component.DaggerQuotaConversionComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.AGENT_QUOTA_CONVERSION)
/* renamed from: com.seven.movie.agent.mvp.ui.activity.QuotaConversionActivity */
/* loaded from: classes2.dex */
public class QuotaConversionActivity extends HLWBasePageActivity<QuotaConversionPresenter> implements QuotaConversionContract.View {
    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int providerPageId() {
        return 6;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerQuotaConversionComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3727R.C3734layout.activity_quota_conversion;
    }

    @Subscriber(tag = EventBusHub.GAME.CLOSE_QUOTA)
    public void closeQuota(String str) {
        onBackPressed();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("额度转换");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.llBaseContains.setBackgroundColor(ContextCompat.getColor(this, C3727R.C3730color.public_white));
        initLoading();
    }

    @Override // com.seven.movie.agent.mvp.contract.QuotaConversionContract.View
    public void showLoading() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.agent.mvp.contract.QuotaConversionContract.View
    public void dismissLoading() {
        this.mLoadingDialog.hiddenDialog();
    }
}
