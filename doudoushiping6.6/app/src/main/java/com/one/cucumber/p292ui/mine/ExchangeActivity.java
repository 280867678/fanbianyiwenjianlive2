package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.ExchangeBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VerificationBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.CodeInputView;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.C21620x;

/* renamed from: com.one.cucumber.ui.mine.ExchangeActivity */
/* loaded from: classes4.dex */
public class ExchangeActivity extends BackBaseActivity implements CodeInputView.AbstractC10869a {

    /* renamed from: r */
    private static final int f33059r = 1;

    /* renamed from: s */
    private static final int f33060s = 2;

    /* renamed from: d */
    TextView f33061d;

    /* renamed from: e */
    ImageView f33062e;

    /* renamed from: f */
    TextView f33063f;

    /* renamed from: g */
    TextView f33064g;

    /* renamed from: h */
    CodeInputView f33065h;

    /* renamed from: i */
    EditText f33066i;

    /* renamed from: j */
    CodeInputView f33067j;

    /* renamed from: k */
    EditText f33068k;

    /* renamed from: l */
    RelativeLayout f33069l;

    /* renamed from: m */
    RelativeLayout f33070m;

    /* renamed from: n */
    TextView f33071n;

    /* renamed from: o */
    ImageView f33072o;

    /* renamed from: p */
    TextView f33073p;

    /* renamed from: q */
    TextView f33074q;

    /* renamed from: t */
    private int[] f33075t = {C8607R.C8609drawable.mine_badge_lv1_img, C8607R.C8609drawable.mine_badge_lv1_img, C8607R.C8609drawable.mine_badge_lv2_img, C8607R.C8609drawable.mine_badge_lv3_img, C8607R.C8609drawable.mine_badge_lv4_img, C8607R.C8609drawable.mine_badge_lv5_img, C8607R.C8609drawable.mine_badge_driver_img};

    /* renamed from: u */
    private UserInfoBean f33076u;

    /* renamed from: a */
    public static void m38950a(Context context) {
        context.startActivity(new Intent(context, ExchangeActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f33076u = C10633an.m36595a().m36558l();
        if (this.f33076u != null) {
            m38947c();
            m38945d();
            m38944e();
            return;
        }
        finish();
        LoginActivity.m39795a(this.mContext);
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.vip_exchange;
    }

    /* renamed from: c */
    public void m38947c() {
        String str;
        C8930b.m41342a(this.f33062e, this.f33076u.getIcon());
        if (!TextUtils.isEmpty(this.f33076u.getAliasName())) {
            this.f33063f.setText(this.f33076u.getAliasName());
        } else if (!TextUtils.isEmpty(this.f33076u.getName())) {
            this.f33063f.setText(this.f33076u.getName());
        } else {
            this.f33063f.setText(C10724x.m35991b(this.f33076u.getPhone()));
        }
        this.f33067j.setShowMode(1);
        this.f33074q.setEnabled(false);
        switch (this.f33076u.getLevel()) {
            case 0:
                str = getString(C8607R.string.user_lv0);
                break;
            case 1:
                str = getString(C8607R.string.user_lv1);
                break;
            case 2:
                str = getString(C8607R.string.user_lv2);
                break;
            case 3:
                str = getString(C8607R.string.user_lv3);
                break;
            case 4:
                str = getString(C8607R.string.user_lv4);
                break;
            case 5:
                str = getString(C8607R.string.user_lv5);
                break;
            case 6:
                str = getString(C8607R.string.user_lv6);
                break;
            default:
                str = getString(C8607R.string.user_lv0);
                break;
        }
        this.f33064g.setText(str);
    }

    /* renamed from: d */
    public void m38945d() {
        EditText editText = this.f33066i;
        editText.addTextChangedListener(new C9871a(this.f33065h, editText));
        EditText editText2 = this.f33068k;
        editText2.addTextChangedListener(new C9871a(this.f33067j, editText2));
        this.f33065h.setOnKeyOverListener(this);
        this.f33067j.setOnKeyOverListener(this);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_exchange;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_change, C8607R.C8610id.confim_code_show, C8607R.C8610id.dialog_two_cancel, C8607R.C8610id.dialog_one_confim, C8607R.C8610id.dialog_two_confim);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33061d = (TextView) findViewById(C8607R.C8610id.confim_code_show);
        this.f33062e = (ImageView) findViewById(C8607R.C8610id.user_icon);
        this.f33063f = (TextView) findViewById(C8607R.C8610id.user_name);
        this.f33064g = (TextView) findViewById(C8607R.C8610id.tv_level);
        this.f33065h = (CodeInputView) findViewById(C8607R.C8610id.confim_code_edit_show);
        this.f33066i = (EditText) findViewById(C8607R.C8610id.confim_code_edit);
        this.f33067j = (CodeInputView) findViewById(C8607R.C8610id.activie_code_edit_show);
        this.f33068k = (EditText) findViewById(C8607R.C8610id.activie_code_edit);
        this.f33069l = (RelativeLayout) findViewById(C8607R.C8610id.exchange_success);
        this.f33070m = (RelativeLayout) findViewById(C8607R.C8610id.exchange_fail);
        this.f33071n = (TextView) findViewById(C8607R.C8610id.dialog_one_content);
        this.f33072o = (ImageView) findViewById(C8607R.C8610id.iv_level);
        this.f33073p = (TextView) findViewById(C8607R.C8610id.dialog_two_content);
        this.f33074q = (TextView) findViewById(C8607R.C8610id.tv_change);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.tv_change) {
            C8932e.m41311a("我的", "兑换码兑换", C9025c.C9102z.C9106d.f30096b);
            String obj = this.f33066i.getText().toString();
            String charSequence = this.f33061d.getText().toString();
            String obj2 = this.f33068k.getText().toString();
            if (TextUtils.equals(obj2, charSequence + "family" + charSequence)) {
                C8915i.f29131a = !C8915i.f29131a;
                C21620x.Ext.setWearefamily(C8915i.f29131a);
                if (C8915i.f29131a) {
                    Toast.makeText(this.mContext, "呵呵", 0).show();
                } else {
                    Toast.makeText(this.mContext, "嘿嘿", 0).show();
                }
            } else if (!obj.equals(charSequence)) {
                C10650ay.m36472a(C8607R.string.code_error);
                m38944e();
            } else if (this.f33068k.getText().length() != 12) {
                C10650ay.m36472a(C8607R.string.input_right_code);
                m38944e();
            } else {
                C8967c.m41225a(C8987b.C8999d.C9000a.C9001a.C9002a.f29679a);
                m38943f();
            }
        } else if (id == C8607R.C8610id.confim_code_show) {
            m38944e();
        } else if (id == C8607R.C8610id.dialog_one_confim) {
            C8932e.m41311a("我的", "兑换码兑换", C9025c.C9102z.C9106d.f30097c);
            finish();
        } else if (id == C8607R.C8610id.dialog_two_cancel) {
            finish();
        } else if (id == C8607R.C8610id.dialog_two_confim) {
            m38944e();
            this.f33066i.setText("");
            this.f33068k.setText("");
            this.f33070m.setVisibility(8);
        }
    }

    /* renamed from: e */
    public void m38944e() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29213bc);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TopicDb.COLUMN_NAME_USERID, this.f33076u.getUserId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 1, new TypeToken<ArrayList<VerificationBean>>() { // from class: com.one.cucumber.ui.mine.ExchangeActivity.1
        }.getType()));
    }

    /* renamed from: f */
    public void m38943f() {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29214bd);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("verifyCode", this.f33066i.getText().toString());
            jSONObject.put("activationCode", this.f33068k.getText().toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 2, new TypeToken<ArrayList<ExchangeBean>>() { // from class: com.one.cucumber.ui.mine.ExchangeActivity.2
        }.getType()));
        showWaitingDialog();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1) {
            ArrayList arrayList = (ArrayList) baseModel.obj;
            if (arrayList != null && arrayList.get(0) != null) {
                this.f33061d.setText(C10680c.m36286i(((VerificationBean) arrayList.get(0)).getVerificationCode()));
            }
        } else if (i == 2) {
            C8967c.m41225a(C8987b.C8999d.C9000a.C9001a.C9002a.f29680b);
            ArrayList arrayList2 = (ArrayList) baseModel.obj;
            if (arrayList2 == null) {
                m38951a(-1, baseModel.msg);
            } else if (arrayList2.size() > 0) {
                ExchangeBean exchangeBean = (ExchangeBean) arrayList2.get(0);
                int level = exchangeBean.getLevel();
                if (level < 0) {
                    this.f33072o.setVisibility(8);
                    return;
                }
                this.f33072o.setVisibility(0);
                int[] iArr = this.f33075t;
                if (level > iArr.length - 1) {
                    level = iArr.length - 1;
                }
                m38951a(this.f33075t[level], exchangeBean.getTitle());
            }
        }
    }

    /* renamed from: a */
    private void m38951a(int i, String str) {
        int i2 = 0;
        this.f33069l.setVisibility(0);
        this.f33070m.setVisibility(8);
        ImageView imageView = this.f33072o;
        if (i == -1) {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        if (i != -1) {
            this.f33072o.setImageResource(i);
        }
        this.f33071n.setText(str);
    }

    /* renamed from: c */
    private void m38946c(String str) {
        this.f33069l.setVisibility(8);
        this.f33070m.setVisibility(0);
        this.f33073p.setText(str);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        super.handleResponseError(message);
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        int i = message.what;
        if (i == 1) {
            this.f33061d.setText(C8607R.string.refresh);
            return false;
        } else if (i != 2) {
            return false;
        } else {
            m38946c(baseModel.msg);
            return false;
        }
    }

    @Override // com.one.cucumber.widget.CodeInputView.AbstractC10869a
    /* renamed from: b */
    public void mo35569b(String str) {
        hideKeyBoard(this);
        if (str.length() == 12) {
            m38948b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38948b(boolean z) {
        if (z) {
            this.f33074q.setEnabled(true);
        } else {
            this.f33074q.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.mine.ExchangeActivity$a */
    /* loaded from: classes4.dex */
    public class C9871a implements TextWatcher {

        /* renamed from: b */
        private CodeInputView f33080b;

        /* renamed from: c */
        private EditText f33081c;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public C9871a(CodeInputView codeInputView, EditText editText) {
            this.f33080b = codeInputView;
            this.f33081c = editText;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.f33080b.setText(this.f33081c.getText().toString());
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ExchangeActivity.this.m38948b(ExchangeActivity.this.f33066i.getText().toString().trim().length() == 3 && ExchangeActivity.this.f33068k.getText().toString().trim().length() == 12);
        }
    }
}
