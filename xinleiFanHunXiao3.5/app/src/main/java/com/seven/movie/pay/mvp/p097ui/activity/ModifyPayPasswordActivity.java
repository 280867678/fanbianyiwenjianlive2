package com.seven.movie.pay.mvp.p097ui.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.AntiShake;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.EditUitls;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract;
import com.seven.movie.pay.mvp.presenter.ModifyPasswordPresenter;
import com.seven.movie.pay.mvp.presenter.ModifyPayPasswordPresenter;
import com.seven.movie.pay.p096di.component.DaggerModifyPayPasswordComponent;

@Route(path = RouterHub.PAY_MODIF_YPAY_PASSWORD)
/* renamed from: com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity */
/* loaded from: classes2.dex */
public class ModifyPayPasswordActivity extends HLWBaseActivity<ModifyPayPasswordPresenter> implements ModifyPayPasswordContract.View {
    @BindView(2131427521)
    EditText etUserCode;
    @BindView(2131427690)
    ImageView ivVercodeClose;
    @BindView(2131427772)
    LinearLayout llUserModifyPassword;
    @BindView(2131428312)
    TextView tvUserBtn;
    @BindView(2131428314)
    TextView tvUserMobile;
    @BindView(2131428319)
    TextView tvUserVerification;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerModifyPayPasswordComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_modify_pay_password;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        ((ModifyPayPasswordPresenter) this.mPresenter).setTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
    }

    public void initView() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        this.tvUserMobile.setText(EditUitls.phoneNumber(sessionUser.getCellphone(), sessionUser.getCountryCode()));
        this.etUserCode.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int i = 0;
                ModifyPayPasswordActivity.this.setSelectBtn(editable.toString().length() > 0);
                ImageView imageView = ModifyPayPasswordActivity.this.ivVercodeClose;
                if (editable.toString().length() <= 0) {
                    i = 8;
                }
                imageView.setVisibility(i);
            }
        });
    }

    public void setSelectBtn(boolean z) {
        this.tvUserBtn.setEnabled(z);
        this.tvUserBtn.setBackgroundResource(z ? C5080R.C5084drawable.btn_white_nomal : C5080R.C5084drawable.btn_white_enable_nomal);
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View
    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View
    public void setSuccess() {
        Bundle bundle = new Bundle();
        bundle.putString(ApiConstant.DATA, this.etUserCode.getText().toString().trim());
        ModifyPasswordPresenter.startActivity(this, bundle);
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View
    public void setTitleText(int i) {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(getBaseContext(), i));
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View
    public void setUserVerificationText(String str) {
        this.tvUserVerification.setText(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View
    public void setUserVerificationBackground(int i) {
        this.tvUserVerification.setBackgroundResource(i);
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View
    public void setUserVerificationEnable(boolean z) {
        this.tvUserVerification.setEnabled(z);
    }

    @Override // com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View
    public boolean isUserVerficationViewNull() {
        return this.tvUserVerification == null;
    }

    @OnClick({2131428312, 2131428319, 2131427690})
    public void onClick(View view) {
        int id = view.getId();
        if (!AntiShake.check(Integer.valueOf(id))) {
            if (id == C5080R.C5085id.tv_user_btn) {
                SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
                ((ModifyPayPasswordPresenter) this.mPresenter).checkSmsCaptcha(sessionUser.getCellphone(), sessionUser.getCountryCode(), this.etUserCode.getText().toString().trim());
            } else if (id == C5080R.C5085id.tv_user_verification) {
                SessionUser sessionUser2 = SessionManager.getDefault().getSessionUser();
                ((ModifyPayPasswordPresenter) this.mPresenter).sendCode(sessionUser2.getCellphone(), sessionUser2.getCountryCode());
            } else if (id == C5080R.C5085id.iv_vercode_close) {
                this.etUserCode.setText("");
            }
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
