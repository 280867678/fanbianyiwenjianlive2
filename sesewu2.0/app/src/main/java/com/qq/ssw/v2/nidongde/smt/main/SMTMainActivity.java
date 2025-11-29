package com.qq.ssw.v2.nidongde.smt.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw.v2.nidongde.smt.search.SMTSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;
import tencent.p758xl.C6812l;
import tencent.p768y0.Fragment;
import tencent.p789yl.C7057l;

/* compiled from: SMTMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.main.SMTMainActivity */
/* loaded from: classes.dex */
public final class SMTMainActivity extends AbstractActivityC1950f {

    /* renamed from: u */
    public static final /* synthetic */ int f2964u = 0;

    /* renamed from: s */
    public ArrayList<KSTab> f2965s;

    /* renamed from: t */
    public int f2966t = EnumC4689a.SMT.type;

    /* compiled from: SMTMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.smt.main.SMTMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0512a extends BottomNavigationTab {
        public C0512a() {
            super(R.string.xj_nav_tab_index_title, R.drawable.smt_tab_shou_ye_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            SMTMainActivity sMTMainActivity = SMTMainActivity.this;
            ArrayList<KSTab> arrayList = sMTMainActivity.f2965s;
            if (arrayList != null) {
                int i = sMTMainActivity.f2966t;
                C5964j.m2153e(arrayList, "navInfoData");
                C7057l lVar = new C7057l();
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("key_activity_param_1", arrayList);
                bundle.putInt("key_activity_param_2", i);
                lVar.m936R0(bundle);
                return lVar;
            }
            C5964j.m2147k("navInfoData");
            throw null;
        }
    }

    /* compiled from: SMTMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.smt.main.SMTMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0513b extends BottomNavigationTab {
        public C0513b() {
            super(R.string.nav_tab_zhao_pian, R.drawable.smt_tab_zhao_pian_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C6812l();
        }
    }

    public SMTMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.white));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.smt_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.color.white, null));
        return C4211b.m5270a(new C0512a(), new C0513b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.smt_selected_color));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        ArrayList<KSTab> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        C5964j.m2155c(parcelableArrayListExtra);
        this.f2965s = parcelableArrayListExtra;
        this.f2966t = getIntent().getIntExtra("key_activity_param_2", EnumC4689a.SMT.type);
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: E */
    public void mo8586E() {
        this.f9195r = "水蜜桃视频";
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundColor(getResources().getColor(R.color.smt_selected_color));
        textView.setTextColor(getResources().getColor(R.color.white));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.nav_search);
        imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getResources().getColor(R.color.white)));
        imageView2.setVisibility(0);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: tencent.vl.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SMTMainActivity sMTMainActivity = SMTMainActivity.this;
                int i = SMTMainActivity.f2964u;
                C5964j.m2153e(sMTMainActivity, "this$0");
                C5964j.m2153e(sMTMainActivity, "activity");
                sMTMainActivity.startActivity(new Intent(sMTMainActivity, SMTSearchActivity.class));
            }
        });
    }
}
