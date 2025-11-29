package com.qq.ssw.v2.nidongde.p009hg.launch;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p127dc.C1537k;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p256hf.HGApi;
import tencent.p318jf.HGLaunchFragment;
import tencent.p703vs.C5964j;

/* compiled from: HGLaunchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.launch.HGLaunchActivity */
/* loaded from: classes.dex */
public final class HGLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    public HGLaunchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        HGApi.C2273a aVar = HGApi.f10264a;
        String str = C1537k.f7617b;
        C5964j.m2154d(str, "BASE_URL");
        aVar.m8272a(str);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        return new HGLaunchFragment();
    }
}
