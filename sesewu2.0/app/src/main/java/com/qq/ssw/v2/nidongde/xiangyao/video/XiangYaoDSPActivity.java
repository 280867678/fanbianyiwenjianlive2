package com.qq.ssw.v2.nidongde.xiangyao.video;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p729wn.XiangYaoDSPVideoFragment;

/* compiled from: XiangYaoDSPActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangyao.video.XiangYaoDSPActivity */
/* loaded from: classes.dex */
public final class XiangYaoDSPActivity extends SingleFragmentActivity<XiangYaoDSPVideoFragment> {

    /* renamed from: o */
    public int f3034o = -1;

    /* renamed from: p */
    public String f3035p = "";

    /* renamed from: q */
    public int f3036q = -1;

    /* renamed from: r */
    public int f3037r = 1;

    public XiangYaoDSPActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.XiangYao;
    }

    /* renamed from: C */
    public static final Intent m11409C(Activity activity, int i, int i2, String str, int i3, int i4) {
        Intent c = outline.m3635c(activity, "activity", str, "requestParams", activity, XiangYaoDSPActivity.class, "key_activity_param_1", i);
        c.putExtra("key_activity_param_2", i2);
        c.putExtra("key_activity_param_3", str);
        c.putExtra("key_activity_param_4", i3);
        c.putExtra("key_activity_param_5", i4);
        return c;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.KS_DSP.type);
        this.f3034o = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f3035p = stringExtra;
        this.f3036q = getIntent().getIntExtra("key_activity_param_4", -1);
        this.f3037r = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p729wn.XiangYaoDSPActivity.f23848a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public XiangYaoDSPVideoFragment mo8580z() {
        return XiangYaoDSPVideoFragment.f23861t0.m1757a(this.f3034o, this.f3035p, this.f3036q, this.f3037r);
    }
}
