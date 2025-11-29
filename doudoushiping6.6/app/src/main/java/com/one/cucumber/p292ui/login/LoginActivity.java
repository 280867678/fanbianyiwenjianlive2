package com.one.cucumber.p292ui.login;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.LocalBroadcastManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3633an;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CountryCodeBean;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.UserParamsBean;
import com.one.cucumber.entity.event.LoginInfoEvent;
import com.one.cucumber.entity.event.RefreshUploadVideoDataEvent;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.utils.C10620ad;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10709n;
import com.one.cucumber.utils.p300c.C10688a;
import com.one.cucumber.video.VideoHeadService;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import de.greenrobot.event.EventBus;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* renamed from: com.one.cucumber.ui.login.LoginActivity */
/* loaded from: classes3.dex */
public class LoginActivity extends BaseActivity {

    /* renamed from: a */
    public static LoginActivity f31966a = null;

    /* renamed from: m */
    private static final int f31967m = 1;

    /* renamed from: n */
    private static final int f31968n = 2;

    /* renamed from: o */
    private static final int f31969o = 3;

    /* renamed from: p */
    private static final int f31970p = 9;

    /* renamed from: x */
    private static boolean f31971x;

    /* renamed from: A */
    private InputMethodManager f31972A;

    /* renamed from: B */
    private String f31973B;

    /* renamed from: C */
    private String f31974C;

    /* renamed from: D */
    private String f31975D;

    /* renamed from: E */
    private String f31976E;

    /* renamed from: F */
    private boolean f31977F;

    /* renamed from: b */
    RelativeLayout f31978b;

    /* renamed from: c */
    RelativeLayout f31979c;

    /* renamed from: d */
    RelativeLayout f31980d;

    /* renamed from: e */
    TextView f31981e;

    /* renamed from: f */
    EditText f31982f;

    /* renamed from: g */
    EditText f31983g;

    /* renamed from: h */
    EditText f31984h;

    /* renamed from: i */
    EditText f31985i;

    /* renamed from: j */
    View f31986j;

    /* renamed from: k */
    TextView f31987k;

    /* renamed from: l */
    CheckBox f31988l;

    /* renamed from: q */
    private SharedPreferences f31989q;

    /* renamed from: r */
    private TextView f31990r;

    /* renamed from: s */
    private TextView f31991s;

    /* renamed from: t */
    private ImageView f31992t;

    /* renamed from: u */
    private TextView f31993u;

    /* renamed from: v */
    private TextView f31994v;

    /* renamed from: w */
    private boolean f31995w;

    /* renamed from: y */
    private List<CountryCodeBean> f31996y = new ArrayList();

    /* renamed from: z */
    private String f31997z;

    /* renamed from: a */
    public static void m39795a(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, LoginActivity.class);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static void m39797a(@AbstractC0208af Activity activity, int i) {
        activity.startActivityForResult(new Intent(activity, LoginActivity.class), i);
    }

    /* renamed from: a */
    public static void m39796a(@AbstractC0208af Fragment fragment, int i) {
        fragment.startActivityForResult(new Intent(fragment.getActivity(), LoginActivity.class), i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        f31966a = this;
        this.f31989q = getSharedPreferences("CustomerPassword", 0);
        this.f31972A = (InputMethodManager) getSystemService("input_method");
        this.f31995w = true;
        this.f31997z = getResources().getString(C8607R.string.unknown_country);
        this.f31996y = (List) BaseApplication.getGson().fromJson(C3633an.m59202k("country.json"), new TypeToken<ArrayList<CountryCodeBean>>() { // from class: com.one.cucumber.ui.login.LoginActivity.1
        }.getType());
        Collections.sort(this.f31996y, new Comparator<CountryCodeBean>() { // from class: com.one.cucumber.ui.login.LoginActivity.3
            /* renamed from: a */
            public int compare(CountryCodeBean countryCodeBean, CountryCodeBean countryCodeBean2) {
                return countryCodeBean.getNamePinyin().compareTo(countryCodeBean2.getNamePinyin());
            }
        });
        this.f31984h.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.LoginActivity.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (LoginActivity.this.f31984h.length() <= 0 || LoginActivity.this.f31985i.length() < 6) {
                    LoginActivity.this.m39790a(false);
                } else {
                    LoginActivity.this.m39790a(true);
                }
            }
        });
        this.f31982f.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.LoginActivity.5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                LoginActivity loginActivity = LoginActivity.this;
                loginActivity.f31975D = Marker.ANY_NON_NULL_MARKER + editable.toString();
                int i = 0;
                while (true) {
                    if (i >= LoginActivity.this.f31996y.size()) {
                        break;
                    } else if (LoginActivity.this.f31975D.equals(((CountryCodeBean) LoginActivity.this.f31996y.get(i)).getCountryCode())) {
                        LoginActivity loginActivity2 = LoginActivity.this;
                        loginActivity2.f31976E = ((CountryCodeBean) loginActivity2.f31996y.get(i)).getCountryName();
                        LoginActivity.this.f31981e.setText(((CountryCodeBean) LoginActivity.this.f31996y.get(i)).getCountryName());
                        C10633an.m36595a().m36582a(C8911g.f29014X, LoginActivity.this.f31975D);
                        break;
                    } else {
                        LoginActivity loginActivity3 = LoginActivity.this;
                        loginActivity3.f31976E = loginActivity3.f31997z;
                        LoginActivity.this.f31981e.setText(LoginActivity.this.f31997z);
                        i++;
                    }
                }
                if (LoginActivity.this.f31983g.length() < 1 || LoginActivity.this.f31982f.length() <= 0 || LoginActivity.this.f31985i.length() < 1) {
                    LoginActivity.this.m39790a(false);
                } else {
                    LoginActivity.this.m39790a(true);
                }
            }
        });
        this.f31983g.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.LoginActivity.6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (LoginActivity.this.f31983g.length() < 1 || LoginActivity.this.f31982f.length() <= 0 || LoginActivity.this.f31985i.length() < 1) {
                    LoginActivity.this.m39790a(false);
                } else {
                    LoginActivity.this.m39790a(true);
                }
            }
        });
        this.f31985i.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.LoginActivity.7
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"NewApi"})
            public void afterTextChanged(Editable editable) {
                if (LoginActivity.this.f31995w) {
                    if (LoginActivity.this.f31983g.length() < 1 || LoginActivity.this.f31982f.length() <= 0 || LoginActivity.this.f31985i.length() < 1) {
                        LoginActivity.this.m39790a(false);
                    } else {
                        LoginActivity.this.m39790a(true);
                    }
                } else if (LoginActivity.this.f31984h.length() <= 0 || LoginActivity.this.f31985i.length() < 1) {
                    LoginActivity.this.m39790a(false);
                } else {
                    LoginActivity.this.m39790a(true);
                }
            }
        });
        new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.login.LoginActivity.8
            @Override // java.lang.Runnable
            public void run() {
                LoginActivity.this.f31982f.requestFocus();
                LoginActivity.this.f31972A.showSoftInput(LoginActivity.this.f31982f, 0);
            }
        }, 700L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39790a(boolean z) {
        if (z) {
            this.f31977F = true;
            this.f31987k.setEnabled(true);
            return;
        }
        this.f31977F = false;
        this.f31987k.setEnabled(false);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_new_login;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_sign_new_account, C8607R.C8610id.tv_forget_password, C8607R.C8610id.tv_change_login_type, C8607R.C8610id.view_show_password, C8607R.C8610id.rl_country_info, C8607R.C8610id.tv_sign_in, C8607R.C8610id.img_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31990r = (TextView) findViewById(C8607R.C8610id.tv_forget_password);
        this.f31991s = (TextView) findViewById(C8607R.C8610id.tv_sign_new_account);
        this.f31992t = (ImageView) findViewById(C8607R.C8610id.img_back);
        this.f31993u = (TextView) findViewById(C8607R.C8610id.tv_change_login_type);
        this.f31994v = (TextView) findViewById(C8607R.C8610id.tv_login_type_name);
        this.f31978b = (RelativeLayout) findViewById(C8607R.C8610id.rl_country_info);
        this.f31979c = (RelativeLayout) findViewById(C8607R.C8610id.rl_phone_info);
        this.f31980d = (RelativeLayout) findViewById(C8607R.C8610id.rl_user_name_login);
        this.f31981e = (TextView) findViewById(C8607R.C8610id.tv_country_name);
        this.f31982f = (EditText) findViewById(C8607R.C8610id.et_country_code);
        this.f31983g = (EditText) findViewById(C8607R.C8610id.et_phone);
        this.f31984h = (EditText) findViewById(C8607R.C8610id.et_username);
        this.f31985i = (EditText) findViewById(C8607R.C8610id.et_password);
        this.f31986j = findViewById(C8607R.C8610id.view_show_password);
        this.f31987k = (TextView) findViewById(C8607R.C8610id.tv_sign_in);
        this.f31988l = (CheckBox) findViewById(C8607R.C8610id.ck_remember_password);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.tv_change_login_type) {
            if (this.f31995w) {
                this.f31995w = false;
                this.f31993u.setText(getResources().getString(C8607R.string.phone_login));
                this.f31994v.setText(getResources().getString(C8607R.string.user_name_login));
                this.f31978b.setVisibility(8);
                this.f31979c.setVisibility(8);
                this.f31980d.setVisibility(0);
                this.f31981e.setText(getResources().getString(C8607R.string.unknown_country));
                this.f31982f.setText("");
                this.f31983g.setText("");
                this.f31984h.setText("");
                this.f31985i.setText("");
                f31971x = false;
                m39789b();
                this.f31984h.requestFocus();
                this.f31972A.showSoftInput(this.f31984h, 0);
                return;
            }
            this.f31995w = true;
            this.f31993u.setText(getResources().getString(C8607R.string.user_name_login));
            this.f31994v.setText(getResources().getString(C8607R.string.phone_login));
            this.f31978b.setVisibility(0);
            this.f31979c.setVisibility(0);
            this.f31980d.setVisibility(8);
            this.f31981e.setText(getResources().getString(C8607R.string.unknown_country));
            this.f31982f.setText("");
            this.f31983g.setText("");
            this.f31984h.setText("");
            this.f31985i.setText("");
            f31971x = false;
            m39789b();
            this.f31982f.requestFocus();
            this.f31972A.showSoftInput(this.f31982f, 0);
        } else if (id == C8607R.C8610id.tv_forget_password) {
            ForgetPasswordActivity.m39826a(this);
        } else if (id == C8607R.C8610id.tv_sign_new_account) {
            PhoneSignVerificationActivity.m39772a(this);
        } else if (id == C8607R.C8610id.img_back) {
            finish();
        } else if (id == C8607R.C8610id.view_show_password) {
            f31971x = !f31971x;
            m39789b();
        } else if (id == C8607R.C8610id.rl_country_info) {
            startActivityForResult(new Intent(this, CountryCodeActivity.class), 1);
        } else if (id == C8607R.C8610id.tv_sign_in) {
            if (this.f31995w) {
                this.f31973B = this.f31983g.getText().toString();
            } else {
                this.f31973B = this.f31984h.getText().toString();
                this.f31975D = "";
                this.f31976E = "";
            }
            this.f31974C = this.f31985i.getText().toString();
            m39791a(this.f31973B, this.f31974C, this.f31975D, this.f31976E);
        }
    }

    /* renamed from: a */
    private void m39798a() {
        String string = this.f31989q.getString("Account", null);
        if (!TextUtils.isEmpty(string)) {
            C10680c.m36291g(string);
        }
        this.f31983g.setText(string);
        this.f31985i.setText(this.f31989q.getString("Password", null));
        this.f31988l.setChecked(this.f31989q.getBoolean("IsCheck", true));
    }

    /* renamed from: b */
    private void m39789b() {
        if (f31971x) {
            this.f31986j.setBackgroundResource(C8607R.C8609drawable.login_eye_open_icon);
            this.f31985i.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            this.f31986j.setBackgroundResource(C8607R.C8609drawable.login_eye_close_icon);
            this.f31985i.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        EditText editText = this.f31985i;
        editText.setSelection(editText.getText().length());
    }

    /* renamed from: a */
    private void m39791a(String str, String str2, String str3, String str4) {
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
            cucumberParams.post(new CucumberCallback(this, 1, new TypeToken<ArrayList<LiveLoginInfo>>() { // from class: com.one.cucumber.ui.login.LoginActivity.9
            }.getType()));
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        if (baseModel.code == -1) {
            C10650ay.m36470a(this, baseModel.msg);
        }
        hideWaitingDialog();
        return false;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1) {
            setResult(-1);
            ArrayList arrayList = (ArrayList) baseModel.obj;
            if (baseModel.code == 0) {
                m39782e();
                C10624ag.m36660a("TCT", "token=" + ((LiveLoginInfo) arrayList.get(0)).getToken());
                C10624ag.m36660a("TCT", "登录成功");
                C10633an.m36595a().m36591a((LiveLoginInfo) arrayList.get(0));
                C10633an.m36595a().m36582a(C8911g.f29005O, ((LiveLoginInfo) arrayList.get(0)).getToken());
                m39786c();
                this.f31989q.edit().putString("Account", this.f31973B).apply();
                if (this.f31988l.isChecked()) {
                    this.f31989q.edit().putString("Password", this.f31974C).apply();
                } else {
                    this.f31989q.edit().putString("Password", null).apply();
                }
                C8961a.m41243a().m41239b(C10620ad.m36684a());
                LocalBroadcastManager.getInstance(getmContext()).sendBroadcast(new Intent(C10709n.f36364f));
            }
        } else if (i == 2) {
            C10624ag.m36660a("TCT", "获取用户信息成功");
            hideWaitingDialog();
            ArrayList arrayList2 = (ArrayList) baseModel.obj;
            C10633an.m36595a().m36587a((UserInfoBean) arrayList2.get(0));
            if (C10633an.m36595a().m36586a(((UserInfoBean) arrayList2.get(0)).getAliasName())) {
                m39784d();
            }
            EventBus.getDefault().post(new RefreshUploadVideoDataEvent(1));
            LoginInfoEvent loginInfoEvent = new LoginInfoEvent();
            loginInfoEvent.isLogin = true;
            C10688a.m36253a().m36252a(this);
            C10688a a = C10688a.m36253a();
            a.m36250a(((UserInfoBean) arrayList2.get(0)).getChannelCode() + AbstractC17582d.f55805a + ((UserInfoBean) arrayList2.get(0)).getSubchannelCode(), "2");
            StringBuilder sb = new StringBuilder();
            sb.append(((UserInfoBean) arrayList2.get(0)).getUserId());
            sb.append("");
            C8967c.m41223b(sb.toString());
            EventBus.getDefault().post(loginInfoEvent);
            finish();
        }
    }

    /* renamed from: c */
    private void m39786c() {
        new CucumberParams(C8915i.m41417a(1001), C8915i.f29165ah).get(new CucumberCallback(this, 2, new TypeToken<ArrayList<UserInfoBean>>() { // from class: com.one.cucumber.ui.login.LoginActivity.10
        }.getType()));
    }

    /* renamed from: d */
    private void m39784d() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29166ai);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AopConstants.CITY, C10680c.m36281l());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("numbercode");
            this.f31976E = extras.getString("countryname");
            this.f31975D = extras.getString("numbercode");
            String substring = string.substring(1);
            this.f31982f.setText(substring);
            this.f31981e.setText(this.f31976E);
            this.f31982f.setSelection(substring.length());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            C10680c.m36331a(motionEvent, getCurrentFocus(), this);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e */
    private void m39782e() {
        C8940b.m41306a(C8915i.f29279cp, UserParamsBean.class).m41253a(new RequestCallback<UserParamsBean>() { // from class: com.one.cucumber.ui.login.LoginActivity.2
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
                    VideoHeadService.m35938a(LoginActivity.this.getmContext(), arrayList.get(0).getMovHeader());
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
