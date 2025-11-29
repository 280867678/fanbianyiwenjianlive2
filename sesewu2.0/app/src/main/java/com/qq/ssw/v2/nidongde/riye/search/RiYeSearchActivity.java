package com.qq.ssw.v2.nidongde.riye.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p136dl.C1638o;
import tencent.p191fc.SingleFragmentActivity;

/* compiled from: RiYeSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.search.RiYeSearchActivity */
/* loaded from: classes.dex */
public final class RiYeSearchActivity extends SingleFragmentActivity<C1638o> {
    public RiYeSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1638o mo8580z() {
        return new C1638o();
    }
}
