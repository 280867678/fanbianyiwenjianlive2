package com.qq.ssw.v2.nidongde.p014mt.video;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p384lj.MTVideosFragment;
import tencent.p703vs.C5964j;

/* compiled from: MTVideoActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.video.MTVideoActivity */
/* loaded from: classes.dex */
public final class MTVideoActivity extends SingleFragmentActivity<MTVideosFragment> {

    /* renamed from: o */
    public String f2897o;

    public MTVideoActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2897o = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public MTVideosFragment mo8580z() {
        MTVideosFragment.C3135a aVar = MTVideosFragment.f13452p0;
        String str = this.f2897o;
        if (str != null) {
            return aVar.m7143a(-901, str);
        }
        C5964j.m2147k("param");
        throw null;
    }
}
