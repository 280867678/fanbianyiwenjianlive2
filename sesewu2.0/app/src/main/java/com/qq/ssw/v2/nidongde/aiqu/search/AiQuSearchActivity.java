package com.qq.ssw.v2.nidongde.aiqu.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p533qd.C4602l;

/* compiled from: AiQuSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.aiqu.search.AiQuSearchActivity */
/* loaded from: classes.dex */
public final class AiQuSearchActivity extends SingleFragmentActivity<C4602l> {
    public AiQuSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.aq_toolbar));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C4602l mo8580z() {
        return new C4602l();
    }
}
