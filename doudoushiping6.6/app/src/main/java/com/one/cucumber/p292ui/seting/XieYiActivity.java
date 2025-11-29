package com.one.cucumber.p292ui.seting;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.widget.AppThemeWebView;

/* renamed from: com.one.cucumber.ui.seting.XieYiActivity */
/* loaded from: classes4.dex */
public class XieYiActivity extends BackBaseActivity {

    /* renamed from: d */
    private AppThemeWebView f34057d;

    /* renamed from: a */
    public static void m38080a(Context context) {
        context.startActivity(new Intent(context, XieYiActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.protocol;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    @SuppressLint({"SetJavaScriptEnabled"})
    public void initView() {
        this.f34057d.getSettings().setJavaScriptEnabled(true);
        this.f34057d.getSettings().setBlockNetworkImage(false);
        this.f34057d.loadUrl("file:///android_asset/xieyi.html");
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_xie_yi;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34057d = (AppThemeWebView) findViewById(C8607R.C8610id.web_view);
    }
}
