package com.one.cucumber.p292ui.search;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BackBaseActivity;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.search.LabelSearchActivity */
/* loaded from: classes4.dex */
public class LabelSearchActivity extends BackBaseActivity {

    /* renamed from: d */
    public static final String f33886d = "tabName";

    /* renamed from: e */
    public static final String f33887e = "id";

    /* renamed from: f */
    private TextView f33888f;

    /* renamed from: g */
    private LabelSearchResultFragment f33889g;

    /* renamed from: h */
    private String f33890h;

    /* renamed from: i */
    private int f33891i;

    /* renamed from: a */
    public static void m38206a(Context context, int i, String str) {
        Intent intent = new Intent(context, LabelSearchActivity.class);
        intent.putExtra("id", i);
        intent.putExtra(f33886d, str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        Intent intent = getIntent();
        this.f33891i = intent.getIntExtra("id", 1);
        this.f33890h = intent.getStringExtra(f33886d);
        if (!TextUtils.isEmpty(this.f33890h)) {
            this.f33888f.setText(this.f33890h);
            this.f33888f.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.f33891i));
        this.f33889g = LabelSearchResultFragment.m38187a(arrayList);
        getSupportFragmentManager().beginTransaction().add(C8607R.C8610id.fragment_container, this.f33889g).commit();
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.label_choose;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_label_search;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33888f = (TextView) findViewById(C8607R.C8610id.tv_title);
    }
}
