package com.one.cucumber.p292ui.vip;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.request.RequestOptions;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.p280d.C8930b;

/* renamed from: com.one.cucumber.ui.vip.PayImageScanActivity */
/* loaded from: classes4.dex */
public class PayImageScanActivity extends BaseActivity {

    /* renamed from: a */
    private ImageView f35883a;

    /* renamed from: b */
    private LinearLayout f35884b;

    /* renamed from: c */
    private String f35885c;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m44002a((Activity) this);
        C7741b.m44000a(this, -16777216, 0);
        C7741b.m43973e(this);
        this.f35885c = getIntent().getExtras().getString("url");
        if (this.f35885c.startsWith("http") || this.f35885c.startsWith("/storage")) {
            C8930b.m41332c(this.f35883a, this.f35885c, (RequestOptions) null);
        } else {
            C8930b.m41340a(this.f35883a, this.f35885c, C8930b.m41352a(3));
        }
        this.f35884b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.vip.PayImageScanActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PayImageScanActivity.this.finish();
            }
        });
    }

    /* renamed from: a */
    public static void m36819a(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        Intent intent = new Intent();
        intent.setClass(context, PayImageScanActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_pay_image_scan;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35883a = (ImageView) findViewById(C8607R.C8610id.iv_img);
        this.f35884b = (LinearLayout) findViewById(C8607R.C8610id.ll_content);
    }
}
