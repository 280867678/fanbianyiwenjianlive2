package com.qq.ssw.v2.nidongde.qiyou.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p385lk.C3151o;

/* compiled from: QiYouSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.search.QiYouSearchActivity */
/* loaded from: classes.dex */
public final class QiYouSearchActivity extends SingleFragmentActivity<C3151o> {
    public QiYouSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.qiyou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C3151o mo8580z() {
        return new C3151o();
    }
}
