package com.qq.ssw.v2.nidongde.qiukui.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p230gk.C2178m;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: QiuKuiSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiukui.search.QiuKuiSearchActivity */
/* loaded from: classes.dex */
public final class QiuKuiSearchActivity extends SingleFragmentActivity<C2178m> {

    /* renamed from: o */
    public EnumC4689a f2916o = EnumC4689a.CM;

    public QiuKuiSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        EnumC4689a b = EnumC4689a.m4489b(getIntent().getIntExtra("key_activity_param_platform", EnumC4689a.CM.type));
        C5964j.m2154d(b, "of(intent.getIntExtra(Ap…TFORM, Platform.CM.type))");
        this.f2916o = b;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.qk_toolbar));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2178m mo8580z() {
        EnumC4689a aVar = this.f2916o;
        C5964j.m2153e(aVar, "currentPlatform");
        C2178m mVar = new C2178m();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", aVar.type);
        mVar.m936R0(bundle);
        return mVar;
    }
}
