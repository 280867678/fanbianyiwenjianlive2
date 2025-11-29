package com.seven.movie.user.mvp.p113ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.jess.arms.base.BaseActivity;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.EditUitls;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.LoginRegisterContract;
import com.seven.movie.user.mvp.model.entity.rep.PhoneCheckp;
import com.seven.movie.user.mvp.presenter.ForgetPasswordPresenter;
import com.seven.movie.user.mvp.presenter.LoginRegisterPresenter;
import com.seven.movie.user.p112di.component.DaggerLoginRegisterComponent;
import com.seven.movie.user.widget.LoginView;
import com.seven.movie.user.widget.RegisterView;
import com.seven.movie.user.widget.VerficationCodeView;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.USER_NEW_LOGIN_ACTIVITY)
/* renamed from: com.seven.movie.user.mvp.ui.activity.LoginRegisterActivity */
/* loaded from: classes6.dex */
public class LoginRegisterActivity extends HLWBaseActivity<LoginRegisterPresenter> implements LoginRegisterContract.View {
    @BindView(2131428098)
    LoginView mLoginView;
    @BindView(2131428363)
    StatusBar mSbTitle;
    @BindView(2131428340)
    RegisterView rvRegister;
    @BindView(2131428911)
    VerficationCodeView vcVerfication;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerLoginRegisterComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_login_register;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
        initTitle();
    }

    public void initTitle() {
        this.mSbTitle.setImmersive(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ((LoginRegisterPresenter) this.mPresenter).init(intent);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void initRegisterView() {
        this.mSbTitle.setTitle(ArmsUtils.getString(this, C5753R.string.user_register));
        this.mSbTitle.setRightText(ArmsUtils.getString(this, C5753R.string.user_login));
        this.mSbTitle.setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$YWmBEHg7LdYNBRSeK53yfU08oZM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initRegisterView$0$LoginRegisterActivity(view);
            }
        });
        this.mSbTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$LwcSRfrSGyvNuBy_CoPjNXn1q8M
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initRegisterView$1$LoginRegisterActivity(view);
            }
        });
        this.rvRegister.setUserCodeListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$Z5XRiJzbvNpzeGVNM7XRA4m2Nn0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initRegisterView$2$LoginRegisterActivity(view);
            }
        });
        this.rvRegister.setNextOnclickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$BfyOJXtoH20lv5NoeeJsGiOfstw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initRegisterView$3$LoginRegisterActivity(view);
            }
        });
        this.rvRegister.setProtocolListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.LoginRegisterActivity.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putString(ApiConstant.WEB_URL, "file:///android_asset/HLWUserApp.html");
                bundle.putString("title", LoginRegisterActivity.this.getResources().getString(C5753R.string.user_agreement));
                bundle.putBoolean(ApiConstant.WIDE_VIEW_PORT, false);
                Utils.navigation(LoginRegisterActivity.this, RouterHub.SHARE_NORMAL_ACTIVITY_WEB, bundle);
            }
        });
    }

    public /* synthetic */ void lambda$initRegisterView$0$LoginRegisterActivity(View view) {
        ((LoginRegisterPresenter) this.mPresenter).lunchRegisterToLogin();
    }

    public /* synthetic */ void lambda$initRegisterView$1$LoginRegisterActivity(View view) {
        killMyself();
    }

    public /* synthetic */ void lambda$initRegisterView$2$LoginRegisterActivity(View view) {
        startActivity(new Intent(this, SearchStateNumActivity.class));
    }

    public /* synthetic */ void lambda$initRegisterView$3$LoginRegisterActivity(View view) {
        ((LoginRegisterPresenter) this.mPresenter).isPhoneNum();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void initVerficationView() {
        this.mSbTitle.setTitle(ArmsUtils.getString(this, C5753R.string.user_verfication));
        this.mSbTitle.setRightText("");
        this.mSbTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$Eu4pneEXYl8SjL82Vclb9fOa_Sg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initVerficationView$4$LoginRegisterActivity(view);
            }
        });
        this.vcVerfication.setCountryCodeValue(getContryCode());
        this.vcVerfication.setCountryCode(EditUitls.phoneNumber(getMobileNum(), getContryCode()));
        this.vcVerfication.setCountry(this.rvRegister.getContry());
        this.vcVerfication.setOnCodeListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$belFAQwh1uQF9UPSmdpGLTx1Fjo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initVerficationView$5$LoginRegisterActivity(view);
            }
        });
        this.vcVerfication.setOnRegisterListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$Op6DPVcM9Vn9PHH4pVcs0y2hF1c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initVerficationView$6$LoginRegisterActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initVerficationView$4$LoginRegisterActivity(View view) {
        ((LoginRegisterPresenter) this.mPresenter).lunchVerificationToRegister();
    }

    public /* synthetic */ void lambda$initVerficationView$5$LoginRegisterActivity(View view) {
        ((LoginRegisterPresenter) this.mPresenter).sendCode();
    }

    public /* synthetic */ void lambda$initVerficationView$6$LoginRegisterActivity(View view) {
        ((LoginRegisterPresenter) this.mPresenter).checkBeforeSignUp(this.vcVerfication.getCode(), this.vcVerfication.getPassword());
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void initLoginView() {
        this.mSbTitle.setTitle(ArmsUtils.getString(this, C5753R.string.user_password_login));
        this.mSbTitle.setRightText(ArmsUtils.getString(this, C5753R.string.user_register));
        this.mSbTitle.setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$T2qgNu_hZ1Y1CMtCs1islSe8eWc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initLoginView$7$LoginRegisterActivity(view);
            }
        });
        this.mSbTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$PFiHleK6EhPhKHV4zcslJPtmcXk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initLoginView$8$LoginRegisterActivity(view);
            }
        });
        this.mSbTitle.setTitle("密码登录");
        this.mLoginView.setFastLoginListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$rGe7IZ51miS06zGIFU8Wf7vHbGg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initLoginView$9$LoginRegisterActivity(view);
            }
        });
        this.mLoginView.setPasswordListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$D-U1IkL9H4ITy24zeLIKbBPATdU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initLoginView$10$LoginRegisterActivity(view);
            }
        });
        this.mLoginView.setFastToPasswordLoginListener(new LoginView.OnFastLoginListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$D7ZX6a9G5JKCJRm4DIU_tWUYd-A
            @Override // com.seven.movie.user.widget.LoginView.OnFastLoginListener
            public final void setOnValues(String str) {
                LoginRegisterActivity.this.lambda$initLoginView$11$LoginRegisterActivity(str);
            }
        });
        this.mLoginView.setForgetPasswordListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.LoginRegisterActivity.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ((LoginRegisterPresenter) ((BaseActivity) LoginRegisterActivity.this).mPresenter).isRegisterMobileNum();
            }
        });
        this.mLoginView.setCodeListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$QxQF2j-Op7vfNa3mYMSTiS2uMdI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initLoginView$12$LoginRegisterActivity(view);
            }
        });
        this.mLoginView.setCountryCodeListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$LoginRegisterActivity$F4rmWriICx5_sa2bbYva8B8ZTdo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterActivity.this.lambda$initLoginView$13$LoginRegisterActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initLoginView$7$LoginRegisterActivity(View view) {
        this.mLoginView.clearData();
        ((LoginRegisterPresenter) this.mPresenter).lunchLoginToRegister();
    }

    public /* synthetic */ void lambda$initLoginView$8$LoginRegisterActivity(View view) {
        killMyself();
    }

    public /* synthetic */ void lambda$initLoginView$9$LoginRegisterActivity(View view) {
        ((LoginRegisterPresenter) this.mPresenter).fastLogin(this.mLoginView.getMobileNum(), this.mLoginView.getCode(), this.mLoginView.getContryCode());
    }

    public /* synthetic */ void lambda$initLoginView$10$LoginRegisterActivity(View view) {
        ((LoginRegisterPresenter) this.mPresenter).login(this.mLoginView.getMobileNum(), this.mLoginView.getPassword(), this.mLoginView.getContryCode());
    }

    public /* synthetic */ void lambda$initLoginView$11$LoginRegisterActivity(String str) {
        this.mSbTitle.setTitle(StringUtils.emptyString(str));
    }

    public /* synthetic */ void lambda$initLoginView$12$LoginRegisterActivity(View view) {
        ((LoginRegisterPresenter) this.mPresenter).sendCode();
    }

    public /* synthetic */ void lambda$initLoginView$13$LoginRegisterActivity(View view) {
        startActivity(new Intent(this, SearchStateNumActivity.class));
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void showLoginView() {
        this.mLoginView.setVisibility(0);
        this.rvRegister.setVisibility(8);
        this.vcVerfication.setVisibility(8);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void showRegisterView() {
        this.mLoginView.setVisibility(8);
        this.rvRegister.setVisibility(0);
        this.vcVerfication.setVisibility(8);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void showVerficaitonView() {
        this.mLoginView.setVisibility(8);
        this.rvRegister.setVisibility(8);
        this.vcVerfication.setVisibility(0);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public String getVerficationCountry() {
        return this.vcVerfication.getContry();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public String getVerficationCountryCode() {
        return this.vcVerfication.getContryCode();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void setVerficationCodeText(String str) {
        this.vcVerfication.setUserCodeText(str);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void isVerficationCodeEnable(boolean z) {
        this.vcVerfication.isUserCodeEnable(z);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void lunchActivity() {
        ((LoginRegisterPresenter) this.mPresenter).lunchLoginToRegister();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public String getLoginMobileNum() {
        return this.mLoginView.getMobileNum();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public String getLoginCountryCode() {
        return this.mLoginView.getContryCode();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void setLoginVerficationCodeText(String str) {
        this.mLoginView.setUserCodeText(str);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void isLoginVerficationCodeEnable(boolean z) {
        this.mLoginView.isUserCodeEnable(z);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public String getRegisterInvitation() {
        return this.rvRegister.getInvitationCode();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void lunchLoginToRegister() {
        this.rvRegister.clearData();
        AnimationUtil.startLoginInAnimation(this.mLoginView, this.rvRegister);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void lunchRegisterToLogin() {
        this.mLoginView.clearData();
        AnimationUtil.startLoginInAnimation(this.rvRegister, this.mLoginView);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void lunchRegisterToVerfication() {
        this.vcVerfication.clearData();
        AnimationUtil.startLoginInAnimation(this.rvRegister, this.vcVerfication);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void lunchVerficationToRegister() {
        AnimationUtil.startLoginOutAnimation(this.vcVerfication, this.rvRegister);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void setLoginCountry(String str) {
        this.mLoginView.setCountry(str);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void setRegisterCountry(String str) {
        this.rvRegister.setCountry(str);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void setLoginCountryCode(String str) {
        this.mLoginView.setCountryCode(str);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void setRegisterCountryCode(String str) {
        this.rvRegister.setCountryCode(str);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void isLoginPhoneRigster() {
        Bundle bundle = new Bundle();
        bundle.putString(ApiConstant.MOBILE_NUM, this.mLoginView.getMobileNum());
        bundle.putString(ApiConstant.CONTRY_CODE, this.mLoginView.getContryCode());
        bundle.putInt("type", 2);
        ForgetPasswordPresenter.startActivity(this, bundle);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void hideTitleRightText() {
        this.mSbTitle.setRightText("");
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public String getAppInvitationCode() {
        return this.vcVerfication.getInvitationCode();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public String getContryCode() {
        return this.rvRegister.getContryCode();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public void isPhoneSuccess(PhoneCheckp phoneCheckp) {
        ((LoginRegisterPresenter) this.mPresenter).lunchRegisterToVerification();
        this.vcVerfication.setData(phoneCheckp);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public String getInvitationCode() {
        return OpenInstallDataUtils.getInvitationNewCode(SessionManager.getDefault().getOpenInstallData());
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.View
    public String getMobileNum() {
        return this.rvRegister.getMobileText();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !((LoginRegisterPresenter) this.mPresenter).setKeyDownBack()) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int providerPageId() {
        return ((LoginRegisterPresenter) this.mPresenter).isRegister() ? 5 : -1;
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
