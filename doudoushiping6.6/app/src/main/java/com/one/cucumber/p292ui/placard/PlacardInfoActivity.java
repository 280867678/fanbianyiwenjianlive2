package com.one.cucumber.p292ui.placard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.widget.AppThemeWebView;
import com.umeng.socialize.net.dplus.C16398a;

/* renamed from: com.one.cucumber.ui.placard.PlacardInfoActivity */
/* loaded from: classes4.dex */
public class PlacardInfoActivity extends BackBaseActivity {

    /* renamed from: d */
    private static final String f33868d = "web_url";

    /* renamed from: e */
    private static final String f33869e = "web_title";

    /* renamed from: f */
    private AppThemeWebView f33870f;

    /* renamed from: g */
    private TextView f33871g;

    /* renamed from: h */
    private String f33872h;

    /* renamed from: i */
    private String f33873i;

    /* renamed from: a */
    public static void m38216a(Context context, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f33868d, str);
        bundle.putString(f33869e, str2);
        Intent intent = new Intent();
        intent.setClass(context, PlacardInfoActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m38214c();
        initView();
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.announcement;
    }

    /* renamed from: c */
    private void m38214c() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f33872h = intent.getStringExtra(f33868d);
            this.f33873i = intent.getStringExtra(f33869e);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    @SuppressLint({"SetJavaScriptEnabled"})
    public void initView() {
        this.f33871g.setText(this.f33873i);
        this.f33870f.getSettings().setJavaScriptEnabled(true);
        this.f33870f.getSettings().setBlockNetworkImage(false);
        this.f33870f.setWebViewClient(new WebViewClient() { // from class: com.one.cucumber.ui.placard.PlacardInfoActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (str.contains("potato-intent")) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(C10633an.m36595a().m36558l().getPotato_url()));
                        intent.addFlags(C16398a.f51297ad);
                        PlacardInfoActivity.this.startActivity(intent);
                        return true;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return true;
                    }
                } else {
                    PlacardInfoActivity.this.f33870f.loadUrl(str);
                    return true;
                }
            }
        });
        this.f33870f.m35621a(this.f33872h);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_placard_info;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33870f = (AppThemeWebView) findViewById(C8607R.C8610id.placard_info_web);
        this.f33871g = (TextView) findViewById(C8607R.C8610id.placecard_info_title);
    }
}
