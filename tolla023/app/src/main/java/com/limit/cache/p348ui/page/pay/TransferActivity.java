package com.limit.cache.p348ui.page.pay;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.R$id;
import com.limit.cache.bean.ObPayment;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5669l;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1490t;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p429c0.C7464p;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.pay.TransferActivity */
/* loaded from: classes.dex */
public final class TransferActivity extends BaseActivity {

    /* renamed from: u */
    private double f24879u;

    /* renamed from: com.limit.cache.ui.page.pay.TransferActivity$a */
    /* loaded from: classes.dex */
    public static final class C6313a extends AbstractC5583c<PayAmountEntity> {
        C6313a() {
            super(TransferActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PayAmountEntity payAmountEntity) {
            TransferActivity.this.m5876a1(payAmountEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.pay.TransferActivity$b */
    /* loaded from: classes.dex */
    public static final class C6314b implements TextWatcher {
        C6314b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextView textView;
            C7603l.m1980e(editable, C6817am.f26892aB);
            int i = 0;
            if (editable.length() == 0) {
                textView = (TextView) TransferActivity.this.findViewById(R$id.tv_et_activity_transfer_hint);
            } else {
                textView = (TextView) TransferActivity.this.findViewById(R$id.tv_et_activity_transfer_hint);
                i = 4;
            }
            textView.setVisibility(i);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }
    }

    /* renamed from: com.limit.cache.ui.page.pay.TransferActivity$c */
    /* loaded from: classes.dex */
    public static final class C6315c extends AbstractC5583c<ObPayment> {
        C6315c() {
            super(TransferActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ObPayment obPayment) {
            Intent intent = new Intent(TransferActivity.this, PayWaitActivity.class);
            intent.putExtra("order_id", obPayment == null ? null : obPayment.getOrder_id());
            TransferActivity.this.startActivityForResult(intent, 1);
        }
    }

    /* renamed from: R0 */
    private final void m5885R0() {
        C5594i.m7839b().m7861w().m2583k(C1493w.m21634f(this)).mo2505d(new C6313a());
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: S0 */
    private final void m5884S0() {
        this.f24879u = getIntent().getDoubleExtra("money", 0.0d);
        findViewById(R.id.tv_activity_transfer_btn).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.pay.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TransferActivity.m5883T0(TransferActivity.this, view);
            }
        });
        findViewById(R.id.tv_activity_transfer_btn_all).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.pay.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TransferActivity.m5882U0(TransferActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_activity_transfer_money)).setText(C1490t.m21646c(Double.valueOf(this.f24879u)));
        m5877Z0();
        TextView m15554J0 = m15554J0();
        m15554J0.setText("交易记录");
        m15554J0.setVisibility(0);
        m15554J0.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.pay.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TransferActivity.m5881V0(TransferActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public static final void m5883T0(TransferActivity transferActivity, View view) {
        C7603l.m1980e(transferActivity, "this$0");
        transferActivity.m5875b1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public static final void m5882U0(TransferActivity transferActivity, View view) {
        String m2261w;
        C7603l.m1980e(transferActivity, "this$0");
        m2261w = C7464p.m2261w(C1490t.m21646c(Double.valueOf(transferActivity.f24879u)), ",", "", false, 4, null);
        if (m2261w.length() < 11) {
            int i = R$id.et_activity_transfer;
            EditText editText = (EditText) transferActivity.findViewById(i);
            C7603l.m1982c(editText);
            editText.setText(m2261w);
            EditText editText2 = (EditText) transferActivity.findViewById(i);
            C7603l.m1982c(editText2);
            editText2.setSelection(m2261w.length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static final void m5881V0(TransferActivity transferActivity, View view) {
        C7603l.m1980e(transferActivity, "this$0");
        C5477j.m8327P(transferActivity);
    }

    /* renamed from: Z0 */
    private final void m5877Z0() {
        InputFilter[] inputFilterArr = {new C5669l()};
        int i = R$id.et_activity_transfer;
        ((EditText) findViewById(i)).setFilters(inputFilterArr);
        ((EditText) findViewById(i)).addTextChangedListener(new C6314b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a1 */
    public final void m5876a1(PayAmountEntity payAmountEntity) {
        if (payAmountEntity != null) {
            try {
                if (payAmountEntity.getObpay() == null) {
                    return;
                }
                ((TextView) findViewById(R$id.tv_activity_transfer_1)).setText("从91萝莉钱包转账至欧宝钱包，每日仅支持转账" + ((Object) payAmountEntity.getObpay().getAll_num()) + "次，每次最多" + C1490t.m21646c(Double.valueOf(payAmountEntity.getObpay().getAll_amount())) + "元。");
                StringBuilder sb = new StringBuilder();
                sb.append("今日剩余转账次数：");
                sb.append(payAmountEntity.getObpay().getNum());
                sb.append((char) 27425);
                ((TextView) findViewById(R$id.tv_activity_transfer_2)).setText(sb.toString());
                ((TextView) findViewById(R$id.tv_activity_transfer_3)).setText("今日剩余转账额度：" + C1490t.m21646c(Double.valueOf(payAmountEntity.getObpay().getAmount())) + (char) 20803);
                this.f24879u = payAmountEntity.getAmount();
                ((TextView) findViewById(R$id.tv_activity_transfer_money)).setText(C1490t.m21646c(Double.valueOf(this.f24879u)));
            } catch (Exception e) {
                C1474g.f6864a.m21703b("Exception", e.toString());
            }
        }
    }

    /* renamed from: b1 */
    private final void m5875b1() {
        double d;
        String str;
        EditText editText = (EditText) findViewById(R$id.et_activity_transfer);
        C7603l.m1982c(editText);
        String obj = editText.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            C1467b0.m21713e(this, "转账金额不能为空");
            return;
        }
        try {
            d = Double.parseDouble(obj);
        } catch (Exception e) {
            C1474g.f6864a.m21703b("TransferActivity", e.toString());
            d = 0.0d;
        }
        double d2 = this.f24879u;
        if (d > d2) {
            str = C7603l.m1974k("转账金额不能大于", C1490t.m21646c(Double.valueOf(d2)));
        } else {
            if (!(d == 0.0d)) {
                C5594i.m7839b().m7961G0(obj).m2583k(C1493w.m21634f(this)).mo2505d(new C6315c());
                return;
            }
            str = "转账金额不能为0";
        }
        C1467b0.m21713e(this, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            setResult(-1);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_transfer);
        m15552L0(findViewById(R.id.toolbar));
        m15548P0("转账");
        m5884S0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m5885R0();
    }
}
