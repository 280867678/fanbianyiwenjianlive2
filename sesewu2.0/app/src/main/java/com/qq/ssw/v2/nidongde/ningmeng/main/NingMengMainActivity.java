package com.qq.ssw.v2.nidongde.ningmeng.main;

import android.util.TypedValue;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p191fc.AbstractActivityC1949d;
import tencent.p222gc.BottomNavigationTab;
import tencent.p333k.AppCompatResources;
import tencent.p486os.C4211b;
import tencent.p508pj.C4350b;
import tencent.p703vs.C5964j;

/* compiled from: NingMengMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.main.NingMengMainActivity */
/* loaded from: classes.dex */
public final class NingMengMainActivity extends AbstractActivityC1949d {
    public NingMengMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.fg_action_bar_bg));
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        bottomNavigationView.setItemTextColor(getColorStateList(R.color.fg_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.color.fg_action_bar_bg, null));
        return C4211b.m5270a(new tencent.p508pj.NingMengMainActivity(), new C4350b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
    }
}
