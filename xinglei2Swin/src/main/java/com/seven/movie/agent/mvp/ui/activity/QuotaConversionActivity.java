package com.seven.movie.agent.mvp.ui.activity;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.agent.R;
import com.seven.movie.agent.di.component.DaggerQuotaConversionComponent;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract$View;
import com.seven.movie.agent.mvp.presenter.QuotaConversionPresenter;
import com.seven.movie.common.base.HLWBasePageActivity;
import org.simple.eventbus.Subscriber;

@Route(path = "/agent/QuotaConversionActivity")
public class QuotaConversionActivity extends HLWBasePageActivity<QuotaConversionPresenter> implements QuotaConversionContract$View {
    protected int providerPageId() {
        return 6;
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerQuotaConversionComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_quota_conversion;
    }

    @Subscriber(tag = "close_quota")
    public void closeQuota(String str) {
        onBackPressed();
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("额度转换");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    protected void initWidget() {
        super.initWidget();
        this.llBaseContains.setBackgroundColor(ContextCompat.getColor(this, R.color.public_white));
        initLoading();
    }

    public void showLoading() {
        this.mLoadingDialog.showDialog();
    }

    public void dismissLoading() {
        this.mLoadingDialog.hiddenDialog();
    }
}
