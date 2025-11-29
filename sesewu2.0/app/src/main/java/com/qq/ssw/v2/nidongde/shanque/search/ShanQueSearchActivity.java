package com.qq.ssw.v2.nidongde.shanque.search;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p541ql.C4688l;

/* compiled from: ShanQueSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.shanque.search.ShanQueSearchActivity */
/* loaded from: classes.dex */
public final class ShanQueSearchActivity extends SingleFragmentActivity<C4688l> {
    public ShanQueSearchActivity() {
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
    public C4688l mo8580z() {
        return new C4688l();
    }
}
