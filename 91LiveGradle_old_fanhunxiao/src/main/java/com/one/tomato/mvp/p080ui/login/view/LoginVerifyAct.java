package com.one.tomato.mvp.p080ui.login.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.support.p002v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.ForgetPsSec;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView;
import com.one.tomato.mvp.p080ui.login.presenter.LoginPresenter;
import com.one.tomato.thirdpart.captcha.CaptchaUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.LoginVerifyAct */
/* compiled from: LoginVerifyAct.kt */
public final class LoginVerifyAct extends MvpBaseActivity<ILoginContact$ILoginView, LoginPresenter> implements ILoginContact$ILoginView {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private String account = "";
    private CaptchaUtil captchaUtil;
    private String country_code = "";
    private String country_name = "";
    private int loginQuickType = 7;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.login_verify_act;
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView
    public void handleVerifyPhoneCode(ForgetPsSec forgetPsSec) {
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView
    public void handlerSafetyVerify(LoginInfo loginInfo) {
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void onError(String str) {
    }

    public static final /* synthetic */ LoginPresenter access$getMPresenter$p(LoginVerifyAct loginVerifyAct) {
        return (LoginPresenter) loginVerifyAct.getMPresenter();
    }

    /* renamed from: com.one.tomato.mvp.ui.login.view.LoginVerifyAct$Companion */
    /* compiled from: LoginVerifyAct.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(int i, Context context, String str, String str2, String str3) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(str, "account");
            Intent intent = new Intent();
            intent.putExtra("verify_type", i);
            intent.putExtra("verify_account", str);
            intent.putExtra("country_code", str2);
            intent.putExtra("country_name", str3);
            intent.setClass(context, LoginVerifyAct.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public LoginPresenter createPresenter() {
        return new LoginPresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        String str;
        String str2;
        String str3;
        Intent intent = getIntent();
        this.loginQuickType = intent != null ? intent.getIntExtra("verify_type", 7) : 7;
        Intent intent2 = getIntent();
        if (intent2 == null || (str = intent2.getStringExtra("verify_account")) == null) {
            str = "";
        }
        this.account = str;
        Intent intent3 = getIntent();
        if (intent3 == null || (str2 = intent3.getStringExtra("country_code")) == null) {
            str2 = "";
        }
        this.country_code = str2;
        Intent intent4 = getIntent();
        if (intent4 == null || (str3 = intent4.getStringExtra("country_name")) == null) {
            str3 = "";
        }
        this.country_name = str3;
        this.captchaUtil = new CaptchaUtil(getMContext());
        addOnclick();
        int i = this.loginQuickType;
        if (i == 6) {
            ((TextView) _$_findCachedViewById(R$id.tv_login_title)).setText(AppUtil.getString(R.string.login_verify_email));
            Context mContext = getMContext();
            if (mContext != null) {
                Drawable drawable = ContextCompat.getDrawable(mContext, R.drawable.register_email);
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                }
                TextView textView = (TextView) _$_findCachedViewById(R$id.account_text);
                if (textView != null) {
                    textView.setCompoundDrawables(drawable, null, null, null);
                }
                TextView textView2 = (TextView) _$_findCachedViewById(R$id.account_text);
                Intrinsics.checkExpressionValueIsNotNull(textView2, "account_text");
                textView2.setText(this.account);
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        } else if (i == 7) {
            ((TextView) _$_findCachedViewById(R$id.tv_login_title)).setText(AppUtil.getString(R.string.login_verify_phone));
            Context mContext2 = getMContext();
            if (mContext2 != null) {
                Drawable drawable2 = ContextCompat.getDrawable(mContext2, R.drawable.login_phone);
                if (drawable2 != null) {
                    drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                }
                TextView textView3 = (TextView) _$_findCachedViewById(R$id.account_text);
                if (textView3 != null) {
                    textView3.setCompoundDrawables(drawable2, null, null, null);
                }
                TextView textView4 = (TextView) _$_findCachedViewById(R$id.account_text);
                Intrinsics.checkExpressionValueIsNotNull(textView4, "account_text");
                textView4.setText('+' + this.country_code + ' ' + this.account);
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView
    public void handlerLogin(LoginInfo loginInfo) {
        if (this.loginQuickType == 7) {
            PreferencesUtil.getInstance().putString("country_name", this.country_name);
            PreferencesUtil.getInstance().putString("country_code", this.country_code);
            PreferencesUtil.getInstance().putString("login_user_phone", this.account);
            PreferencesUtil.getInstance().putString("login_user_account", null);
            return;
        }
        PreferencesUtil.getInstance().putString("login_user_account", this.account);
        PreferencesUtil.getInstance().putString("country_name", null);
        PreferencesUtil.getInstance().putString("country_code", null);
        PreferencesUtil.getInstance().putString("login_user_phone", null);
    }

    private final void addOnclick() {
        ((TextView) _$_findCachedViewById(R$id.tv_get_code)).setOnClickListener(new LoginVerifyAct$addOnclick$1(this));
        ((TextView) _$_findCachedViewById(R$id.tv_login)).setOnClickListener(new LoginVerifyAct$addOnclick$2(this));
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_back);
        if (imageView != null) {
            imageView.setOnClickListener(new LoginVerifyAct$addOnclick$3(this));
        }
        CaptchaUtil captchaUtil2 = this.captchaUtil;
        if (captchaUtil2 != null) {
            captchaUtil2.setCaptchaUtilListener(new LoginVerifyAct$addOnclick$4(this));
        }
    }

    /* access modifiers changed from: private */
    public final void sendCode() {
        ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_input_code);
        if (clearEditText != null) {
            clearEditText.post(new LoginVerifyAct$sendCode$1(this));
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        dismissDialog();
        finish();
    }

    /* access modifiers changed from: private */
    public final void showImageVer() {
        if (DBUtil.getSystemParam().loginCaptcha == 1) {
            CaptchaUtil captchaUtil2 = this.captchaUtil;
            if (captchaUtil2 != null) {
                captchaUtil2.validate();
                return;
            }
            return;
        }
        login("");
    }

    /* access modifiers changed from: private */
    public final void login(String str) {
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_login);
        if (textView != null) {
            textView.post(new LoginVerifyAct$login$1(this, str));
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        CaptchaUtil captchaUtil2 = this.captchaUtil;
        if (captchaUtil2 != null) {
            captchaUtil2.onDestroy();
        }
    }
}
