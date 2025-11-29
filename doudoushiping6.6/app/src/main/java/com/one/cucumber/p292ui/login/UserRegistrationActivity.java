package com.one.cucumber.p292ui.login;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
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
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.Classify;
import com.one.cucumber.entity.CountryCodeBean;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.UserParamsBean;
import com.one.cucumber.entity.VerificationBean;
import com.one.cucumber.entity.event.RefreshUploadVideoDataEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.mine.UserManagerActivity;
import com.one.cucumber.p292ui.seting.XieYiActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.p300c.C10688a;
import de.greenrobot.event.EventBus;
import io.reactivex.disposables.C17788a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.login.UserRegistrationActivity */
/* loaded from: classes4.dex */
public class UserRegistrationActivity extends BaseActivity {

    /* renamed from: H */
    private static boolean f32080H = false;

    /* renamed from: m */
    private static final int f32081m = 2;

    /* renamed from: n */
    private static final int f32082n = 3;

    /* renamed from: o */
    private static final int f32083o = 5;

    /* renamed from: p */
    private static final int f32084p = 7;

    /* renamed from: q */
    private static final int f32085q = 9;

    /* renamed from: r */
    private static final int f32086r = 10;

    /* renamed from: A */
    private boolean f32087A;

    /* renamed from: B */
    private ImageView f32088B;

    /* renamed from: D */
    private String f32090D;

    /* renamed from: E */
    private String f32091E;

    /* renamed from: G */
    private int f32093G;

    /* renamed from: I */
    private SharedPreferences f32094I;

    /* renamed from: J */
    private InputMethodManager f32095J;

    /* renamed from: a */
    RelativeLayout f32096a;

    /* renamed from: b */
    RelativeLayout f32097b;

    /* renamed from: c */
    TextView f32098c;

    /* renamed from: d */
    EditText f32099d;

    /* renamed from: e */
    View f32100e;

    /* renamed from: f */
    EditText f32101f;

    /* renamed from: g */
    TextView f32102g;

    /* renamed from: h */
    TextView f32103h;

    /* renamed from: i */
    EditText f32104i;

    /* renamed from: j */
    EditText f32105j;

    /* renamed from: k */
    TextView f32106k;

    /* renamed from: l */
    String f32107l;

    /* renamed from: s */
    private String f32108s;

    /* renamed from: t */
    private TextView f32109t;

    /* renamed from: u */
    private TextView f32110u;

    /* renamed from: v */
    private TextView f32111v;

    /* renamed from: w */
    private TextView f32112w;

    /* renamed from: x */
    private TextView f32113x;

    /* renamed from: y */
    private TextView f32114y;

    /* renamed from: z */
    private boolean f32115z;

    /* renamed from: C */
    private List<CountryCodeBean> f32089C = new ArrayList();

    /* renamed from: F */
    private C17788a f32092F = new C17788a();

    /* renamed from: a */
    public static void m39739a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, UserRegistrationActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43991b(this);
        this.f32095J = (InputMethodManager) getSystemService("input_method");
        this.f32094I = getSharedPreferences("CustomerPassword", 0);
        this.f32090D = getResources().getString(C8607R.string.unknown_country);
        this.f32087A = true;
        this.f32105j.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (editable.length() == 3) {
                    UserRegistrationActivity.this.f32115z = true;
                    UserRegistrationActivity.this.f32113x.setBackground(UserRegistrationActivity.this.getResources().getDrawable(C8607R.C8609drawable.shape_30_theme));
                    UserRegistrationActivity.this.f32113x.setTextColor(UserRegistrationActivity.this.getResources().getColor(C8607R.color.button_text));
                    return;
                }
                UserRegistrationActivity.this.f32115z = false;
                UserRegistrationActivity.this.f32113x.setTextColor(UserRegistrationActivity.this.getResources().getColor(C8607R.color.desc));
                UserRegistrationActivity.this.f32113x.setBackground(UserRegistrationActivity.this.getResources().getDrawable(C8607R.C8609drawable.shape_30_promotion_desc));
            }
        });
        this.f32089C = (List) BaseApplication.getGson().fromJson(C3633an.m59202k("country.json"), new TypeToken<ArrayList<CountryCodeBean>>() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.4
        }.getType());
        Collections.sort(this.f32089C, new Comparator<CountryCodeBean>() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.5
            /* renamed from: a */
            public int compare(CountryCodeBean countryCodeBean, CountryCodeBean countryCodeBean2) {
                return countryCodeBean.getNamePinyin().compareTo(countryCodeBean2.getNamePinyin());
            }
        });
        this.f32104i.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.6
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
                    if (UserRegistrationActivity.this.f32104i.length() < 1 || UserRegistrationActivity.this.f32099d.length() < 1) {
                        UserRegistrationActivity.this.m39733a(false);
                    } else {
                        UserRegistrationActivity.this.m39733a(true);
                    }
                }
            }
        });
        this.f32099d.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.7
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (UserRegistrationActivity.this.f32104i.length() < 1 || UserRegistrationActivity.this.f32099d.length() < 1) {
                    UserRegistrationActivity.this.m39733a(false);
                } else {
                    UserRegistrationActivity.this.m39733a(true);
                }
            }
        });
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.8
            @Override // java.lang.Runnable
            public void run() {
                UserRegistrationActivity.this.f32104i.requestFocus();
                UserRegistrationActivity.this.f32095J.showSoftInput(UserRegistrationActivity.this.f32104i, 0);
            }
        }, 700L);
        String string = getResources().getString(C8607R.string.next_step_tip);
        String string2 = getResources().getString(C8607R.string.user_registration_agreement);
        this.f32102g.setText(Html.fromHtml(String.format(string + "<font color=\"#FF487D\">%s", string2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39733a(boolean z) {
        if (z) {
            this.f32098c.setEnabled(true);
        } else {
            this.f32098c.setEnabled(false);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_user_registration;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back, C8607R.C8610id.tv_sign_type, C8607R.C8610id.tv_phone_sign_ok, C8607R.C8610id.tv_next_step, C8607R.C8610id.view_show_password, C8607R.C8610id.tv_immediate_login, C8607R.C8610id.tv_refresh_verification, C8607R.C8610id.tv_agreement_tip);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32109t = (TextView) findViewById(C8607R.C8610id.tv_phone1);
        this.f32110u = (TextView) findViewById(C8607R.C8610id.tv_phone2);
        this.f32111v = (TextView) findViewById(C8607R.C8610id.tv_phone3);
        this.f32112w = (TextView) findViewById(C8607R.C8610id.tv_refresh_verification);
        this.f32113x = (TextView) findViewById(C8607R.C8610id.tv_phone_sign_ok);
        this.f32114y = (TextView) findViewById(C8607R.C8610id.tv_sign_type);
        this.f32088B = (ImageView) findViewById(C8607R.C8610id.img_back);
        this.f32096a = (RelativeLayout) findViewById(C8607R.C8610id.rl_phone_verification);
        this.f32097b = (RelativeLayout) findViewById(C8607R.C8610id.rl_username_registration_input);
        this.f32098c = (TextView) findViewById(C8607R.C8610id.tv_next_step);
        this.f32099d = (EditText) findViewById(C8607R.C8610id.et_password);
        this.f32100e = findViewById(C8607R.C8610id.view_show_password);
        this.f32101f = (EditText) findViewById(C8607R.C8610id.et_invitation_code);
        this.f32102g = (TextView) findViewById(C8607R.C8610id.tv_agreement_tip);
        this.f32103h = (TextView) findViewById(C8607R.C8610id.tv_immediate_login);
        this.f32104i = (EditText) findViewById(C8607R.C8610id.et_username);
        this.f32105j = (EditText) findViewById(C8607R.C8610id.et_input_verification_code);
        this.f32106k = (TextView) findViewById(C8607R.C8610id.tv_retry_refresh_tip);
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
            f32080H = !f32080H;
            m39732b();
        } else if (id == C8607R.C8610id.tv_next_step) {
            m39740a();
        } else if (id == C8607R.C8610id.tv_phone_sign_ok) {
            if (this.f32115z) {
                String trim = this.f32105j.getText().toString().trim();
                String str = this.f32107l;
                if (trim.equals(str)) {
                    m39734a(this.f32104i.getText().toString().trim(), this.f32099d.getText().toString().trim(), this.f32101f.getText().toString().trim(), str);
                    return;
                }
                C10650ay.m36464b("验证码输入不正确", 1);
                m39735a(this.f32104i.getText().toString(), this.f32099d.getText().toString());
            }
        } else if (id == C8607R.C8610id.tv_refresh_verification) {
            m39740a();
        } else if (id == C8607R.C8610id.tv_sign_type) {
            PhoneSignVerificationActivity.m39772a(this);
            finish();
        } else if (id == C8607R.C8610id.img_back) {
            finish();
        }
    }

    /* renamed from: a */
    private void m39740a() {
        String trim = this.f32104i.getText().toString().trim();
        String trim2 = this.f32099d.getText().toString().trim();
        if (!C10680c.m36288h(trim)) {
            C10650ay.m36467a("用户名输入格式不正确");
        } else if (trim2.length() <= 5) {
            C10650ay.m36467a("密码输入长度不能小于6位");
        } else if (trim2.length() > 20) {
            C10650ay.m36467a("密码输入长度不能大于20位");
        } else {
            m39735a(trim, trim2);
        }
    }

    /* renamed from: b */
    private void m39732b() {
        if (f32080H) {
            this.f32100e.setBackgroundResource(C8607R.C8609drawable.login_eye_open_icon);
            this.f32099d.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            this.f32100e.setBackgroundResource(C8607R.C8609drawable.login_eye_close_icon);
            this.f32099d.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        EditText editText = this.f32099d;
        editText.setSelection(editText.getText().length());
    }

    /* renamed from: c */
    private void m39728c() {
        new CucumberParams(C8915i.m41417a(1001), C8915i.f29165ah).get(new CucumberCallback(this, 7, new TypeToken<ArrayList<UserInfoBean>>() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.9
        }.getType()));
    }

    /* renamed from: a */
    private void m39735a(String str, String str2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29145aN);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("password", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 9, new TypeToken<ArrayList<VerificationBean>>() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.10
        }.getType()));
    }

    /* renamed from: b */
    private void m39729b(String str, String str2) {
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
                jSONObject.put("cntryCode", "");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            cucumberParams.setAsJsonContent(true);
            cucumberParams.setBodyContent(jSONObject.toString());
            cucumberParams.post(new CucumberCallback(this, 10, new TypeToken<ArrayList<LiveLoginInfo>>() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.11
            }.getType()));
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        C10650ay.m36464b(((BaseModel) message.obj).msg, 1);
        hideWaitingDialog();
        if (message.what == 9) {
            this.f32096a.setVisibility(0);
            this.f32097b.setVisibility(8);
            this.f32106k.setVisibility(0);
            this.f32107l = "";
            this.f32109t.setText("");
            this.f32110u.setText("");
            this.f32111v.setText("");
        }
        return false;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i != 2) {
            if (i == 7) {
                LoginActivity.f31966a.finish();
                C10633an.m36595a().m36587a((UserInfoBean) ((ArrayList) baseModel.obj).get(0));
                EventBus.getDefault().post(new RefreshUploadVideoDataEvent(1));
                C10688a.m36253a().m36252a(this);
                startActivity(new Intent(this, UserManagerActivity.class));
                finish();
            } else if (i == 9) {
                ArrayList arrayList = (ArrayList) baseModel.obj;
                if (arrayList != null && arrayList.get(0) != null) {
                    this.f32106k.setVisibility(8);
                    this.f32096a.setVisibility(0);
                    this.f32097b.setVisibility(8);
                    this.f32105j.requestFocus();
                    this.f32095J.showSoftInput(this.f32105j, 0);
                    m39736a(((VerificationBean) arrayList.get(0)).getVerificationCode());
                }
            } else if (i == 10) {
                ArrayList arrayList2 = (ArrayList) baseModel.obj;
                if (baseModel.code == 0) {
                    C10624ag.m36660a("TCT", "token=" + ((LiveLoginInfo) arrayList2.get(0)).getToken());
                    C10633an.m36595a().m36591a((LiveLoginInfo) arrayList2.get(0));
                    C10633an.m36595a().m36582a(C8911g.f29005O, ((LiveLoginInfo) arrayList2.get(0)).getToken());
                    m39728c();
                    m39727d();
                }
            }
        } else if (baseModel.code == 0) {
            m39729b(this.f32104i.getText().toString().trim(), this.f32099d.getText().toString().trim());
        }
    }

    /* renamed from: a */
    private void m39736a(String str) {
        this.f32107l = C10680c.m36286i(str);
        TextView textView = this.f32109t;
        textView.setText(this.f32107l.charAt(0) + "");
        TextView textView2 = this.f32110u;
        textView2.setText(this.f32107l.charAt(1) + "");
        TextView textView3 = this.f32111v;
        textView3.setText(this.f32107l.charAt(2) + "");
    }

    /* renamed from: a */
    public void m39734a(String str, String str2, String str3, String str4) {
        showWaitingDialog();
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29161ad);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("password", str2);
            jSONObject.put("inviteCode", str3);
            jSONObject.put("verificationCode", str4);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.2
        }.getType()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: d */
    private void m39727d() {
        C8940b.m41306a(C8915i.f29279cp, UserParamsBean.class).m41253a(new RequestCallback<UserParamsBean>() { // from class: com.one.cucumber.ui.login.UserRegistrationActivity.3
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
