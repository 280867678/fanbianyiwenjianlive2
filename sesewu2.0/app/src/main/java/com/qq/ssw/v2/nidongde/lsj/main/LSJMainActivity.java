package com.qq.ssw.v2.nidongde.lsj.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.lsj.search.LSJSearchActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p227gh.LSJActorsFragment;
import tencent.p289ih.LSJCategoriesFragment;
import tencent.p475oh.LSJVideosFragment;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* compiled from: LSJMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.main.LSJMainActivity */
/* loaded from: classes.dex */
public final class LSJMainActivity extends AbstractActivityC1950f {

    /* renamed from: s */
    public static final /* synthetic */ int f2832s = 0;

    /* compiled from: LSJMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.lsj.main.LSJMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0496a extends BottomNavigationTab {
        public C0496a() {
            super(R.string.hx_nav_tab_first_title, R.drawable.lsj_shouye_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return LSJVideosFragment.f16443q0.m5322a("LSJ_RECOMMEND_TYPE", 46, 1);
        }
    }

    /* compiled from: LSJMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.lsj.main.LSJMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0497b extends BottomNavigationTab {
        public C0497b() {
            super(R.string.mm_nav_tab_collection_title, R.drawable.lsj_remen_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new LSJCategoriesFragment();
        }
    }

    /* compiled from: LSJMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.lsj.main.LSJMainActivity$c */
    /* loaded from: classes.dex */
    public static final class C0498c extends BottomNavigationTab {
        public C0498c() {
            super(R.string.nav_common_title_up_zhu, R.drawable.lsj_upzhu_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new LSJActorsFragment();
        }
    }

    public LSJMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.lsj_bottom_navigation_color));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.lsj_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.lsj_bottom_navigation_item_bg, null));
        return C4211b.m5270a(new C0496a(), new C0497b(), new C0498c());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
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
        view.setBackgroundColor(getResources().getColor(R.color.lsg_bg));
        textView.setTextColor(getResources().getColor(R.color.white));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        View findViewById = view.findViewById(R.id.nav_search);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.kh.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LSJMainActivity lSJMainActivity = LSJMainActivity.this;
                int i = LSJMainActivity.f2832s;
                C5964j.m2153e(lSJMainActivity, "this$0");
                int i2 = EnumC4689a.LSJ.type;
                C5964j.m2153e(lSJMainActivity, "activity");
                Intent intent = new Intent(lSJMainActivity, LSJSearchActivity.class);
                intent.putExtra("key_activity_param_1", i2);
                lSJMainActivity.startActivity(intent);
            }
        });
    }
}
