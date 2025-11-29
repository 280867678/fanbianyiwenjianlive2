package com.one.tomato.mvp.p080ui.login.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.p002v4.app.NotificationCompat;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.ForgetPsSec;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView;
import com.one.tomato.mvp.p080ui.login.presenter.RegisterPresenter;
import com.one.tomato.thirdpart.captcha.CaptchaUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity */
public final class ForgetPsActivity extends MvpBaseActivity<ILoginContact$ILoginView, RegisterPresenter> implements ILoginContact$ILoginView {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private CaptchaUtil captchaUtil;
    private boolean isCodeInput;
    private boolean isPSInput1;
    private boolean isPSInput2;
    private boolean isPhoneInput;
    private String sec = "";
    private int step = 1;
    private int type;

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
        return R.layout.activity_forget_ps;
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView
    public void handlerLogin(LoginInfo loginInfo) {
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

    public static final /* synthetic */ RegisterPresenter access$getMPresenter$p(ForgetPsActivity forgetPsActivity) {
        return (RegisterPresenter) forgetPsActivity.getMPresenter();
    }

    public static final /* synthetic */ void access$nextAccount(ForgetPsActivity forgetPsActivity) {
        forgetPsActivity.nextAccount();
    }

    public static final /* synthetic */ void access$sendCode(ForgetPsActivity forgetPsActivity) {
        forgetPsActivity.sendCode();
    }

    /* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity$Companion */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, ForgetPsActivity.class);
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

    private final void changeUI() {
        int i = this.type;
        if (i == 0) {
            ((TextView) _$_findCachedViewById(R$id.tv_register_title)).setText(getString(R.string.login_forget_password));
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.ll_select);
            Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_select");
            linearLayout.setVisibility(0);
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R$id.ll_input_account);
            Intrinsics.checkExpressionValueIsNotNull(linearLayout2, "ll_input_account");
            linearLayout2.setVisibility(8);
            ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_input_password);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "cl_input_password");
            constraintLayout.setVisibility(8);
        } else if (i == 1) {
            int i2 = this.step;
            if (i2 == 1) {
                ((TextView) _$_findCachedViewById(R$id.tv_register_title)).setText(R.string.forget_ps_title1);
                LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R$id.ll_select);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout3, "ll_select");
                linearLayout3.setVisibility(8);
                LinearLayout linearLayout4 = (LinearLayout) _$_findCachedViewById(R$id.ll_input_account);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout4, "ll_input_account");
                linearLayout4.setVisibility(0);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_forget_phone);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout2, "cl_forget_phone");
                constraintLayout2.setVisibility(0);
                ConstraintLayout constraintLayout3 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_forget_email);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout3, "cl_forget_email");
                constraintLayout3.setVisibility(8);
                ConstraintLayout constraintLayout4 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_input_password);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout4, "cl_input_password");
                constraintLayout4.setVisibility(8);
            } else if (i2 == 2) {
                ((TextView) _$_findCachedViewById(R$id.tv_register_title)).setText(R.string.forget_ps_title2);
                LinearLayout linearLayout5 = (LinearLayout) _$_findCachedViewById(R$id.ll_select);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout5, "ll_select");
                linearLayout5.setVisibility(8);
                LinearLayout linearLayout6 = (LinearLayout) _$_findCachedViewById(R$id.ll_input_account);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout6, "ll_input_account");
                linearLayout6.setVisibility(8);
                ConstraintLayout constraintLayout5 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_input_password);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout5, "cl_input_password");
                constraintLayout5.setVisibility(0);
            }
        } else if (i == 2) {
            int i3 = this.step;
            if (i3 == 1) {
                ((TextView) _$_findCachedViewById(R$id.tv_register_title)).setText(getString(R.string.forget_email));
                LinearLayout linearLayout7 = (LinearLayout) _$_findCachedViewById(R$id.ll_select);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout7, "ll_select");
                linearLayout7.setVisibility(8);
                LinearLayout linearLayout8 = (LinearLayout) _$_findCachedViewById(R$id.ll_input_account);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout8, "ll_input_account");
                linearLayout8.setVisibility(0);
                ConstraintLayout constraintLayout6 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_forget_phone);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout6, "cl_forget_phone");
                constraintLayout6.setVisibility(8);
                ConstraintLayout constraintLayout7 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_forget_email);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout7, "cl_forget_email");
                constraintLayout7.setVisibility(0);
                ConstraintLayout constraintLayout8 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_input_password);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout8, "cl_input_password");
                constraintLayout8.setVisibility(8);
            } else if (i3 == 2) {
                ((TextView) _$_findCachedViewById(R$id.tv_register_title)).setText(R.string.forget_ps_title2);
                LinearLayout linearLayout9 = (LinearLayout) _$_findCachedViewById(R$id.ll_select);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout9, "ll_select");
                linearLayout9.setVisibility(8);
                LinearLayout linearLayout10 = (LinearLayout) _$_findCachedViewById(R$id.ll_input_account);
                Intrinsics.checkExpressionValueIsNotNull(linearLayout10, "ll_input_account");
                linearLayout10.setVisibility(8);
                ConstraintLayout constraintLayout9 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_input_password);
                Intrinsics.checkExpressionValueIsNotNull(constraintLayout9, "cl_input_password");
                constraintLayout9.setVisibility(0);
            }
        }
    }

    private final void addListener() {
        ((ImageView) _$_findCachedViewById(R$id.iv_back)).setOnClickListener(new ForgetPsActivity$addListener$1(this));
        TextView textView = (TextView) _$_findCachedViewById(R$id.forget_phone);
        if (textView != null) {
            textView.setOnClickListener(new ForgetPsActivity$addListener$2(this));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.forget_email);
        if (textView2 != null) {
            textView2.setOnClickListener(new ForgetPsActivity$addListener$3(this));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.forget_other);
        if (textView3 != null) {
            textView3.setOnClickListener(new ForgetPsActivity$addListener$4(this));
        }
        ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setOnClickListener(new ForgetPsActivity$addListener$5(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_arrow_right)).setOnClickListener(new ForgetPsActivity$addListener$6(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_login_phone)).setOnClickListener(new ForgetPsActivity$addListener$7(this));
        ((EditText) _$_findCachedViewById(R$id.et_country_code)).addTextChangedListener(new ForgetPsActivity$addListener$8(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_phone)).addTextChangedListener(new ForgetPsActivity$addListener$9(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input_email)).addTextChangedListener(new ForgetPsActivity$addListener$10(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_verify_code)).addTextChangedListener(new ForgetPsActivity$addListener$11(this));
        ((TextView) _$_findCachedViewById(R$id.tv_get_code)).setOnClickListener(new ForgetPsActivity$addListener$12(this));
        ((TextView) _$_findCachedViewById(R$id.tv_input_account_next)).setOnClickListener(new ForgetPsActivity$addListener$13(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input_ps1)).addTextChangedListener(new ForgetPsActivity$addListener$14(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input_ps2)).addTextChangedListener(new ForgetPsActivity$addListener$15(this));
        ((TextView) _$_findCachedViewById(R$id.tv_input_ps_next)).setOnClickListener(new ForgetPsActivity$addListener$16(this));
        CaptchaUtil captchaUtil2 = this.captchaUtil;
        if (captchaUtil2 != null) {
            captchaUtil2.setCaptchaUtilListener(new ForgetPsActivity$addListener$17(this));
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("captchaUtil");
            throw null;
        }
    }

    private final void sendCode() {
        ((TextView) _$_findCachedViewById(R$id.tv_get_code)).postDelayed(new ForgetPsActivity$sendCode$1(this), 500);
    }

    private final void nextAccount() {
        hideKeyBoard(this);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_verify_code);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_verify_code");
        String obj = clearEditText.getText().toString();
        if (obj != null) {
            linkedHashMap.put("verifyCode", StringsKt__StringsKt.trim(obj).toString());
            int i = this.type;
            if (i == 1) {
                EditText editText = (EditText) _$_findCachedViewById(R$id.et_country_code);
                Intrinsics.checkExpressionValueIsNotNull(editText, "et_country_code");
                String obj2 = editText.getText().toString();
                if (obj2 != null) {
                    linkedHashMap.put("countryCode", StringsKt__StringsKt.trim(obj2).toString());
                    ClearEditText clearEditText2 = (ClearEditText) _$_findCachedViewById(R$id.et_phone);
                    Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_phone");
                    String obj3 = clearEditText2.getText().toString();
                    if (obj3 != null) {
                        linkedHashMap.put("phone", StringsKt__StringsKt.trim(obj3).toString());
                        RegisterPresenter registerPresenter = (RegisterPresenter) getMPresenter();
                        if (registerPresenter != null) {
                            registerPresenter.verifyPhoneCode(linkedHashMap);
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            } else if (i == 2) {
                ClearEditText clearEditText3 = (ClearEditText) _$_findCachedViewById(R$id.et_input_email);
                Intrinsics.checkExpressionValueIsNotNull(clearEditText3, "et_input_email");
                String obj4 = clearEditText3.getText().toString();
                if (obj4 != null) {
                    linkedHashMap.put(NotificationCompat.CATEGORY_EMAIL, StringsKt__StringsKt.trim(obj4).toString());
                    RegisterPresenter registerPresenter2 = (RegisterPresenter) getMPresenter();
                    if (registerPresenter2 != null) {
                        registerPresenter2.varifyEmail(linkedHashMap);
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView
    public void handleVerifyPhoneCode(ForgetPsSec forgetPsSec) {
        hideWaitingDialog();
        this.sec = forgetPsSec != null ? forgetPsSec.getSec() : null;
        this.step = 2;
        changeUI();
    }

    private final void nextPs() {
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
        if (DBUtil.getSystemParam().loginCaptcha == 1) {
            CaptchaUtil captchaUtil2 = this.captchaUtil;
            if (captchaUtil2 != null) {
                captchaUtil2.validate();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("captchaUtil");
                throw null;
            }
        } else {
            login("");
        }
    }

    private final void login(String str) {
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_get_code);
        if (textView != null) {
            textView.post(new ForgetPsActivity$login$1(this, str));
        }
    }

    private final void otherType() {
        CustomAlertDialog customAlertDialog = new CustomAlertDialog(this);
        customAlertDialog.setTitle(R.string.forget_by_tomato_title);
        customAlertDialog.setMessage(R.string.forget_by_tomato_message);
        customAlertDialog.setCancelButton(R.string.forget_by_tomato_nag);
        customAlertDialog.setConfirmButton(R.string.forget_by_tomato_pos, new ForgetPsActivity$otherType$1(customAlertDialog));
        customAlertDialog.setCancelButtonTextColor(R.color.tip_color);
        customAlertDialog.setConfirmButtonTextColor(R.color.tip_color);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        hideWaitingDialog();
        setResult(-1);
        finish();
    }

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
}
