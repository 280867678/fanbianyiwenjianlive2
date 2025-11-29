package com.qq.ssw.v2.nidongde.p014mt.main;

import android.util.TypedValue;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1555t;
import tencent.p191fc.AbstractActivityC1949d;
import tencent.p222gc.BottomNavigationTab;
import tencent.p291ij.MTApi;
import tencent.p322jj.C2744b;
import tencent.p333k.AppCompatResources;
import tencent.p486os.C4211b;
import tencent.p703vs.C5964j;

/* compiled from: MTMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.main.MTMainActivity */
/* loaded from: classes.dex */
public final class MTMainActivity extends AbstractActivityC1949d {

    /* renamed from: r */
    public int f2896r;

    public MTMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.mm_default_bg_color));
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        bottomNavigationView.setItemTextColor(getColorStateList(R.color.xj_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.color.mm_default_bg_color, null));
        return C4211b.m5270a(new tencent.p322jj.MTMainActivity(this.f2896r), new C2744b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        MTApi.C2458a aVar = MTApi.f10918a;
        String str = C1555t.f7718a;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = MTApi.C2458a.f10921c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        MTApi.C2458a.f10920b = (MTApi) bVar.m9604b().m9610b(MTApi.class);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        this.f2896r = getIntent().getIntExtra("key_activity_param_platform", 0);
    }
}
