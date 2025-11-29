package com.qq.ssw.v2.nidongde.xiaozhu.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p327jo.C2772l;

/* compiled from: XiaoZhuSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.search.XiaoZhuSearchActivity */
/* loaded from: classes.dex */
public final class XiaoZhuSearchActivity extends SingleFragmentActivity<C2772l> {
    public XiaoZhuSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.xz_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2772l mo8580z() {
        return new C2772l();
    }
}
