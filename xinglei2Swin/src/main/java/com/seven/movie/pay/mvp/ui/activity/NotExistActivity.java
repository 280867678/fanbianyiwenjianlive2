package com.seven.movie.pay.mvp.ui.activity;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerNotExistComponent;
import com.seven.movie.pay.mvp.contract.NotExistContract.View;
import com.seven.movie.pay.mvp.presenter.NotExistPresenter;

@Route(path = "/pay/NotExistActivity")
public class NotExistActivity extends HLWBaseActivity<NotExistPresenter> implements View {
    @BindView(2131427599)
    ImageView imgEmpty;
    @BindView(2131428103)
    TextView tvBtnEmpty;
    @BindView(2131428133)
    TextView tvEmpty;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerNotExistComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_not_exist;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("提示");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
        initView();
    }

    public void initView() {
        this.tvBtnEmpty.setText("点击返回");
        this.tvEmpty.setText("当前界面不存在");
        this.tvBtnEmpty.setOnClickListener(new -$$Lambda$NotExistActivity$rPSKFfPep-uPcV5uwChYGTxRg6E(this));
    }

    public /* synthetic */ void lambda$initView$0$NotExistActivity(android.view.View view) {
        finish();
    }
}
