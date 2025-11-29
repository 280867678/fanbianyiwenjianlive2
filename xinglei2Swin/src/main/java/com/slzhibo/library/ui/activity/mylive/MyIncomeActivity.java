package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.presenter.MyIncomePresenter;
import com.slzhibo.library.ui.view.iview.IMyIncomeView;

public class MyIncomeActivity extends BaseActivity<MyIncomePresenter> implements IMyIncomeView {
    private TextView tvNumber;

    static /* synthetic */ void lambda$initListener$0(View view) {
    }

    static /* synthetic */ void lambda$initListener$1(View view) {
    }

    public void onDataSuccess(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
        }
    }

    public void onResultError(int i) {
    }

    protected MyIncomePresenter createPresenter() {
        return new MyIncomePresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_my_income;
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_my_live_my_income);
        this.tvNumber = (TextView) findViewById(R.id.tv_number);
        ((MyIncomePresenter) this.mPresenter).initData();
    }

    public void initListener() {
        super.initListener();
        findViewById(R.id.tv_convert).setOnClickListener(-$$Lambda$MyIncomeActivity$f69FmkFcqQ7ik3TTYso_wgTiWL8.INSTANCE);
        findViewById(R.id.tv_withdraw).setOnClickListener(-$$Lambda$MyIncomeActivity$lfYpkh5R_1e3qVYjlNOWjbQww_M.INSTANCE);
    }
}
