package com.qq.ssw.v2.nidongde.tianmei_fake.dsp;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p042am.C0937i;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: TianMeiFakeDSPActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPActivity */
/* loaded from: classes.dex */
public final class TianMeiFakeDSPActivity extends SingleFragmentActivity<C0937i> {

    /* renamed from: s */
    public static final C0514a f2973s = new C0514a(null);

    /* renamed from: o */
    public int f2974o = -1;

    /* renamed from: p */
    public String f2975p = "";

    /* renamed from: q */
    public int f2976q = -1;

    /* renamed from: r */
    public int f2977r = 1;

    /* compiled from: TianMeiFakeDSPActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPActivity$a */
    /* loaded from: classes.dex */
    public static final class C0514a {
        public C0514a(DefaultConstructorMarker fVar) {
        }
    }

    public TianMeiFakeDSPActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.TianMeiFakeShortVideo;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.XiongMaoDSP.type);
        this.f2974o = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f2975p = stringExtra;
        this.f2976q = getIntent().getIntExtra("key_activity_param_4", -1);
        this.f2977r = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p042am.TianMeiFakeDSPActivity.f5570a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C0937i mo8580z() {
        int i = this.f2974o;
        String str = this.f2975p;
        int i2 = this.f2976q;
        int i3 = this.f2977r;
        C5964j.m2153e(str, "requestParams");
        C0937i iVar = new C0937i();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putInt("key_activity_param_3", i2);
        e.putInt("key_activity_param_4", i3);
        iVar.m936R0(e);
        return iVar;
    }
}
