package com.one.cucumber.p292ui.avstar;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.p292ui.search.SearchActivity;

/* renamed from: com.one.cucumber.ui.avstar.AvClassifyActivity */
/* loaded from: classes4.dex */
public class AvClassifyActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f31180a = "item";

    /* renamed from: b */
    private ImageView f31181b;

    /* renamed from: c */
    private ImageView f31182c;

    /* renamed from: d */
    private TextView f31183d;

    /* renamed from: e */
    private GridItem f31184e;

    /* renamed from: a */
    public static void m40205a(Context context, GridItem gridItem) {
        Intent intent = new Intent();
        intent.setClass(context, AvClassifyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("item", gridItem);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f31184e = (GridItem) getIntent().getExtras().getSerializable("item");
        m40206a();
        this.f31183d.setText(C8607R.string.txt_channel_recommend_star);
        this.f31182c.setVisibility(4);
        AvClassifyFragment avClassifyFragment = new AvClassifyFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("item", this.f31184e);
        avClassifyFragment.setArguments(bundle2);
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.classify_fragment_contrain, avClassifyFragment).commit();
    }

    /* renamed from: a */
    public void m40206a() {
        this.f31181b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.avstar.AvClassifyActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AvClassifyActivity.this.finish();
            }
        });
        this.f31182c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.avstar.AvClassifyActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SearchActivity.m38174a(AvClassifyActivity.this.mContext);
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_classify;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31181b = (ImageView) findViewById(C8607R.C8610id.classify_back);
        this.f31182c = (ImageView) findViewById(C8607R.C8610id.classify_search);
        this.f31183d = (TextView) findViewById(C8607R.C8610id.mian_search_text);
    }
}
