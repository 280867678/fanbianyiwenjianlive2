package com.one.tomato.mvp.p080ui.login.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.p002v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.ForgetPsSec;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.entity.p079db.SystemParam;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView;
import com.one.tomato.mvp.p080ui.login.presenter.LoginPresenter;
import com.one.tomato.mvp.p080ui.login.view.LoginVerifyAct;
import com.one.tomato.thirdpart.captcha.CaptchaUtil;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.one.tomato.widget.ClearEditText;
import com.totfq.liverr.R;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.slf4j.Marker;

/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity */
/* compiled from: LoginActivity.kt */
public final class LoginActivity extends MvpBaseActivity<ILoginContact$ILoginView, LoginPresenter> implements ILoginContact$ILoginView {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private CaptchaUtil captchaUtil;
    private boolean isInputAccount;
    private boolean isInputCode;
    private boolean isInputPassword;
    private boolean isInputPhone;
    private String loginLastAccount = "";
    private int loginQuickType = 7;
    private int loginType;
    private SystemParam systemParam;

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
        return R.layout.activity_login;
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView
    public void handleVerifyPhoneCode(ForgetPsSec forgetPsSec) {
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void onError(String str) {
    }

    public static final /* synthetic */ LoginPresenter access$getMPresenter$p(LoginActivity loginActivity) {
        return (LoginPresenter) loginActivity.getMPresenter();
    }

    /* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$Companion */
    /* compiled from: LoginActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, LoginActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public LoginPresenter createPresenter() {
        return new LoginPresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        LoginPresenter loginPresenter = (LoginPresenter) getMPresenter();
        if (loginPresenter != null) {
            loginPresenter.requestCountryCodeFromDB();
        }
        SystemParam systemParam2 = DBUtil.getSystemParam();
        Intrinsics.checkExpressionValueIsNotNull(systemParam2, "DBUtil.getSystemParam()");
        this.systemParam = systemParam2;
        this.captchaUtil = new CaptchaUtil(getMContext());
        String string = PreferencesUtil.getInstance().getString("login_user_phone", "");
        Intrinsics.checkExpressionValueIsNotNull(string, "PreferencesUtil.getInsta…sConstant.USER_PHONE, \"\")");
        this.loginLastAccount = string;
        if (TextUtils.isEmpty(this.loginLastAccount)) {
            String string2 = PreferencesUtil.getInstance().getString("login_user_account", "");
            Intrinsics.checkExpressionValueIsNotNull(string2, "PreferencesUtil.getInsta…onstant.USER_ACCOUNT, \"\")");
            this.loginLastAccount = string2;
        }
        if (!TextUtils.isEmpty(this.loginLastAccount)) {
            this.loginType = 10;
            SystemParam systemParam3 = this.systemParam;
            if (systemParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("systemParam");
                throw null;
            } else if (systemParam3.multipleDevice == 0) {
                this.loginType = 2;
            }
        } else {
            this.loginType = PreferencesUtil.getInstance().getInt("login_type", 2);
        }
        changeUI();
        addListener();
    }

    /* access modifiers changed from: private */
    public final void changeUI() {
        RoundedImageView roundedImageView;
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_login);
        if (textView != null) {
            textView.setText(getString(R.string.login_handle));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.tv_register);
        if (textView2 != null) {
            textView2.setText(getString(R.string.login_no_account));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.tv_register);
        if (textView3 != null) {
            Context mContext = getMContext();
            if (mContext != null) {
                textView3.setTextColor(ContextCompat.getColor(mContext, R.color.text_middle));
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
        int i = this.loginType;
        if (i == 2) {
            ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_phone_account);
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R$id.liner_login_out);
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            TextView textView4 = (TextView) _$_findCachedViewById(R$id.text_change_account);
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = (TextView) _$_findCachedViewById(R$id.tv_login_title);
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            ((TextView) _$_findCachedViewById(R$id.tv_login_title)).setText(R.string.login_type_account);
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_login_out);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            ConstraintLayout constraintLayout2 = (ConstraintLayout) _$_findCachedViewById(R$id.con_register_phone);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout2, "con_register_phone");
            constraintLayout2.setVisibility(8);
            ConstraintLayout constraintLayout3 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_password);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout3, "cl_login_password");
            constraintLayout3.setVisibility(0);
            ConstraintLayout constraintLayout4 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_quick);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout4, "cl_login_quick");
            constraintLayout4.setVisibility(8);
            TextView textView6 = (TextView) _$_findCachedViewById(R$id.text_find_account);
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R$id.constraintLayout);
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(R$id.ll_protocal);
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            TextView textView8 = (TextView) _$_findCachedViewById(R$id.tv_forget_ps);
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            ConstraintLayout constraintLayout5 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_account);
            if (constraintLayout5 != null) {
                constraintLayout5.setVisibility(0);
            }
            TextView textView9 = (TextView) _$_findCachedViewById(R$id.text_change_login);
            Intrinsics.checkExpressionValueIsNotNull(textView9, "text_change_login");
            textView9.setVisibility(0);
            String string = PreferencesUtil.getInstance().getString("login_user_account");
            ((ClearEditText) _$_findCachedViewById(R$id.et_account)).setText(string);
            this.isInputAccount = !TextUtils.isEmpty(string);
            this.isInputPhone = false;
            ((ClearEditText) _$_findCachedViewById(R$id.et_password)).setText("");
            this.isInputPassword = false;
            ((ClearEditText) _$_findCachedViewById(R$id.et_input_code)).setText("");
            this.isInputCode = false;
            TextView textView10 = (TextView) _$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView10, "tv_login");
            textView10.setEnabled(false);
            TextView textView11 = (TextView) _$_findCachedViewById(R$id.tv_appeal);
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
            TextView textView12 = (TextView) _$_findCachedViewById(R$id.tv_login_type_line);
            if (textView12 != null) {
                textView12.setVisibility(0);
            }
            TextView textView13 = (TextView) _$_findCachedViewById(R$id.tv_forget_ps);
            if (textView13 != null) {
                textView13.setVisibility(0);
            }
            TextView textView14 = (TextView) _$_findCachedViewById(R$id.tv_login_type_line2);
            if (textView14 != null) {
                textView14.setVisibility(0);
            }
            TextView textView15 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView15 != null) {
                textView15.setVisibility(0);
            }
            TextView textView16 = (TextView) _$_findCachedViewById(R$id.text_change_login);
            if (textView16 != null) {
                textView16.setText(AppUtil.getString(R.string.login_type_quick));
            }
        } else if (i == 3) {
            ((TextView) _$_findCachedViewById(R$id.tv_login_title)).setText(R.string.login_type_quick);
            TextView textView17 = (TextView) _$_findCachedViewById(R$id.tv_login_title);
            if (textView17 != null) {
                textView17.setVisibility(0);
            }
            TextView textView18 = (TextView) _$_findCachedViewById(R$id.text_change_login);
            Intrinsics.checkExpressionValueIsNotNull(textView18, "text_change_login");
            textView18.setVisibility(0);
            RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_login_out);
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            ConstraintLayout constraintLayout6 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_phone_account);
            if (constraintLayout6 != null) {
                constraintLayout6.setVisibility(0);
            }
            LinearLayout linearLayout4 = (LinearLayout) _$_findCachedViewById(R$id.liner_login_out);
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            ConstraintLayout constraintLayout7 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_password);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout7, "cl_login_password");
            constraintLayout7.setVisibility(8);
            TextView textView19 = (TextView) _$_findCachedViewById(R$id.text_change_account);
            if (textView19 != null) {
                textView19.setVisibility(8);
            }
            ConstraintLayout constraintLayout8 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_quick);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout8, "cl_login_quick");
            constraintLayout8.setVisibility(0);
            TextView textView20 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView20 != null) {
                textView20.setVisibility(0);
            }
            LinearLayout linearLayout5 = (LinearLayout) _$_findCachedViewById(R$id.ll_protocal);
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            TextView textView21 = (TextView) _$_findCachedViewById(R$id.tv_forget_ps);
            if (textView21 != null) {
                textView21.setVisibility(0);
            }
            ConstraintLayout constraintLayout9 = (ConstraintLayout) _$_findCachedViewById(R$id.con_register_phone);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout9, "con_register_phone");
            constraintLayout9.setVisibility(0);
            TextView textView22 = (TextView) _$_findCachedViewById(R$id.text_find_account);
            if (textView22 != null) {
                textView22.setVisibility(8);
            }
            TextView textView23 = (TextView) _$_findCachedViewById(R$id.tv_login_type_line);
            Intrinsics.checkExpressionValueIsNotNull(textView23, "tv_login_type_line");
            textView23.setVisibility(8);
            TextView textView24 = (TextView) _$_findCachedViewById(R$id.tv_login_type_line2);
            Intrinsics.checkExpressionValueIsNotNull(textView24, "tv_login_type_line2");
            textView24.setVisibility(0);
            ConstraintLayout constraintLayout10 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_account);
            if (constraintLayout10 != null) {
                constraintLayout10.setVisibility(8);
            }
            String string2 = PreferencesUtil.getInstance().getString("login_user_phone");
            ((ClearEditText) _$_findCachedViewById(R$id.et_phone)).setText(string2);
            this.isInputPhone = !TextUtils.isEmpty(string2);
            this.isInputAccount = false;
            String string3 = PreferencesUtil.getInstance().getString("country_code", AppUtil.getString(R.string.ps_city));
            Intrinsics.checkExpressionValueIsNotNull(string3, "countryCode");
            if (!StringsKt.contains$default(string3, Marker.ANY_NON_NULL_MARKER, false, 2, null)) {
                string3 = '+' + string3;
            }
            ((EditText) _$_findCachedViewById(R$id.et_country_code)).setText(string3);
            String string4 = PreferencesUtil.getInstance().getString("country_name", AppUtil.getString(R.string.location_country_china));
            ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setText(string4);
            if (AppUtil.getString(R.string.ps_city).equals(string3) && TextUtils.isEmpty(string4)) {
                ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setText(R.string.location_country_china);
            }
            ((ClearEditText) _$_findCachedViewById(R$id.et_password)).setText("");
            this.isInputPassword = false;
            ((ClearEditText) _$_findCachedViewById(R$id.et_input_code)).setText("");
            this.isInputCode = false;
            TextView textView25 = (TextView) _$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView25, "tv_login");
            textView25.setEnabled(false);
            TextView textView26 = (TextView) _$_findCachedViewById(R$id.tv_get_code);
            Intrinsics.checkExpressionValueIsNotNull(textView26, "tv_get_code");
            textView26.setEnabled(this.isInputPhone);
            TextView textView27 = (TextView) _$_findCachedViewById(R$id.tv_appeal);
            if (textView27 != null) {
                textView27.setVisibility(0);
            }
            TextView textView28 = (TextView) _$_findCachedViewById(R$id.tv_login_type_line);
            if (textView28 != null) {
                textView28.setVisibility(0);
            }
            TextView textView29 = (TextView) _$_findCachedViewById(R$id.tv_forget_ps);
            if (textView29 != null) {
                textView29.setVisibility(8);
            }
            TextView textView30 = (TextView) _$_findCachedViewById(R$id.tv_login_type_line2);
            if (textView30 != null) {
                textView30.setVisibility(8);
            }
            TextView textView31 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView31 != null) {
                textView31.setVisibility(0);
            }
            TextView textView32 = (TextView) _$_findCachedViewById(R$id.text_change_login);
            if (textView32 != null) {
                textView32.setText(AppUtil.getString(R.string.login_type_account));
            }
        } else if (i == 4) {
            ((TextView) _$_findCachedViewById(R$id.tv_login_title)).setText(getString(R.string.login_find_account_title));
            TextView textView33 = (TextView) _$_findCachedViewById(R$id.tv_login_title);
            if (textView33 != null) {
                textView33.setVisibility(0);
            }
            ConstraintLayout constraintLayout11 = (ConstraintLayout) _$_findCachedViewById(R$id.con_register_phone);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout11, "con_register_phone");
            constraintLayout11.setVisibility(8);
            ConstraintLayout constraintLayout12 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_password);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout12, "cl_login_password");
            constraintLayout12.setVisibility(0);
            ConstraintLayout constraintLayout13 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_quick);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout13, "cl_login_quick");
            constraintLayout13.setVisibility(8);
            LinearLayout linearLayout6 = (LinearLayout) _$_findCachedViewById(R$id.constraintLayout);
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(8);
            }
            TextView textView34 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView34 != null) {
                textView34.setVisibility(0);
            }
            LinearLayout linearLayout7 = (LinearLayout) _$_findCachedViewById(R$id.ll_protocal);
            if (linearLayout7 != null) {
                linearLayout7.setVisibility(8);
            }
            TextView textView35 = (TextView) _$_findCachedViewById(R$id.tv_forget_ps);
            if (textView35 != null) {
                textView35.setVisibility(8);
            }
            TextView textView36 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView36 != null) {
                textView36.setText(getString(R.string.login_aready_account));
            }
            TextView textView37 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView37 != null) {
                Context mContext2 = getMContext();
                if (mContext2 != null) {
                    textView37.setTextColor(ContextCompat.getColor(mContext2, R.color.text_light));
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
            TextView textView38 = (TextView) _$_findCachedViewById(R$id.text_find_account);
            if (textView38 != null) {
                textView38.setVisibility(8);
            }
            String string5 = PreferencesUtil.getInstance().getString("login_user_account");
            ((ClearEditText) _$_findCachedViewById(R$id.et_account)).setText(string5);
            this.isInputAccount = !TextUtils.isEmpty(string5);
            this.isInputPhone = false;
            ((ClearEditText) _$_findCachedViewById(R$id.et_password)).setText("");
            this.isInputPassword = false;
            ((ClearEditText) _$_findCachedViewById(R$id.et_input_code)).setText("");
            this.isInputCode = false;
            TextView textView39 = (TextView) _$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView39, "tv_login");
            textView39.setEnabled(false);
            TextView textView40 = (TextView) _$_findCachedViewById(R$id.tv_login);
            if (textView40 != null) {
                textView40.setText(AppUtil.getString(R.string.common_confirm));
            }
        } else if (i == 5) {
            ((TextView) _$_findCachedViewById(R$id.tv_login_title)).setText(getString(R.string.login_bind_phone));
            TextView textView41 = (TextView) _$_findCachedViewById(R$id.tv_login_title);
            if (textView41 != null) {
                textView41.setVisibility(0);
            }
            ConstraintLayout constraintLayout14 = (ConstraintLayout) _$_findCachedViewById(R$id.con_register_phone);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout14, "con_register_phone");
            constraintLayout14.setVisibility(0);
            ConstraintLayout constraintLayout15 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_password);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout15, "cl_login_password");
            constraintLayout15.setVisibility(8);
            ConstraintLayout constraintLayout16 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_quick);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout16, "cl_login_quick");
            constraintLayout16.setVisibility(0);
            TextView textView42 = (TextView) _$_findCachedViewById(R$id.text_find_account);
            if (textView42 != null) {
                textView42.setVisibility(8);
            }
            TextView textView43 = (TextView) _$_findCachedViewById(R$id.tv_forget_ps);
            if (textView43 != null) {
                textView43.setVisibility(0);
            }
            LinearLayout linearLayout8 = (LinearLayout) _$_findCachedViewById(R$id.constraintLayout);
            if (linearLayout8 != null) {
                linearLayout8.setVisibility(8);
            }
            TextView textView44 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView44 != null) {
                textView44.setVisibility(0);
            }
            LinearLayout linearLayout9 = (LinearLayout) _$_findCachedViewById(R$id.ll_protocal);
            if (linearLayout9 != null) {
                linearLayout9.setVisibility(8);
            }
            TextView textView45 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView45 != null) {
                textView45.setText(getString(R.string.login_bind_phone_promt));
            }
            TextView textView46 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView46 != null) {
                Context mContext3 = getMContext();
                if (mContext3 != null) {
                    textView46.setTextColor(ContextCompat.getColor(mContext3, R.color.text_light));
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
            String string6 = PreferencesUtil.getInstance().getString("country_code", AppUtil.getString(R.string.ps_city));
            ((EditText) _$_findCachedViewById(R$id.et_country_code)).setText(string6);
            String string7 = PreferencesUtil.getInstance().getString("country_name", "");
            ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setText(string7);
            if (AppUtil.getString(R.string.ps_city).equals(string6) && TextUtils.isEmpty(string7)) {
                ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setText(R.string.location_country_china);
            }
            String string8 = PreferencesUtil.getInstance().getString("login_user_phone");
            ((ClearEditText) _$_findCachedViewById(R$id.et_phone)).setText(string8);
            this.isInputPhone = !TextUtils.isEmpty(string8);
            this.isInputAccount = false;
            ((ClearEditText) _$_findCachedViewById(R$id.et_password)).setText("");
            this.isInputPassword = false;
            ((ClearEditText) _$_findCachedViewById(R$id.et_input_code)).setText("");
            this.isInputCode = false;
            TextView textView47 = (TextView) _$_findCachedViewById(R$id.tv_login);
            Intrinsics.checkExpressionValueIsNotNull(textView47, "tv_login");
            textView47.setEnabled(false);
            TextView textView48 = (TextView) _$_findCachedViewById(R$id.tv_get_code);
            Intrinsics.checkExpressionValueIsNotNull(textView48, "tv_get_code");
            textView48.setEnabled(this.isInputPhone);
            TextView textView49 = (TextView) _$_findCachedViewById(R$id.tv_login);
            if (textView49 != null) {
                textView49.setText(AppUtil.getString(R.string.login_bind_btn));
            }
        } else if (i == 10) {
            ConstraintLayout constraintLayout17 = (ConstraintLayout) _$_findCachedViewById(R$id.cl_login_phone_account);
            if (constraintLayout17 != null) {
                constraintLayout17.setVisibility(8);
            }
            LinearLayout linearLayout10 = (LinearLayout) _$_findCachedViewById(R$id.liner_login_out);
            if (linearLayout10 != null) {
                linearLayout10.setVisibility(0);
            }
            TextView textView50 = (TextView) _$_findCachedViewById(R$id.text_change_account);
            if (textView50 != null) {
                textView50.setVisibility(0);
            }
            TextView textView51 = (TextView) _$_findCachedViewById(R$id.tv_login_title);
            if (textView51 != null) {
                textView51.setVisibility(8);
            }
            RelativeLayout relativeLayout3 = (RelativeLayout) _$_findCachedViewById(R$id.relate_login_out);
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(0);
            }
            TextView textView52 = (TextView) _$_findCachedViewById(R$id.text_change_login);
            Intrinsics.checkExpressionValueIsNotNull(textView52, "text_change_login");
            textView52.setVisibility(8);
            String string9 = PreferencesUtil.getInstance().getString("login_member_head", "");
            if (string9 != null) {
                ImageLoaderUtil.loadHeadImage(getMContext(), (RoundedImageView) _$_findCachedViewById(R$id.round_view), new ImageBean(string9));
            }
            if (TextUtils.isEmpty(string9) && (roundedImageView = (RoundedImageView) _$_findCachedViewById(R$id.round_view)) != null) {
                roundedImageView.setImageResource(R.drawable.default_img_head);
            }
            String str = this.loginLastAccount;
            TextView textView53 = (TextView) _$_findCachedViewById(R$id.text_login_out_account);
            if (textView53 != null) {
                textView53.setText(AppUtil.getMaskPhone(str));
            }
            TextView textView54 = (TextView) _$_findCachedViewById(R$id.tv_appeal);
            if (textView54 != null) {
                textView54.setVisibility(0);
            }
            TextView textView55 = (TextView) _$_findCachedViewById(R$id.tv_login_type_line);
            if (textView55 != null) {
                textView55.setVisibility(0);
            }
            TextView textView56 = (TextView) _$_findCachedViewById(R$id.tv_forget_ps);
            if (textView56 != null) {
                textView56.setVisibility(8);
            }
            TextView textView57 = (TextView) _$_findCachedViewById(R$id.tv_login_type_line2);
            if (textView57 != null) {
                textView57.setVisibility(8);
            }
            TextView textView58 = (TextView) _$_findCachedViewById(R$id.tv_register);
            if (textView58 != null) {
                textView58.setVisibility(0);
            }
        }
    }

    private final void addListener() {
        ((ImageView) _$_findCachedViewById(R$id.iv_back)).setOnClickListener(new LoginActivity$addListener$1(this));
        ((TextView) _$_findCachedViewById(R$id.tv_country_name)).setOnClickListener(new LoginActivity$addListener$2(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_arrow_right)).setOnClickListener(new LoginActivity$addListener$3(this));
        ((ImageView) _$_findCachedViewById(R$id.iv_login_phone)).setOnClickListener(new LoginActivity$addListener$4(this));
        ((TextView) _$_findCachedViewById(R$id.tv_forget_ps)).setOnClickListener(new LoginActivity$addListener$5(this));
        ((TextView) _$_findCachedViewById(R$id.tv_login)).setOnClickListener(new LoginActivity$addListener$6(this));
        ((TextView) _$_findCachedViewById(R$id.tv_register)).setOnClickListener(new LoginActivity$addListener$7(this));
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_change_login);
        if (textView != null) {
            textView.setOnClickListener(new LoginActivity$addListener$8(this));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_change_account);
        if (textView2 != null) {
            textView2.setOnClickListener(new LoginActivity$addListener$9(this));
        }
        ((TextView) _$_findCachedViewById(R$id.tv_get_code)).setOnClickListener(new LoginActivity$addListener$10(this));
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_find_account);
        if (textView3 != null) {
            textView3.setOnClickListener(new LoginActivity$addListener$11(this));
        }
        ((TextView) _$_findCachedViewById(R$id.tv_protocal)).setOnClickListener(new LoginActivity$addListener$12(this));
        ((EditText) _$_findCachedViewById(R$id.et_country_code)).addTextChangedListener(new LoginActivity$addListener$13(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_phone)).addTextChangedListener(new LoginActivity$addListener$14(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_account)).addTextChangedListener(new LoginActivity$addListener$15(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_password)).addTextChangedListener(new LoginActivity$addListener$16(this));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input_code)).addTextChangedListener(new LoginActivity$addListener$17(this));
        TextView textView4 = (TextView) _$_findCachedViewById(R$id.tv_appeal);
        if (textView4 != null) {
            textView4.setOnClickListener(new LoginActivity$addListener$18(this));
        }
        CaptchaUtil captchaUtil2 = this.captchaUtil;
        if (captchaUtil2 != null) {
            captchaUtil2.setCaptchaUtilListener(new LoginActivity$addListener$19(this));
        }
    }

    /* access modifiers changed from: private */
    public final void sendCode() {
        ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_input_code);
        if (clearEditText != null) {
            clearEditText.post(new LoginActivity$sendCode$1(this));
        }
    }

    /* access modifiers changed from: private */
    public final void login(String str) {
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_login);
        if (textView != null) {
            textView.post(new LoginActivity$login$1(this, str));
        }
    }

    /* access modifiers changed from: private */
    public final void showImageVer() {
        if (this.loginType != 3) {
            login("");
        } else if (DBUtil.getSystemParam().loginCaptcha == 1) {
            CaptchaUtil captchaUtil2 = this.captchaUtil;
            if (captchaUtil2 != null) {
                captchaUtil2.validate();
            }
        } else {
            login("");
        }
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView
    public void handlerLogin(LoginInfo loginInfo) {
        if (3 == this.loginType) {
            PreferencesUtil instance = PreferencesUtil.getInstance();
            TextView textView = (TextView) _$_findCachedViewById(R$id.tv_country_name);
            Intrinsics.checkExpressionValueIsNotNull(textView, "tv_country_name");
            String obj = textView.getText().toString();
            int length = obj.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = obj.charAt(!z ? i : length) <= ' ';
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            instance.putString("country_name", obj.subSequence(i, length + 1).toString());
            PreferencesUtil instance2 = PreferencesUtil.getInstance();
            EditText editText = (EditText) _$_findCachedViewById(R$id.et_country_code);
            Intrinsics.checkExpressionValueIsNotNull(editText, "et_country_code");
            String obj2 = editText.getText().toString();
            int length2 = obj2.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length2) {
                boolean z4 = obj2.charAt(!z3 ? i2 : length2) <= ' ';
                if (!z3) {
                    if (!z4) {
                        z3 = true;
                    } else {
                        i2++;
                    }
                } else if (!z4) {
                    break;
                } else {
                    length2--;
                }
            }
            instance2.putString("country_code", obj2.subSequence(i2, length2 + 1).toString());
            PreferencesUtil instance3 = PreferencesUtil.getInstance();
            ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_phone);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_phone");
            String obj3 = clearEditText.getText().toString();
            int length3 = obj3.length() - 1;
            int i3 = 0;
            boolean z5 = false;
            while (i3 <= length3) {
                boolean z6 = obj3.charAt(!z5 ? i3 : length3) <= ' ';
                if (!z5) {
                    if (!z6) {
                        z5 = true;
                    } else {
                        i3++;
                    }
                } else if (!z6) {
                    break;
                } else {
                    length3--;
                }
            }
            instance3.putString("login_user_phone", obj3.subSequence(i3, length3 + 1).toString());
            PreferencesUtil.getInstance().putString("login_user_account", null);
        } else {
            ClearEditText clearEditText2 = (ClearEditText) _$_findCachedViewById(R$id.et_account);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_account");
            String obj4 = clearEditText2.getText().toString();
            int length4 = obj4.length() - 1;
            int i4 = 0;
            boolean z7 = false;
            while (i4 <= length4) {
                boolean z8 = obj4.charAt(!z7 ? i4 : length4) <= ' ';
                if (!z7) {
                    if (!z8) {
                        z7 = true;
                    } else {
                        i4++;
                    }
                } else if (!z8) {
                    break;
                } else {
                    length4--;
                }
            }
            String obj5 = obj4.subSequence(i4, length4 + 1).toString();
            if (TextUtils.isEmpty(obj5)) {
                obj5 = !TextUtils.isEmpty(this.loginLastAccount) ? this.loginLastAccount : "";
            }
            PreferencesUtil.getInstance().putString("login_user_account", obj5);
            PreferencesUtil.getInstance().putString("country_name", null);
            PreferencesUtil.getInstance().putString("country_code", null);
            PreferencesUtil.getInstance().putString("login_user_phone", null);
        }
        PreferencesUtil.getInstance().putInt("login_type", this.loginType);
    }

    @Override // com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView
    public void handlerSafetyVerify(LoginInfo loginInfo) {
        dismissDialog();
        String str = null;
        Integer valueOf = loginInfo != null ? Integer.valueOf(loginInfo.getType()) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            ToastUtil.showCenterToast(AppUtil.getString(R.string.login_account_excption));
            Intent intent = new Intent(this, AccoutnAprealActivity.class);
            Context mContext = getMContext();
            if (mContext != null) {
                mContext.startActivity(intent);
            }
        } else if (valueOf != null && valueOf.intValue() == 2) {
            LoginVerifyAct.Companion companion = LoginVerifyAct.Companion;
            Context mContext2 = getMContext();
            if (mContext2 != null) {
                String phone = loginInfo.getPhone();
                Intrinsics.checkExpressionValueIsNotNull(phone, "loginInfo.phone");
                if (loginInfo != null) {
                    str = loginInfo.getCountryCode();
                }
                companion.startAct(7, mContext2, phone, str, "");
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        } else if (valueOf != null && valueOf.intValue() == 3) {
            LoginVerifyAct.Companion companion2 = LoginVerifyAct.Companion;
            Context mContext3 = getMContext();
            if (mContext3 != null) {
                String email = loginInfo.getEmail();
                Intrinsics.checkExpressionValueIsNotNull(email, "loginInfo.email");
                companion2.startAct(6, mContext3, email, "", "");
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        dismissDialog();
        finish();
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i == 1) {
            finish();
        } else if (i == 111) {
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
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        TimerTaskUtil.getInstance().onStop();
        CaptchaUtil captchaUtil2 = this.captchaUtil;
        if (captchaUtil2 != null) {
            captchaUtil2.onDestroy();
        }
    }
}
