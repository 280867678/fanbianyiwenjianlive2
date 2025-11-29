package com.qq.ssw.v2.nidongde.lsj.video;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p475oh.C4146m;
import tencent.p703vs.C5964j;

/* compiled from: LSJVideoMainTabActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.video.LSJVideoMainTabActivity */
/* loaded from: classes.dex */
public final class LSJVideoMainTabActivity extends SingleFragmentActivity<C4146m> {

    /* renamed from: o */
    public int f2834o;

    /* renamed from: p */
    public String f2835p = "";

    public LSJVideoMainTabActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2834o = getIntent().getIntExtra("key_activity_param_1", 0);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra);
        this.f2835p = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C4146m mo8580z() {
        int i = this.f2834o;
        String str = this.f2835p;
        C5964j.m2153e(str, "title");
        C4146m mVar = new C4146m();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_3", str);
        mVar.m936R0(bundle);
        return mVar;
    }
}
