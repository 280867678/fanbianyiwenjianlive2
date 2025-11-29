package com.qq.ssw.v2.nidongde.smt.search;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p727wl.C6244n;

/* compiled from: SMTSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.search.SMTSearchActivity */
/* loaded from: classes.dex */
public final class SMTSearchActivity extends SingleFragmentActivity<C6244n> {
    public SMTSearchActivity() {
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
    public C6244n mo8580z() {
        return new C6244n();
    }
}
