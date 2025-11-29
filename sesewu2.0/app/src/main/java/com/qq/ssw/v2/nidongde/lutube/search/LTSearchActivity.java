package com.qq.ssw.v2.nidongde.lutube.search;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p444nh.LSJUtil;
import tencent.p692vh.C5890o;

/* compiled from: LTSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.search.LTSearchActivity */
/* loaded from: classes.dex */
public final class LTSearchActivity extends SingleFragmentActivity<C5890o> {

    /* renamed from: o */
    public int f2847o;

    public LTSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2847o = getIntent().getIntExtra("key_activity_param_platform", 0);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor((LSJUtil.m6737w() || LSJUtil.m6735y()) ? R.color.white : R.color.nana_action_bar_bg));
        if (LSJUtil.m6737w() || LSJUtil.m6735y()) {
            getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        }
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C5890o mo8580z() {
        int i = this.f2847o;
        C5890o oVar = new C5890o();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_platform", i);
        oVar.m936R0(bundle);
        return oVar;
    }
}
