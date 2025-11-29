package com.seven.movie.pay.mvp.ui.activity;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.PayPasswordView;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerModifyPasswordComponent;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View;
import com.seven.movie.pay.mvp.presenter.ModifyPasswordPresenter;
import com.seven.movie.pay.mvp.presenter.ModifyPayPasswordPresenter;

@Route(path = "/pay/ModifyPasswordActivity")
public class ModifyPasswordActivity extends HLWBaseActivity<ModifyPasswordPresenter> implements View {
    @BindView(2131428224)
    TextView mTvPayInfo;
    @BindView(2131427874)
    PayPasswordView pvPassword;
    @BindView(2131428147)
    TextView tvForgetPassword;
    @BindView(2131428304)
    TextView tvUserBtn;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerModifyPasswordComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_modify_password;
    }

    protected void initTitleBarView() {
        ((ModifyPasswordPresenter) this.mPresenter).setTitle();
    }

    protected void initWidget() {
        super.initWidget();
        initView();
    }

    public void initView() {
        this.pvPassword.setInputCompleteListener(new ModifyPasswordActivity$1(this));
    }

    protected void onLeftTitleClick() {
        ((ModifyPasswordPresenter) this.mPresenter).setLeftTitleOnClick();
    }

    @OnClick({2131428147, 2131428304})
    public void onClick(android.view.View view) {
        view = view.getId();
        if (view == R.id.tv_forget_password) {
            SessionManager.getDefault().setModifyPayPasswordStatus(11);
            ModifyPayPasswordPresenter.startActivity(this);
        } else if (view == R.id.tv_user_btn) {
            ((ModifyPasswordPresenter) this.mPresenter).setStatus();
        }
    }

    public void showOneStep() {
        this.mTvPayInfo.setText("输入交易密码");
        this.tvForgetPassword.setVisibility(0);
        this.pvPassword.clearData();
    }

    public void showTwoStep() {
        this.mTvPayInfo.setText("设置新交易密码");
        this.tvForgetPassword.setVisibility(8);
        this.pvPassword.clearData();
    }

    public void showThreeStep() {
        this.mTvPayInfo.setText("确认新交易密码");
        this.tvForgetPassword.setVisibility(8);
        this.pvPassword.clearData();
    }

    public String getPassword() {
        return this.pvPassword.getEditContent();
    }

    public void setNoClearDataTwoStep(String str) {
        this.mTvPayInfo.setText("设置新交易密码");
        this.tvForgetPassword.setVisibility(8);
        this.pvPassword.clearData();
        this.pvPassword.setEditText(str);
        this.pvPassword.showSoftInputFromWindow();
    }

    public void setTitleText(int i) {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(getBaseContext(), i));
        this.mTitleBarView.chooseWhiteTheme();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && ((ModifyPasswordPresenter) this.mPresenter).setKeyDownBack()) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setSelectBtn(boolean z) {
        this.tvUserBtn.setEnabled(z);
        this.tvUserBtn.setBackgroundResource(z ? R.drawable.btn_white_nomal : R.drawable.btn_white_enable_nomal);
    }

    public void killMyself() {
        finish();
    }
}
