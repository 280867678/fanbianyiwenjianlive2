package com.qq.ssw.v2.nidongde.youshou.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p390lp.C3195o;

/* compiled from: YouShouSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.youshou.search.YouShouSearchActivity */
/* loaded from: classes.dex */
public final class YouShouSearchActivity extends SingleFragmentActivity<C3195o> {
    public YouShouSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C3195o mo8580z() {
        return new C3195o();
    }
}
