package com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p044ao.C0953m;
import tencent.p191fc.SingleFragmentActivity;

/* compiled from: XiaoHuangShuDSPSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.dsp.search.XiaoHuangShuDSPSearchActivity */
/* loaded from: classes.dex */
public final class XiaoHuangShuDSPSearchActivity extends SingleFragmentActivity<C0953m> {
    public XiaoHuangShuDSPSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C0953m mo8580z() {
        return new C0953m();
    }
}
