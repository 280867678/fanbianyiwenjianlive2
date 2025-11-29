package com.seven.movie.pay.mvp.ui.activity;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.AntiShake;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.EditUitls;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerModifyPayPasswordComponent;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View;
import com.seven.movie.pay.mvp.presenter.ModifyPasswordPresenter;
import com.seven.movie.pay.mvp.presenter.ModifyPayPasswordPresenter;

@Route(path = "/pay/ModifyPayPasswordActivity")
public class ModifyPayPasswordActivity extends HLWBaseActivity<ModifyPayPasswordPresenter> implements View {
    @BindView(2131427520)
    EditText etUserCode;
    @BindView(2131427685)
    ImageView ivVercodeClose;
    @BindView(2131427767)
    LinearLayout llUserModifyPassword;
    @BindView(2131428304)
    TextView tvUserBtn;
    @BindView(2131428306)
    TextView tvUserMobile;
    @BindView(2131428311)
    TextView tvUserVerification;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerModifyPayPasswordComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_modify_pay_password;
    }

    protected void initTitleBarView() {
        ((ModifyPayPasswordPresenter) this.mPresenter).setTitle();
    }

    protected void initWidget() {
        super.initWidget();
        initView();
    }

    public void initView() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        this.tvUserMobile.setText(EditUitls.phoneNumber(sessionUser.getCellphone(), sessionUser.getCountryCode()));
        this.etUserCode.addTextChangedListener(new ModifyPayPasswordActivity$1(this));
    }

    public void setSelectBtn(boolean z) {
        this.tvUserBtn.setEnabled(z);
        this.tvUserBtn.setBackgroundResource(z ? R.drawable.btn_white_nomal : R.drawable.btn_white_enable_nomal);
    }

    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }

    public void setSuccess() {
        Bundle bundle = new Bundle();
        bundle.putString(ApiConstant.DATA, this.etUserCode.getText().toString().trim());
        ModifyPasswordPresenter.startActivity(this, bundle);
    }

    public void setTitleText(int i) {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(getBaseContext(), i));
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void setUserVerificationText(String str) {
        this.tvUserVerification.setText(str);
    }

    public void setUserVerificationBackground(int i) {
        this.tvUserVerification.setBackgroundResource(i);
    }

    public void setUserVerificationEnable(boolean z) {
        this.tvUserVerification.setEnabled(z);
    }

    public boolean isUserVerficationViewNull() {
        return this.tvUserVerification == null;
    }

    @OnClick({2131428304, 2131428311, 2131427685})
    public void onClick(android.view.View view) {
        view = view.getId();
        if (!AntiShake.check(Integer.valueOf(view))) {
            if (view == R.id.tv_user_btn) {
                view = SessionManager.getDefault().getSessionUser();
                ((ModifyPayPasswordPresenter) this.mPresenter).checkSmsCaptcha(view.getCellphone(), view.getCountryCode(), this.etUserCode.getText().toString().trim());
            } else if (view == R.id.tv_user_verification) {
                view = SessionManager.getDefault().getSessionUser();
                ((ModifyPayPasswordPresenter) this.mPresenter).sendCode(view.getCellphone(), view.getCountryCode());
            } else if (view == R.id.iv_vercode_close) {
                this.etUserCode.setText("");
            }
        }
    }

    public void killMyself() {
        finish();
    }
}
