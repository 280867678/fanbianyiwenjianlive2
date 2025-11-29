package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
import android.os.CountDownTimer;
import android.support.p025v4.app.FragmentActivity;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import cn.jiguang.internal.JConstants;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.p245b.DiskCacheStrategy;
import com.p168a.p169a.JSON;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.CodeUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.SystemUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.VerifyUtils;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.StringCallback;
import java.util.HashMap;
import p054c.Call;
import p054c.Request;

/* loaded from: classes2.dex */
public class RegisterActivity extends BaseActivity {
    private final int REGISTER = 0;
    @BindView
    EditText mCodeEt;
    private CountDownTimer mCountDownTimer;
    private int mJoinType;
    @BindView
    EditText mMobileEt;
    @BindView
    EditText mPassCodeEt;
    @BindView
    View mPassV;
    @BindView
    TextView mRegisterTv;
    @BindView
    TextView mSendVerifyTv;
    @BindView
    TextView tvConfirmBtn;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_register_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        this.mJoinType = getIntent().getIntExtra("join_type", 0);
        initView();
    }

    private void initView() {
        this.tvConfirmBtn.setClickable(false);
        if (this.mJoinType == 1) {
            this.mRegisterTv.setVisibility(0);
            this.mPassV.setVisibility(0);
            this.mPassCodeEt.setHint(getString(R.string.please_set_new_password));
        }
        this.mMobileEt.setText(SharedPreferenceHelper.m4342c());
        this.mMobileEt.addTextChangedListener(new TextWatcher() { // from class: com.wasai.apk.activity.RegisterActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(RegisterActivity.this.mMobileEt.getText().toString()) || TextUtils.isEmpty(RegisterActivity.this.mCodeEt.getText().toString()) || TextUtils.isEmpty(RegisterActivity.this.mPassCodeEt.getText().toString())) {
                    RegisterActivity.this.tvConfirmBtn.setClickable(false);
                    RegisterActivity.this.tvConfirmBtn.setBackgroundResource(R.drawable.bg_login_btn);
                    return;
                }
                RegisterActivity.this.tvConfirmBtn.setClickable(true);
                RegisterActivity.this.tvConfirmBtn.setBackgroundResource(R.drawable.bg_login_btn);
            }
        });
        this.mCodeEt.addTextChangedListener(new TextWatcher() { // from class: com.wasai.apk.activity.RegisterActivity.5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(RegisterActivity.this.mMobileEt.getText().toString()) || TextUtils.isEmpty(RegisterActivity.this.mCodeEt.getText().toString()) || TextUtils.isEmpty(RegisterActivity.this.mPassCodeEt.getText().toString())) {
                    RegisterActivity.this.tvConfirmBtn.setClickable(false);
                    RegisterActivity.this.tvConfirmBtn.setBackgroundResource(R.drawable.bg_login_btn);
                    return;
                }
                RegisterActivity.this.tvConfirmBtn.setClickable(true);
                RegisterActivity.this.tvConfirmBtn.setBackgroundResource(R.drawable.bg_login_btn);
            }
        });
        this.mPassCodeEt.addTextChangedListener(new TextWatcher() { // from class: com.wasai.apk.activity.RegisterActivity.6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(RegisterActivity.this.mMobileEt.getText().toString()) || TextUtils.isEmpty(RegisterActivity.this.mCodeEt.getText().toString()) || TextUtils.isEmpty(RegisterActivity.this.mPassCodeEt.getText().toString())) {
                    RegisterActivity.this.tvConfirmBtn.setClickable(false);
                    RegisterActivity.this.tvConfirmBtn.setBackgroundResource(R.drawable.bg_login_btn);
                    return;
                }
                RegisterActivity.this.tvConfirmBtn.setClickable(true);
                RegisterActivity.this.tvConfirmBtn.setBackgroundResource(R.drawable.bg_login_btn);
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.confirm_tv) {
            if (id == R.id.login_tv) {
                startActivity(new Intent(getApplicationContext(), PhoneLoginActivity.class));
                finish();
            } else if (id == R.id.register_tv) {
                Intent intent = new Intent(getApplicationContext(), RegisterActivity.class);
                intent.putExtra("join_type", 0);
                startActivity(intent);
                finish();
            } else if (id == R.id.send_verify_tv) {
                showVerifyDialog();
            }
        } else if (this.mJoinType == 0) {
            getRealIp();
        } else {
            updatePassword();
        }
    }

    private void updatePassword() {
        final String trim = this.mMobileEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.phone_number_null);
        } else if (!VerifyUtils.m3812a(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.wrong_phone_number);
        } else {
            String trim2 = this.mCodeEt.getText().toString().trim();
            if (TextUtils.isEmpty(trim2)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_code_number_null);
                return;
            }
            final String trim3 = this.mPassCodeEt.getText().toString().trim();
            if (TextUtils.isEmpty(trim3)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_new_password);
            } else if (trim3.length() < 6 || trim3.length() > 16) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.new_length_wrong);
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("phone", trim);
                hashMap.put("password", trim3);
                hashMap.put("smsCode", trim2);
                OkHttpUtils.m387e().m380a(ChatApi.f21855bX).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.RegisterActivity.7
                    /* renamed from: a */
                    public void onResponse(BaseResponse baseResponse, int i) {
                        RegisterActivity.this.dismissLoadingDialog();
                        if (baseResponse == null) {
                            ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.set_new_password_fail);
                        } else if (baseResponse.m_istatus == 1) {
                            SharedPreferenceHelper.m4351a(RegisterActivity.this.getApplicationContext(), trim);
                            SharedPreferenceHelper.m4344b(RegisterActivity.this.getApplicationContext(), trim3);
                            ToastUtil.m3819b(RegisterActivity.this.getApplicationContext(), R.string.set_new_password_success);
                            RegisterActivity.this.startActivity(new Intent(RegisterActivity.this.getApplicationContext(), PhoneLoginActivity.class));
                            RegisterActivity.this.finish();
                        } else {
                            String str = baseResponse.m_strMessage;
                            if (!TextUtils.isEmpty(str)) {
                                ToastUtil.m3821a(RegisterActivity.this.getApplicationContext(), str);
                            } else {
                                ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.set_new_password_fail);
                            }
                        }
                    }

                    @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onError(Call eVar, Exception exc, int i) {
                        super.onError(eVar, exc, i);
                        ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.set_new_password_fail);
                        RegisterActivity.this.dismissLoadingDialog();
                    }

                    @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onBefore(Request aaVar, int i) {
                        super.onBefore(aaVar, i);
                        RegisterActivity.this.showLoadingDialog();
                    }
                });
            }
        }
    }

    private void getRealIp() {
        OkHttpUtils.m388d().m380a(ChatApi.f21924cn).m384a().m350b(new StringCallback() { // from class: com.wasai.apk.activity.RegisterActivity.8
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                try {
                    RegisterActivity.this.register("0.0.0.0");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            /* renamed from: a */
            public void onResponse(String str, int i) {
                try {
                    C6047k.m3851a("WX真实IP: " + str);
                    if (TextUtils.isEmpty(str) || !str.contains("{") || !str.contains("}")) {
                        RegisterActivity.this.register("0.0.0.0");
                    } else {
                        try {
                            String substring = str.substring(str.indexOf("{"), str.indexOf("}") + 1);
                            C6047k.m3851a("截取的: " + substring);
                            String h = JSON.m17434b(substring).m16959h("cip");
                            if (!TextUtils.isEmpty(h)) {
                                RegisterActivity.this.register(h);
                            } else {
                                RegisterActivity.this.register("0.0.0.0");
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            RegisterActivity.this.register("0.0.0.0");
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    try {
                        RegisterActivity.this.register("0.0.0.0");
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void register(String str) {
        final String trim = this.mMobileEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.phone_number_null);
        } else if (!VerifyUtils.m3812a(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.wrong_phone_number);
        } else {
            String trim2 = this.mCodeEt.getText().toString().trim();
            if (TextUtils.isEmpty(trim2)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_code_number_null);
                return;
            }
            final String trim3 = this.mPassCodeEt.getText().toString().trim();
            if (TextUtils.isEmpty(trim3)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_password);
            } else if (trim3.length() < 6 || trim3.length() > 16) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.length_wrong);
            } else {
                String str2 = "Android " + SystemUtil.m3830a();
                String a = SystemUtil.m3829a(getApplicationContext());
                HashMap hashMap = new HashMap();
                hashMap.put("phone", trim);
                hashMap.put("password", trim3);
                hashMap.put("smsCode", trim2);
                hashMap.put("t_phone_type", "Android");
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                hashMap.put("t_system_version", str2);
                hashMap.put("deviceNumber", a);
                hashMap.put("ip", str);
                String e = AppManager.m4489h().m4492e();
                if (TextUtils.isEmpty(e)) {
                    e = CodeUtil.m3880a(getApplicationContext());
                }
                hashMap.put("shareUserId", e);
                OkHttpUtils.m387e().m380a(ChatApi.f21854bW).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ChatUserInfo>>() { // from class: com.wasai.apk.activity.RegisterActivity.9
                    /* renamed from: a */
                    public void onResponse(BaseResponse<ChatUserInfo> baseResponse, int i) {
                        C6047k.m3849b("注册==--", JSON.m17447a(baseResponse));
                        RegisterActivity.this.dismissLoadingDialog();
                        if (baseResponse == null) {
                            ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.register_fail);
                        } else if (baseResponse.m_istatus == 1) {
                            SharedPreferenceHelper.m4351a(RegisterActivity.this.getApplicationContext(), trim);
                            SharedPreferenceHelper.m4344b(RegisterActivity.this.getApplicationContext(), trim3);
                            CodeUtil.m3877c(RegisterActivity.this.getApplicationContext());
                            ToastUtil.m3819b(RegisterActivity.this.getApplicationContext(), R.string.register_success);
                            RegisterActivity.this.startActivity(new Intent(RegisterActivity.this.getApplicationContext(), PhoneLoginActivity.class));
                            RegisterActivity.this.finish();
                        } else {
                            String str3 = baseResponse.m_strMessage;
                            if (!TextUtils.isEmpty(str3)) {
                                ToastUtil.m3821a(RegisterActivity.this.getApplicationContext(), str3);
                            } else {
                                ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.register_fail);
                            }
                        }
                    }

                    @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onBefore(Request aaVar, int i) {
                        super.onBefore(aaVar, i);
                        RegisterActivity.this.showLoadingDialog();
                    }

                    @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onError(Call eVar, Exception exc, int i) {
                        super.onError(eVar, exc, i);
                        RegisterActivity.this.dismissLoadingDialog();
                        ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.system_error);
                    }
                });
            }
        }
    }

    private void showVerifyDialog() {
        String trim = this.mMobileEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.phone_number_null);
        } else if (!VerifyUtils.m3812a(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.wrong_phone_number);
        } else {
            Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
            View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_sms_verify_layout, (ViewGroup) null);
            setVerifyDialogView(inflate, dialog, trim);
            dialog.setContentView(inflate);
            Point point = new Point();
            getWindowManager().getDefaultDisplay().getSize(point);
            Window window = dialog.getWindow();
            if (window != null) {
                window.getAttributes().width = point.x;
                window.setGravity(17);
            }
            dialog.setCanceledOnTouchOutside(true);
            if (!isFinishing()) {
                dialog.show();
            }
        }
    }

    private void setVerifyDialogView(View view, final Dialog dialog, final String str) {
        ((ImageView) view.findViewById(R.id.cancel_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.RegisterActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        final ImageView imageView = (ImageView) view.findViewById(R.id.code_iv);
        final String str2 = ChatApi.f21840bI + str;
        System.out.println("==--http setVerifyDialogView url=  " + str2);
        Glide.m11477a((FragmentActivity) this).m11132a(str2).m11402a(DiskCacheStrategy.f13961b).m11387b(true).m11167a(imageView);
        ((TextView) view.findViewById(R.id.change_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.RegisterActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Glide.m11477a((FragmentActivity) RegisterActivity.this).m11132a(str2).m11402a(DiskCacheStrategy.f13961b).m11387b(true).m11167a(imageView);
            }
        });
        final EditText editText = (EditText) view.findViewById(R.id.code_et);
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.RegisterActivity.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String trim = editText.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.please_input_image_code);
                    return;
                }
                RegisterActivity.this.checkVerifyCode(trim, str);
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkVerifyCode(final String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str2);
        hashMap.put("verifyCode", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21841bJ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.RegisterActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.wrong_image_code);
                } else {
                    RegisterActivity.this.sendSmsVerifyCode(str);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.wrong_image_code);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSmsVerifyCode(String str) {
        String trim = this.mMobileEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.phone_number_null);
        } else if (!VerifyUtils.m3812a(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.wrong_phone_number);
        } else {
            HashMap hashMap = new HashMap();
            hashMap.put("phone", trim);
            hashMap.put("resType", "1");
            hashMap.put("verifyCode", str);
            OkHttpUtils.m387e().m380a(ChatApi.f21884c).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.RegisterActivity.3
                /* renamed from: a */
                public void onResponse(BaseResponse baseResponse, int i) {
                    C6047k.m3849b("获取短信验证码==--", JSON.m17447a(baseResponse));
                    RegisterActivity.this.dismissLoadingDialog();
                    if (baseResponse != null && baseResponse.m_istatus == 1) {
                        String str2 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str2) && str2.contains(RegisterActivity.this.getResources().getString(R.string.send_success))) {
                            ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.send_success_des);
                            RegisterActivity.this.startCountDown();
                        }
                    } else if (baseResponse == null || baseResponse.m_istatus != 0) {
                        ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.send_code_fail);
                    } else {
                        String str3 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str3)) {
                            ToastUtil.m3821a(RegisterActivity.this.getApplicationContext(), str3);
                        } else {
                            ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.send_code_fail);
                        }
                    }
                }

                @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onBefore(Request aaVar, int i) {
                    super.onBefore(aaVar, i);
                    RegisterActivity.this.showLoadingDialog();
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                    super.onError(eVar, exc, i);
                    RegisterActivity.this.dismissLoadingDialog();
                    ToastUtil.m3822a(RegisterActivity.this.getApplicationContext(), (int) R.string.system_error);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.wasai.apk.activity.RegisterActivity$4] */
    public void startCountDown() {
        this.mSendVerifyTv.setClickable(false);
        this.mCountDownTimer = new CountDownTimer(JConstants.MIN, 1000L) { // from class: com.wasai.apk.activity.RegisterActivity.4
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                RegisterActivity.this.mSendVerifyTv.setText(RegisterActivity.this.getResources().getString(R.string.re_send_one) + (j / 1000) + RegisterActivity.this.getResources().getString(R.string.second));
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                RegisterActivity.this.mSendVerifyTv.setClickable(true);
                RegisterActivity.this.mSendVerifyTv.setText(R.string.get_code_one);
                if (RegisterActivity.this.mCountDownTimer != null) {
                    RegisterActivity.this.mCountDownTimer.cancel();
                    RegisterActivity.this.mCountDownTimer = null;
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.mCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.mCountDownTimer = null;
        }
    }
}
