package com.one.cucumber.p292ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;

/* renamed from: com.one.cucumber.ui.vip.VipChooseOrderActivity */
/* loaded from: classes4.dex */
public class VipChooseOrderActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f35913a = "agentPayment";

    /* renamed from: b */
    public static final String f35914b = "feedback_type";

    /* renamed from: c */
    VipChooseOrderFragment f35915c;

    /* renamed from: d */
    private TextView f35916d;

    /* renamed from: e */
    private ImageView f35917e;

    /* renamed from: a */
    public static void m36809a(Context context, boolean z, int i) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f35913a, z);
        bundle.putInt("feedback_type", i);
        Intent intent = new Intent();
        intent.setClass(context, VipChooseOrderActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        Bundle extras = getIntent().getExtras();
        boolean z = extras.getBoolean(f35913a);
        int i = extras.getInt("feedback_type");
        if (z) {
            this.f35916d.setText("选择问题订单");
        } else {
            this.f35916d.setText("其他订单");
        }
        this.f35916d.setVisibility(0);
        this.f35917e.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.vip.VipChooseOrderActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VipChooseOrderActivity.this.finish();
            }
        });
        this.f35915c = new VipChooseOrderFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(f35913a, z);
        bundle2.putInt("feedback_type", i);
        this.f35915c.setArguments(bundle2);
        new Handler().post(new Runnable() { // from class: com.one.cucumber.ui.vip.VipChooseOrderActivity.2
            @Override // java.lang.Runnable
            public void run() {
                VipChooseOrderActivity.this.getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fragment_payment_order_list, VipChooseOrderActivity.this.f35915c).commit();
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_vip_choose_order;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35916d = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f35917e = (ImageView) findViewById(C8607R.C8610id.iv_back);
    }
}
