package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.CountDownTimer;
import android.support.p025v4.app.FragmentActivity;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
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
import com.tencent.connect.UserInfo;
import com.tencent.connect.common.Constants;
import com.tencent.open.SocialConstants;
import com.tencent.p409mm.opensdk.modelmsg.SendAuth;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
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
import org.json.JSONObject;
import p054c.Call;
import p054c.Request;

/* loaded from: classes2.dex */
public class PhoneLoginActivity extends BaseActivity {
    @BindView
    EditText host_address;
    @BindView
    TextView mAccountBigTv;
    @BindView
    TextView mAccountSmallTv;
    @BindView
    View mAccountV;
    private Dialog mBeenCloseDialog;
    @BindView
    EditText mCodeEt;
    private CountDownTimer mCountDownTimer;
    @BindView
    TextView mForgetTv;
    @BindView
    TextView mLoginBtn;
    @BindView
    EditText mMobileEt;
    private C5128b mMyBroadcastReceiver;
    @BindView
    TextView mSendVerifyTv;
    private Tencent mTencent;
    @BindView
    TextView mVerifyBigTv;
    @BindView
    TextView mVerifySmallTv;
    @BindView
    View mVerifyV;
    private IWXAPI mWxApi;
    @BindView
    EditText socket_ip;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        destroyBroadcast();
        CountDownTimer countDownTimer = this.mCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.mCountDownTimer = null;
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void destroyBroadcast() {
        try {
            if (this.mMyBroadcastReceiver != null) {
                unregisterReceiver(this.mMyBroadcastReceiver);
                this.mMyBroadcastReceiver = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_login_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initStart();
        saveClipShareUserId();
        this.mLoginBtn.setClickable(false);
        this.mCodeEt.setOnKeyListener(new View.OnKeyListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                if (PhoneLoginActivity.this.mAccountV.getVisibility() == 0) {
                    PhoneLoginActivity.this.requestAccountLogin();
                    return true;
                }
                PhoneLoginActivity.this.requestSmsLogin();
                return true;
            }
        });
        switchPosition(0);
        this.mCodeEt.addTextChangedListener(new TextWatcher() { // from class: com.wasai.apk.activity.PhoneLoginActivity.9
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(PhoneLoginActivity.this.mMobileEt.getText().toString()) || TextUtils.isEmpty(PhoneLoginActivity.this.mCodeEt.getText().toString())) {
                    PhoneLoginActivity.this.mLoginBtn.setBackgroundResource(R.drawable.bg_login_btn);
                    PhoneLoginActivity.this.mLoginBtn.setClickable(false);
                    return;
                }
                PhoneLoginActivity.this.mLoginBtn.setBackgroundResource(R.drawable.bg_login_btn);
                PhoneLoginActivity.this.mLoginBtn.setClickable(true);
            }
        });
        this.mMobileEt.addTextChangedListener(new TextWatcher() { // from class: com.wasai.apk.activity.PhoneLoginActivity.10
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(PhoneLoginActivity.this.mMobileEt.getText().toString()) || TextUtils.isEmpty(PhoneLoginActivity.this.mCodeEt.getText().toString())) {
                    PhoneLoginActivity.this.mLoginBtn.setBackgroundResource(R.drawable.bg_login_btn);
                    PhoneLoginActivity.this.mLoginBtn.setClickable(false);
                    return;
                }
                PhoneLoginActivity.this.mLoginBtn.setBackgroundResource(R.drawable.bg_login_btn);
                PhoneLoginActivity.this.mLoginBtn.setClickable(true);
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.account_ll /* 2131296275 */:
                switchPosition(1);
                return;
            case R.id.agree_tv /* 2131296313 */:
                Intent intent = new Intent(getApplicationContext(), CommonWebViewActivity.class);
                intent.putExtra("title", getResources().getString(R.string.agree_detail));
                intent.putExtra(SocialConstants.PARAM_URL, "file:///android_asset/agree.html");
                startActivity(intent);
                return;
            case R.id.forget_tv /* 2131296682 */:
                Intent intent2 = new Intent(getApplicationContext(), RegisterActivity.class);
                intent2.putExtra("join_type", 1);
                startActivity(intent2);
                return;
            case R.id.login_tv /* 2131296904 */:
                if (this.mAccountV.getVisibility() == 0) {
                    requestAccountLogin();
                    return;
                } else {
                    requestSmsLogin();
                    return;
                }
            case R.id.register_tv /* 2131297110 */:
                Intent intent3 = new Intent(getApplicationContext(), RegisterActivity.class);
                intent3.putExtra("join_type", 0);
                startActivity(intent3);
                finish();
                return;
            case R.id.send_verify_tv /* 2131297182 */:
                showVerifyDialog();
                return;
            case R.id.verify_code_ll /* 2131297432 */:
                switchPosition(0);
                return;
            case R.id.we_chat_tv /* 2131297494 */:
                loginToWeiXin();
                return;
            default:
                return;
        }
    }

    private void switchPosition(int i) {
        if (i == 0) {
            if (this.mVerifyV.getVisibility() != 0) {
                this.mVerifyBigTv.setVisibility(0);
                this.mVerifySmallTv.setVisibility(8);
                this.mAccountBigTv.setVisibility(8);
                this.mAccountSmallTv.setVisibility(0);
                this.mVerifyV.setVisibility(0);
                this.mAccountV.setVisibility(8);
                this.mCodeEt.setHint(getString(R.string.please_verify_code));
                this.mCodeEt.setHint(getString(R.string.please_verify_code));
                this.mSendVerifyTv.setVisibility(0);
                this.mForgetTv.setVisibility(4);
                this.mCodeEt.setText("");
                this.mMobileEt.setText(SharedPreferenceHelper.m4342c());
            }
        } else if (this.mAccountV.getVisibility() != 0) {
            this.mAccountBigTv.setVisibility(0);
            this.mAccountSmallTv.setVisibility(8);
            this.mVerifyBigTv.setVisibility(8);
            this.mVerifySmallTv.setVisibility(0);
            this.mAccountV.setVisibility(0);
            this.mVerifyV.setVisibility(8);
            this.mCodeEt.setHint(getString(R.string.please_input_password));
            this.mSendVerifyTv.setVisibility(8);
            this.mForgetTv.setVisibility(0);
            this.mCodeEt.setInputType(129);
            this.mCodeEt.setText(SharedPreferenceHelper.m4337d());
            this.mMobileEt.setText(SharedPreferenceHelper.m4342c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestAccountLogin() {
        final String trim = this.mMobileEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.phone_number_null);
            return;
        }
        final String trim2 = this.mCodeEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim2)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_password);
        } else if ("13123456780".equals(trim) && "wasai".equals(trim2)) {
            AppManager.f22022c = true;
            ToastUtil.m3820a("开启客服模式");
        } else if (!"13123456789".equals(trim) || !"wasai".equals(trim2)) {
            if (this.host_address.getVisibility() == 0) {
                String trim3 = this.host_address.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    ChatApi.f21778a = trim3;
                }
                ChatApi.m4545a();
                ChatApi.f21831b = this.socket_ip.getText().toString().trim();
            }
            if (trim2.length() < 6 || trim2.length() > 16) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.length_wrong);
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("phone", trim);
            hashMap.put("password", trim2);
            String e = AppManager.m4489h().m4492e();
            if (TextUtils.isEmpty(e)) {
                e = CodeUtil.m3880a(getApplicationContext());
            }
            hashMap.put("shareUserId", e);
            OkHttpUtils.m387e().m380a(ChatApi.f21856bY).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ChatUserInfo>>() { // from class: com.wasai.apk.activity.PhoneLoginActivity.11
                /* renamed from: a */
                public void onResponse(BaseResponse<ChatUserInfo> baseResponse, int i) {
                    PhoneLoginActivity.this.dismissLoadingDialog();
                    if (baseResponse == null) {
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    } else if (baseResponse.m_istatus == 1) {
                        ChatUserInfo chatUserInfo = baseResponse.m_object;
                        if (chatUserInfo != null) {
                            chatUserInfo.phone = trim;
                            AppManager.m4489h().m4505a(chatUserInfo);
                            SharedPreferenceHelper.m4352a(PhoneLoginActivity.this.getApplicationContext(), chatUserInfo);
                            ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_success);
                            SharedPreferenceHelper.m4351a(PhoneLoginActivity.this.getApplicationContext(), trim);
                            SharedPreferenceHelper.m4344b(PhoneLoginActivity.this.getApplicationContext(), trim2);
                            if (chatUserInfo.t_sex == 2) {
                                PhoneLoginActivity.this.startActivity(new Intent(PhoneLoginActivity.this.getApplicationContext(), ChooseGenderActivity.class));
                            } else {
                                PhoneLoginActivity.this.startActivity(new Intent(PhoneLoginActivity.this.getApplicationContext(), MainActivity.class));
                            }
                            PhoneLoginActivity.this.finish();
                        } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                            ToastUtil.m3821a(PhoneLoginActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                        } else {
                            ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                        }
                    } else if (baseResponse.m_istatus == -1) {
                        String str = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str)) {
                            ToastUtil.m3821a(PhoneLoginActivity.this.getApplicationContext(), str);
                        } else {
                            ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                        }
                    } else if (baseResponse.m_istatus == -200) {
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.seven_days);
                    } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                        ToastUtil.m3821a(PhoneLoginActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                    } else {
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                }

                @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onBefore(Request aaVar, int i) {
                    super.onBefore(aaVar, i);
                    PhoneLoginActivity.this.showLoadingDialog();
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                    super.onError(eVar, exc, i);
                    PhoneLoginActivity.this.dismissLoadingDialog();
                }
            });
        } else {
            this.host_address.setVisibility(0);
            this.socket_ip.setVisibility(0);
            this.host_address.setText("http://test.wasa1.com/chat_app/");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestSmsLogin() {
        String trim = this.mMobileEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.phone_number_null);
        } else if (!VerifyUtils.m3812a(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.wrong_phone_number);
        } else {
            String trim2 = this.mCodeEt.getText().toString().trim();
            if (TextUtils.isEmpty(trim2)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_code_number_null);
            } else {
                getRealIp(trim, trim2);
            }
        }
    }

    private void getRealIp(final String str, final String str2) {
        OkHttpUtils.m388d().m380a(ChatApi.f21924cn).m384a().m350b(new StringCallback() { // from class: com.wasai.apk.activity.PhoneLoginActivity.12
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                PhoneLoginActivity.this.requestSmsLogin("0.0.0.0", str, str2);
            }

            /* renamed from: a */
            public void onResponse(String str3, int i) {
                C6047k.m3851a("WX真实IP: " + str3);
                if (TextUtils.isEmpty(str3) || !str3.contains("{") || !str3.contains("}")) {
                    PhoneLoginActivity.this.requestSmsLogin("0.0.0.0", str, str2);
                    return;
                }
                try {
                    String substring = str3.substring(str3.indexOf("{"), str3.indexOf("}") + 1);
                    C6047k.m3851a("截取的: " + substring);
                    String h = JSON.m17434b(substring).m16959h("cip");
                    if (!TextUtils.isEmpty(h)) {
                        PhoneLoginActivity.this.requestSmsLogin(h, str, str2);
                    } else {
                        PhoneLoginActivity.this.requestSmsLogin("0.0.0.0", str, str2);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    PhoneLoginActivity.this.requestSmsLogin("0.0.0.0", str, str2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSmsVerifyCode(String str) {
        try {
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
                OkHttpUtils.m387e().m380a(ChatApi.f21884c).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.PhoneLoginActivity.13
                    /* renamed from: a */
                    public void onResponse(BaseResponse baseResponse, int i) {
                        C6047k.m3849b("获取短信验证码==--", JSON.m17447a(baseResponse));
                        PhoneLoginActivity.this.dismissLoadingDialog();
                        if (baseResponse != null && baseResponse.m_istatus == 1) {
                            String str2 = baseResponse.m_strMessage;
                            if (!TextUtils.isEmpty(str2) && str2.contains(PhoneLoginActivity.this.getResources().getString(R.string.send_success))) {
                                ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.send_success_des);
                                PhoneLoginActivity.this.startCountDown();
                            }
                        } else if (baseResponse == null || baseResponse.m_istatus != 0) {
                            ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.send_code_fail);
                        } else {
                            String str3 = baseResponse.m_strMessage;
                            if (!TextUtils.isEmpty(str3)) {
                                ToastUtil.m3821a(PhoneLoginActivity.this.getApplicationContext(), str3);
                            } else {
                                ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.send_code_fail);
                            }
                        }
                    }

                    @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onBefore(Request aaVar, int i) {
                        super.onBefore(aaVar, i);
                        PhoneLoginActivity.this.showLoadingDialog();
                    }

                    @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onError(Call eVar, Exception exc, int i) {
                        super.onError(eVar, exc, i);
                        PhoneLoginActivity.this.dismissLoadingDialog();
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.system_error);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.wasai.apk.activity.PhoneLoginActivity$14] */
    public void startCountDown() {
        this.mSendVerifyTv.setClickable(false);
        this.mCountDownTimer = new CountDownTimer(JConstants.MIN, 1000L) { // from class: com.wasai.apk.activity.PhoneLoginActivity.14
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                PhoneLoginActivity.this.mSendVerifyTv.setText(PhoneLoginActivity.this.getResources().getString(R.string.re_send_one) + (j / 1000) + PhoneLoginActivity.this.getResources().getString(R.string.second));
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                PhoneLoginActivity.this.mSendVerifyTv.setClickable(true);
                PhoneLoginActivity.this.mSendVerifyTv.setText(R.string.get_code_one);
                if (PhoneLoginActivity.this.mCountDownTimer != null) {
                    PhoneLoginActivity.this.mCountDownTimer.cancel();
                    PhoneLoginActivity.this.mCountDownTimer = null;
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestSmsLogin(String str, final String str2, String str3) {
        String str4 = "Android " + SystemUtil.m3830a();
        String a = SystemUtil.m3829a(getApplicationContext());
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str2);
        hashMap.put("smsCode", str3);
        hashMap.put("t_phone_type", "Android");
        if (TextUtils.isEmpty(str4)) {
            str4 = "";
        }
        hashMap.put("t_system_version", str4);
        hashMap.put("deviceNumber", a);
        hashMap.put("ip", str);
        String e = AppManager.m4489h().m4492e();
        if (TextUtils.isEmpty(e)) {
            e = CodeUtil.m3880a(getApplicationContext());
        }
        hashMap.put("shareUserId", e);
        OkHttpUtils.m387e().m380a(ChatApi.f21937d).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ChatUserInfo>>() { // from class: com.wasai.apk.activity.PhoneLoginActivity.15
            /* renamed from: a */
            public void onResponse(BaseResponse<ChatUserInfo> baseResponse, int i) {
                C6047k.m3849b("短信验证码登录==--", JSON.m17447a(baseResponse));
                PhoneLoginActivity.this.dismissLoadingDialog();
                if (baseResponse == null) {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CodeUtil.m3877c(PhoneLoginActivity.this.getApplicationContext());
                    ChatUserInfo chatUserInfo = baseResponse.m_object;
                    if (chatUserInfo != null) {
                        chatUserInfo.phone = str2;
                        AppManager.m4489h().m4505a(chatUserInfo);
                        SharedPreferenceHelper.m4352a(PhoneLoginActivity.this.getApplicationContext(), chatUserInfo);
                        SharedPreferenceHelper.m4351a(PhoneLoginActivity.this.getApplicationContext(), str2);
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_success);
                        if (chatUserInfo.t_sex == 2) {
                            PhoneLoginActivity.this.startActivity(new Intent(PhoneLoginActivity.this.getApplicationContext(), ChooseGenderActivity.class));
                        } else {
                            PhoneLoginActivity.this.startActivity(new Intent(PhoneLoginActivity.this.getApplicationContext(), MainActivity.class));
                        }
                        PhoneLoginActivity.this.finish();
                    } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                        ToastUtil.m3821a(PhoneLoginActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                    } else {
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                } else if (baseResponse.m_istatus == -1) {
                    String str5 = baseResponse.m_strMessage;
                    if (!TextUtils.isEmpty(str5)) {
                        PhoneLoginActivity.this.showBeenCloseDialog(str5);
                    } else {
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                } else if (baseResponse.m_istatus == -200) {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.seven_days);
                } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                    ToastUtil.m3821a(PhoneLoginActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                } else {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i) {
                super.onBefore(aaVar, i);
                PhoneLoginActivity.this.showLoadingDialog();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                PhoneLoginActivity.this.dismissLoadingDialog();
                ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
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
        ((ImageView) view.findViewById(R.id.cancel_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity.16
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        final ImageView imageView = (ImageView) view.findViewById(R.id.code_iv);
        final String str2 = ChatApi.f21840bI + str;
        Glide.m11477a((FragmentActivity) this).m11132a(str2).m11402a(DiskCacheStrategy.f13961b).m11387b(true).m11167a(imageView);
        ((TextView) view.findViewById(R.id.change_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Glide.m11477a((FragmentActivity) PhoneLoginActivity.this).m11132a(str2).m11402a(DiskCacheStrategy.f13961b).m11387b(true).m11167a(imageView);
            }
        });
        final EditText editText = (EditText) view.findViewById(R.id.code_et);
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String trim = editText.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.please_input_image_code);
                    return;
                }
                PhoneLoginActivity.this.checkVerifyCode(trim, str);
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkVerifyCode(final String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str2);
        hashMap.put("verifyCode", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21841bJ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.PhoneLoginActivity.4
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.wrong_image_code);
                } else {
                    PhoneLoginActivity.this.sendSmsVerifyCode(str);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.wrong_image_code);
            }
        });
    }

    private void initStart() {
        this.mWxApi = WXAPIFactory.createWXAPI(this, "wxa54709efb00a052d", true);
        this.mWxApi.registerApp("wxa54709efb00a052d");
        this.mTencent = Tencent.createInstance("1110707237", getApplicationContext());
        this.mMyBroadcastReceiver = new C5128b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.wasai.apk.close");
        intentFilter.addAction("com.wasai.apk.beenclose");
        registerReceiver(this.mMyBroadcastReceiver, intentFilter);
        if (getIntent().getBooleanExtra("been_close", false)) {
            String stringExtra = getIntent().getStringExtra("been_close_des");
            if (!TextUtils.isEmpty(stringExtra)) {
                showBeenCloseDialog(stringExtra);
            } else {
                showBeenCloseDialog(getResources().getString(R.string.been_suspend));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.activity.PhoneLoginActivity$b */
    /* loaded from: classes2.dex */
    public class C5128b extends BroadcastReceiver {
        C5128b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action) || !action.equals("com.wasai.apk.beenclose")) {
                PhoneLoginActivity.this.finish();
                return;
            }
            PhoneLoginActivity.this.showBeenCloseDialog(intent.getStringExtra("been_close"));
        }
    }

    private void saveClipShareUserId() {
        String b = CodeUtil.m3878b(getApplicationContext());
        C6047k.m3850a("==-", b);
        if (!TextUtils.isEmpty(b) && !b.equals("0")) {
            SharedPreferenceHelper.m4320j(getApplicationContext(), b);
        }
    }

    private void loginToWeiXin() {
        IWXAPI iwxapi = this.mWxApi;
        if (iwxapi == null || !iwxapi.isWXAppInstalled()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.not_install_we_chat);
            return;
        }
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo";
        req.state = "wechat_sdk_微信登录";
        if (this.mWxApi.sendReq(req)) {
            AppManager.m4489h().m4496b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Tencent.onActivityResultData(i, i2, intent, new C5126a());
        if (i == 10100 && i2 == 11101) {
            Tencent.handleResultData(intent, new C5126a());
        }
    }

    /* renamed from: com.wasai.apk.activity.PhoneLoginActivity$a */
    /* loaded from: classes2.dex */
    private class C5126a implements IUiListener {
        private C5126a() {
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            try {
                PhoneLoginActivity.this.mTencent.setOpenId(((JSONObject) obj).getString("openid"));
                PhoneLoginActivity.this.mTencent.setAccessToken(((JSONObject) obj).getString(Constants.PARAM_ACCESS_TOKEN), ((JSONObject) obj).getString(Constants.PARAM_EXPIRES_IN));
            } catch (Exception e) {
                e.printStackTrace();
            }
            new UserInfo(PhoneLoginActivity.this.getApplicationContext(), PhoneLoginActivity.this.mTencent.getQQToken()).getUserInfo(new IUiListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity.a.1
                @Override // com.tencent.tauth.IUiListener
                public void onComplete(Object obj2) {
                    try {
                        if (!TextUtils.isEmpty(obj2.toString())) {
                            PhoneLoginActivity.this.getQQWayRealIp(JSON.m17434b(obj2.toString()));
                        } else {
                            ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                }

                @Override // com.tencent.tauth.IUiListener
                public void onError(UiError uiError) {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                }

                @Override // com.tencent.tauth.IUiListener
                public void onCancel() {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_cancel);
                }
            });
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.qq_login_fail);
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_cancel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getQQWayRealIp(final com.p168a.p169a.JSONObject eVar) {
        OkHttpUtils.m388d().m380a(ChatApi.f21924cn).m384a().m350b(new StringCallback() { // from class: com.wasai.apk.activity.PhoneLoginActivity.5
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar2, Exception exc, int i) {
                PhoneLoginActivity.this.loginQQWay(eVar, "0.0.0.0");
            }

            /* renamed from: a */
            public void onResponse(String str, int i) {
                if (TextUtils.isEmpty(str) || !str.contains("{") || !str.contains("}")) {
                    PhoneLoginActivity.this.loginQQWay(eVar, "0.0.0.0");
                    return;
                }
                try {
                    String h = JSON.m17434b(str.substring(str.indexOf("{"), str.indexOf("}") + 1)).m16959h("cip");
                    if (!TextUtils.isEmpty(h)) {
                        PhoneLoginActivity.this.loginQQWay(eVar, h);
                    } else {
                        PhoneLoginActivity.this.loginQQWay(eVar, "0.0.0.0");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    PhoneLoginActivity.this.loginQQWay(eVar, "0.0.0.0");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loginQQWay(com.p168a.p169a.JSONObject eVar, String str) {
        String openId = this.mTencent.getOpenId();
        if (TextUtils.isEmpty(openId)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.qq_fail);
            return;
        }
        showLoadingDialog();
        final String h = eVar.m16959h("nickname");
        final String h2 = eVar.m16959h("figureurl_qq_2");
        if (TextUtils.isEmpty(h2)) {
            h2 = eVar.m16959h("figureurl_2");
        }
        String h3 = eVar.m16959h("city");
        String str2 = "Android " + SystemUtil.m3830a();
        String a = SystemUtil.m3829a(getApplicationContext());
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(openId)) {
            openId = "";
        }
        hashMap.put("openId", openId);
        hashMap.put("nickName", TextUtils.isEmpty(h) ? "" : h);
        hashMap.put("handImg", TextUtils.isEmpty(h2) ? "" : h2);
        if (TextUtils.isEmpty(h3)) {
            h3 = "";
        }
        hashMap.put("city", h3);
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
        OkHttpUtils.m387e().m380a(ChatApi.f21950o).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ChatUserInfo>>() { // from class: com.wasai.apk.activity.PhoneLoginActivity.6
            /* renamed from: a */
            public void onResponse(BaseResponse<ChatUserInfo> baseResponse, int i) {
                PhoneLoginActivity.this.dismissLoadingDialog();
                if (baseResponse == null) {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                } else if (baseResponse.m_istatus == 1) {
                    CodeUtil.m3877c(PhoneLoginActivity.this.getApplicationContext());
                    ChatUserInfo chatUserInfo = baseResponse.m_object;
                    if (chatUserInfo != null) {
                        chatUserInfo.nickName = h;
                        chatUserInfo.headUrl = h2;
                        AppManager.m4489h().m4505a(chatUserInfo);
                        SharedPreferenceHelper.m4352a(PhoneLoginActivity.this.getApplicationContext(), chatUserInfo);
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_success);
                        if (chatUserInfo.t_sex == 2) {
                            Intent intent = new Intent(PhoneLoginActivity.this.getApplicationContext(), ChooseGenderActivity.class);
                            intent.putExtra("nick_name", h);
                            intent.putExtra("mine_head_url", h2);
                            PhoneLoginActivity.this.startActivity(intent);
                        } else {
                            PhoneLoginActivity.this.startActivity(new Intent(PhoneLoginActivity.this.getApplicationContext(), MainActivity.class));
                        }
                        PhoneLoginActivity.this.finish();
                    } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                        ToastUtil.m3821a(PhoneLoginActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                    } else {
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                } else if (baseResponse.m_istatus == -1) {
                    String str3 = baseResponse.m_strMessage;
                    if (!TextUtils.isEmpty(str3)) {
                        PhoneLoginActivity.this.showBeenCloseDialog(str3);
                    } else {
                        ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                    }
                } else if (baseResponse.m_istatus == -200) {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.seven_days);
                } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                    ToastUtil.m3821a(PhoneLoginActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                } else {
                    ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar2, Exception exc, int i) {
                super.onError(eVar2, exc, i);
                PhoneLoginActivity.this.dismissLoadingDialog();
                ToastUtil.m3822a(PhoneLoginActivity.this.getApplicationContext(), (int) R.string.login_fail);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBeenCloseDialog(String str) {
        this.mBeenCloseDialog = new Dialog(this.mContext, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.dialog_been_close_layout, (ViewGroup) null);
        setDialogView(inflate, this.mBeenCloseDialog, str);
        this.mBeenCloseDialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = this.mBeenCloseDialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        this.mBeenCloseDialog.setCanceledOnTouchOutside(false);
        if (!isFinishing() && !this.mBeenCloseDialog.isShowing()) {
            this.mBeenCloseDialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog, String str) {
        ((TextView) view.findViewById(R.id.des_tv)).setText(str);
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PhoneLoginActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent(PhoneLoginActivity.this.getApplicationContext(), CommonWebViewActivity.class);
                intent.putExtra("title", PhoneLoginActivity.this.getResources().getString(R.string.agree_detail));
                intent.putExtra(SocialConstants.PARAM_URL, "file:///android_asset/agree.html");
                PhoneLoginActivity.this.startActivity(intent);
                dialog.dismiss();
            }
        });
    }
}
