package com.qq.ssw.v2.nidongde.p012ks.dsp.videos;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p319jg.KSDSPVideoListFragment;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KSDSPVideoListActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.dsp.videos.KSDSPVideoListActivity */
/* loaded from: classes.dex */
public final class KSDSPVideoListActivity extends SingleFragmentActivity<KSDSPVideoListFragment> {

    /* renamed from: o */
    public int f2797o = -1;

    /* renamed from: p */
    public String f2798p = "";

    /* renamed from: q */
    public String f2799q = "";

    public KSDSPVideoListActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11561C(Activity activity, int i, String str, String str2) {
        C5964j.m2153e(activity, "activity");
        C5964j.m2153e(str, "param");
        C5964j.m2153e(str2, "navTitle");
        Intent intent = new Intent(activity, KSDSPVideoListActivity.class);
        intent.putExtra("key_activity_param_1", i);
        intent.putExtra("key_activity_param_2", str);
        intent.putExtra("key_activity_param_3", str2);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2797o = getIntent().getIntExtra("key_activity_param_1", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2798p = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra2);
        this.f2799q = stringExtra2;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public KSDSPVideoListFragment mo8580z() {
        int i = this.f2797o;
        String str = this.f2798p;
        String str2 = this.f2799q;
        C5964j.m2153e(str, "param");
        C5964j.m2153e(str2, "navTitle");
        KSDSPVideoListFragment kVar = new KSDSPVideoListFragment();
        Bundle e = outline.m3631e("key_activity_param_1", i, "key_activity_param_2", str);
        e.putString("key_activity_param_3", str2);
        kVar.m936R0(e);
        return kVar;
    }
}
