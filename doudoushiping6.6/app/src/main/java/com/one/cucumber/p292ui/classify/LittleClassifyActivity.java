package com.one.cucumber.p292ui.classify;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.p292ui.search.SearchActivity;

/* renamed from: com.one.cucumber.ui.classify.LittleClassifyActivity */
/* loaded from: classes4.dex */
public class LittleClassifyActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f31343a = "item";

    /* renamed from: b */
    public static final String f31344b = "type";

    /* renamed from: c */
    public static final int f31345c = 1;

    /* renamed from: d */
    public static final int f31346d = 2;

    /* renamed from: e */
    private ImageView f31347e;

    /* renamed from: f */
    private ImageView f31348f;

    /* renamed from: g */
    private TextView f31349g;

    /* renamed from: h */
    private String f31350h;

    /* renamed from: i */
    private int f31351i;

    /* renamed from: a */
    public static void m40153a(Context context, String str, int i) {
        Intent intent = new Intent();
        intent.setClass(context, LittleClassifyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("item", str);
        bundle.putInt("type", i);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        this.f31350h = extras.getString("item");
        this.f31351i = extras.getInt("type");
        m40154a();
        if (this.f31351i == 2) {
            this.f31349g.setText(this.f31350h);
        }
        LittleClassifyFragment littleClassifyFragment = new LittleClassifyFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("item", this.f31350h);
        littleClassifyFragment.setArguments(bundle2);
        littleClassifyFragment.m40150a(this.f31351i);
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.classify_fragment_contrain, littleClassifyFragment).commit();
    }

    /* renamed from: a */
    public void m40154a() {
        this.f31347e.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.classify.LittleClassifyActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LittleClassifyActivity.this.finish();
            }
        });
        this.f31348f.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.classify.LittleClassifyActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SearchActivity.m38174a(LittleClassifyActivity.this.mContext);
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_little_classify;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31347e = (ImageView) findViewById(C8607R.C8610id.classify_back);
        this.f31348f = (ImageView) findViewById(C8607R.C8610id.classify_search);
        this.f31349g = (TextView) findViewById(C8607R.C8610id.mian_search_text);
    }
}
