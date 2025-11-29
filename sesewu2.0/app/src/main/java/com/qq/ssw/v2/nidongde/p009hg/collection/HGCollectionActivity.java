package com.qq.ssw.v2.nidongde.p009hg.collection;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p287if.HGCollectionContentFragment;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HGCollectionActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.collection.HGCollectionActivity */
/* loaded from: classes.dex */
public final class HGCollectionActivity extends SingleFragmentActivity<HGCollectionContentFragment> {

    /* renamed from: o */
    public String f2757o = "";

    /* renamed from: p */
    public String f2758p = "";

    /* renamed from: q */
    public String f2759q = "";

    public HGCollectionActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2757o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra2);
        this.f2759q = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra3);
        this.f2758p = stringExtra3;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.mm_default_bg_color));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public HGCollectionContentFragment mo8580z() {
        String str = this.f2757o;
        String str2 = this.f2759q;
        String str3 = this.f2758p;
        C5964j.m2153e(str, "pdId");
        C5964j.m2153e(str2, "navName");
        C5964j.m2153e(str3, "clsId");
        HGCollectionContentFragment hVar = new HGCollectionContentFragment();
        Bundle f = outline.m3629f("key_activity_param_1", str, "key_activity_param_2", str2);
        f.putString("key_activity_param_3", str3);
        hVar.m936R0(f);
        return hVar;
    }
}
