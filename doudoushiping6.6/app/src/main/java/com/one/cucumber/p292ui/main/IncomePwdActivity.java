package com.one.cucumber.p292ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.IncomePwdEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.p292ui.login.BindPhoneActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.tomatolive.library.utils.ConstantUtils;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.main.IncomePwdActivity */
/* loaded from: classes4.dex */
public class IncomePwdActivity extends BaseActivity {

    /* renamed from: a */
    private ConstraintLayout f32463a;

    /* renamed from: b */
    private TextView f32464b;

    /* renamed from: c */
    private EditText f32465c;

    /* renamed from: d */
    private TextView f32466d;

    /* renamed from: e */
    private ConstraintLayout f32467e;

    /* renamed from: f */
    private EditText f32468f;

    /* renamed from: g */
    private EditText f32469g;

    /* renamed from: h */
    private TextView f32470h;

    /* renamed from: i */
    private TextView f32471i;

    /* renamed from: j */
    private int f32472j;

    /* renamed from: k */
    private CountDownTimerC9721a f32473k;

    /* renamed from: l */
    private UserInfoBean f32474l;

    /* renamed from: m */
    private String f32475m;

    /* renamed from: c */
    static /* synthetic */ int m39432c(IncomePwdActivity incomePwdActivity) {
        int i = incomePwdActivity.f32472j + 1;
        incomePwdActivity.f32472j = i;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32474l = C10633an.m36595a().m36558l();
        UserInfoBean userInfoBean = this.f32474l;
        if (userInfoBean == null) {
            finish();
        } else if (TextUtils.isEmpty(userInfoBean.getPhone())) {
            startActivity(new Intent(this, BindPhoneActivity.class));
            finish();
        } else {
            this.f32475m = this.f32474l.getCountryCode();
            if (TextUtils.isEmpty(this.f32475m)) {
                this.f32475m = "+86";
            }
            this.f32473k = new CountDownTimerC9721a(60000L, 1000L);
            this.f32471i.setVisibility(0);
            m39435b();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_income_pwd;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32467e = (ConstraintLayout) findViewById(C8607R.C8610id.cl_new);
        this.f32468f = (EditText) findViewById(C8607R.C8610id.et_pwd_new);
        this.f32469g = (EditText) findViewById(C8607R.C8610id.et_pwd_check_new);
        this.f32463a = (ConstraintLayout) findViewById(C8607R.C8610id.cl_code);
        this.f32465c = (EditText) findViewById(C8607R.C8610id.et_code);
        this.f32464b = (TextView) findViewById(C8607R.C8610id.tv_phone);
        this.f32466d = (TextView) findViewById(C8607R.C8610id.tv_get_code);
        this.f32470h = (TextView) findViewById(C8607R.C8610id.tv_submit);
        this.f32471i = (TextView) findViewById(C8607R.C8610id.tv_title);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_submit, C8607R.C8610id.tv_get_code);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_submit) {
            int i = this.f32472j;
            if (i != 0) {
                if (i == 1) {
                    m39437a();
                }
            } else if (TextUtils.isEmpty(this.f32465c.getText().toString())) {
                C10650ay.m36467a("请输入验证码");
            } else {
                m39429e();
            }
        } else if (id == C8607R.C8610id.tv_get_code) {
            m39433c();
        }
    }

    /* renamed from: a */
    private void m39437a() {
        m39431d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39435b() {
        int i = C8607R.string.hint_set_income_pwd_new;
        int i2 = C8607R.string.sure;
        int i3 = this.f32472j;
        if (i3 == 0) {
            i = C8607R.string.txt_code_title;
            this.f32463a.setVisibility(0);
            this.f32467e.setVisibility(8);
            i2 = C8607R.string.next_step;
            TextView textView = this.f32464b;
            textView.setText(this.f32475m + ConstantUtils.PLACEHOLDER_STR_ONE + this.f32474l.getPhone());
            m39433c();
        } else if (i3 == 1) {
            this.f32463a.setVisibility(8);
            this.f32467e.setVisibility(0);
            this.f32468f.requestFocus();
        }
        this.f32471i.setText(getResources().getString(i));
        this.f32470h.setText(getResources().getString(i2));
    }

    /* renamed from: c */
    private void m39433c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", this.f32474l.getPhone());
            jSONObject.put("type", "bindPhone");
            jSONObject.put("countryCode", this.f32475m);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40419a(this.mContext, C8915i.f29159ab, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.ui.main.IncomePwdActivity.2
        }.getType(), false, true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<Object>>() { // from class: com.one.cucumber.ui.main.IncomePwdActivity.1
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<Object>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<Object>> httpResult) {
                IncomePwdActivity.this.f32473k.start();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }
        });
    }

    /* renamed from: com.one.cucumber.ui.main.IncomePwdActivity$a */
    /* loaded from: classes4.dex */
    class CountDownTimerC9721a extends CountDownTimer {
        public CountDownTimerC9721a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            IncomePwdActivity.this.f32466d.setClickable(false);
            TextView textView = IncomePwdActivity.this.f32466d;
            textView.setText("已发送（" + (j / 1000) + "S)");
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            IncomePwdActivity.this.f32466d.setClickable(true);
            IncomePwdActivity.this.f32466d.setText("重新获取");
        }
    }

    /* renamed from: d */
    private void m39431d() {
        if (TextUtils.isEmpty(this.f32468f.getText().toString()) || TextUtils.isEmpty(this.f32469g.getText().toString())) {
            C10650ay.m36467a("请输入完整");
        } else if (this.f32468f.getText().toString().length() < 6 || this.f32469g.getText().toString().length() < 6) {
            C10650ay.m36467a("请输入6位密码");
        } else if (!this.f32468f.getText().toString().equals(this.f32469g.getText().toString())) {
            C10650ay.m36467a("两次密码不一致");
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("phone", this.f32474l.getPhone());
                jSONObject.put("smsCode", this.f32465c.getText().toString());
                jSONObject.put("newPassword", this.f32468f.getText().toString());
                jSONObject.put("countryCode", this.f32475m);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            C9314l.m40419a(this.mContext, C8915i.f29270cg, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.ui.main.IncomePwdActivity.4
            }.getType(), false, true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<Object>>() { // from class: com.one.cucumber.ui.main.IncomePwdActivity.3
                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35062a() {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: b */
                public void mo35059b(HttpResult<ArrayList<Object>> httpResult) {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35061a(HttpResult<ArrayList<Object>> httpResult) {
                    EventBus.getDefault().post(new IncomePwdEvent(-1));
                    C10650ay.m36467a(IncomePwdActivity.this.getResources().getString(C8607R.string.txt_set_success));
                    IncomePwdActivity.this.finish();
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                    C10650ay.m36467a(responseThrowable.message);
                }
            });
        }
    }

    /* renamed from: e */
    private void m39429e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", this.f32474l.getPhone());
            jSONObject.put("smsCode", this.f32465c.getText().toString());
            jSONObject.put("countryCode", this.f32475m);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40424a(this.mContext, C8915i.f29160ac, new TypeToken<HttpResult<Object>>() { // from class: com.one.cucumber.ui.main.IncomePwdActivity.6
        }.getType(), jSONObject, new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.ui.main.IncomePwdActivity.5
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<Object> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<Object> httpResult) {
                IncomePwdActivity.m39432c(IncomePwdActivity.this);
                IncomePwdActivity.this.m39435b();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }
        });
    }
}
