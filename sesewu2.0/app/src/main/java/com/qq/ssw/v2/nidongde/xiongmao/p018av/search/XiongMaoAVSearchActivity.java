package com.qq.ssw.v2.nidongde.xiongmao.p018av.search;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p451no.C3548o;

/* compiled from: XiongMaoAVSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.av.search.XiongMaoAVSearchActivity */
/* loaded from: classes.dex */
public final class XiongMaoAVSearchActivity extends SingleFragmentActivity<C3548o> {
    public XiongMaoAVSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C3548o mo8580z() {
        return new C3548o();
    }
}
