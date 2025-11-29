package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.PayPasswordView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract;
import com.seven.movie.pay.mvp.presenter.ModifyPasswordPresenter;
import com.seven.movie.pay.mvp.presenter.ModifyPayPasswordPresenter;
import com.seven.movie.pay.p096di.component.DaggerModifyPasswordComponent;

@Route(path = RouterHub.PAY_PASSWORD)
/* renamed from: com.seven.movie.pay.mvp.ui.activity.ModifyPasswordActivity */
/* loaded from: classes3.dex */
public class ModifyPasswordActivity extends HLWBaseActivity<ModifyPasswordPresenter> implements ModifyPasswordContract.View {
    @BindView(2131428224)
    TextView mTvPayInfo;
    @BindView(2131427874)
    PayPasswordView pvPassword;
    @BindView(2131428147)
    TextView tvForgetPassword;
    @BindView(2131428304)
    TextView tvUserBtn;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerModifyPasswordComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_modify_password;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        ((ModifyPasswordPresenter) this.mPresenter).setTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
    }

    public void initView() {
        this.pvPassword.setInputCompleteListener(new PayPasswordView.InputCompleteListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ModifyPasswordActivity.1
            @Override // com.seven.movie.commonres.widget.PayPasswordView.InputCompleteListener
            public void inputComplete() {
                ModifyPasswordActivity.this.setSelectBtn(true);
            }

            @Override // com.seven.movie.commonres.widget.PayPasswordView.InputCompleteListener
            public void invalidContent() {
                ModifyPasswordActivity.this.setSelectBtn(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onLeftTitleClick() {
        ((ModifyPasswordPresenter) this.mPresenter).setLeftTitleOnClick();
    }

    @OnClick({2131428147, 2131428304})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5080R.C5085id.tv_forget_password) {
            SessionManager.getDefault().setModifyPayPasswordStatus(11);
            ModifyPayPasswordPresenter.startActivity(this);
        } else if (id == C5080R.C5085id.tv_user_btn) {
            ((ModifyPasswordPresenter) this.mPresenter).setStatus();
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View
    public void showOneStep() {
        this.mTvPayInfo.setText("输入交易密码");
        this.tvForgetPassword.setVisibility(0);
        this.pvPassword.clearData();
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View
    public void showTwoStep() {
        this.mTvPayInfo.setText("设置新交易密码");
        this.tvForgetPassword.setVisibility(8);
        this.pvPassword.clearData();
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View
    public void showThreeStep() {
        this.mTvPayInfo.setText("确认新交易密码");
        this.tvForgetPassword.setVisibility(8);
        this.pvPassword.clearData();
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View
    public String getPassword() {
        return this.pvPassword.getEditContent();
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View
    public void setNoClearDataTwoStep(String str) {
        this.mTvPayInfo.setText("设置新交易密码");
        this.tvForgetPassword.setVisibility(8);
        this.pvPassword.clearData();
        this.pvPassword.setEditText(str);
        this.pvPassword.showSoftInputFromWindow();
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View
    public void setTitleText(int i) {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(getBaseContext(), i));
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !((ModifyPasswordPresenter) this.mPresenter).setKeyDownBack()) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    public void setSelectBtn(boolean z) {
        this.tvUserBtn.setEnabled(z);
        this.tvUserBtn.setBackgroundResource(z ? C5080R.C5084drawable.btn_white_nomal : C5080R.C5084drawable.btn_white_enable_nomal);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
