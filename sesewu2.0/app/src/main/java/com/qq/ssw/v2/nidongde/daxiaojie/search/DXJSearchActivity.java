package com.qq.ssw.v2.nidongde.daxiaojie.search;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p534qe.C4613l;

/* compiled from: DXJSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.search.DXJSearchActivity */
/* loaded from: classes.dex */
public final class DXJSearchActivity extends SingleFragmentActivity<C4613l> {
    public DXJSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.wowo_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C4613l mo8580z() {
        return new C4613l();
    }
}
