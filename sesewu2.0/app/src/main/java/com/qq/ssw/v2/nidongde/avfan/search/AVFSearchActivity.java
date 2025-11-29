package com.qq.ssw.v2.nidongde.avfan.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p542qm.EnumC4689a;
import tencent.p688vd.C5870o;

/* compiled from: AVFSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.search.AVFSearchActivity */
/* loaded from: classes.dex */
public final class AVFSearchActivity extends SingleFragmentActivity<C5870o> {

    /* renamed from: o */
    public int f2706o = EnumC4689a.AVF.type;

    public AVFSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2706o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.AVF.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.avf_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C5870o mo8580z() {
        int i = this.f2706o;
        C5870o oVar = new C5870o();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        oVar.m936R0(bundle);
        return oVar;
    }
}
