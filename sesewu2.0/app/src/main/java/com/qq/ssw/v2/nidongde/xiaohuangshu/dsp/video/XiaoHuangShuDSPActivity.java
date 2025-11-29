package com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.video;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p075bo.XiaoHuangShuDSPVideoFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: XiaoHuangShuDSPActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.video.XiaoHuangShuDSPActivity */
/* loaded from: classes.dex */
public final class XiaoHuangShuDSPActivity extends SingleFragmentActivity<XiaoHuangShuDSPVideoFragment> {

    /* renamed from: s */
    public static final C0527a f3044s = new C0527a(null);

    /* renamed from: o */
    public int f3045o = -1;

    /* renamed from: p */
    public String f3046p = "";

    /* renamed from: q */
    public int f3047q = -1;

    /* renamed from: r */
    public int f3048r = 1;

    /* compiled from: XiaoHuangShuDSPActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.video.XiaoHuangShuDSPActivity$a */
    /* loaded from: classes.dex */
    public static final class C0527a {
        public C0527a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final Intent m11407a(Activity activity, int i, int i2, String str, int i3, int i4) {
            Intent c = outline.m3635c(activity, "activity", str, "requestParams", activity, XiaoHuangShuDSPActivity.class, "key_activity_param_1", i);
            c.putExtra("key_activity_param_2", i2);
            c.putExtra("key_activity_param_3", str);
            c.putExtra("key_activity_param_4", i3);
            c.putExtra("key_activity_param_5", i4);
            return c;
        }
    }

    public XiaoHuangShuDSPActivity() {
        new LinkedHashMap();
        EnumC4689a aVar = EnumC4689a.XiangYao;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        getIntent().getIntExtra("key_activity_param_1", EnumC4689a.KS_DSP.type);
        this.f3045o = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f3046p = stringExtra;
        this.f3047q = getIntent().getIntExtra("key_activity_param_4", -1);
        this.f3048r = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p075bo.XiaoHuangShuDSPActivity.f6144a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public XiaoHuangShuDSPVideoFragment mo8580z() {
        return XiaoHuangShuDSPVideoFragment.f6157v0.m9647a(this.f3045o, this.f3046p, this.f3047q, this.f3048r);
    }
}
