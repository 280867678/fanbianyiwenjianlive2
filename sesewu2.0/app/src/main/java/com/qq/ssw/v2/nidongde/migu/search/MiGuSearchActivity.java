package com.qq.ssw.v2.nidongde.migu.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p134dj.C1618l;
import tencent.p191fc.SingleFragmentActivity;

/* compiled from: MiGuSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.search.MiGuSearchActivity */
/* loaded from: classes.dex */
public final class MiGuSearchActivity extends SingleFragmentActivity<C1618l> {
    public MiGuSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.bl_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1618l mo8580z() {
        return new C1618l();
    }
}
