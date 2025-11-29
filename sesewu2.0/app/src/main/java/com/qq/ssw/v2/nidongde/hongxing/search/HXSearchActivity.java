package com.qq.ssw.v2.nidongde.hongxing.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p597sf.C5307o;

/* compiled from: HXSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.search.HXSearchActivity */
/* loaded from: classes.dex */
public final class HXSearchActivity extends SingleFragmentActivity<C5307o> {
    public HXSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.xj_toolbar));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C5307o mo8580z() {
        return new C5307o();
    }
}
