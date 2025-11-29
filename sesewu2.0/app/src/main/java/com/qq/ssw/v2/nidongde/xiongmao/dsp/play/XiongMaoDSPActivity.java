package com.qq.ssw.v2.nidongde.xiongmao.dsp.play;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p544qo.XiongMaoDSPVideoFragment;
import tencent.p583s1.outline;

/* compiled from: XiongMaoDSPActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPActivity */
/* loaded from: classes.dex */
public final class XiongMaoDSPActivity extends SingleFragmentActivity<XiongMaoDSPVideoFragment> {

    /* renamed from: o */
    public int f3065o = -1;

    /* renamed from: p */
    public String f3066p = "";

    /* renamed from: q */
    public int f3067q = -1;

    /* renamed from: r */
    public int f3068r = 1;

    public XiongMaoDSPActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.XiongMaoDSP;
    }

    /* renamed from: C */
    public static final Intent m11401C(Activity activity, int i, int i2, String str, int i3, int i4) {
        Intent c = outline.m3635c(activity, "activity", str, "requestParams", activity, XiongMaoDSPActivity.class, "key_activity_param_1", i);
        c.putExtra("key_activity_param_2", i2);
        c.putExtra("key_activity_param_3", str);
        c.putExtra("key_activity_param_4", i3);
        c.putExtra("key_activity_param_5", i4);
        return c;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.XiongMaoDSP.type);
        this.f3065o = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f3066p = stringExtra;
        this.f3067q = getIntent().getIntExtra("key_activity_param_4", -1);
        this.f3068r = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p544qo.XiongMaoDSPActivity.f18382a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public XiongMaoDSPVideoFragment mo8580z() {
        return XiongMaoDSPVideoFragment.f18394t0.m4481a(this.f3065o, this.f3066p, this.f3067q, this.f3068r);
    }
}
