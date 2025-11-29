package com.one.cucumber.p292ui.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.Classify;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.PinEntryEditText;
import com.tomatolive.library.utils.ConstantUtils;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.login.ModifyPwdActivity */
/* loaded from: classes4.dex */
public class ModifyPwdActivity extends BackBaseActivity {

    /* renamed from: i */
    private static final int f32008i = 1001;

    /* renamed from: j */
    private static final int f32009j = 1002;

    /* renamed from: d */
    CircleImageView f32010d;

    /* renamed from: e */
    TextView f32011e;

    /* renamed from: f */
    TextView f32012f;

    /* renamed from: g */
    TextView f32013g;

    /* renamed from: h */
    PinEntryEditText f32014h;

    /* renamed from: k */
    private TextView f32015k;

    /* renamed from: l */
    private TextView f32016l;

    /* renamed from: m */
    private EditText f32017m;

    /* renamed from: n */
    private String f32018n;

    /* renamed from: o */
    private CountDownTimerC9582a f32019o;

    /* renamed from: p */
    private String f32020p;

    /* renamed from: a */
    public static void m39779a(Context context, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("phone", str);
        bundle.putString("countryCode", str2);
        Intent intent = new Intent();
        intent.setClass(context, ModifyPwdActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f32019o = new CountDownTimerC9582a(60000L, 1000L);
        Bundle extras = getIntent().getExtras();
        this.f32018n = extras.getString("phone");
        TextView textView = this.f32015k;
        textView.setText("手机号：" + C10724x.m35991b(this.f32018n));
        this.f32020p = extras.getString("countryCode");
        if (TextUtils.isEmpty(this.f32020p)) {
            this.f32020p = "+86";
        }
        this.f32014h.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.login.ModifyPwdActivity.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ModifyPwdActivity.this.f32013g.setVisibility(charSequence.length() <= 0 ? 0 : 4);
            }
        });
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.password_change;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m39775c();
    }

    /* renamed from: c */
    private void m39775c() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            C8930b.m41342a(this.f32010d, l.getIcon());
            if (!TextUtils.isEmpty(l.getAliasName())) {
                this.f32011e.setText(l.getAliasName());
            } else if (!TextUtils.isEmpty(l.getName())) {
                this.f32011e.setText(l.getName());
            } else {
                this.f32011e.setText(C10724x.m35991b(l.getPhone()));
            }
            String str = "LV0.小白";
            switch (l.getLevel()) {
                case 1:
                    str = "LV1.入门";
                    break;
                case 2:
                    str = "LV2.进阶";
                    break;
                case 3:
                    str = "LV3.达人";
                    break;
                case 4:
                    str = "LV4.专家";
                    break;
                case 5:
                    str = "LV5.教授";
                    break;
                case 6:
                    str = "LV6.老司机";
                    break;
            }
            this.f32012f.setText(str);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.acivity_modify_pwd;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32010d = (CircleImageView) findViewById(C8607R.C8610id.iv_head);
        this.f32011e = (TextView) findViewById(C8607R.C8610id.tv_name);
        this.f32012f = (TextView) findViewById(C8607R.C8610id.tv_level);
        this.f32015k = (TextView) findViewById(C8607R.C8610id.tv_code_string);
        this.f32013g = (TextView) findViewById(C8607R.C8610id.tv_hint);
        this.f32014h = (PinEntryEditText) findViewById(C8607R.C8610id.et_code);
        this.f32016l = (TextView) findViewById(C8607R.C8610id.tvGetCode);
        this.f32017m = (EditText) findViewById(C8607R.C8610id.et_password);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tvGetCode, C8607R.C8610id.tv_complete);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.tvGetCode) {
            m39777a(this.f32018n, this.f32020p);
        } else if (id != C8607R.C8610id.tv_complete) {
        } else {
            if (TextUtils.isEmpty(this.f32014h.getText().toString())) {
                C10650ay.m36467a("请输入验证码");
            } else if (TextUtils.isEmpty(this.f32017m.getText().toString())) {
                C10650ay.m36467a("请输入密码");
            } else {
                m39776a(this.f32018n, this.f32014h.getText().toString(), this.f32017m.getText().toString().trim(), this.f32020p);
            }
        }
    }

    /* renamed from: a */
    public void m39776a(String str, String str2, String str3, String str4) {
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
        cucumberParams.post(new CucumberCallback(this, 1001, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.login.ModifyPwdActivity.2
        }.getType()));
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
        if (i == 1001) {
            C10650ay.m36467a(baseModel.msg);
            finish();
        } else if (i == 1002 && baseModel.code == 0) {
            Toast.makeText(this, "获取验证码成功", 0).show();
            TextView textView = this.f32015k;
            textView.setText("已向手机发送验证码：" + this.f32020p + ConstantUtils.PLACEHOLDER_STR_ONE + C10724x.m35991b(this.f32018n));
            this.f32019o.start();
        }
    }

    /* renamed from: a */
    private void m39777a(String str, String str2) {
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
        cucumberParams.post(new CucumberCallback(this, 1002, new TypeToken<ArrayList<Classify>>() { // from class: com.one.cucumber.ui.login.ModifyPwdActivity.3
        }.getType()));
    }

    /* renamed from: com.one.cucumber.ui.login.ModifyPwdActivity$a */
    /* loaded from: classes4.dex */
    class CountDownTimerC9582a extends CountDownTimer {
        public CountDownTimerC9582a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            ModifyPwdActivity.this.f32016l.setClickable(false);
            TextView textView = ModifyPwdActivity.this.f32016l;
            textView.setText("已发送（" + (j / 1000) + "S)");
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            ModifyPwdActivity.this.f32016l.setClickable(true);
            ModifyPwdActivity.this.f32016l.setText("重新获取");
        }
    }
}
