package com.one.cucumber.p292ui.login;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.p019v4.content.LocalBroadcastManager;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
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
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.entity.ParamBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.UserParamsBean;
import com.one.cucumber.entity.event.RefreshUploadVideoDataEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.mine.UserManagerActivity;
import com.one.cucumber.p292ui.seting.XieYiActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.utils.p300c.C10688a;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.mipush.sdk.AbstractC16744j;
import de.greenrobot.event.EventBus;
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

/* renamed from: com.one.cucumber.ui.login.PhoneSignVerificationActivity */
/* loaded from: classes4.dex */
public class PhoneSignVerificationActivity extends BaseActivity {

    /* renamed from: K */
    private static boolean f32025K = false;

    /* renamed from: l */
    private static final int f32026l = 2;

    /* renamed from: m */
    private static final int f32027m = 3;

    /* renamed from: n */
    private static final int f32028n = 5;

    /* renamed from: o */
    private static final int f32029o = 7;

    /* renamed from: p */
    private static final int f32030p = 9;

    /* renamed from: q */
    private static final int f32031q = 10;

    /* renamed from: r */
    private static final int f32032r = 12;

    /* renamed from: A */
    private TextView f32033A;

    /* renamed from: B */
    private GradientDrawable f32034B;

    /* renamed from: C */
    private boolean f32035C;

    /* renamed from: D */
    private boolean f32036D;

    /* renamed from: E */
    private ImageView f32037E;

    /* renamed from: G */
    private String f32039G;

    /* renamed from: H */
    private String f32040H;

    /* renamed from: J */
    private int f32042J;

    /* renamed from: L */
    private SharedPreferences f32043L;

    /* renamed from: M */
    private InputMethodManager f32044M;

    /* renamed from: a */
    EditText f32045a;

    /* renamed from: b */
    RelativeLayout f32046b;

    /* renamed from: c */
    RelativeLayout f32047c;

    /* renamed from: d */
    EditText f32048d;

    /* renamed from: e */
    TextView f32049e;

    /* renamed from: f */
    TextView f32050f;

    /* renamed from: g */
    TextView f32051g;

    /* renamed from: h */
    EditText f32052h;

    /* renamed from: i */
    View f32053i;

    /* renamed from: j */
    EditText f32054j;

    /* renamed from: k */
    TextView f32055k;

    /* renamed from: s */
    private String f32056s;

    /* renamed from: t */
    private EditText f32057t;

    /* renamed from: u */
    private TextView f32058u;

    /* renamed from: v */
    private TextView f32059v;

    /* renamed from: w */
    private TextView f32060w;

    /* renamed from: x */
    private TextView f32061x;

    /* renamed from: y */
    private TextView f32062y;

    /* renamed from: z */
    private TextView f32063z;

    /* renamed from: F */
    private List<CountryCodeBean> f32038F = new ArrayList();

    /* renamed from: I */
    private C17788a f32041I = new C17788a();

    /* renamed from: m */
    static /* synthetic */ int m39742m(PhoneSignVerificationActivity phoneSignVerificationActivity) {
        int i = phoneSignVerificationActivity.f32042J;
        phoneSignVerificationActivity.f32042J = i - 1;
        return i;
    }

    /* renamed from: a */
    public static void m39772a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, PhoneSignVerificationActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43991b(this);
        this.f32043L = getSharedPreferences("CustomerPassword", 0);
        this.f32039G = getResources().getString(C8607R.string.unknown_country);
        this.f32036D = true;
        this.f32044M = (InputMethodManager) getSystemService("input_method");
        this.f32034B = new GradientDrawable();
        this.f32034B.setColor(getResources().getColor(C8607R.color.theme));
        this.f32034B.setCornerRadius(4.0f);
        this.f32034B.setBounds(1, 80, 100, 90);
        this.f32058u.setCompoundDrawables(null, this.f32034B, null, null);
        this.f32057t.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (editable.length() == 4) {
                    PhoneSignVerificationActivity.this.m39758b(true);
                } else {
                    PhoneSignVerificationActivity.this.m39758b(false);
                }
                PhoneSignVerificationActivity.this.m39768a(editable.toString());
            }
        });
        this.f32057t.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.9
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    PhoneSignVerificationActivity phoneSignVerificationActivity = PhoneSignVerificationActivity.this;
                    phoneSignVerificationActivity.m39768a(phoneSignVerificationActivity.f32057t.getText().toString().trim());
                    return;
                }
                PhoneSignVerificationActivity.this.f32058u.setCompoundDrawables(null, null, null, null);
                PhoneSignVerificationActivity.this.f32059v.setCompoundDrawables(null, null, null, null);
                PhoneSignVerificationActivity.this.f32060w.setCompoundDrawables(null, null, null, null);
                PhoneSignVerificationActivity.this.f32061x.setCompoundDrawables(null, null, null, null);
            }
        });
        this.f32038F = (List) BaseApplication.getGson().fromJson(C3633an.m59202k("country.json"), new TypeToken<ArrayList<CountryCodeBean>>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.10
        }.getType());
        Collections.sort(this.f32038F, new Comparator<CountryCodeBean>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.11
            /* renamed from: a */
            public int compare(CountryCodeBean countryCodeBean, CountryCodeBean countryCodeBean2) {
                return countryCodeBean.getNamePinyin().compareTo(countryCodeBean2.getNamePinyin());
            }
        });
        this.f32048d.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.12
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (PhoneSignVerificationActivity.this.f32045a.length() < 6 || PhoneSignVerificationActivity.this.f32048d.length() <= 0 || PhoneSignVerificationActivity.this.f32052h.length() < 6) {
                    PhoneSignVerificationActivity.this.m39764a(false);
                } else {
                    PhoneSignVerificationActivity.this.m39764a(true);
                }
                if (editable.length() > 0) {
                    PhoneSignVerificationActivity phoneSignVerificationActivity = PhoneSignVerificationActivity.this;
                    phoneSignVerificationActivity.f32040H = Marker.ANY_NON_NULL_MARKER + editable.toString();
                    for (int i = 0; i < PhoneSignVerificationActivity.this.f32038F.size(); i++) {
                        if (PhoneSignVerificationActivity.this.f32040H.equals(((CountryCodeBean) PhoneSignVerificationActivity.this.f32038F.get(i)).getCountryCode())) {
                            PhoneSignVerificationActivity phoneSignVerificationActivity2 = PhoneSignVerificationActivity.this;
                            phoneSignVerificationActivity2.f32056s = ((CountryCodeBean) phoneSignVerificationActivity2.f32038F.get(i)).getCountryName();
                            PhoneSignVerificationActivity.this.f32049e.setText(((CountryCodeBean) PhoneSignVerificationActivity.this.f32038F.get(i)).getCountryName());
                            return;
                        }
                        PhoneSignVerificationActivity phoneSignVerificationActivity3 = PhoneSignVerificationActivity.this;
                        phoneSignVerificationActivity3.f32056s = phoneSignVerificationActivity3.f32039G;
                        PhoneSignVerificationActivity.this.f32049e.setText(PhoneSignVerificationActivity.this.f32039G);
                    }
                }
            }
        });
        this.f32045a.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.13
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (PhoneSignVerificationActivity.this.f32045a.length() < 6 || PhoneSignVerificationActivity.this.f32048d.length() <= 0 || PhoneSignVerificationActivity.this.f32052h.length() < 6) {
                    PhoneSignVerificationActivity.this.m39764a(false);
                } else {
                    PhoneSignVerificationActivity.this.m39764a(true);
                }
            }
        });
        this.f32052h.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.14
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (PhoneSignVerificationActivity.this.f32045a.length() < 6 || PhoneSignVerificationActivity.this.f32048d.length() <= 0 || PhoneSignVerificationActivity.this.f32052h.length() < 6) {
                    PhoneSignVerificationActivity.this.m39764a(false);
                } else {
                    PhoneSignVerificationActivity.this.m39764a(true);
                }
            }
        });
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.15
            @Override // java.lang.Runnable
            public void run() {
                PhoneSignVerificationActivity.this.f32048d.requestFocus();
                PhoneSignVerificationActivity.this.f32044M.showSoftInput(PhoneSignVerificationActivity.this.f32048d, 0);
            }
        }, 700L);
        String string = getResources().getString(C8607R.string.next_step_tip);
        String string2 = getResources().getString(C8607R.string.user_registration_agreement);
        this.f32055k.setText(Html.fromHtml(String.format(string + "<font color=\"#FF487D\">%s", string2)));
        ParamBean q = C10633an.m36595a().m36553q();
        if (q != null) {
            m39773a(q.getSwitch_regist_name());
        } else {
            m39752e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39764a(boolean z) {
        if (z) {
            this.f32050f.setEnabled(true);
        } else {
            this.f32050f.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39758b(boolean z) {
        if (z) {
            this.f32035C = true;
            this.f32062y.setEnabled(true);
            return;
        }
        this.f32035C = false;
        this.f32062y.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39768a(String str) {
        int length = str.length();
        if (length == 0) {
            this.f32058u.setCompoundDrawables(null, this.f32034B, null, null);
            this.f32059v.setCompoundDrawables(null, null, null, null);
            this.f32060w.setCompoundDrawables(null, null, null, null);
            this.f32061x.setCompoundDrawables(null, null, null, null);
            this.f32058u.setText("");
            this.f32059v.setText("");
            this.f32060w.setText("");
            this.f32061x.setText("");
        } else if (length == 1) {
            this.f32058u.setCompoundDrawables(null, null, null, null);
            this.f32059v.setCompoundDrawables(null, this.f32034B, null, null);
            this.f32060w.setCompoundDrawables(null, null, null, null);
            this.f32061x.setCompoundDrawables(null, null, null, null);
            TextView textView = this.f32058u;
            textView.setText(str.charAt(0) + "");
            this.f32059v.setText("");
            this.f32060w.setText("");
            this.f32061x.setText("");
        } else if (length == 2) {
            this.f32058u.setCompoundDrawables(null, null, null, null);
            this.f32059v.setCompoundDrawables(null, null, null, null);
            this.f32060w.setCompoundDrawables(null, this.f32034B, null, null);
            this.f32061x.setCompoundDrawables(null, null, null, null);
            TextView textView2 = this.f32058u;
            textView2.setText(str.charAt(0) + "");
            TextView textView3 = this.f32059v;
            textView3.setText(str.charAt(1) + "");
            this.f32060w.setText("");
            this.f32061x.setText("");
        } else if (length == 3) {
            this.f32058u.setCompoundDrawables(null, null, null, null);
            this.f32059v.setCompoundDrawables(null, null, null, null);
            this.f32060w.setCompoundDrawables(null, null, null, null);
            this.f32061x.setCompoundDrawables(null, this.f32034B, null, null);
            TextView textView4 = this.f32058u;
            textView4.setText(str.charAt(0) + "");
            TextView textView5 = this.f32059v;
            textView5.setText(str.charAt(1) + "");
            TextView textView6 = this.f32060w;
            textView6.setText(str.charAt(2) + "");
            this.f32061x.setText("");
        } else if (length == 4) {
            this.f32058u.setCompoundDrawables(null, null, null, null);
            this.f32059v.setCompoundDrawables(null, null, null, null);
            this.f32060w.setCompoundDrawables(null, null, null, null);
            this.f32061x.setCompoundDrawables(null, null, null, null);
            TextView textView7 = this.f32058u;
            textView7.setText(str.charAt(0) + "");
            TextView textView8 = this.f32059v;
            textView8.setText(str.charAt(1) + "");
            TextView textView9 = this.f32060w;
            textView9.setText(str.charAt(2) + "");
            TextView textView10 = this.f32061x;
            textView10.setText(str.charAt(3) + "");
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_phone_sign_verification_layout;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back, C8607R.C8610id.tv_sign_type, C8607R.C8610id.tv_phone_sign_ok, C8607R.C8610id.tv_phone_send_verification_code, C8607R.C8610id.rl_country_info, C8607R.C8610id.tv_next_step, C8607R.C8610id.view_show_password, C8607R.C8610id.tv_agreement_tip, C8607R.C8610id.tv_immediate_login);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32045a = (EditText) findViewById(C8607R.C8610id.et_phone);
        this.f32057t = (EditText) findViewById(C8607R.C8610id.et_phone_verification_vode);
        this.f32058u = (TextView) findViewById(C8607R.C8610id.tv_phone1);
        this.f32059v = (TextView) findViewById(C8607R.C8610id.tv_phone2);
        this.f32060w = (TextView) findViewById(C8607R.C8610id.tv_phone3);
        this.f32061x = (TextView) findViewById(C8607R.C8610id.tv_phone4);
        this.f32062y = (TextView) findViewById(C8607R.C8610id.tv_phone_sign_ok);
        this.f32063z = (TextView) findViewById(C8607R.C8610id.tv_phone_send_verification_code);
        this.f32033A = (TextView) findViewById(C8607R.C8610id.tv_sign_type);
        this.f32037E = (ImageView) findViewById(C8607R.C8610id.img_back);
        this.f32046b = (RelativeLayout) findViewById(C8607R.C8610id.rl_phone_verification);
        this.f32047c = (RelativeLayout) findViewById(C8607R.C8610id.rl_phone_sign_input);
        this.f32048d = (EditText) findViewById(C8607R.C8610id.et_country_code);
        this.f32049e = (TextView) findViewById(C8607R.C8610id.tv_country_name);
        this.f32050f = (TextView) findViewById(C8607R.C8610id.tv_next_step);
        this.f32051g = (TextView) findViewById(C8607R.C8610id.tv_phone);
        this.f32052h = (EditText) findViewById(C8607R.C8610id.et_password);
        this.f32053i = findViewById(C8607R.C8610id.view_show_password);
        this.f32054j = (EditText) findViewById(C8607R.C8610id.et_invitation_code);
        this.f32055k = (TextView) findViewById(C8607R.C8610id.tv_agreement_tip);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.tv_immediate_login) {
            startLoginActivity();
            finish();
        } else if (id == C8607R.C8610id.tv_agreement_tip) {
            XieYiActivity.m38080a(this);
        } else if (id == C8607R.C8610id.view_show_password) {
            f32025K = !f32025K;
            m39757c();
        } else if (id == C8607R.C8610id.tv_next_step) {
            if (TextUtils.isEmpty(this.f32045a.getText().toString().trim())) {
                Toast.makeText(this, "手机号码不能为空", 0).show();
            } else {
                m39767a(this.f32045a.getText().toString().trim(), this.f32052h.getText().toString().trim(), this.f32048d.getText().toString().trim());
            }
        } else if (id == C8607R.C8610id.rl_country_info) {
            startActivityForResult(new Intent(this, CountryCodeActivity.class), 1);
        } else if (id == C8607R.C8610id.tv_phone1) {
            this.f32057t.setSelection(0);
            this.f32057t.requestFocus();
        } else if (id == C8607R.C8610id.tv_phone2) {
            this.f32057t.setSelection(1);
            this.f32057t.requestFocus();
        } else if (id == C8607R.C8610id.tv_phone3) {
            this.f32057t.requestFocus();
            this.f32057t.setSelection(2);
        } else if (id == C8607R.C8610id.tv_phone4) {
            this.f32057t.requestFocus();
            this.f32057t.setSelection(3);
        } else if (id == C8607R.C8610id.tv_phone_sign_ok) {
            if (this.f32035C) {
                if (TextUtils.isEmpty(this.f32056s)) {
                    this.f32056s = "中国";
                }
                String trim = this.f32045a.getText().toString().trim();
                String trim2 = this.f32052h.getText().toString().trim();
                String trim3 = this.f32054j.getText().toString().trim();
                String trim4 = this.f32057t.getText().toString().trim();
                m39765a(trim, trim2, trim3, trim4, Marker.ANY_NON_NULL_MARKER + this.f32048d.getText().toString().trim(), this.f32056s);
            }
        } else if (id == C8607R.C8610id.tv_phone_send_verification_code) {
            if (this.f32042J <= 0) {
                String trim5 = this.f32045a.getText().toString().trim();
                if (TextUtils.isEmpty(trim5)) {
                    Toast.makeText(this, "手机号码不能为空", 0).show();
                } else {
                    m39759b(trim5, AbstractC16744j.f52627a, this.f32040H);
                }
            }
        } else if (id == C8607R.C8610id.tv_sign_type) {
            UserRegistrationActivity.m39739a(this);
            finish();
        } else if (id == C8607R.C8610id.img_back) {
            finish();
        }
    }

    /* renamed from: a */
    private void m39774a() {
        this.f32041I.m17132a();
        this.f32041I.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.16
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                if (PhoneSignVerificationActivity.this.f32042J >= 0) {
                    TextView textView = PhoneSignVerificationActivity.this.f32063z;
                    textView.setText(PhoneSignVerificationActivity.this.getResources().getString(C8607R.string.send_registration) + ConstantUtils.PLACEHOLDER_STR_ONE + PhoneSignVerificationActivity.this.f32042J + C16041ao.f49863ap);
                } else {
                    PhoneSignVerificationActivity.this.m39763b();
                    PhoneSignVerificationActivity.this.f32063z.setText(PhoneSignVerificationActivity.this.getResources().getString(C8607R.string.send_registration));
                }
                PhoneSignVerificationActivity.m39742m(PhoneSignVerificationActivity.this);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39763b() {
        C17788a aVar = this.f32041I;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    /* renamed from: c */
    private void m39757c() {
        if (f32025K) {
            this.f32053i.setBackgroundResource(C8607R.C8609drawable.login_eye_open_icon);
            this.f32052h.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            this.f32053i.setBackgroundResource(C8607R.C8609drawable.login_eye_close_icon);
            this.f32052h.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        EditText editText = this.f32052h;
        editText.setSelection(editText.getText().length());
    }

    /* renamed from: d */
    private void m39754d() {
        new CucumberParams(C8915i.m41417a(1001), C8915i.f29165ah).get(new CucumberCallback(this, 7, new TypeToken<ArrayList<UserInfoBean>>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.2
        }.getType()));
    }

    /* renamed from: a */
    public void m39765a(String str, String str2, String str3, String str4, String str5, String str6) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29158aa);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", str);
            jSONObject.put("password", str2);
            jSONObject.put("inviteCode", str3);
            jSONObject.put("smsCode", str4);
            jSONObject.put("countryCode", str5);
            jSONObject.put("countryName", str6);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 5, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.3
        }.getType()));
    }

    /* renamed from: a */
    private void m39767a(String str, String str2, String str3) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29258cU);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", str);
            jSONObject.put("password", str2);
            jSONObject.put("countryCode", str3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 12, new TypeToken<ArrayList<String>>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.4
        }.getType()));
    }

    /* renamed from: b */
    private void m39759b(String str, String str2, String str3) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29159ab);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone", str);
            jSONObject.put("type", str2);
            jSONObject.put("countryCode", str3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 3, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.5
        }.getType()));
    }

    /* renamed from: a */
    private void m39766a(String str, String str2, String str3, String str4) {
        if (str.isEmpty()) {
            C10650ay.m36467a(getString(C8607R.string.text_username_empty));
        } else if (str2.isEmpty()) {
            C10650ay.m36467a(getString(C8607R.string.text_pwd_empty));
        } else if (str2.length() < 6) {
            C10650ay.m36467a(getString(C8607R.string.text_pwd_less));
        } else {
            showWaitingDialog();
            CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29162ae);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", str);
                jSONObject.put("password", str2);
                jSONObject.put("cntryCode", str3);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            cucumberParams.setAsJsonContent(true);
            cucumberParams.setBodyContent(jSONObject.toString());
            cucumberParams.post(new CucumberCallback(this, 10, new TypeToken<ArrayList<LiveLoginInfo>>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.6
            }.getType()));
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        C10650ay.m36464b(((BaseModel) message.obj).msg, 1);
        return false;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 2) {
            return;
        }
        if (i == 3) {
            this.f32047c.setVisibility(8);
            this.f32046b.setVisibility(0);
            TextView textView = this.f32051g;
            textView.setText(this.f32040H + ConstantUtils.PLACEHOLDER_STR_ONE + this.f32045a.getText().toString());
            this.f32057t.requestFocus();
            this.f32044M.showSoftInput(this.f32057t, 0);
            if (baseModel.code == 0) {
                this.f32042J = 60;
                m39774a();
            }
        } else if (i != 5) {
            if (i == 7) {
                LoginActivity.f31966a.finish();
                C10633an.m36595a().m36587a((UserInfoBean) ((ArrayList) baseModel.obj).get(0));
                C10633an a = C10633an.m36595a();
                a.m36582a(C8911g.f29014X, Marker.ANY_NON_NULL_MARKER + this.f32048d.getText().toString().trim());
                EventBus.getDefault().post(new RefreshUploadVideoDataEvent(4));
                C10688a.m36253a().m36252a(this);
                startActivity(new Intent(this, UserManagerActivity.class));
                finish();
            } else if (i == 12) {
                hideWaitingDialog();
                m39759b(this.f32045a.getText().toString().trim(), AbstractC16744j.f52627a, this.f32040H);
            } else if (i == 9) {
                ArrayList arrayList = (ArrayList) baseModel.obj;
                if (arrayList != null && arrayList.get(0) != null) {
                    m39773a(((ParamBean) arrayList.get(0)).getSwitch_regist_name());
                }
            } else if (i == 10) {
                ArrayList arrayList2 = (ArrayList) baseModel.obj;
                if (baseModel.code == 0) {
                    C10624ag.m36660a("TCT", "token=" + ((LiveLoginInfo) arrayList2.get(0)).getToken());
                    C10633an.m36595a().m36591a((LiveLoginInfo) arrayList2.get(0));
                    C10633an.m36595a().m36582a(C8911g.f29005O, ((LiveLoginInfo) arrayList2.get(0)).getToken());
                    LocalBroadcastManager.getInstance(getmContext()).sendBroadcast(new Intent(C10709n.f36364f));
                    m39754d();
                    m39750f();
                }
            }
        } else if (baseModel.code == 0) {
            C8967c.m41225a(C8987b.C9019g.C9020a.f29724a);
            m39766a(this.f32045a.getText().toString().trim(), this.f32052h.getText().toString().trim(), this.f32040H, this.f32056s);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m39763b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("numbercode");
            this.f32056s = extras.getString("countryname");
            String substring = string.substring(1);
            this.f32048d.setText(substring);
            this.f32049e.setText(this.f32056s);
            this.f32048d.setSelection(substring.length());
        }
    }

    /* renamed from: e */
    private void m39752e() {
        new CucumberParams(C8915i.m41417a(1001), C8915i.f29179av).get(new CucumberCallback(this, 9, new TypeToken<ArrayList<ParamBean>>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.7
        }.getType()));
    }

    /* renamed from: a */
    private void m39773a(int i) {
        if (i == 1) {
            this.f32033A.setVisibility(0);
        } else {
            this.f32033A.setVisibility(8);
        }
    }

    /* renamed from: f */
    private void m39750f() {
        C8940b.m41306a(C8915i.f29279cp, UserParamsBean.class).m41253a(new RequestCallback<UserParamsBean>() { // from class: com.one.cucumber.ui.login.PhoneSignVerificationActivity.8
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserParamsBean> baseModel2, boolean z) {
                ArrayList<UserParamsBean> arrayList = baseModel2.dataList;
                if (arrayList != null && arrayList.get(0) != null) {
                    C10633an.m36595a().m36584a(C8911g.f29032aO, arrayList.get(0).getIsReward());
                    C10633an.m36595a().m36582a(C8911g.f29030aM, arrayList.get(0).getShare_url());
                    C10633an.m36595a().m36582a(C8911g.f29063ax, arrayList.get(0).getPotato_url());
                    C10624ag.m36660a("TCT", "(PreferencesConstant.USER_MOV_HEADER=" + arrayList.get(0).getMovHeader());
                    C10624ag.m36660a("TCT", "(PreferencesConstant.USER_WATER_MARK=" + arrayList.get(0).getMovWatermark());
                    C10633an.m36595a().m36582a(C8911g.f29064ay, arrayList.get(0).getMovHeader());
                    C10633an.m36595a().m36582a(C8911g.f29065az, arrayList.get(0).getMovWatermark());
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                C10633an.m36595a().m36582a(C8911g.f29064ay, "");
                C10633an.m36595a().m36582a(C8911g.f29065az, "");
            }
        });
    }
}
