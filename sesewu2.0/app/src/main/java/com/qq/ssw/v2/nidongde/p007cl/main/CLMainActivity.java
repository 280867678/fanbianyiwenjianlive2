package com.qq.ssw.v2.nidongde.p007cl.main;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p286ie.C2417f;

/* compiled from: CLMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.cl.main.CLMainActivity */
/* loaded from: classes.dex */
public final class CLMainActivity extends SingleFragmentActivity<C2417f> {
    public CLMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2417f mo8580z() {
        return new C2417f();
    }
}
