package com.qq.ssw.v2.nidongde.avfan.main;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p325jm.TJJStyleFragment;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p595sd.C5294v;
import tencent.p703vs.C5964j;
import tencent.p719wd.AVFYuanChuangFragment;
import tencent.p768y0.Fragment;

/* compiled from: AVFMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.main.AVFMainActivity */
/* loaded from: classes.dex */
public final class AVFMainActivity extends AbstractActivityC1950f {

    /* renamed from: s */
    public int f2705s = EnumC4689a.AVF.type;

    /* compiled from: AVFMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.avfan.main.AVFMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0472a extends BottomNavigationTab {
        public C0472a() {
            super(R.string.aiqu_nav_tab_index_title, R.drawable.avf_tab_index_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C5294v();
        }
    }

    /* compiled from: AVFMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.avfan.main.AVFMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0473b extends BottomNavigationTab {
        public C0473b() {
            super(R.string.nav_common_title_yuan_chuang, R.drawable.avf_tab_yuanchuang_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new AVFYuanChuangFragment();
        }
    }

    /* compiled from: AVFMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.avfan.main.AVFMainActivity$c */
    /* loaded from: classes.dex */
    public static final class C0474c extends BottomNavigationTab {
        public C0474c() {
            super(R.string.nav_common_title_yuan_chuang, R.drawable.avf_tab_yuanchuang_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new AVFYuanChuangFragment();
        }
    }

    /* compiled from: AVFMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.avfan.main.AVFMainActivity$d */
    /* loaded from: classes.dex */
    public static final class C0475d extends BottomNavigationTab {
        public C0475d() {
            super(R.string.nav_common_title_fen_lei, R.drawable.fg_styles_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new TJJStyleFragment();
        }
    }

    public AVFMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.avf_bottom_navigation_bar));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.avf_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.avf_bottom_navigation_item_bg, null));
        if (this.f2705s == EnumC4689a.AVF.type) {
            return C4211b.m5270a(new C0472a(), new C0473b());
        }
        return C4211b.m5270a(new C0474c(), new C0475d());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.avf_bg));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: D */
    public void mo8587D() {
        this.f2705s = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.AVF.type);
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundResource(R.color.avf_bg);
        textView.setTextColor(getResources().getColor(R.color.white));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.nav_search);
        imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getResources().getColor(R.color.white)));
        imageView2.setVisibility(8);
    }
}
