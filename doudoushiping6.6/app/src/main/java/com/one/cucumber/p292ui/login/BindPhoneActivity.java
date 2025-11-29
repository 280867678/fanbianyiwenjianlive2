package com.one.cucumber.p292ui.login;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.blankj.utilcode.util.C3633an;
import com.google.gson.reflect.TypeToken;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.Classify;
import com.one.cucumber.entity.CountryCodeBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* renamed from: com.one.cucumber.ui.login.BindPhoneActivity */
/* loaded from: classes2.dex */
public class BindPhoneActivity extends BaseActivity {

    /* renamed from: h */
    private static final int f31883h = 2;

    /* renamed from: i */
    private static final int f31884i = 3;

    /* renamed from: a */
    TextView f31885a;

    /* renamed from: b */
    EditText f31886b;

    /* renamed from: c */
    EditText f31887c;

    /* renamed from: d */
    TextView f31888d;

    /* renamed from: e */
    EditText f31889e;

    /* renamed from: f */
    TextView f31890f;

    /* renamed from: g */
    RelativeLayout f31891g;

    /* renamed from: j */
    private CountDownTimerC9552a f31892j;

    /* renamed from: k */
    private List<CountryCodeBean> f31893k = new ArrayList();

    /* renamed from: l */
    private String f31894l;

    /* renamed from: m */
    private InputMethodManager f31895m;

    /* renamed from: n */
    private String f31896n;

    /* renamed from: o */
    private String f31897o;

    /* renamed from: p */
    private String f31898p;

    /* renamed from: q */
    private String f31899q;

    /* renamed from: r */
    private boolean f31900r;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43991b(this);
        this.f31892j = new CountDownTimerC9552a(60000L, 1000L);
        this.f31895m = (InputMethodManager) getSystemService("input_method");
        this.f31894l = getResources().getString(C8607R.string.unknown_country);
        this.f31893k = (List) BaseApplication.getGson().fromJson(C3633an.m59202k("country.json"), new TypeToken<ArrayList<CountryCodeBean>>() { // from class: com.one.cucumber.ui.login.BindPhoneActivity.1
        }.getType());
        Collections.sort(this.f31893k, new Comparator<CountryCodeBean>() { // from class: com.one.cucumber.ui.login.BindPhoneActivity.2
            /* renamed from: a */
            public int compare(CountryCodeBean countryCodeBean, CountryCodeBean countryCodeBean2) {
                return countryCodeBean.getNamePinyin().compareTo(countryCodeBean2.getNamePinyin());
            }
        });
        this.f31887c.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.BindPhoneActivity.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (editable.length() > 0) {
                    BindPhoneActivity bindPhoneActivity = BindPhoneActivity.this;
                    bindPhoneActivity.f31898p = Marker.ANY_NON_NULL_MARKER + editable.toString();
                    int i = 0;
                    while (true) {
                        if (i >= BindPhoneActivity.this.f31893k.size()) {
                            break;
                        } else if (BindPhoneActivity.this.f31898p.equals(((CountryCodeBean) BindPhoneActivity.this.f31893k.get(i)).getCountryCode())) {
                            BindPhoneActivity bindPhoneActivity2 = BindPhoneActivity.this;
                            bindPhoneActivity2.f31899q = ((CountryCodeBean) bindPhoneActivity2.f31893k.get(i)).getCountryName();
                            BindPhoneActivity.this.f31888d.setText(((CountryCodeBean) BindPhoneActivity.this.f31893k.get(i)).getCountryName());
                            break;
                        } else {
                            BindPhoneActivity bindPhoneActivity3 = BindPhoneActivity.this;
                            bindPhoneActivity3.f31899q = bindPhoneActivity3.f31894l;
                            BindPhoneActivity.this.f31888d.setText(BindPhoneActivity.this.f31894l);
                            i++;
                        }
                    }
                    if (BindPhoneActivity.this.f31889e.length() < 6 || BindPhoneActivity.this.f31887c.length() <= 0 || BindPhoneActivity.this.f31886b.length() < 3) {
                        BindPhoneActivity.this.m39839a(false);
                    } else {
                        BindPhoneActivity.this.m39839a(true);
                    }
                }
            }
        });
        this.f31889e.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.BindPhoneActivity.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (BindPhoneActivity.this.f31889e.length() < 6 || BindPhoneActivity.this.f31887c.length() <= 0 || BindPhoneActivity.this.f31886b.length() < 3) {
                    BindPhoneActivity.this.m39839a(false);
                } else {
                    BindPhoneActivity.this.m39839a(true);
                }
            }
        });
        this.f31886b.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.BindPhoneActivity.5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (BindPhoneActivity.this.f31889e.length() < 6 || BindPhoneActivity.this.f31887c.length() <= 0 || BindPhoneActivity.this.f31886b.length() < 3) {
                    BindPhoneActivity.this.m39839a(false);
                } else {
                    BindPhoneActivity.this.m39839a(true);
                }
            }
        });
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.login.BindPhoneActivity.6
            @Override // java.lang.Runnable
            public void run() {
                BindPhoneActivity.this.f31887c.requestFocus();
                BindPhoneActivity.this.f31895m.showSoftInput(BindPhoneActivity.this.f31887c, 0);
            }
        }, 700L);
        String f = C10633an.m36595a().m36566f(C8911g.f29014X);
        if (!TextUtils.isEmpty(f)) {
            if (f.contains(Marker.ANY_NON_NULL_MARKER)) {
                f = f.substring(1);
            }
            this.f31887c.setText(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39839a(boolean z) {
        if (z) {
            this.f31900r = true;
            this.f31885a.setEnabled(true);
            return;
        }
        this.f31900r = false;
        this.f31885a.setEnabled(false);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_bind_phone;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31885a = (TextView) findViewById(C8607R.C8610id.tv_bind_phone);
        this.f31886b = (EditText) findViewById(C8607R.C8610id.et_pin_entry);
        this.f31887c = (EditText) findViewById(C8607R.C8610id.et_country_code);
        this.f31888d = (TextView) findViewById(C8607R.C8610id.tv_country_name);
        this.f31889e = (EditText) findViewById(C8607R.C8610id.et_phone);
        this.f31890f = (TextView) findViewById(C8607R.C8610id.get_Verification_number);
        this.f31891g = (RelativeLayout) findViewById(C8607R.C8610id.rl_country_info);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back, C8607R.C8610id.tv_bind_phone, C8607R.C8610id.get_Verification_number, C8607R.C8610id.rl_country_info);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.img_back) {
            finish();
        } else if (id == C8607R.C8610id.get_Verification_number) {
            String trim = this.f31889e.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                Toast.makeText(this, "手机号码不能为空", 0).show();
                return;
            }
            m39841a(trim, Marker.ANY_NON_NULL_MARKER + this.f31887c.getText().toString().trim());
        } else if (id == C8607R.C8610id.tv_bind_phone) {
            if (TextUtils.isEmpty(this.f31889e.getText().toString().trim())) {
                Toast.makeText(this, "手机号码不能为空", 0).show();
            } else if (TextUtils.isEmpty(this.f31886b.getText().toString())) {
                C10650ay.m36467a("请输入验证码");
            } else {
                if (TextUtils.isEmpty(this.f31899q)) {
                    this.f31899q = "中国";
                }
                String trim2 = this.f31889e.getText().toString().trim();
                String trim3 = this.f31886b.getText().toString().trim();
                m39840a(trim2, trim3, Marker.ANY_NON_NULL_MARKER + this.f31887c.getText().toString().trim(), this.f31899q);
            }
        } else if (id == C8607R.C8610id.rl_country_info) {
            startActivityForResult(new Intent(this, CountryCodeActivity.class), 1);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        C10650ay.m36467a(((BaseModel) message.obj).msg);
        return false;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 2) {
            UserInfoBean l = C10633an.m36595a().m36558l();
            l.setPhone(this.f31889e.getText().toString());
            l.setCountryCode(Marker.ANY_NON_NULL_MARKER + this.f31887c.getText().toString());
            C10633an.m36595a().m36587a(l);
            finish();
        } else if (i == 3 && baseModel.code == 0) {
            Toast.makeText(this, "获取验证码成功", 0).show();
            this.f31892j.start();
        }
    }

    /* renamed from: a */
    public void m39840a(String str, String str2, String str3, String str4) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29178au);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", str);
            jSONObject.put("smsCode", str2);
            jSONObject.put("countryCode", str3);
            jSONObject.put("countryName", str4);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.login.BindPhoneActivity.7
        }.getType()));
    }

    /* renamed from: a */
    private void m39841a(String str, String str2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29159ab);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", str);
            jSONObject.put("type", "bindPhone");
            jSONObject.put("countryCode", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 3, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.login.BindPhoneActivity.8
        }.getType()));
    }

    /* renamed from: com.one.cucumber.ui.login.BindPhoneActivity$a */
    /* loaded from: classes4.dex */
    class CountDownTimerC9552a extends CountDownTimer {
        public CountDownTimerC9552a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            BindPhoneActivity.this.f31890f.setClickable(false);
            TextView textView = BindPhoneActivity.this.f31890f;
            textView.setText("已发送（" + (j / 1000) + "S)");
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            BindPhoneActivity.this.f31890f.setClickable(true);
            BindPhoneActivity.this.f31890f.setText("重新获取");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("numbercode");
            this.f31899q = extras.getString("countryname");
            this.f31898p = extras.getString("numbercode");
            String substring = string.substring(1);
            this.f31887c.setText(substring);
            this.f31888d.setText(this.f31899q);
            this.f31887c.setSelection(substring.length());
        }
    }
}
