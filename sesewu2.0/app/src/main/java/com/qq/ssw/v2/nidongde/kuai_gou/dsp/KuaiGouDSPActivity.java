package com.qq.ssw.v2.nidongde.kuai_gou.dsp;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p567rg.C5163i;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: KuaiGouDSPActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.dsp.KuaiGouDSPActivity */
/* loaded from: classes.dex */
public final class KuaiGouDSPActivity extends SingleFragmentActivity<C5163i> {

    /* renamed from: s */
    public static final C0493a f2804s = new C0493a(null);

    /* renamed from: o */
    public int f2805o = -1;

    /* renamed from: p */
    public String f2806p = "";

    /* renamed from: q */
    public int f2807q = -1;

    /* renamed from: r */
    public int f2808r = 1;

    /* compiled from: KuaiGouDSPActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.dsp.KuaiGouDSPActivity$a */
    /* loaded from: classes.dex */
    public static final class C0493a {
        public C0493a(DefaultConstructorMarker fVar) {
        }
    }

    public KuaiGouDSPActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.KuaiGOu_DSP91;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.XiongMaoDSP.type);
        this.f2805o = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f2806p = stringExtra;
        this.f2807q = getIntent().getIntExtra("key_activity_param_4", -1);
        this.f2808r = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p567rg.KuaiGouDSPActivity.f19895a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C5163i mo8580z() {
        int i = this.f2805o;
        String str = this.f2806p;
        int i2 = this.f2807q;
        int i3 = this.f2808r;
        C5964j.m2153e(str, "requestParams");
        C5163i iVar = new C5163i();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putInt("key_activity_param_3", i2);
        e.putInt("key_activity_param_4", i3);
        iVar.m936R0(e);
        return iVar;
    }
}
