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

/* renamed from: com.one.cucumber.ui.vip.FeedbackOrderActivity */
/* loaded from: classes4.dex */
public class FeedbackOrderActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f35860a = "feedback_type";

    /* renamed from: b */
    public static final String f35861b = "package_type";

    /* renamed from: c */
    FeedbackOrderFragment f35862c;

    /* renamed from: d */
    private TextView f35863d;

    /* renamed from: e */
    private ImageView f35864e;

    /* renamed from: a */
    public static void m36824a(Context context, int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("package_type", i);
        bundle.putInt("feedback_type", i2);
        Intent intent = new Intent();
        intent.setClass(context, FeedbackOrderActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        Bundle extras = getIntent().getExtras();
        int i = extras.getInt("package_type");
        int i2 = extras.getInt("feedback_type");
        if (i2 == 1) {
            this.f35863d.setText("充值未到账订单");
        } else {
            this.f35863d.setText("选择问题订单");
        }
        this.f35863d.setVisibility(0);
        this.f35864e.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.vip.FeedbackOrderActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FeedbackOrderActivity.this.finish();
            }
        });
        this.f35862c = new FeedbackOrderFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("package_type", i);
        bundle2.putInt("feedback_type", i2);
        this.f35862c.setArguments(bundle2);
        new Handler().post(new Runnable() { // from class: com.one.cucumber.ui.vip.FeedbackOrderActivity.2
            @Override // java.lang.Runnable
            public void run() {
                FeedbackOrderActivity.this.getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fragment_payment_order_list, FeedbackOrderActivity.this.f35862c).commit();
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_vip_choose_order;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35863d = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f35864e = (ImageView) findViewById(C8607R.C8610id.iv_back);
    }
}
