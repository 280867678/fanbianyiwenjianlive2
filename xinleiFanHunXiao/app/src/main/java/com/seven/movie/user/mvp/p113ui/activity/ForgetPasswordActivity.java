package com.seven.movie.user.mvp.p113ui.activity;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.EditUitls;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.ForgetPasswordContract;
import com.seven.movie.user.mvp.presenter.ForgetPasswordPresenter;
import com.seven.movie.user.p112di.component.DaggerForgetPasswordComponent;
import com.seven.movie.user.p112di.module.ForgetPasswordModule;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity */
/* loaded from: classes6.dex */
public class ForgetPasswordActivity extends HLWBaseActivity<ForgetPasswordPresenter> implements ForgetPasswordContract.View {
    @BindView(2131427607)
    EditText etUserCode;
    @BindView(2131427609)
    EditText etUserPassword;
    private boolean isInputCompelete = false;
    private boolean isPassword = false;
    @BindView(2131427813)
    ImageView mIvPasswordClose;
    @BindView(2131427884)
    ImageView mIvVercodeClose;
    @BindView(2131428266)
    RelativeLayout mRlEyes;
    @BindView(2131428057)
    LinearLayout mUserModifyPassword;
    @BindView(2131427734)
    ImageView tbUserEye;
    @BindView(2131428805)
    TextView tvUserBtn;
    @BindView(2131428829)
    TextView tvUserMobile;
    @BindView(2131428857)
    TextView tvUserVerification;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerForgetPasswordComponent.builder().appComponent(appComponent).forgetPasswordModule(new ForgetPasswordModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5749R.C5756layout.activity_forget_password;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(getBaseContext(), C5749R.string.user_modify_password));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
        initdata();
    }

    public void initdata() {
        this.etUserCode.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                boolean z = true;
                int i = 0;
                ForgetPasswordActivity.this.isInputCompelete = editable.toString().length() > 0;
                ForgetPasswordActivity forgetPasswordActivity = ForgetPasswordActivity.this;
                if (!forgetPasswordActivity.isPassword || !ForgetPasswordActivity.this.isInputCompelete) {
                    z = false;
                }
                forgetPasswordActivity.setSelectBtn(z);
                ForgetPasswordActivity forgetPasswordActivity2 = ForgetPasswordActivity.this;
                ImageView imageView = forgetPasswordActivity2.mIvVercodeClose;
                if (!forgetPasswordActivity2.isInputCompelete) {
                    i = 8;
                }
                imageView.setVisibility(i);
            }
        });
        this.mRlEyes.setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$ForgetPasswordActivity$tuBOWl480vIKOLNuJyWrTT1PFdc
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ForgetPasswordActivity.this.lambda$initdata$0$ForgetPasswordActivity(view, motionEvent);
            }
        });
        this.etUserPassword.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                boolean z = true;
                int i = 0;
                ForgetPasswordActivity.this.isPassword = editable.length() > 0;
                ForgetPasswordActivity forgetPasswordActivity = ForgetPasswordActivity.this;
                if (!forgetPasswordActivity.isPassword || !ForgetPasswordActivity.this.isInputCompelete) {
                    z = false;
                }
                forgetPasswordActivity.setSelectBtn(z);
                ForgetPasswordActivity forgetPasswordActivity2 = ForgetPasswordActivity.this;
                ImageView imageView = forgetPasswordActivity2.mIvPasswordClose;
                if (!forgetPasswordActivity2.isPassword) {
                    i = 8;
                }
                imageView.setVisibility(i);
            }
        });
    }

    public /* synthetic */ boolean lambda$initdata$0$ForgetPasswordActivity(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.tbUserEye.setImageResource(C5749R.mipmap.reg_password_ic_display);
            this.etUserPassword.setInputType(1);
        } else if (action == 1) {
            this.tbUserEye.setImageResource(C5749R.mipmap.reg_password_ic_hide);
            this.etUserPassword.setInputType(129);
        }
        return true;
    }

    public void setSelectBtn(boolean z) {
        this.tvUserBtn.setEnabled(z);
        this.tvUserBtn.setBackgroundResource(z ? C5749R.C5753drawable.btn_white_nomal : C5749R.C5753drawable.btn_white_enable_nomal);
    }

    @OnClick({2131428805, 2131428857, 2131427884, 2131427813})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5749R.C5754id.tv_user_btn) {
            ((ForgetPasswordPresenter) this.mPresenter).passwordForget(this.etUserCode.getText().toString(), this.etUserPassword.getText().toString().trim());
        } else if (id == C5749R.C5754id.tv_user_verification) {
            ((ForgetPasswordPresenter) this.mPresenter).initRequest();
        } else if (id == C5749R.C5754id.iv_vercode_close) {
            this.etUserCode.setText("");
        } else if (id == C5749R.C5754id.iv_password_close) {
            this.etUserPassword.setText("");
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    @Override // com.seven.movie.user.mvp.contract.ForgetPasswordContract.View
    public void modifySuccess() {
        EventBus.getDefault().post(false, "close_activity");
    }

    @Override // com.seven.movie.user.mvp.contract.ForgetPasswordContract.View
    public void setMobileCountryNum(String str, String str2) {
        this.tvUserMobile.setText(EditUitls.phoneNumber(str, str2));
    }

    @Override // com.seven.movie.user.mvp.contract.ForgetPasswordContract.View
    public void setUserVerificationText(String str) {
        this.tvUserVerification.setText(str);
    }

    @Override // com.seven.movie.user.mvp.contract.ForgetPasswordContract.View
    public void setUserVerificationBackground(int i) {
        this.tvUserVerification.setBackgroundResource(i);
    }

    @Override // com.seven.movie.user.mvp.contract.ForgetPasswordContract.View
    public void setUserVerificationEnable(boolean z) {
        this.tvUserVerification.setEnabled(z);
    }

    @Override // com.seven.movie.user.mvp.contract.ForgetPasswordContract.View
    public boolean isUserVerficationViewNull() {
        return this.tvUserVerification == null;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showMessage(@NonNull @NotNull String str) {
        if (!TextUtils.isEmpty(str)) {
            Toast.makeText(this, str, 0).show();
        } else {
            Toast.makeText(this, "错误信息为空", 0).show();
        }
    }
}
