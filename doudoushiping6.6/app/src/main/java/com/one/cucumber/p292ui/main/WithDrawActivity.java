package com.one.cucumber.p292ui.main;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.IncomeEvent;
import com.one.cucumber.entity.event.IncomePwdEvent;
import com.one.cucumber.entity.event.UpdatePayBeanEvent;
import com.one.cucumber.entity.main.AmountBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.MyIncomeBean;
import com.one.cucumber.entity.main.PayBean;
import com.one.cucumber.entity.main.WithDrawBean;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.income.CashWithdrawalDetailActivity;
import com.one.cucumber.p292ui.login.BindPhoneActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.CustomerKeyboard;
import com.one.cucumber.widget.PasswordEditText;
import com.tomatolive.library.utils.ConstantUtils;
import de.greenrobot.event.EventBus;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.main.WithDrawActivity */
/* loaded from: classes4.dex */
public class WithDrawActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f32764a = "type";

    /* renamed from: b */
    private final int f32765b = 111;

    /* renamed from: c */
    private MyIncomeBean f32766c;

    /* renamed from: d */
    private ImageView f32767d;

    /* renamed from: e */
    private TextView f32768e;

    /* renamed from: f */
    private TextView f32769f;

    /* renamed from: g */
    private TextView f32770g;

    /* renamed from: h */
    private EditText f32771h;

    /* renamed from: i */
    private TextView f32772i;

    /* renamed from: j */
    private TextView f32773j;

    /* renamed from: k */
    private TextView f32774k;

    /* renamed from: l */
    private TextView f32775l;

    /* renamed from: m */
    private TextView f32776m;

    /* renamed from: n */
    private TextView f32777n;

    /* renamed from: o */
    private TextView f32778o;

    /* renamed from: p */
    private TextView f32779p;

    /* renamed from: q */
    private boolean f32780q;

    /* renamed from: r */
    private PayBean f32781r;

    /* renamed from: s */
    private int f32782s;

    /* renamed from: t */
    private TextView f32783t;

    /* renamed from: u */
    private UserInfoBean f32784u;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!C10537c.m36867b(this.mContext)) {
            finish();
            return;
        }
        setStatusBarFullScreen();
        this.f32776m.setText(getResources().getString(C8607R.string.txt_withdraw_title));
        this.f32776m.setVisibility(0);
        this.f32777n.setText(getResources().getString(C8607R.string.txt_withdraw_help));
        this.f32777n.setVisibility(0);
        this.f32779p.setText(getResources().getString(C8607R.string.txt_withdraw_label, "0.00"));
        this.f32773j.setText(getResources().getString(C8607R.string.txt_withdraw_rate, "0.0%"));
        this.f32775l.setText(getResources().getString(C8607R.string.txt_withdraw_num, "0.00"));
        this.f32774k.setText(getResources().getString(C8607R.string.txt_withdraw_get, "0.00"));
        this.f32782s = getIntent().getIntExtra("type", 0);
        int i = this.f32782s;
        if (i == 1 || i == 3 || i == 4) {
            this.f32783t.setVisibility(8);
        }
        m39192b();
        m39193a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39206a() {
        this.f32779p.setText(getResources().getString(C8607R.string.txt_withdraw_label, C10724x.m35995b(((float) this.f32766c.getTaxLow()) / 100.0f)));
        this.f32771h.setText("");
        TextView textView = this.f32773j;
        Resources resources = getResources();
        int i = C8607R.string.txt_withdraw_rate;
        textView.setText(resources.getString(i, this.f32766c.getTaxRate() + "%"));
        this.f32775l.setText(getResources().getString(C8607R.string.txt_withdraw_num, C10724x.m35995b(this.f32766c.getRealMoney() / 100.0d)));
        if (this.f32766c.getPatFreeze() == 1) {
            this.f32772i.setText(getResources().getString(C8607R.string.txt_withdraw_freeze_platform));
        } else if (this.f32766c.getPatFreeze() == 0) {
            this.f32772i.setText(getResources().getString(C8607R.string.txt_withdraw_freeze_retry));
        } else if (this.f32766c.getPassFreeze() == 1) {
            this.f32772i.setText(getResources().getString(C8607R.string.txt_withdraw_freeze));
        } else {
            this.f32772i.setText(getResources().getString(C8607R.string.txt_withdraw_free));
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_with_draw;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32783t = (TextView) findViewById(C8607R.C8610id.tv_rule);
        this.f32767d = (ImageView) findViewById(C8607R.C8610id.iv_logo);
        this.f32770g = (TextView) findViewById(C8607R.C8610id.tv_alipay_label);
        this.f32769f = (TextView) findViewById(C8607R.C8610id.tv_alipay);
        this.f32768e = (TextView) findViewById(C8607R.C8610id.tv_empty);
        this.f32778o = (TextView) findViewById(C8607R.C8610id.tv_unit);
        this.f32777n = (TextView) findViewById(C8607R.C8610id.tv_feature);
        this.f32776m = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32772i = (TextView) findViewById(C8607R.C8610id.tv_submit);
        this.f32773j = (TextView) findViewById(C8607R.C8610id.tv_withdraw_rate);
        this.f32774k = (TextView) findViewById(C8607R.C8610id.tv_withdraw_get);
        this.f32775l = (TextView) findViewById(C8607R.C8610id.tv_withdraw_label);
        this.f32771h = (EditText) findViewById(C8607R.C8610id.et_withdraw);
        this.f32779p = (TextView) findViewById(C8607R.C8610id.tv_withdraw);
        this.f32771h.addTextChangedListener(new TextWatcher() { // from class: com.one.cucumber.ui.main.WithDrawActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                double parseDouble;
                BigDecimal bigDecimal;
                String trim = editable.toString().trim();
                WithDrawActivity.this.f32778o.setText(TextUtils.isEmpty(trim) ? "" : "¥");
                if (trim.equals("0")) {
                    WithDrawActivity.this.m39193a(false);
                } else if (trim.equals(".")) {
                    WithDrawActivity.this.m39194a("0.");
                } else {
                    boolean z = true;
                    if (trim.length() != 2 || !trim.substring(0, 1).equals("0") || trim.substring(1).equals(".")) {
                        int indexOf = trim.indexOf(".");
                        if (indexOf < 0 || (trim.length() - indexOf) - 1 <= 2) {
                            try {
                                parseDouble = Double.parseDouble(WithDrawActivity.this.f32771h.getText().toString());
                            } catch (Exception unused) {
                                WithDrawActivity.this.f32774k.setText(WithDrawActivity.this.getResources().getString(C8607R.string.txt_withdraw_get, "0.00"));
                            }
                            if (Double.parseDouble(WithDrawActivity.this.f32771h.getText().toString()) > WithDrawActivity.this.f32766c.getRealMoney() / 100.0d) {
                                WithDrawActivity.this.m39194a(C10724x.m35995b(WithDrawActivity.this.f32766c.getRealMoney() / 100.0d));
                                return;
                            }
                            if (Double.parseDouble(WithDrawActivity.this.f32771h.getText().toString()) < ((float) WithDrawActivity.this.f32766c.getTaxLow()) / 100.0f) {
                                WithDrawActivity.this.m39193a(false);
                            }
                            double parseDouble2 = Double.parseDouble(WithDrawActivity.this.f32771h.getText().toString());
                            double taxRate = WithDrawActivity.this.f32766c.getTaxRate() / 100.0d;
                            double taxLow = ((float) WithDrawActivity.this.f32766c.getTaxLow()) / 100.0f;
                            if (parseDouble2 * taxRate <= taxLow) {
                                bigDecimal = new BigDecimal(parseDouble2).subtract(new BigDecimal(taxLow)).setScale(2, 1);
                            } else {
                                bigDecimal = new BigDecimal(parseDouble).subtract(new BigDecimal(parseDouble * taxRate)).setScale(2, 1);
                            }
                            WithDrawActivity.this.m39193a(bigDecimal.compareTo(new BigDecimal(0)) > 0);
                            TextView textView = WithDrawActivity.this.f32774k;
                            Resources resources = WithDrawActivity.this.getResources();
                            int i = C8607R.string.txt_withdraw_get;
                            Object[] objArr = new Object[1];
                            objArr[0] = bigDecimal.compareTo(new BigDecimal(0)) > 0 ? bigDecimal.toString() : "0.00";
                            textView.setText(resources.getString(i, objArr));
                            WithDrawActivity withDrawActivity = WithDrawActivity.this;
                            if (indexOf == trim.length() - 1) {
                                z = false;
                            }
                            withDrawActivity.m39193a(z);
                            return;
                        }
                        editable.delete(indexOf + 3, indexOf + 4);
                        return;
                    }
                    WithDrawActivity.this.m39194a(trim.substring(1));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39193a(boolean z) {
        if (!z || this.f32781r == null) {
            this.f32772i.setEnabled(false);
        } else {
            this.f32772i.setEnabled(true);
        }
    }

    public void onEventMainThread(IncomePwdEvent incomePwdEvent) {
        this.f32766c.setPassFreeze(incomePwdEvent.mIsFreeze);
        this.f32766c.setHasPass(true);
        m39206a();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_withdraw_all, C8607R.C8610id.tv_submit, C8607R.C8610id.tv_feature, C8607R.C8610id.cl_type, C8607R.C8610id.tv_rule);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        this.f32784u = C10633an.m36595a().m36558l();
        if (this.f32766c == null || this.f32784u == null) {
            finish();
            return;
        }
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_withdraw_all) {
            m39194a(C10724x.m35995b(this.f32766c.getRealMoney() / 100.0d));
        } else if (id == C8607R.C8610id.tv_submit) {
            C8967c.m41225a(C8987b.C8999d.C9000a.C9009e.C9010a.f29697b);
            if (TextUtils.isEmpty(this.f32784u.getPhone())) {
                startActivity(new Intent(this, BindPhoneActivity.class));
                finish();
            } else if (!this.f32766c.isHasPass()) {
                startActivity(new Intent(this, IncomePwdActivity.class));
            } else if (this.f32766c.getPatFreeze() == 1) {
                C10650ay.m36467a(getResources().getString(C8607R.string.txt_withdraw_freeze_platform));
            } else if (this.f32766c.getPatFreeze() == 0) {
                m39192b();
            } else if (this.f32766c.getPassFreeze() == 1) {
                startActivity(new Intent(this, IncomePwdActivity.class));
            } else {
                m39185d();
            }
        } else if (id == C8607R.C8610id.tv_feature) {
            startActivity(new Intent(this, IncomeHelpActivity.class));
        } else if (id == C8607R.C8610id.cl_type) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("bean", this.f32766c);
            Intent intent = new Intent(this, WithdrawTypeActivity.class);
            intent.putExtras(bundle);
            startActivityForResult(intent, 111);
        } else if (id == C8607R.C8610id.tv_rule) {
            startActivity(new Intent(this, WithdrawRuleActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 111) {
            this.f32781r = (PayBean) intent.getSerializableExtra("data");
            m39188b(this.f32781r != null);
            m39200a(this.f32781r);
            for (int i3 = 0; i3 < this.f32766c.getAccountList().size(); i3++) {
                PayBean payBean = this.f32766c.getAccountList().get(i3);
                payBean.setDefaultAccount(false);
                if (payBean.getAccountId() == this.f32781r.getAccountId()) {
                    payBean.setDefaultAccount(true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39194a(String str) {
        this.f32771h.setText(str);
        EditText editText = this.f32771h;
        editText.setSelection(editText.getText().length());
    }

    /* renamed from: b */
    private void m39192b() {
        showWaitingDialog();
        HashMap hashMap = new HashMap();
        hashMap.put("accountType", Integer.valueOf(this.f32782s));
        C9314l.m40421a(this.mContext, C8915i.f29267cd, new TypeToken<HttpResult<ArrayList<MyIncomeBean>>>() { // from class: com.one.cucumber.ui.main.WithDrawActivity.3
        }.getType(), true, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<MyIncomeBean>>() { // from class: com.one.cucumber.ui.main.WithDrawActivity.2
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<MyIncomeBean>> httpResult) {
                if (httpResult.data != null && httpResult.data.size() != 0) {
                    WithDrawActivity.this.f32766c = httpResult.data.get(0);
                    WithDrawActivity.this.m39206a();
                    WithDrawActivity.this.m39187c();
                    WithDrawActivity.this.hideWaitingDialog();
                }
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
                WithDrawActivity.this.hideWaitingDialog();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<MyIncomeBean>> httpResult) {
                WithDrawActivity.this.hideWaitingDialog();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                WithDrawActivity.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m39187c() {
        this.f32781r = null;
        ArrayList<PayBean> accountList = this.f32766c.getAccountList();
        boolean z = false;
        for (int i = 0; i < accountList.size(); i++) {
            PayBean payBean = accountList.get(i);
            if (payBean.isDefaultAccount()) {
                this.f32781r = payBean;
            }
        }
        if (this.f32781r != null) {
            z = true;
        }
        m39188b(z);
        m39200a(this.f32781r);
    }

    /* renamed from: d */
    private void m39185d() {
        m39183e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m39183e() {
        if (!this.f32780q) {
            this.f32780q = true;
            final Dialog dialog = new Dialog(this.mContext, C8607R.style.ActionSheetDialogStyle);
            View inflate = View.inflate(this.mContext, C8607R.C8611layout.layout_pay_pwd, null);
            ((ImageView) inflate.findViewById(C8607R.C8610id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$WithDrawActivity$vOnNe1S-k4ep6NX243GgSnO8u20
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    dialog.dismiss();
                }
            });
            ((TextView) inflate.findViewById(C8607R.C8610id.tv_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$WithDrawActivity$aQABCqGUhGkoUKrEUTD4S9cXpso
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WithDrawActivity.this.m39201a(view);
                }
            });
            final PasswordEditText passwordEditText = (PasswordEditText) inflate.findViewById(C8607R.C8610id.password_et);
            ((CustomerKeyboard) inflate.findViewById(C8607R.C8610id.custom_key_board)).setOnCustomerKeyboardClickListener(new CustomerKeyboard.AbstractC10913a() { // from class: com.one.cucumber.ui.main.WithDrawActivity.4
                @Override // com.one.cucumber.widget.CustomerKeyboard.AbstractC10913a
                /* renamed from: a */
                public void mo35455a(String str) {
                    passwordEditText.m35226a(str);
                }

                @Override // com.one.cucumber.widget.CustomerKeyboard.AbstractC10913a
                /* renamed from: a */
                public void mo35456a() {
                    passwordEditText.m35231a();
                }
            });
            passwordEditText.setOnPasswordFullListener(new PasswordEditText.AbstractC10960a() { // from class: com.one.cucumber.ui.main.WithDrawActivity.5
                @Override // com.one.cucumber.widget.PasswordEditText.AbstractC10960a
                /* renamed from: a */
                public void mo35222a(String str) {
                    dialog.dismiss();
                    WithDrawActivity.this.m39189b(str);
                }
            });
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$WithDrawActivity$QNXs9rmake-QymH6h-NnzfuGjRo
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    WithDrawActivity.this.m39202a(dialogInterface);
                }
            });
            dialog.setCancelable(false);
            inflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            dialog.setContentView(inflate);
            Window window = dialog.getWindow();
            window.setGravity(80);
            window.getDecorView().setPadding(0, 150, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
            window.setWindowAnimations(C8607R.style.dialogWindowAnim);
            dialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39201a(View view) {
        startActivity(new Intent(this, IncomePwdActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39202a(DialogInterface dialogInterface) {
        this.f32780q = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39189b(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("accountType", this.f32782s);
            jSONObject.put("accountId", this.f32781r.getAccountId());
            jSONObject.put("money", this.f32771h.getText().toString());
            jSONObject.put("password", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40419a(this.mContext, C8915i.f29278co, new TypeToken<HttpResult<ArrayList<WithDrawBean>>>() { // from class: com.one.cucumber.ui.main.WithDrawActivity.7
        }.getType(), false, false, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<WithDrawBean>>() { // from class: com.one.cucumber.ui.main.WithDrawActivity.6
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<WithDrawBean>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<WithDrawBean>> httpResult) {
                WithDrawBean withDrawBean;
                if (httpResult.data != null && (withDrawBean = httpResult.data.get(0)) != null) {
                    AmountBean amountBean = new AmountBean();
                    amountBean.setAnchorBalance(withDrawBean.getAnchorBalance());
                    amountBean.setPopBalance(withDrawBean.getPopBalance());
                    amountBean.setRechargeBalance(withDrawBean.getRechargeBalance());
                    amountBean.setUperBalance(withDrawBean.getUperBalance());
                    amountBean.setTotalBalance(withDrawBean.getTotalBalance());
                    amountBean.setGameBalance(withDrawBean.getGameBalance());
                    EventBus.getDefault().post(new IncomeEvent(amountBean));
                    CashWithdrawalDetailActivity.m39873a(WithDrawActivity.this.mContext, withDrawBean.getId());
                    WithDrawActivity.this.finish();
                }
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                if (responseThrowable.code == -7) {
                    WithDrawActivity.this.m39205a(2, responseThrowable.message);
                } else if (responseThrowable.code == -8) {
                    WithDrawActivity.this.m39205a(1, responseThrowable.message);
                } else {
                    C10650ay.m36467a(responseThrowable.message);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39205a(final int i, String str) {
        String string = getResources().getString(C8607R.string.txt_input_again);
        String string2 = getResources().getString(C8607R.string.txt_modify_pwd);
        if (i == 0) {
            string = getResources().getString(C8607R.string.forget_password);
        } else if (i != 1 && i == 2) {
            string = getResources().getString(C8607R.string.cancel);
        }
        C11042g.m34867a((Activity) this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.main.WithDrawActivity.8
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                WithDrawActivity withDrawActivity = WithDrawActivity.this;
                withDrawActivity.startActivity(new Intent(withDrawActivity.mContext, IncomePwdActivity.class));
            }
        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.main.WithDrawActivity.9
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (i != 2) {
                    WithDrawActivity.this.m39183e();
                    return;
                }
                WithDrawActivity.this.f32766c.setPassFreeze(1);
                WithDrawActivity.this.m39206a();
            }
        }, null, "", str, string2, string, false);
    }

    /* renamed from: b */
    private void m39188b(boolean z) {
        int i = 0;
        this.f32767d.setVisibility(z ? 0 : 4);
        this.f32770g.setVisibility(z ? 0 : 4);
        this.f32769f.setVisibility(z ? 0 : 4);
        TextView textView = this.f32768e;
        if (z) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    /* renamed from: a */
    private void m39200a(PayBean payBean) {
        String str;
        Resources resources;
        int i;
        if (payBean != null) {
            this.f32770g.setText(payBean.getPayType() == 1 ? getString(C8607R.string.txt_alipay) : payBean.getAccountName());
            TextView textView = this.f32769f;
            if (payBean.getPayType() == 1) {
                str = payBean.getAccountNo() + ConstantUtils.PLACEHOLDER_STR_TWO + payBean.getUserName();
            } else {
                str = getString(C8607R.string.txt_bank_tail, new Object[]{payBean.getAccountNo()});
            }
            textView.setText(str);
            ImageView imageView = this.f32767d;
            if (payBean.getPayType() == 1) {
                resources = getResources();
                i = C8607R.C8609drawable.list_ailpay;
            } else {
                resources = getResources();
                i = C8607R.C8609drawable.list_bank;
            }
            imageView.setImageDrawable(resources.getDrawable(i));
        }
    }

    /* renamed from: f */
    private void m39181f() {
        View inflate = LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.dialog_withdraw_rule, (ViewGroup) null);
        final AlertDialog create = new AlertDialog.Builder(this.mContext).setView(inflate).create();
        create.setCancelable(false);
        Window window = create.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            create.show();
            Display defaultDisplay = getWindowManager().getDefaultDisplay();
            WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
            double width = defaultDisplay.getWidth();
            Double.isNaN(width);
            attributes.width = (int) (width * 0.7d);
            create.getWindow().setAttributes(attributes);
            ((ImageView) inflate.findViewById(C8607R.C8610id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$WithDrawActivity$SxsXQt88Tb-EZXQyohIOnFOOJ7U
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    create.dismiss();
                }
            });
        }
    }

    public void onEventMainThread(UpdatePayBeanEvent updatePayBeanEvent) {
        m39192b();
    }
}
