package com.one.cucumber.p292ui.classify;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.p292ui.search.SearchActivity;

/* renamed from: com.one.cucumber.ui.classify.ClassifyActivity */
/* loaded from: classes4.dex */
public class ClassifyActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f31286a = "item";

    /* renamed from: b */
    private ImageView f31287b;

    /* renamed from: c */
    private ImageView f31288c;

    /* renamed from: d */
    private GridItem f31289d;

    /* renamed from: a */
    public static void m40173a(Context context, GridItem gridItem) {
        Intent intent = new Intent();
        intent.setClass(context, ClassifyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("item", gridItem);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f31289d = (GridItem) getIntent().getExtras().getSerializable("item");
        m40174a();
        ClassifyFragment classifyFragment = new ClassifyFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("item", this.f31289d);
        classifyFragment.setArguments(bundle2);
        getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.classify_fragment_contrain, classifyFragment).commit();
    }

    /* renamed from: a */
    public void m40174a() {
        this.f31287b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.classify.ClassifyActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ClassifyActivity.this.finish();
            }
        });
        this.f31288c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.classify.ClassifyActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SearchActivity.m38174a(ClassifyActivity.this.mContext);
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_classify;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31287b = (ImageView) findViewById(C8607R.C8610id.classify_back);
        this.f31288c = (ImageView) findViewById(C8607R.C8610id.classify_search);
    }
}
