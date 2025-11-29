package com.qq.ssw.v2.nidongde.p012ks.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p381lg.C3107f;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: KSMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.main.KSMainActivity */
/* loaded from: classes.dex */
public final class KSMainActivity extends SingleFragmentActivity<C3107f> {

    /* renamed from: o */
    public ArrayList<KSTab> f2801o;

    /* renamed from: p */
    public int f2802p = EnumC4689a.KS.type;

    public KSMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        ArrayList<KSTab> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        C5964j.m2155c(parcelableArrayListExtra);
        this.f2801o = parcelableArrayListExtra;
        this.f2802p = getIntent().getIntExtra("key_activity_param_2", EnumC4689a.KS.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C3107f mo8580z() {
        ArrayList<KSTab> arrayList = this.f2801o;
        if (arrayList != null) {
            int i = this.f2802p;
            C5964j.m2153e(arrayList, "navInfoData");
            C3107f fVar = new C3107f();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", arrayList);
            bundle.putInt("key_activity_param_2", i);
            fVar.m936R0(bundle);
            return fVar;
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }
}
