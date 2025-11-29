package com.one.cucumber.p292ui.login;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3633an;
import com.google.gson.reflect.TypeToken;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.Classify;
import com.one.cucumber.entity.CountryCodeBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.proguard.C16041ao;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* renamed from: com.one.cucumber.ui.login.ForgetPasswordActivity */
/* loaded from: classes4.dex */
public class ForgetPasswordActivity extends BaseActivity {

    /* renamed from: m */
    private static final int f31920m = 2;

    /* renamed from: n */
    private static final int f31921n = 3;

    /* renamed from: o */
    private static final int f31922o = 7;

    /* renamed from: A */
    private TextView f31923A;

    /* renamed from: C */
    private String f31925C;

    /* renamed from: D */
    private String f31926D;

    /* renamed from: E */
    private InputMethodManager f31927E;

    /* renamed from: F */
    private boolean f31928F;

    /* renamed from: G */
    private GradientDrawable f31929G;

    /* renamed from: a */
    EditText f31930a;

    /* renamed from: b */
    EditText f31931b;

    /* renamed from: c */
    TextView f31932c;

    /* renamed from: d */
    TextView f31933d;

    /* renamed from: e */
    RelativeLayout f31934e;

    /* renamed from: f */
    RelativeLayout f31935f;

    /* renamed from: g */
    TextView f31936g;

    /* renamed from: h */
    EditText f31937h;

    /* renamed from: i */
    TextView f31938i;

    /* renamed from: j */
    EditText f31939j;

    /* renamed from: k */
    View f31940k;

    /* renamed from: l */
    ImageView f31941l;

    /* renamed from: q */
    private String f31943q;

    /* renamed from: r */
    private String f31944r;

    /* renamed from: u */
    private int f31947u;

    /* renamed from: v */
    private String f31948v;

    /* renamed from: w */
    private TextView f31949w;

    /* renamed from: x */
    private TextView f31950x;

    /* renamed from: y */
    private TextView f31951y;

    /* renamed from: z */
    private TextView f31952z;

    /* renamed from: p */
    private boolean f31942p = false;

    /* renamed from: s */
    private boolean f31945s = true;

    /* renamed from: t */
    private C17788a f31946t = new C17788a();

    /* renamed from: B */
    private List<CountryCodeBean> f31924B = new ArrayList();

    /* renamed from: l */
    static /* synthetic */ int m39800l(ForgetPasswordActivity forgetPasswordActivity) {
        int i = forgetPasswordActivity.f31947u;
        forgetPasswordActivity.f31947u = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m39826a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, ForgetPasswordActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43991b(this);
        this.f31927E = (InputMethodManager) getSystemService("input_method");
        this.f31929G = new GradientDrawable();
        this.f31929G.setColor(getResources().getColor(C8607R.color.theme));
        this.f31929G.setCornerRadius(4.0f);
        this.f31929G.setBounds(1, 80, 100, 90);
        this.f31950x.setCompoundDrawables(null, this.f31929G, null, null);
        this.f31925C = getResources().getString(C8607R.string.unknown_country);
        this.f31924B = (List) BaseApplication.getGson().fromJson(C3633an.m59202k("country.json"), new TypeToken<ArrayList<CountryCodeBean>>() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.1
        }.getType());
        Collections.sort(this.f31924B, new Comparator<CountryCodeBean>() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.6
            /* renamed from: a */
            public int compare(CountryCodeBean countryCodeBean, CountryCodeBean countryCodeBean2) {
                return countryCodeBean.getNamePinyin().compareTo(countryCodeBean2.getNamePinyin());
            }
        });
        this.f31931b.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.7
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (ForgetPasswordActivity.this.f31930a.length() < 6 || ForgetPasswordActivity.this.f31931b.length() <= 0) {
                    ForgetPasswordActivity.this.m39819a(false);
                } else {
                    ForgetPasswordActivity.this.m39819a(true);
                }
                ForgetPasswordActivity forgetPasswordActivity = ForgetPasswordActivity.this;
                forgetPasswordActivity.f31926D = Marker.ANY_NON_NULL_MARKER + editable.toString();
                for (int i = 0; i < ForgetPasswordActivity.this.f31924B.size(); i++) {
                    if (ForgetPasswordActivity.this.f31926D.equals(((CountryCodeBean) ForgetPasswordActivity.this.f31924B.get(i)).getCountryCode())) {
                        ForgetPasswordActivity forgetPasswordActivity2 = ForgetPasswordActivity.this;
                        forgetPasswordActivity2.f31948v = ((CountryCodeBean) forgetPasswordActivity2.f31924B.get(i)).getCountryName();
                        ForgetPasswordActivity.this.f31932c.setText(((CountryCodeBean) ForgetPasswordActivity.this.f31924B.get(i)).getCountryName());
                        return;
                    }
                    ForgetPasswordActivity forgetPasswordActivity3 = ForgetPasswordActivity.this;
                    forgetPasswordActivity3.f31948v = forgetPasswordActivity3.f31925C;
                    ForgetPasswordActivity.this.f31932c.setText(ForgetPasswordActivity.this.f31925C);
                }
            }
        });
        this.f31930a.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.8
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (ForgetPasswordActivity.this.f31930a.length() < 6 || ForgetPasswordActivity.this.f31931b.length() <= 0) {
                    ForgetPasswordActivity.this.m39819a(false);
                } else {
                    ForgetPasswordActivity.this.m39819a(true);
                }
            }
        });
        this.f31937h.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.9
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    ForgetPasswordActivity forgetPasswordActivity = ForgetPasswordActivity.this;
                    forgetPasswordActivity.m39822a(forgetPasswordActivity.f31937h.getText().toString().trim());
                    return;
                }
                ForgetPasswordActivity.this.f31950x.setCompoundDrawables(null, null, null, null);
                ForgetPasswordActivity.this.f31951y.setCompoundDrawables(null, null, null, null);
                ForgetPasswordActivity.this.f31952z.setCompoundDrawables(null, null, null, null);
                ForgetPasswordActivity.this.f31923A.setCompoundDrawables(null, null, null, null);
            }
        });
        this.f31937h.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.10
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (editable.length() != 4 || ForgetPasswordActivity.this.f31939j.getText().length() < 1) {
                    ForgetPasswordActivity.this.m39813b(false);
                } else {
                    ForgetPasswordActivity.this.m39813b(true);
                }
                ForgetPasswordActivity.this.m39822a(editable.toString());
            }
        });
        this.f31939j.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.11
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (editable.length() < 1 || ForgetPasswordActivity.this.f31937h.getText().length() != 4) {
                    ForgetPasswordActivity.this.m39813b(false);
                } else {
                    ForgetPasswordActivity.this.m39813b(true);
                }
            }
        });
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.12
            @Override // java.lang.Runnable
            public void run() {
                ForgetPasswordActivity.this.f31931b.requestFocus();
                ForgetPasswordActivity.this.f31927E.showSoftInput(ForgetPasswordActivity.this.f31931b, 0);
            }
        }, 700L);
        this.f31933d.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39819a(boolean z) {
        if (z) {
            this.f31933d.setEnabled(true);
        } else {
            this.f31933d.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39813b(boolean z) {
        if (z) {
            this.f31928F = true;
            this.f31938i.setEnabled(true);
            return;
        }
        this.f31928F = false;
        this.f31938i.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39822a(String str) {
        int length = str.length();
        if (length == 0) {
            this.f31950x.setCompoundDrawables(null, this.f31929G, null, null);
            this.f31951y.setCompoundDrawables(null, null, null, null);
            this.f31952z.setCompoundDrawables(null, null, null, null);
            this.f31923A.setCompoundDrawables(null, null, null, null);
            this.f31950x.setText("");
            this.f31951y.setText("");
            this.f31952z.setText("");
            this.f31923A.setText("");
        } else if (length == 1) {
            this.f31950x.setCompoundDrawables(null, null, null, null);
            this.f31951y.setCompoundDrawables(null, this.f31929G, null, null);
            this.f31952z.setCompoundDrawables(null, null, null, null);
            this.f31923A.setCompoundDrawables(null, null, null, null);
            TextView textView = this.f31950x;
            textView.setText(str.charAt(0) + "");
            this.f31951y.setText("");
            this.f31952z.setText("");
            this.f31923A.setText("");
        } else if (length == 2) {
            this.f31950x.setCompoundDrawables(null, null, null, null);
            this.f31951y.setCompoundDrawables(null, null, null, null);
            this.f31952z.setCompoundDrawables(null, this.f31929G, null, null);
            this.f31923A.setCompoundDrawables(null, null, null, null);
            TextView textView2 = this.f31950x;
            textView2.setText(str.charAt(0) + "");
            TextView textView3 = this.f31951y;
            textView3.setText(str.charAt(1) + "");
            this.f31952z.setText("");
            this.f31923A.setText("");
        } else if (length == 3) {
            this.f31950x.setCompoundDrawables(null, null, null, null);
            this.f31951y.setCompoundDrawables(null, null, null, null);
            this.f31952z.setCompoundDrawables(null, null, null, null);
            this.f31923A.setCompoundDrawables(null, this.f31929G, null, null);
            TextView textView4 = this.f31950x;
            textView4.setText(str.charAt(0) + "");
            TextView textView5 = this.f31951y;
            textView5.setText(str.charAt(1) + "");
            TextView textView6 = this.f31952z;
            textView6.setText(str.charAt(2) + "");
            this.f31923A.setText("");
        } else if (length == 4) {
            this.f31950x.setCompoundDrawables(null, null, null, null);
            this.f31951y.setCompoundDrawables(null, null, null, null);
            this.f31952z.setCompoundDrawables(null, null, null, null);
            this.f31923A.setCompoundDrawables(null, null, null, null);
            TextView textView7 = this.f31950x;
            textView7.setText(str.charAt(0) + "");
            TextView textView8 = this.f31951y;
            textView8.setText(str.charAt(1) + "");
            TextView textView9 = this.f31952z;
            textView9.setText(str.charAt(2) + "");
            TextView textView10 = this.f31923A;
            textView10.setText(str.charAt(3) + "");
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_new_forget_password;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back, C8607R.C8610id.tv_next_step, C8607R.C8610id.rl_country_info, C8607R.C8610id.tv_phone_retrieve_ok, C8607R.C8610id.view_show_password, C8607R.C8610id.tv_phone_send_verification_code);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31930a = (EditText) findViewById(C8607R.C8610id.et_phone);
        this.f31931b = (EditText) findViewById(C8607R.C8610id.et_country_code);
        this.f31932c = (TextView) findViewById(C8607R.C8610id.tv_country_name);
        this.f31933d = (TextView) findViewById(C8607R.C8610id.tv_next_step);
        this.f31934e = (RelativeLayout) findViewById(C8607R.C8610id.rl_retrieve_verification);
        this.f31935f = (RelativeLayout) findViewById(C8607R.C8610id.rl_phone_sign_input);
        this.f31936g = (TextView) findViewById(C8607R.C8610id.tv_phone_number);
        this.f31949w = (TextView) findViewById(C8607R.C8610id.tv_phone_send_verification_code);
        this.f31937h = (EditText) findViewById(C8607R.C8610id.et_phone_verification_vode);
        this.f31938i = (TextView) findViewById(C8607R.C8610id.tv_phone_retrieve_ok);
        this.f31950x = (TextView) findViewById(C8607R.C8610id.tv_phone1);
        this.f31951y = (TextView) findViewById(C8607R.C8610id.tv_phone2);
        this.f31952z = (TextView) findViewById(C8607R.C8610id.tv_phone3);
        this.f31923A = (TextView) findViewById(C8607R.C8610id.tv_phone4);
        this.f31939j = (EditText) findViewById(C8607R.C8610id.et_password);
        this.f31940k = findViewById(C8607R.C8610id.view_show_password);
        this.f31941l = (ImageView) findViewById(C8607R.C8610id.img_back);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.view_show_password) {
            this.f31942p = !this.f31942p;
            m39818b();
        } else if (id == C8607R.C8610id.tv_phone_retrieve_ok) {
            if (this.f31928F) {
                m39827a();
            }
        } else if (id == C8607R.C8610id.rl_country_info) {
            startActivityForResult(new Intent(this, CountryCodeActivity.class), 1);
        } else if (id == C8607R.C8610id.tv_next_step) {
            String obj = this.f31930a.getText().toString();
            m39821a(obj, Marker.ANY_NON_NULL_MARKER + this.f31931b.getText().toString().trim());
        } else if (id == C8607R.C8610id.img_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_phone_send_verification_code) {
            this.f31945s = false;
            if (TextUtils.isEmpty(this.f31930a.getText().toString())) {
                C10650ay.m36467a("请输入手机号");
                return;
            }
            String obj2 = this.f31930a.getText().toString();
            m39814b(obj2, Marker.ANY_NON_NULL_MARKER + this.f31931b.getText().toString().trim());
        }
    }

    /* renamed from: a */
    private void m39821a(String str, String str2) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29259cV);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", str);
            jSONObject.put("countryCode", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 7, new TypeToken<ArrayList<String>>() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.13
        }.getType()));
    }

    /* renamed from: a */
    public void m39820a(String str, String str2, String str3, String str4) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29177at);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", str);
            jSONObject.put("smsCode", str2);
            jSONObject.put("newPassword", str3);
            jSONObject.put("countryCode", str4);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.2
        }.getType()));
    }

    /* renamed from: a */
    private void m39827a() {
        if (TextUtils.isEmpty(this.f31930a.getText().toString())) {
            C10650ay.m36467a("请输入手机号");
        } else if (TextUtils.isEmpty(this.f31937h.getText().toString())) {
            C10650ay.m36467a("请输入验证码");
        } else {
            String obj = this.f31930a.getText().toString();
            String obj2 = this.f31937h.getText().toString();
            String trim = this.f31939j.getText().toString().trim();
            m39820a(obj, obj2, trim, Marker.ANY_NON_NULL_MARKER + this.f31931b.getText().toString().trim());
        }
    }

    /* renamed from: b */
    private void m39818b() {
        if (this.f31942p) {
            this.f31940k.setBackgroundResource(C8607R.C8609drawable.login_eye_open_icon);
            this.f31939j.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            this.f31940k.setBackgroundResource(C8607R.C8609drawable.login_eye_close_icon);
            this.f31939j.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        EditText editText = this.f31939j;
        editText.setSelection(editText.getText().length());
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        C10650ay.m36467a(((BaseModel) message.obj).msg);
        return false;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 2) {
            C10650ay.m36467a(baseModel.msg);
            finish();
        } else if (i == 3) {
            this.f31935f.setVisibility(8);
            this.f31934e.setVisibility(0);
            TextView textView = this.f31936g;
            textView.setText(this.f31926D + ConstantUtils.PLACEHOLDER_STR_ONE + this.f31930a.getText().toString());
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    ForgetPasswordActivity.this.f31937h.requestFocus();
                    ForgetPasswordActivity.this.f31927E.showSoftInput(ForgetPasswordActivity.this.f31937h, 0);
                }
            }, 700L);
            if (baseModel.code == 0) {
                this.f31947u = 60;
                m39812c();
            }
        } else if (i == 7) {
            hideWaitingDialog();
            this.f31945s = true;
            String obj = this.f31930a.getText().toString();
            m39814b(obj, Marker.ANY_NON_NULL_MARKER + this.f31931b.getText().toString().trim());
            TextView textView2 = this.f31936g;
            textView2.setText(this.f31926D + ConstantUtils.PLACEHOLDER_STR_ONE + this.f31930a.getText().toString());
        }
    }

    /* renamed from: b */
    private void m39814b(String str, String str2) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29159ab);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", str);
            jSONObject.put("type", "changePassword");
            jSONObject.put("countryCode", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 3, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.4
        }.getType()));
    }

    /* renamed from: c */
    private void m39812c() {
        this.f31946t.m17132a();
        this.f31946t.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.login.ForgetPasswordActivity.5
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                if (ForgetPasswordActivity.this.f31947u >= 0) {
                    TextView textView = ForgetPasswordActivity.this.f31949w;
                    textView.setText(ForgetPasswordActivity.this.getResources().getString(C8607R.string.send_registration) + ConstantUtils.PLACEHOLDER_STR_ONE + ForgetPasswordActivity.this.f31947u + C16041ao.f49863ap);
                } else {
                    ForgetPasswordActivity.this.m39809d();
                    ForgetPasswordActivity.this.f31949w.setText(ForgetPasswordActivity.this.getResources().getString(C8607R.string.send_registration));
                }
                ForgetPasswordActivity.m39800l(ForgetPasswordActivity.this);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m39809d() {
        C17788a aVar = this.f31946t;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m39809d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("numbercode");
            this.f31948v = extras.getString("countryname");
            String substring = string.substring(1);
            this.f31931b.setText(substring);
            this.f31932c.setText(this.f31948v);
            this.f31931b.setSelection(substring.length());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            C10680c.m36331a(motionEvent, getCurrentFocus(), this);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
