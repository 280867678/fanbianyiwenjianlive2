package com.qq.ssw.v2.nidongde.ningmeng.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p539qj.C4660m;

/* compiled from: NingMengSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.search.NingMengSearchActivity */
/* loaded from: classes.dex */
public final class NingMengSearchActivity extends SingleFragmentActivity<C4660m> {
    public NingMengSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C4660m mo8580z() {
        return new C4660m();
    }
}
