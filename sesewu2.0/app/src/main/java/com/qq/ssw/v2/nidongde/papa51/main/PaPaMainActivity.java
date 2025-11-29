package com.qq.ssw.v2.nidongde.papa51.main;

import android.os.Bundle;
import android.os.Parcelable;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaNav;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p299ir.UltimateBarX;
import tencent.p703vs.C5964j;
import tencent.p818zj.C7249n;

/* compiled from: PaPaMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.main.PaPaMainActivity */
/* loaded from: classes.dex */
public final class PaPaMainActivity extends SingleFragmentActivity<C7249n> {

    /* renamed from: o */
    public final List<PaPaNav> f2910o = new ArrayList();

    public PaPaMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        ArrayList<PaPaNav> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        if (parcelableArrayListExtra != null) {
            for (PaPaNav paPaNav : parcelableArrayListExtra) {
                List<PaPaNav> list = this.f2910o;
                C5964j.m2154d(paPaNav, "it");
                list.add(paPaNav);
            }
        }
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, tencent.p818zj.PaPaMainActivity.f27528a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C7249n mo8580z() {
        List<PaPaNav> list = this.f2910o;
        C5964j.m2153e(list, "channels");
        C7249n nVar = new C7249n();
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        for (PaPaNav paPaNav : list) {
            arrayList.add(paPaNav);
        }
        bundle.putParcelableArrayList("key_activity_param_1", arrayList);
        nVar.m936R0(bundle);
        return nVar;
    }
}
