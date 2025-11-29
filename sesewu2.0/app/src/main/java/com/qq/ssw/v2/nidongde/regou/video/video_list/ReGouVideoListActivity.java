package com.qq.ssw.v2.nidongde.regou.video.video_list;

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
import tencent.p703vs.C5964j;
import tencent.p757xk.ReGouVideoListFragment;

/* compiled from: ReGouVideoListActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.video.video_list.ReGouVideoListActivity */
/* loaded from: classes.dex */
public final class ReGouVideoListActivity extends AbstractActivityC1951m<BaseFragment> {

    /* renamed from: s */
    public String f2936s = "";

    /* renamed from: t */
    public String f2937t = "";

    public ReGouVideoListActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra);
        this.f2936s = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_4");
        C5964j.m2155c(stringExtra2);
        this.f2937t = stringExtra2;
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
        return this.f2937t;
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
        String str = this.f2937t + ',' + this.f2936s;
        C5964j.m2153e(str, "navInfo");
        ReGouVideoListFragment iVar = new ReGouVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        iVar.m936R0(bundle);
        return iVar;
    }
}
