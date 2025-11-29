package com.qq.ssw.v2.nidongde.kuai_gou.style;

import android.os.Bundle;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouStyle;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p691vg.KuaiGouStyleListFragment;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouStyleListActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.style.KuaiGouStyleListActivity */
/* loaded from: classes.dex */
public final class KuaiGouStyleListActivity extends SingleFragmentActivity<KuaiGouStyleListFragment> {

    /* renamed from: o */
    public final List<KuaiGouStyle> f2814o = new ArrayList();

    public KuaiGouStyleListActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        List<KuaiGouStyle> list = this.f2814o;
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        C5964j.m2154d(parcelableArrayListExtra, "intent.getParcelableArra…nst.KEY_ACTIVITY_PARAM_1)");
        list.addAll(parcelableArrayListExtra);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public KuaiGouStyleListFragment mo8580z() {
        List<KuaiGouStyle> list = this.f2814o;
        C5964j.m2153e(list, "styles");
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_activity_param_1", new ArrayList<>(list));
        KuaiGouStyleListFragment dVar = new KuaiGouStyleListFragment();
        dVar.m936R0(bundle);
        return dVar;
    }
}
