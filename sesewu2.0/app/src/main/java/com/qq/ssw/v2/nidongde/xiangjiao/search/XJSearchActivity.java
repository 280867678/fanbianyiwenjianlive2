package com.qq.ssw.v2.nidongde.xiangjiao.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p574rn.C5217o;

/* compiled from: XJSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.search.XJSearchActivity */
/* loaded from: classes.dex */
public final class XJSearchActivity extends SingleFragmentActivity<C5217o> {
    public XJSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.xj_toolbar));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C5217o mo8580z() {
        return new C5217o();
    }
}
