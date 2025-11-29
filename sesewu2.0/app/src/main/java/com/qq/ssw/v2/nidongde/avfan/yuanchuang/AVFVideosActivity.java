package com.qq.ssw.v2.nidongde.avfan.yuanchuang;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p719wd.AVFVideosFragment;

/* compiled from: AVFVideosActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.yuanchuang.AVFVideosActivity */
/* loaded from: classes.dex */
public final class AVFVideosActivity extends SingleFragmentActivity<AVFVideosFragment> {

    /* renamed from: o */
    public int f2707o;

    /* renamed from: p */
    public String f2708p = "";

    /* renamed from: q */
    public int f2709q;

    public AVFVideosActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11610C(Context context, int i, String str, int i2) {
        C5964j.m2153e(context, UContent.f3484Q);
        C5964j.m2153e(str, "title");
        Intent intent = new Intent(context, AVFVideosActivity.class);
        intent.putExtra("key_activity_param_1", i);
        intent.putExtra("key_activity_param_2", str);
        intent.putExtra("key_activity_param_3", i2);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2707o = getIntent().getIntExtra("key_activity_param_1", 0);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2708p = stringExtra;
        this.f2709q = getIntent().getIntExtra("key_activity_param_3", 0);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.avf_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public AVFVideosFragment mo8580z() {
        int i = this.f2707o;
        String str = this.f2708p;
        int i2 = this.f2709q;
        C5964j.m2153e(str, "title");
        AVFVideosFragment qVar = new AVFVideosFragment();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putInt("key_activity_param_3", i2);
        qVar.m936R0(e);
        return qVar;
    }
}
