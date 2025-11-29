package com.qq.ssw.v2.nidongde.xiongmao.p018av.zhuanti;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p482oo.XiongMaoAVVideosFragment;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoAVZhuanTiDetailActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.av.zhuanti.XiongMaoAVZhuanTiDetailActivity */
/* loaded from: classes.dex */
public final class XiongMaoAVZhuanTiDetailActivity extends SingleFragmentActivity<XiongMaoAVVideosFragment> {

    /* renamed from: o */
    public String f3063o = "";

    public XiongMaoAVZhuanTiDetailActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f3063o = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public XiongMaoAVVideosFragment mo8580z() {
        return XiongMaoAVVideosFragment.m5299p1(this.f3063o);
    }
}
