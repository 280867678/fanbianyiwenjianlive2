package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.CountDownTimer;
import android.support.p025v4.app.FragmentActivity;
import android.text.TextUtils;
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
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.UserCenterBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.VerifyUtils;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;
import p054c.Request;

/* loaded from: classes2.dex */
public class PhoneVerifyActivity extends BaseActivity {
    private static final String FROM_TYPE = "from_type";
    @BindView
    EditText mCodeEt;
    private CountDownTimer mCountDownTimer;
    private int mFromType;
    @BindView
    EditText mMobileEt;
    @BindView
    TextView mSendVerifyTv;
    private final int NEED_JUMP_TO_YOUNG_MODE = 1;
    private final int FROM_FORGET_PASSWORD = 2;

    public static void startPhoneVerifyActivity(Context context, int i) {
        Intent intent = new Intent(context, PhoneVerifyActivity.class);
        intent.putExtra(FROM_TYPE, i);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_phone_verify_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.phone_verify);
        initStart();
    }

    private void initStart() {
        this.mFromType = getIntent().getIntExtra(FROM_TYPE, 0);
        if (this.mFromType == 2) {
            getInfo();
        }
    }

    private void getInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21943h).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UserCenterBean>>() { // from class: com.wasai.apk.activity.PhoneVerifyActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<UserCenterBean> baseResponse, int i) {
                UserCenterBean userCenterBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (userCenterBean = baseResponse.m_object) != null && !TextUtils.isEmpty(userCenterBean.t_phone)) {
                    PhoneVerifyActivity.this.mMobileEt.setText(userCenterBean.t_phone);
                    PhoneVerifyActivity.this.mMobileEt.setEnabled(false);
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.finish_tv) {
            finishVerify();
        } else if (id == R.id.get_tv) {
            showVerifyDialog();
        }
    }

    private void finishVerify() {
        String str;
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
            if (this.mFromType == 2) {
                str = ChatApi.f21933cw;
            } else {
                str = ChatApi.f21772U;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("userId", getUserId());
            hashMap.put("phone", trim);
            hashMap.put("smsCode", trim2);
            OkHttpUtils.m387e().m380a(str).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.PhoneVerifyActivity.2
                /* renamed from: a */
                public void onResponse(BaseResponse baseResponse, int i) {
                    C6047k.m3849b("修改手机号==--", JSON.m17447a(baseResponse));
                    PhoneVerifyActivity.this.dismissLoadingDialog();
                    if (baseResponse == null) {
                        ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                    } else if (baseResponse.m_istatus == 1) {
                        ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.verify_good);
                        if (PhoneVerifyActivity.this.mFromType == 1) {
                            YoungModePasswordActivity.startYoungPasswordActivity(PhoneVerifyActivity.this, false);
                        } else if (PhoneVerifyActivity.this.mFromType == 2) {
                            SharedPreferenceHelper.m4322i(PhoneVerifyActivity.this.getApplicationContext(), "");
                        } else {
                            Intent intent = new Intent();
                            intent.putExtra("phone_modify", trim);
                            PhoneVerifyActivity.this.setResult(-1, intent);
                        }
                        PhoneVerifyActivity.this.finish();
                    } else {
                        String str2 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str2)) {
                            ToastUtil.m3821a(PhoneVerifyActivity.this.getApplicationContext(), str2);
                        } else {
                            ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                        }
                    }
                }

                @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onBefore(Request aaVar, int i) {
                    super.onBefore(aaVar, i);
                    PhoneVerifyActivity.this.showLoadingDialog();
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                    super.onError(eVar, exc, i);
                    PhoneVerifyActivity.this.dismissLoadingDialog();
                    ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.system_error);
                }
            });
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
        ((ImageView) view.findViewById(R.id.cancel_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PhoneVerifyActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        final ImageView imageView = (ImageView) view.findViewById(R.id.code_iv);
        final String str2 = ChatApi.f21840bI + str;
        Glide.m11477a((FragmentActivity) this).m11132a(str2).m11402a(DiskCacheStrategy.f13961b).m11387b(true).m11167a(imageView);
        ((TextView) view.findViewById(R.id.change_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PhoneVerifyActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Glide.m11477a((FragmentActivity) PhoneVerifyActivity.this).m11132a(str2).m11402a(DiskCacheStrategy.f13961b).m11387b(true).m11167a(imageView);
            }
        });
        final EditText editText = (EditText) view.findViewById(R.id.code_et);
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PhoneVerifyActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String trim = editText.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.please_input_image_code);
                    return;
                }
                PhoneVerifyActivity.this.checkVerifyCode(trim, str);
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkVerifyCode(final String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str2);
        hashMap.put("verifyCode", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21841bJ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.PhoneVerifyActivity.6
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.wrong_image_code);
                } else {
                    PhoneVerifyActivity.this.sendSmsVerifyCode(str);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.wrong_image_code);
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
            String str2 = "2";
            if (this.mFromType == 2) {
                str2 = "3";
            }
            HashMap hashMap = new HashMap();
            hashMap.put("phone", trim);
            hashMap.put("resType", str2);
            hashMap.put("verifyCode", str);
            OkHttpUtils.m387e().m380a(ChatApi.f21884c).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.PhoneVerifyActivity.7
                /* renamed from: a */
                public void onResponse(BaseResponse baseResponse, int i) {
                    C6047k.m3849b("获取短信验证码==--", JSON.m17447a(baseResponse));
                    PhoneVerifyActivity.this.dismissLoadingDialog();
                    if (baseResponse != null && baseResponse.m_istatus == 1) {
                        String str3 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str3) && str3.contains(PhoneVerifyActivity.this.getResources().getString(R.string.send_success))) {
                            ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.send_success_des);
                            PhoneVerifyActivity.this.startCountDown();
                        }
                    } else if (baseResponse == null || baseResponse.m_istatus != 0) {
                        ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.send_code_fail);
                    } else {
                        String str4 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str4)) {
                            ToastUtil.m3821a(PhoneVerifyActivity.this.getApplicationContext(), str4);
                        } else {
                            ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.send_code_fail);
                        }
                    }
                }

                @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onBefore(Request aaVar, int i) {
                    super.onBefore(aaVar, i);
                    PhoneVerifyActivity.this.showLoadingDialog();
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                    super.onError(eVar, exc, i);
                    PhoneVerifyActivity.this.dismissLoadingDialog();
                    ToastUtil.m3822a(PhoneVerifyActivity.this.getApplicationContext(), (int) R.string.system_error);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.wasai.apk.activity.PhoneVerifyActivity$8] */
    public void startCountDown() {
        this.mSendVerifyTv.setClickable(false);
        this.mSendVerifyTv.setTextColor(getResources().getColor(R.color.white));
        this.mSendVerifyTv.setBackgroundResource(R.drawable.shape_send_verify_text_gray_background);
        this.mCountDownTimer = new CountDownTimer(JConstants.MIN, 1000L) { // from class: com.wasai.apk.activity.PhoneVerifyActivity.8
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                PhoneVerifyActivity.this.mSendVerifyTv.setText(PhoneVerifyActivity.this.getResources().getString(R.string.re_send) + (j / 1000) + PhoneVerifyActivity.this.getResources().getString(R.string.second));
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                PhoneVerifyActivity.this.mSendVerifyTv.setClickable(true);
                PhoneVerifyActivity.this.mSendVerifyTv.setTextColor(PhoneVerifyActivity.this.getResources().getColor(R.color.pink_main));
                PhoneVerifyActivity.this.mSendVerifyTv.setBackgroundColor(PhoneVerifyActivity.this.getResources().getColor(R.color.transparent));
                PhoneVerifyActivity.this.mSendVerifyTv.setText(R.string.get_code);
                if (PhoneVerifyActivity.this.mCountDownTimer != null) {
                    PhoneVerifyActivity.this.mCountDownTimer.cancel();
                    PhoneVerifyActivity.this.mCountDownTimer = null;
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
