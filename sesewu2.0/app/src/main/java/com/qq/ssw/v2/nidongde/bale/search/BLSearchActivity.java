package com.qq.ssw.v2.nidongde.bale.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p065be.C1069n;
import tencent.p191fc.SingleFragmentActivity;

/* compiled from: BLSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.search.BLSearchActivity */
/* loaded from: classes.dex */
public final class BLSearchActivity extends SingleFragmentActivity<C1069n> {
    public BLSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.bl_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1069n mo8580z() {
        return new C1069n();
    }
}
