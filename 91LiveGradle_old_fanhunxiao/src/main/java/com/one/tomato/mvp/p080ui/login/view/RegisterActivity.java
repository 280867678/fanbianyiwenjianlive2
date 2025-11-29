package com.one.tomato.mvp.p080ui.login.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.ForgetPsSec;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView;
import com.one.tomato.mvp.p080ui.login.presenter.RegisterPresenter;
import com.one.tomato.thirdpart.captcha.CaptchaUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DeviceInfoUtil;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.encrypt.MD5Util;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity extends MvpBaseActivity<ILoginContact$ILoginView, RegisterPresenter> implements ILoginContact$ILoginView {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private CaptchaUtil captchaUtil;
    private String emailCode = "";
    private boolean isEmailCodeInput;
    private boolean isEmailInput;
    private boolean isPSInput1;
    private boolean isPSInput2;
    private boolean isPhoneCodeInput;
    private boolean isPhoneInput;
    private String phoneCode = "";
    private int step = 1;
    private int type = 1;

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
        return R.layout.activity_register;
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

    public static final /* synthetic */ CaptchaUtil access$getCaptchaUtil$p(RegisterActivity registerActivity) {
        CaptchaUtil captchaUtil2 = registerActivity.captchaUtil;
        if (captchaUtil2 != null) {
            return captchaUtil2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("captchaUtil");
        throw null;
    }

    public static final /* synthetic */ RegisterPresenter access$getMPresenter$p(RegisterActivity registerActivity) {
        return (RegisterPresenter) registerActivity.getMPresenter();
    }

    /* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$Companion */
    /* compiled from: RegisterActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, RegisterActivity.class);
            ((Activity) context).startActivityForResult(intent, 1);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public RegisterPresenter createPresenter() {
        return new RegisterPresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        this.captchaUtil = new CaptchaUtil(this);
        changeUI();
        addListener();
    }

    /* access modifiers changed from: private */
    public final void changeUI() {
        int i = this.type;
        boolean z = false;
        if (i == 1) {
            int i2 = this.step;
            if (i2 == 1) {
                ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_select);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "cl_select");
                constraintLayout.setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.tv_register_phone)).setTextColor(getResources().getColor(R.color.text_dark));
                ((TextView) _$_findCachedViewById(R$id.tv_register_phone)).setTextSize(2, 18.0f);
                View _$_findCachedViewById = _$_findCachedViewById(R$id.view_register_phone_line);
                Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById, "view_register_phone_line");
                _$_findCachedViewById.setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.tv_register_email)).setTextColor(getResources().getColor(R.color.text_light));
                ((TextView) _$_findCachedViewById(R$id.tv_register_email)).setTextSize(2, 16.0f);
                View _$_findCachedViewById2 = _$_findCachedViewById(R$id.view_register_email_line);
                Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById2, "view_register_email_line");
                _$_findCachedViewById2.setVisibility(8);
                LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_input_account);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_input_account");
                linearLayout.setVisibility(0);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_forget_phone);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout2, "cl_forget_phone");
                constraintLayout2.setVisibility(0);
                ConstraintLayout constraintLayout3 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_forget_email);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout3, "cl_forget_email");
                constraintLayout3.setVisibility(8);
                ImageView imageView = (ImageView) _$_findCachedViewById(R$id.iv_select_protocol);
                Intrinsics.checkExpressionValueIsNotNull(imageView, "iv_select_protocol");
                imageView.setSelected(true);
                ConstraintLayout constraintLayout4 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_input_password);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout4, "cl_input_password");
                constraintLayout4.setVisibility(8);
                ((ClearEditText) _$_findCachedViewById(R$id.et_verify_code)).setText(this.phoneCode);
                TextView textView = (TextView) _$_findCachedViewById(R$id.tv_get_code);
                Intrinsics.checkExpressionValueIsNotNull(textView, "tv_get_code");
                textView.setEnabled(this.isPhoneInput);
                TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_input_account_next);
                Intrinsics.checkExpressionValueIsNotNull(textView2, "tv_input_account_next");
                if (this.isPhoneInput && this.isPhoneCodeInput) {
                    z = true;
                }
                textView2.setEnabled(z);
                TimerTaskUtil.getInstance().onStop();
                ((TextView) _$_findCachedViewById(R$id.tv_get_code)).setText(R.string.register_get_code);
            } else if (i2 == 2) {
                ConstraintLayout constraintLayout5 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_select);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout5, "cl_select");
                constraintLayout5.setVisibility(8);
                LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R$id.ll_input_account);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout2, "ll_input_account");
                linearLayout2.setVisibility(8);
                ConstraintLayout constraintLayout6 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_input_password);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout6, "cl_input_password");
                constraintLayout6.setVisibility(0);
            }
        } else if (i == 2) {
            int i3 = this.step;
            if (i3 == 1) {
                ConstraintLayout constraintLayout7 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_select);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout7, "cl_select");
                constraintLayout7.setVisibility(0);
                ((TextView) _$_findCachedViewById(R$id.tv_register_phone)).setTextColor(getResources().getColor(R.color.text_light));
                ((TextView) _$_findCachedViewById(R$id.tv_register_phone)).setTextSize(2, 16.0f);
                View _$_findCachedViewById3 = _$_findCachedViewById(R$id.view_register_phone_line);
                Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById3, "view_register_phone_line");
                _$_findCachedViewById3.setVisibility(8);
                ((TextView) _$_findCachedViewById(R$id.tv_register_email)).setTextColor(getResources().getColor(R.color.text_dark));
                ((TextView) _$_findCachedViewById(R$id.tv_register_email)).setTextSize(2, 18.0f);
                View _$_findCachedViewById4 = _$_findCachedViewById(R$id.view_register_email_line);
                Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById4, "view_register_email_line");
                _$_findCachedViewById4.setVisibility(0);
                LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R$id.ll_input_account);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout3, "ll_input_account");
                linearLayout3.setVisibility(0);
                ConstraintLayout constraintLayout8 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_forget_phone);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout8, "cl_forget_phone");
                constraintLayout8.setVisibility(8);
                ConstraintLayout constraintLayout9 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_forget_email);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout9, "cl_forget_email");
                constraintLayout9.setVisibility(0);
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R$id.iv_select_protocol);
                Intrinsics.checkExpressionValueIsNotNull(imageView2, "iv_select_protocol");
                imageView2.setSelected(true);
                ConstraintLayout constraintLayout10 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_input_password);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout10, "cl_input_password");
                constraintLayout10.setVisibility(8);
                ((ClearEditText) _$_findCachedViewById(R$id.et_verify_code)).setText(this.emailCode);
                TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_get_code);
                Intrinsics.checkExpressionValueIsNotNull(textView3, "tv_get_code");
                textView3.setEnabled(this.isEmailInput);
                TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_input_account_next);
                Intrinsics.checkExpressionValueIsNotNull(textView4, "tv_input_account_next");
                if (this.isEmailInput && this.isEmailCodeInput) {
                    z = true;
                }
                textView4.setEnabled(z);
                TimerTaskUtil.getInstance().onStop();
                ((TextView) _$_findCachedViewById(R$id.tv_get_code)).setText(R.string.register_get_code);
            } else if (i3 == 2) {
                ConstraintLayout constraintLayout11 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_select);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout11, "cl_select");
                constraintLayout11.setVisibility(8);
                LinearLayout linearLayout4 = (LinearLayout) _$_findCachedViewById(R$id.ll_input_account);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout4, "ll_input_account");
                linearLayout4.setVisibility(8);
                ConstraintLayout constraintLayout12 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_input_password);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout12, "cl_input_password");
                constraintLayout12.setVisibility(0);
            }
        }
    }

    private final void addListener() {
        ((ImageView) _$_findCachedViewById(R$id.iv_back)).setOnClickListener(new RegisterActivity$addListener$1(this));
        ((TextView) _$_findCachedViewById(R$id.tv_register_phone)).setOnClickListener(new RegisterActivity$addListener$2(this));
        ((TextView) _$_findCachedViewById(R$id.tv_register_email)).setOnClickListener(new RegisterActivity$addListener$3(this));
        ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setOnClickListener(new RegisterActivity$addListener$4(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_arrow_right)).setOnClickListener(new RegisterActivity$addListener$5(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_login_phone)).setOnClickListener(new RegisterActivity$addListener$6(this));
        ((EditText) _$_findCachedViewById(R$id.et_country_code)).addTextChangedListener(new RegisterActivity$addListener$7(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_phone)).addTextChangedListener(new RegisterActivity$addListener$8(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input_email)).addTextChangedListener(new RegisterActivity$addListener$9(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_verify_code)).addTextChangedListener(new RegisterActivity$addListener$10(this));
        ((TextView) _$_findCachedViewById(R$id.tv_get_code)).setOnClickListener(new RegisterActivity$addListener$11(this));
        ((TextView) _$_findCachedViewById(R$id.tv_input_account_next)).setOnClickListener(new RegisterActivity$addListener$12(this));
        ((TextView) _$_findCachedViewById(R$id.tv_protocal)).setOnClickListener(new RegisterActivity$addListener$13(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_select_protocol)).setOnClickListener(new RegisterActivity$addListener$14(this));
        ((TextView) _$_findCachedViewById(R$id.tv_login)).setOnClickListener(new RegisterActivity$addListener$15(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input_ps1)).addTextChangedListener(new RegisterActivity$addListener$16(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input_ps2)).addTextChangedListener(new RegisterActivity$addListener$17(this));
        ((TextView) _$_findCachedViewById(R$id.tv_input_ps_next)).setOnClickListener(new RegisterActivity$addListener$18(this));
        CaptchaUtil captchaUtil2 = this.captchaUtil;
        if (captchaUtil2 != null) {
            captchaUtil2.setCaptchaUtilListener(new RegisterActivity$addListener$19(this));
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("captchaUtil");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void sendVerCode() {
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_get_code);
        if (textView != null) {
            textView.post(new RegisterActivity$sendVerCode$1(this));
        }
    }

    /* access modifiers changed from: private */
    public final void registerVer(String str) {
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_input_account_next);
        if (textView != null) {
            textView.post(new RegisterActivity$registerVer$1(this, str));
        }
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView
    public void handlerLogin(LoginInfo loginInfo) {
        hideWaitingDialog();
        this.step = 2;
        changeUI();
    }

    /* access modifiers changed from: private */
    public final void nextPs() {
        ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_input_ps1);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_input_ps1");
        if (clearEditText.getText().toString().length() < 6) {
            ToastUtil.showCenterToast((int) R.string.ps_length_tip1);
            return;
        }
        ClearEditText clearEditText2 = (ClearEditText) _$_findCachedViewById(R$id.et_input_ps2);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_input_ps2");
        if (clearEditText2.getText().toString().length() < 6) {
            ToastUtil.showCenterToast((int) R.string.ps_length_tip2);
            return;
        }
        ClearEditText clearEditText3 = (ClearEditText) _$_findCachedViewById(R$id.et_input_ps1);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText3, "et_input_ps1");
        String obj = clearEditText3.getText().toString();
        ClearEditText clearEditText4 = (ClearEditText) _$_findCachedViewById(R$id.et_input_ps2);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText4, "et_input_ps2");
        if (!Intrinsics.areEqual(obj, clearEditText4.getText().toString())) {
            ToastUtil.showCenterToast((int) R.string.ps_twice_tip);
            return;
        }
        hideKeyBoard(this);
        showWaitingDialog();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
        ClearEditText clearEditText5 = (ClearEditText) _$_findCachedViewById(R$id.et_input_ps1);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText5, "et_input_ps1");
        String obj2 = clearEditText5.getText().toString();
        if (obj2 != null) {
            linkedHashMap.put("firstPassword", StringsKt__StringsKt.trim(obj2).toString());
            ClearEditText clearEditText6 = (ClearEditText) _$_findCachedViewById(R$id.et_input_ps2);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText6, "et_input_ps2");
            String obj3 = clearEditText6.getText().toString();
            if (obj3 != null) {
                linkedHashMap.put("secondPassword", StringsKt__StringsKt.trim(obj3).toString());
                linkedHashMap.put("token", DBUtil.getToken());
                RegisterPresenter registerPresenter = (RegisterPresenter) getMPresenter();
                if (registerPresenter != null) {
                    registerPresenter.requestRegisterUpdate(linkedHashMap);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void onError(String str) {
        hideWaitingDialog();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        hideWaitingDialog();
        RegisterUpdateActivity.Companion.startActivity(this);
        PreferencesUtil.getInstance().putBoolean("level_first_login", true);
        setResult(-1);
        finish();
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1 || i != 111) {
            return;
        }
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setText(extras.getString("country_name", AppUtil.getString(R.string.location_country_china)));
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString("country_code", AppUtil.getString(R.string.country_code_china));
                    ((EditText) _$_findCachedViewById(R$id.et_country_code)).setText(string);
                    ((EditText) _$_findCachedViewById(R$id.et_country_code)).setSelection(string.length());
                    return;
                }
                Intrinsics.throwNpe();
                throw null;
            }
            Intrinsics.throwNpe();
            throw null;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        TimerTaskUtil.getInstance().onStop();
        CaptchaUtil captchaUtil2 = this.captchaUtil;
        if (captchaUtil2 != null) {
            captchaUtil2.onDestroy();
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("captchaUtil");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final String getRegId() {
        int memberId = DBUtil.getMemberId();
        int i = memberId % 10;
        int i2 = (memberId % 100) / 10;
        if (i > i2) {
            i2 = i;
            i = i2;
        }
        String uniqueDeviceID = DeviceInfoUtil.getUniqueDeviceID();
        String md5 = MD5Util.md5(uniqueDeviceID + memberId);
        Intrinsics.checkExpressionValueIsNotNull(md5, "MD5Util.md5(devCode + memberId)");
        if (md5 != null) {
            String upperCase = md5.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
            if (upperCase != null) {
                String substring = upperCase.substring(i, i2);
                Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                LogUtil.m2060i("regId = " + substring);
                return substring;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
