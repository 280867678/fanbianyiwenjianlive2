package com.qq.ssw.v2.nidongde.xiongmao.dsp.video_list;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p606so.XiongMaoVideoListFragment;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoDSPVideoListActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.dsp.video_list.XiongMaoDSPVideoListActivity */
/* loaded from: classes.dex */
public final class XiongMaoDSPVideoListActivity extends SingleFragmentActivity<XiongMaoVideoListFragment> {

    /* renamed from: o */
    public int f3069o = -1;

    /* renamed from: p */
    public String f3070p = "";

    /* renamed from: q */
    public String f3071q = "";

    public XiongMaoDSPVideoListActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11400C(Activity activity, int i, String str, String str2) {
        C5964j.m2153e(activity, "activity");
        C5964j.m2153e(str, "param");
        C5964j.m2153e(str2, "navTitle");
        Intent intent = new Intent(activity, XiongMaoDSPVideoListActivity.class);
        intent.putExtra("key_activity_param_1", i);
        intent.putExtra("key_activity_param_2", str);
        intent.putExtra("key_activity_param_3", str2);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3069o = getIntent().getIntExtra("key_activity_param_1", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f3070p = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra2);
        this.f3071q = stringExtra2;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public XiongMaoVideoListFragment mo8580z() {
        return XiongMaoVideoListFragment.m3450q1(this.f3069o, this.f3070p, this.f3071q);
    }
}
