package com.seven.movie.pay.mvp.ui.activity;

import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerPrivilegeIntroComponent;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract.View;
import com.seven.movie.pay.mvp.presenter.PrivilegeIntroPresenter;

@Route(path = "/pay/PrivilegeIntroActivity")
public class PrivilegeIntroActivity extends HLWBasePageActivity<PrivilegeIntroPresenter> implements View {
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerPrivilegeIntroComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_privilege_intro;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("特权介绍");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initRecyclerView() {
        super.initRecyclerView();
        this.ptrRecyclerView.setViewFooterBG(R.color.white);
        setDisplayRefreshEffect(true);
    }

    protected void initWidget() {
        super.initWidget();
    }
}
