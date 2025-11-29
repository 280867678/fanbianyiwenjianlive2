package com.one.cucumber.p292ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.constraint.ConstraintLayout;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.UpdatePayBeanEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.PayBean;
import com.one.cucumber.p292ui.login.BindPhoneActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.tomatolive.library.utils.ConstantUtils;
import de.greenrobot.event.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.main.BindAlipayActivity */
/* loaded from: classes4.dex */
public class BindAlipayActivity extends BaseActivity {

    /* renamed from: a */
    private ConstraintLayout f32151a;

    /* renamed from: b */
    private TextView f32152b;

    /* renamed from: c */
    private EditText f32153c;

    /* renamed from: d */
    private TextView f32154d;

    /* renamed from: e */
    private ConstraintLayout f32155e;

    /* renamed from: f */
    private EditText f32156f;

    /* renamed from: g */
    private EditText f32157g;

    /* renamed from: h */
    private TextView f32158h;

    /* renamed from: i */
    private TextView f32159i;

    /* renamed from: j */
    private TextView f32160j;

    /* renamed from: k */
    private int f32161k;

    /* renamed from: l */
    private UserInfoBean f32162l;

    /* renamed from: m */
    private String f32163m;

    /* renamed from: n */
    private CountDownTimerC9638a f32164n;

    /* renamed from: a */
    static /* synthetic */ int m39704a(BindAlipayActivity bindAlipayActivity) {
        int i = bindAlipayActivity.f32161k + 1;
        bindAlipayActivity.f32161k = i;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32160j.setVisibility(0);
        this.f32162l = C10633an.m36595a().m36558l();
        UserInfoBean userInfoBean = this.f32162l;
        if (userInfoBean == null) {
            finish();
        } else if (TextUtils.isEmpty(userInfoBean.getPhone())) {
            startActivity(new Intent(this, BindPhoneActivity.class));
            finish();
        } else {
            this.f32163m = this.f32162l.getCountryCode();
            if (TextUtils.isEmpty(this.f32163m)) {
                this.f32163m = "+86";
            }
            m39706a();
            this.f32164n = new CountDownTimerC9638a(60000L, 1000L);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_bind_alipay;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32155e = (ConstraintLayout) findViewById(C8607R.C8610id.cl_new);
        this.f32151a = (ConstraintLayout) findViewById(C8607R.C8610id.cl_code);
        this.f32152b = (TextView) findViewById(C8607R.C8610id.tv_phone);
        this.f32153c = (EditText) findViewById(C8607R.C8610id.et_code);
        this.f32156f = (EditText) findViewById(C8607R.C8610id.et_name);
        this.f32157g = (EditText) findViewById(C8607R.C8610id.et_alipay);
        this.f32158h = (TextView) findViewById(C8607R.C8610id.tv_submit);
        this.f32159i = (TextView) findViewById(C8607R.C8610id.tv_hint);
        this.f32160j = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32154d = (TextView) findViewById(C8607R.C8610id.tv_get_code);
        m39697e();
        m39705a(this.f32157g);
        m39705a(this.f32156f);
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
            int i = this.f32161k;
            if (i == 0) {
                m39703b();
            } else if (i == 1) {
                m39699d();
            }
        } else if (id == C8607R.C8610id.tv_get_code) {
            m39701c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39706a() {
        hideKeyBoard(this);
        int i = this.f32161k;
        if (i == 0) {
            this.f32160j.setText(getResources().getString(C8607R.string.txt_code_title));
            this.f32158h.setText(getResources().getString(C8607R.string.next_step));
            TextView textView = this.f32152b;
            textView.setText(this.f32163m + ConstantUtils.PLACEHOLDER_STR_TWO + this.f32162l.getPhone());
            this.f32151a.setVisibility(0);
            this.f32155e.setVisibility(8);
            this.f32159i.setVisibility(8);
            m39701c();
        } else if (i == 1) {
            this.f32160j.setText(getResources().getString(C8607R.string.txt_alipay_bind));
            this.f32158h.setText(getResources().getString(C8607R.string.sure));
            this.f32151a.setVisibility(8);
            this.f32155e.setVisibility(0);
            this.f32159i.setVisibility(0);
            m39695f();
        }
    }

    /* renamed from: b */
    private void m39703b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", this.f32162l.getPhone());
            jSONObject.put("smsCode", this.f32153c.getText().toString());
            jSONObject.put("countryCode", this.f32163m);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40424a(this.mContext, C8915i.f29160ac, new TypeToken<HttpResult<Object>>() { // from class: com.one.cucumber.ui.main.BindAlipayActivity.2
        }.getType(), jSONObject, new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.ui.main.BindAlipayActivity.1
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
                BindAlipayActivity.m39704a(BindAlipayActivity.this);
                BindAlipayActivity.this.m39706a();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }
        });
    }

    /* renamed from: c */
    private void m39701c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", this.f32162l.getPhone());
            jSONObject.put("type", "bindPhone");
            jSONObject.put("countryCode", this.f32163m);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40419a(this.mContext, C8915i.f29159ab, new TypeToken<HttpResult<Object>>() { // from class: com.one.cucumber.ui.main.BindAlipayActivity.4
        }.getType(), false, true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.ui.main.BindAlipayActivity.3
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
                BindAlipayActivity.this.f32164n.start();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }
        });
    }

    /* renamed from: d */
    private void m39699d() {
        if (TextUtils.isEmpty(this.f32156f.getText().toString())) {
            C10650ay.m36467a("请输入姓名");
        } else if (TextUtils.isEmpty(this.f32157g.getText().toString())) {
            C10650ay.m36467a("请输入支付宝");
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("aliAccount", this.f32157g.getText().toString());
                jSONObject.put("name", this.f32156f.getText().toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            C9314l.m40424a(this.mContext, C8915i.f29268ce, new TypeToken<HttpResult<Object>>() { // from class: com.one.cucumber.ui.main.BindAlipayActivity.6
            }.getType(), jSONObject, new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.ui.main.BindAlipayActivity.5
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
                    String str;
                    PayBean payBean = new PayBean();
                    payBean.setAccountId(0);
                    if (BindAlipayActivity.this.f32157g.getText().toString().length() < 8) {
                        str = BindAlipayActivity.this.f32157g.getText().toString();
                    } else {
                        str = BindAlipayActivity.this.f32157g.getText().toString().substring(0, 3) + "****" + BindAlipayActivity.this.f32157g.getText().toString().substring(7);
                    }
                    payBean.setAccountNo(str);
                    payBean.setPayType(1);
                    payBean.setUserName(BindAlipayActivity.this.f32156f.getText().toString());
                    EventBus.getDefault().post(new UpdatePayBeanEvent(payBean));
                    C10650ay.m36467a(BindAlipayActivity.this.getResources().getString(C8607R.string.txt_bind_success));
                    BindAlipayActivity.this.finish();
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                    C10650ay.m36467a(responseThrowable.message);
                }
            });
        }
    }

    /* renamed from: com.one.cucumber.ui.main.BindAlipayActivity$a */
    /* loaded from: classes4.dex */
    class CountDownTimerC9638a extends CountDownTimer {
        public CountDownTimerC9638a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            BindAlipayActivity.this.f32154d.setClickable(false);
            TextView textView = BindAlipayActivity.this.f32154d;
            textView.setText("已发送（" + (j / 1000) + "S)");
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            BindAlipayActivity.this.f32154d.setClickable(true);
            BindAlipayActivity.this.f32154d.setText("重新获取");
        }
    }

    /* renamed from: a */
    private void m39705a(TextView textView) {
        textView.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.main.BindAlipayActivity.7
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                BindAlipayActivity.this.m39695f();
            }
        });
    }

    /* renamed from: e */
    private void m39697e() {
        this.f32153c.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.main.BindAlipayActivity.8
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                BindAlipayActivity.this.m39693g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m39695f() {
        if (!TextUtils.isEmpty(this.f32156f.getText().toString().trim()) && !TextUtils.isEmpty(this.f32157g.getText().toString().trim())) {
            this.f32158h.setEnabled(true);
            this.f32158h.setClickable(true);
            return;
        }
        this.f32158h.setEnabled(false);
        this.f32158h.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m39693g() {
        if (!TextUtils.isEmpty(this.f32153c.getText().toString().trim())) {
            this.f32158h.setEnabled(true);
        } else {
            this.f32158h.setEnabled(false);
        }
    }
}
