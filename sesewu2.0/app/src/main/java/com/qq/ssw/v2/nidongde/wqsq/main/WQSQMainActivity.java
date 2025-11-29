package com.qq.ssw.v2.nidongde.wqsq.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p106cn.C1411f;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p703vs.C5964j;

/* compiled from: WQSQMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.main.WQSQMainActivity */
/* loaded from: classes.dex */
public final class WQSQMainActivity extends SingleFragmentActivity<C1411f> {

    /* renamed from: o */
    public ArrayList<WQSQNavInfo> f3021o;

    public WQSQMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        ArrayList<WQSQNavInfo> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        C5964j.m2155c(parcelableArrayListExtra);
        this.f3021o = parcelableArrayListExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1411f mo8580z() {
        ArrayList<WQSQNavInfo> arrayList = this.f3021o;
        if (arrayList != null) {
            C5964j.m2153e(arrayList, "navInfos");
            C1411f fVar = new C1411f();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", arrayList);
            fVar.m936R0(bundle);
            return fVar;
        }
        C5964j.m2147k("navInfos");
        throw null;
    }
}
