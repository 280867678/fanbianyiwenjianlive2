package com.qq.ssw.v2.nidongde.manmanlu.comics;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.AbstractActivityC1951m;
import tencent.p191fc.BaseFragment;
import tencent.p259hi.ManManLuComicsFragment;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuComicsActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.comics.ManManLuComicsActivity */
/* loaded from: classes.dex */
public final class ManManLuComicsActivity extends AbstractActivityC1951m<BaseFragment> {

    /* renamed from: s */
    public int f2853s = EnumC4689a.ManManLu.type;

    /* renamed from: t */
    public String f2854t = "";

    /* renamed from: u */
    public String f2855u = "";

    /* renamed from: v */
    public String f2856v = "";

    public ManManLuComicsActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2853s = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.ManManLu.type);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2855u = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra2);
        this.f2854t = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("key_activity_param_4");
        C5964j.m2155c(stringExtra3);
        this.f2856v = stringExtra3;
    }

    @Override // tencent.p191fc.AbstractActivityC1951m
    /* renamed from: C */
    public void mo8578C(FrameLayout frameLayout, ImageView imageView, TextView textView) {
        C5964j.m2153e(frameLayout, "navContainerUI");
        C5964j.m2153e(imageView, "navBackUI");
        C5964j.m2153e(textView, "navTitleUI");
        frameLayout.setBackgroundColor(getColor(R.color.hg_bg));
        imageView.setImageTintList(ColorStateList.valueOf(getColor(R.color.ym_indicator_color)));
        textView.setTextColor(getColor(R.color.black));
    }

    @Override // tencent.p191fc.AbstractActivityC1951m
    /* renamed from: D */
    public String mo8577D() {
        return this.f2856v;
    }

    @Override // tencent.p191fc.AbstractActivityC1951m, tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        return ManManLuComicsFragment.m8248p1(this.f2853s, this.f2855u, this.f2854t);
    }
}
