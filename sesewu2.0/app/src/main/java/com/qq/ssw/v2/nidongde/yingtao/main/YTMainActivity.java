package com.qq.ssw.v2.nidongde.yingtao.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTCategory;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p172ep.C1791f;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p703vs.C5964j;

/* compiled from: YTMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yingtao.main.YTMainActivity */
/* loaded from: classes.dex */
public final class YTMainActivity extends SingleFragmentActivity<C1791f> {

    /* renamed from: o */
    public final List<YTCategory> f3090o = new ArrayList();

    public YTMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f3090o.clear();
        List<YTCategory> list = this.f3090o;
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        C5964j.m2155c(parcelableArrayListExtra);
        list.addAll(parcelableArrayListExtra);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C1791f mo8580z() {
        List<YTCategory> list = this.f3090o;
        C5964j.m2153e(list, "categories");
        C1791f fVar = new C1791f();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_activity_param_1", new ArrayList<>(list));
        fVar.m936R0(bundle);
        return fVar;
    }
}
