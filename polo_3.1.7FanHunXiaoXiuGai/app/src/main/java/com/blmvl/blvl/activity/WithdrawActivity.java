package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p001v4.app.NotificationCompat;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.PromoteIncomeInfoBean;
import com.blmvl.blvl.bean.VideoIncomeInfoBean;
import com.blmvl.blvl.bean.WithdrawAccountBean;
import com.blmvl.blvl.event.DelWithdrawAccountEvent;
import com.blmvl.blvl.event.SelectWithdrawAccountEvent;
import com.comod.baselib.view.CustomTextView;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class WithdrawActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b */
    public TextView f986b;

    /* renamed from: c */
    public FrameLayout f987c;

    /* renamed from: d */
    public int f988d = -1;

    /* renamed from: e */
    public LinearLayout f989e;

    /* renamed from: f */
    public CustomTextView f990f;

    /* renamed from: g */
    public LinearLayout f991g;

    /* renamed from: h */
    public EditText f992h;

    /* renamed from: i */
    public TextView f993i;

    /* renamed from: j */
    public TextView f994j;

    /* renamed from: k */
    public int f995k;

    /* renamed from: l */
    public String f996l;

    /* renamed from: m */
    public CustomTextView f997m;

    /* renamed from: n */
    public double f998n;

    /* renamed from: o */
    public double f999o;

    /* renamed from: p */
    public int f1000p;

    /* renamed from: q */
    public Dialog f1001q;

    /* renamed from: r */
    public TextView f1002r;

    /* renamed from: s */
    public TextView f1003s;

    /* renamed from: t */
    public WithdrawAccountBean f1004t;

    /* renamed from: com.blmvl.blvl.activity.WithdrawActivity$a */
    /* loaded from: classes.dex */
    public class C0710a extends HttpCallback {
        public C0710a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            try {
                WithdrawActivity.this.f986b.setEnabled(true);
                DialogUtil.m9459a(WithdrawActivity.this.f1001q);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            try {
                WithdrawActivity.this.f986b.setEnabled(true);
                DialogUtil.m9459a(WithdrawActivity.this.f1001q);
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.m9102c(WithdrawActivity.this, str);
                } else {
                    ToastUtil.m9102c(WithdrawActivity.this, CustomWordUtil.m9463a((int) R.string.str_withdraw_fail));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            try {
                WithdrawActivity.this.f986b.setEnabled(true);
                DialogUtil.m9459a(WithdrawActivity.this.f1001q);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                DialogUtil.m9459a(WithdrawActivity.this.f1001q);
                if (!TextUtils.isEmpty(str)) {
                    String string = JSON.parseObject(str).getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        ToastUtil.m9102c(WithdrawActivity.this, string);
                    }
                }
                WithdrawApplySuccessActivity.m20618a(WithdrawActivity.this);
                WithdrawActivity.this.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: G */
    public final void m20627G() {
        try {
            this.f986b = (TextView) findViewById(R.id.btn_confirm_withdraw);
            this.f986b.setOnClickListener(this);
            this.f987c = (FrameLayout) findViewById(R.id.layout_select_withdraw_account);
            this.f987c.setOnClickListener(this);
            this.f989e = (LinearLayout) findViewById(R.id.layout_select_withdraw_account_default);
            this.f991g = (LinearLayout) findViewById(R.id.layout_account);
            this.f990f = (CustomTextView) findViewById(R.id.account);
            m20625Q();
            this.f992h = (EditText) findViewById(R.id.et_withdraw_amount);
            this.f993i = (TextView) findViewById(R.id.tv_withdraw_amount);
            this.f994j = (TextView) findViewById(R.id.tv_withdraw_rules);
            this.f997m = (CustomTextView) findViewById(R.id.tv_can_withdraw);
            if (this.f995k == 1) {
                VideoIncomeInfoBean videoIncomeInfoBean = (VideoIncomeInfoBean) JSON.parseObject(this.f996l, VideoIncomeInfoBean.class);
                this.f994j.setText(videoIncomeInfoBean.getRule());
                this.f997m.setText(videoIncomeInfoBean.getCan_withdraw());
                this.f998n = Double.parseDouble(videoIncomeInfoBean.getCan_withdraw());
                this.f999o = Double.parseDouble(videoIncomeInfoBean.getRate());
                this.f1000p = 3;
            } else {
                PromoteIncomeInfoBean promoteIncomeInfoBean = (PromoteIncomeInfoBean) JSON.parseObject(this.f996l, PromoteIncomeInfoBean.class);
                this.f994j.setText(promoteIncomeInfoBean.getRule());
                this.f997m.setText(promoteIncomeInfoBean.getCan_withdraw());
                this.f998n = Double.parseDouble(promoteIncomeInfoBean.getCan_withdraw());
                this.f999o = Double.parseDouble(promoteIncomeInfoBean.getRate());
                this.f1000p = 2;
            }
            this.f993i.setText(String.format("提現比例%s%% (含通道手續費)", String.valueOf(this.f999o * 100.0d)));
            this.f992h.addTextChangedListener(this);
            this.f1002r = (TextView) findViewById(R.id.tv_hint);
            this.f1002r.requestFocus();
            this.f1003s = (TextView) findViewById(R.id.tv_balance_hint);
            this.f1003s.setText("菠蘿幣餘額(1菠蘿幣=1元)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m20626N() {
        this.f989e.setVisibility(8);
        this.f991g.setVisibility(0);
    }

    /* renamed from: Q */
    public final void m20625Q() {
        this.f989e.setVisibility(0);
        this.f991g.setVisibility(8);
    }

    /* renamed from: R */
    public final void m20624R() {
        WithdrawAccountBean withdrawAccountBean;
        String trim = this.f992h.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m9102c(this, "請輸入需要提現的菠蘿幣");
        } else if (this.f988d == -1 || (withdrawAccountBean = this.f1004t) == null || TextUtils.isEmpty(withdrawAccountBean.getAccount()) || TextUtils.isEmpty(this.f1004t.getName())) {
            ToastUtil.m9102c(this, getString(R.string.str_select_withdraw_account));
        } else {
            DialogUtil.m9457a(this, this.f1001q);
            this.f986b.setEnabled(false);
            HttpUtil.m9784a(this.f1000p, 1, this.f1004t.getAccount(), this.f1004t.getName(), trim, new C0710a());
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.layout_select_withdraw_account) {
            WithdrawAccountActivity.m20634a(this, this.f988d);
        } else if (view.getId() == R.id.btn_confirm_withdraw) {
            m20624R();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onDelWithdrawAccountEvent(DelWithdrawAccountEvent delWithdrawAccountEvent) {
        if (delWithdrawAccountEvent != null) {
            try {
                if (delWithdrawAccountEvent.getBean() != null && this.f988d == delWithdrawAccountEvent.getBean().getId()) {
                    this.f988d = -1;
                    m20625Q();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSelectWithdrawAccountEvent(SelectWithdrawAccountEvent selectWithdrawAccountEvent) {
        if (selectWithdrawAccountEvent != null) {
            try {
                if (selectWithdrawAccountEvent.getBean() != null) {
                    this.f988d = selectWithdrawAccountEvent.getBean().getId();
                    if (this.f988d != -1) {
                        this.f1004t = selectWithdrawAccountEvent.getBean();
                        m20626N();
                        this.f990f.setText(selectWithdrawAccountEvent.getBean().getAccount());
                    } else {
                        m20625Q();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        m20625Q();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        try {
            String charSequence2 = charSequence.toString();
            if (charSequence2.length() > 0) {
                double parseDouble = Double.parseDouble(charSequence2);
                if (parseDouble > this.f998n) {
                    parseDouble = this.f998n;
                    String valueOf = String.valueOf(parseDouble);
                    this.f992h.setText(valueOf);
                    this.f992h.setSelection(valueOf.length());
                } else if (parseDouble == 0.0d && charSequence2.length() > 1) {
                    this.f992h.setText("0");
                    this.f992h.setSelection(1);
                }
                String format = String.format("提現比例%s%% (含通道手續費)，實際到賬金額¥%s元", String.valueOf(this.f999o * 100.0d), String.valueOf(parseDouble * this.f999o));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) format);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-3041452), format.indexOf("，") + 1, format.length(), 33);
                this.f993i.setText(spannableStringBuilder);
                return;
            }
            this.f993i.setText(String.format("提現比例%s%% (含通道手續費)", String.valueOf(this.f999o * 100.0d)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        WithdrawRecordActivity.m20615a(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_withdraw;
    }

    /* renamed from: a */
    public static void m20623a(Context context, int i, String str) {
        Intent intent = new Intent(context, WithdrawActivity.class);
        intent.putExtra("key_income_obj", str);
        intent.putExtra("key_income_type", i);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_withdraw));
        m21292c(getString(R.string.str_withdraw_record));
        EventBus.m309d().m310c(this);
        this.f996l = getIntent().getStringExtra("key_income_obj");
        this.f995k = getIntent().getIntExtra("key_income_type", 0);
        if (this.f995k == 0 || TextUtils.isEmpty(this.f996l)) {
            finish();
            return;
        }
        m20627G();
        this.f1001q = DialogUtil.m9456a(this, getString(R.string.str_withdraw_ing));
        LogUtil.m9410a("BL_WITHDRAW_PAGE");
    }
}
