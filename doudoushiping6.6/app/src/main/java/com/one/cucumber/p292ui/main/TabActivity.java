package com.one.cucumber.p292ui.main;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;

/* renamed from: com.one.cucumber.ui.main.TabActivity */
/* loaded from: classes4.dex */
public class TabActivity extends BaseActivity {

    /* renamed from: a */
    private static final String f32708a = "id";

    /* renamed from: b */
    private static final String f32709b = "name";

    /* renamed from: c */
    private ImageView f32710c;

    /* renamed from: d */
    private TextView f32711d;

    /* renamed from: e */
    private int f32712e;

    /* renamed from: f */
    private String f32713f;

    /* renamed from: a */
    public static void m39238a(Context context, int i, String str) {
        Intent intent = new Intent();
        intent.putExtra("id", i);
        intent.putExtra("name", str);
        intent.setClass(context, TabActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initExtras() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f32712e = intent.getIntExtra("id", 0);
            this.f32713f = intent.getStringExtra("name");
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_tab;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        LinearLayout linearLayout = (LinearLayout) findViewById(C8607R.C8610id.layout_nav);
        this.f32710c = (ImageView) linearLayout.findViewById(C8607R.C8610id.iv_back);
        this.f32711d = (TextView) linearLayout.findViewById(C8607R.C8610id.tv_title);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        this.f32711d.setText(this.f32713f);
        this.f32711d.setVisibility(0);
        this.f32710c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.TabActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TabActivity.this.finish();
            }
        });
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fl_content, TabFragment.m39234a(this.f32712e, this.f32713f, false)).commit();
    }
}
