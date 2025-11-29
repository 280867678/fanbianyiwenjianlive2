package com.qq.ssw.v2.nidongde.xiangyao.video_list;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p703vs.C5964j;
import tencent.p760xn.XiangYaoDSPVideoListFragment;

/* compiled from: XiangYaoDSPVideoListActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangyao.video_list.XiangYaoDSPVideoListActivity */
/* loaded from: classes.dex */
public final class XiangYaoDSPVideoListActivity extends SingleFragmentActivity<XiangYaoDSPVideoListFragment> {

    /* renamed from: o */
    public int f3038o = -1;

    /* renamed from: p */
    public String f3039p = "";

    /* renamed from: q */
    public String f3040q = "";

    public XiangYaoDSPVideoListActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11408C(Activity activity, int i, String str, String str2) {
        C5964j.m2153e(activity, "activity");
        C5964j.m2153e(str, "param");
        C5964j.m2153e(str2, "navTitle");
        Intent intent = new Intent(activity, XiangYaoDSPVideoListActivity.class);
        intent.putExtra("key_activity_param_1", i);
        intent.putExtra("key_activity_param_2", str);
        intent.putExtra("key_activity_param_3", str2);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3038o = getIntent().getIntExtra("key_activity_param_1", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f3039p = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra2);
        this.f3040q = stringExtra2;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public XiangYaoDSPVideoListFragment mo8580z() {
        return XiangYaoDSPVideoListFragment.m1221q1(this.f3038o, this.f3039p, this.f3040q);
    }
}
