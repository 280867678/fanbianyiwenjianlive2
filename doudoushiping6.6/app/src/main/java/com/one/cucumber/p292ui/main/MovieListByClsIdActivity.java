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

/* renamed from: com.one.cucumber.ui.main.MovieListByClsIdActivity */
/* loaded from: classes4.dex */
public class MovieListByClsIdActivity extends BaseActivity {

    /* renamed from: a */
    private static final String f32558a = "cls_id";

    /* renamed from: b */
    private static final String f32559b = "cls_name";

    /* renamed from: c */
    private ImageView f32560c;

    /* renamed from: d */
    private TextView f32561d;

    /* renamed from: e */
    private int f32562e;

    /* renamed from: f */
    private String f32563f;

    /* renamed from: a */
    public static void m39382a(Context context, int i, String str) {
        if (context != null) {
            Intent intent = new Intent();
            intent.putExtra(f32558a, i);
            intent.putExtra(f32559b, str);
            intent.setClass(context, MovieListByClsIdActivity.class);
            context.startActivity(intent);
        }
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
            this.f32562e = intent.getIntExtra(f32558a, 0);
            this.f32563f = intent.getStringExtra(f32559b);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_movie_list_by_cls_id;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        LinearLayout linearLayout = (LinearLayout) findViewById(C8607R.C8610id.layout_nav);
        this.f32560c = (ImageView) linearLayout.findViewById(C8607R.C8610id.iv_back);
        this.f32561d = (TextView) linearLayout.findViewById(C8607R.C8610id.tv_title);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        this.f32561d.setText(this.f32563f);
        this.f32561d.setVisibility(0);
        this.f32560c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.main.MovieListByClsIdActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MovieListByClsIdActivity.this.finish();
            }
        });
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.fl_content, MovieListByClsIdFragment.m39379a(this.f32562e, this.f32563f)).commit();
    }
}
