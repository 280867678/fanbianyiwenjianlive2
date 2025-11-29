package com.qq.ssw.v2.nidongde.kuai_gou.zhibo.actor;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p784yg.KuaiGouZhiBoVideoFragment;

/* compiled from: KuaiGouZhiBoActorActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.zhibo.actor.KuaiGouZhiBoActorActivity */
/* loaded from: classes.dex */
public final class KuaiGouZhiBoActorActivity extends SingleFragmentActivity<KuaiGouZhiBoVideoFragment> {

    /* renamed from: o */
    public String f2817o = "";

    public KuaiGouZhiBoActorActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2817o = stringExtra;
        C5964j.m2155c(getIntent().getStringExtra("key_activity_param_2"));
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p784yg.KuaiGouZhiBoActorActivity.f26506a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public KuaiGouZhiBoVideoFragment mo8580z() {
        KuaiGouZhiBoVideoFragment.C7008a aVar = KuaiGouZhiBoVideoFragment.f26518s0;
        String str = this.f2817o;
        C5964j.m2153e(str, "requestParams");
        KuaiGouZhiBoVideoFragment hVar = new KuaiGouZhiBoVideoFragment();
        Bundle e = outline.m3631e("key_activity_param_1", -1, "key_activity_param_2", str);
        e.putInt("key_activity_param_3", -1);
        e.putInt("key_activity_param_4", -1);
        hVar.m936R0(e);
        return hVar;
    }
}
