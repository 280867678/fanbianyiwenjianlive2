package com.qq.ssw.v2.nidongde.youshou.main;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p359kp.C2986f;

/* compiled from: YouShouMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.main.YouShouMainActivity */
/* loaded from: classes.dex */
public final class YouShouMainActivity extends SingleFragmentActivity<C2986f> {
    public YouShouMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2986f mo8580z() {
        return new C2986f();
    }
}
