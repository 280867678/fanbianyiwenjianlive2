package com.qq.ssw.v2.nidongde.regou.video.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p486os.C4211b;
import tencent.p664uk.C5623f;
import tencent.p703vs.C5964j;

/* compiled from: ReGouGuoNeiMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.video.main.ReGouGuoNeiMainActivity */
/* loaded from: classes.dex */
public final class ReGouGuoNeiMainActivity extends SingleFragmentActivity<C5623f> {
    public ReGouGuoNeiMainActivity() {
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
    public C5623f mo8580z() {
        ArrayList<String> a = C4211b.m5270a("%E6%8E%A8%E8%8D%90", "%E6%9C%80%E6%96%B0", "%E6%8E%92%E8%A1%8C");
        C5964j.m2153e(a, "navInfoData");
        C5623f fVar = new C5623f();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("key_activity_param_1", a);
        fVar.m936R0(bundle);
        return fVar;
    }
}
