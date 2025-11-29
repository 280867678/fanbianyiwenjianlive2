package com.qq.ssw.v2.nidongde.madou.search;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p133di.C1607k;
import tencent.p191fc.SingleFragmentActivity;

/* compiled from: MDSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.search.MDSearchActivity */
/* loaded from: classes.dex */
public final class MDSearchActivity extends SingleFragmentActivity<C1607k> {
    public MDSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.mm_default_bg_color));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1607k mo8580z() {
        return new C1607k();
    }
}
