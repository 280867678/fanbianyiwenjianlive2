package com.seven.movie.pay.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerNotExistComponent;
import com.seven.movie.pay.mvp.contract.NotExistContract;
import com.seven.movie.pay.mvp.presenter.NotExistPresenter;

@Route(path = RouterHub.PAY_NOT_EXIST)
/* loaded from: classes3.dex */
public class NotExistActivity extends HLWBaseActivity<NotExistPresenter> implements NotExistContract.View {
    @BindView(2131427599)
    ImageView imgEmpty;
    @BindView(2131428103)
    TextView tvBtnEmpty;
    @BindView(2131428133)
    TextView tvEmpty;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerNotExistComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return R.layout.activity_not_exist;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("提示");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
    }

    public void initView() {
        this.tvBtnEmpty.setText("点击返回");
        this.tvEmpty.setText("当前界面不存在");
        this.tvBtnEmpty.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.-$$Lambda$NotExistActivity$rPSKFfPep-uPcV5uwChYGTxRg6E
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotExistActivity.this.lambda$initView$0$NotExistActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$NotExistActivity(View view) {
        finish();
    }
}
