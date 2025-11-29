package com.qq.ssw.v2.nidongde.p010kh.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.p010kh.search.KHSearchActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p131dg.KHReDianListFragment;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p486os.C4211b;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;
import tencent.p783yf.KHIndexFragment;

/* compiled from: KHMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.main.KHMainActivity */
/* loaded from: classes.dex */
public final class KHMainActivity extends AbstractActivityC1950f {

    /* renamed from: s */
    public static final /* synthetic */ int f2784s = 0;

    /* compiled from: KHMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.kh.main.KHMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0488a extends BottomNavigationTab {
        public C0488a() {
            super(R.string.xj_nav_tab_index_title, R.drawable.kh_tab_index_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new KHIndexFragment();
        }
    }

    /* compiled from: KHMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.kh.main.KHMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0489b extends BottomNavigationTab {
        public C0489b() {
            super(R.string.xj_nav_tab_hot_title, R.drawable.kh_tab_re_dian_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new KHReDianListFragment();
        }
    }

    public KHMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.kh_bottom_navigation_item_color));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.kh_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.kh_bottom_navigation_item_bg, null));
        return C4211b.m5270a(new C0488a(), new C0489b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.kh_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundColor(getResources().getColor(R.color.kh_toolbar));
        textView.setTextColor(getResources().getColor(R.color.white));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        View findViewById = view.findViewById(R.id.nav_search);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.bg.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHMainActivity kHMainActivity = KHMainActivity.this;
                int i = KHMainActivity.f2784s;
                C5964j.m2153e(kHMainActivity, "this$0");
                C5964j.m2153e(kHMainActivity, "activity");
                kHMainActivity.startActivity(new Intent(kHMainActivity, KHSearchActivity.class));
            }
        });
    }
}
