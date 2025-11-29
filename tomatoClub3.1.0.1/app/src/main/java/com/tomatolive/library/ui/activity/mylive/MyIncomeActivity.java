package com.tomatolive.library.ui.activity.mylive;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tomatolive.library.R$id;
import com.tomatolive.library.R$layout;
import com.tomatolive.library.R$string;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.ui.presenter.MyIncomePresenter;
import com.tomatolive.library.ui.view.iview.IMyIncomeView;

/* loaded from: classes2.dex */
public class MyIncomeActivity extends BaseActivity<MyIncomePresenter> implements IMyIncomeView {
    private TextView tvNumber;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void a(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(View view) {
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return R$layout.fq_activity_my_income;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        findViewById(R$id.tv_convert).setOnClickListener(x0.a);
        findViewById(R$id.tv_withdraw).setOnClickListener(w0.a);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R$string.fq_my_live_my_income);
        this.tvNumber = (TextView) findViewById(R$id.tv_number);
        ((MyIncomePresenter) this.mPresenter).initData();
    }

    @Override // com.tomatolive.library.ui.view.iview.IMyIncomeView
    public void onDataSuccess(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            this.tvNumber.setText(anchorEntity.balance);
        }
    }

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseActivity
    public MyIncomePresenter createPresenter() {
        return new MyIncomePresenter(this.mContext, this);
    }
}
