package com.one.cucumber.p292ui.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.app.FragmentTransaction;
import android.view.View;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.entity.TagBean;

/* renamed from: com.one.cucumber.ui.video.ShortVideoTagSearchActivity */
/* loaded from: classes4.dex */
public class ShortVideoTagSearchActivity extends BaseActivity {

    /* renamed from: a */
    private static final String f35222a = "tag_bean";

    /* renamed from: b */
    private TagBean f35223b;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m37311a(Context context, TagBean tagBean) {
        if (tagBean != null) {
            Intent intent = new Intent(context, ShortVideoTagSearchActivity.class);
            intent.putExtra(f35222a, tagBean);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43974d(this, (View) null);
        C7741b.m43971f(this);
        setBlackNavigationBarColor();
        ShortVideoTagSearchFragment a = ShortVideoTagSearchFragment.m37309a(this.f35223b);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.replace(C8607R.C8610id.content, a);
        beginTransaction.commit();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_short_video_tag_search;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initExtras() {
        super.initExtras();
        Intent intent = getIntent();
        if (intent != null) {
            this.f35223b = (TagBean) intent.getParcelableExtra(f35222a);
        }
    }
}
