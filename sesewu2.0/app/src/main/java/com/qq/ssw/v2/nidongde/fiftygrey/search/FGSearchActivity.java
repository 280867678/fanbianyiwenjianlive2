package com.qq.ssw.v2.nidongde.fiftygrey.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p162ef.C1747n;
import tencent.p191fc.SingleFragmentActivity;

/* compiled from: FGSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.fiftygrey.search.FGSearchActivity */
/* loaded from: classes.dex */
public final class FGSearchActivity extends SingleFragmentActivity<C1747n> {
    public FGSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1747n mo8580z() {
        return new C1747n();
    }
}
