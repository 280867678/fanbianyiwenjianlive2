package com.qq.ssw.v2.nidongde.xiaozhu.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.xiaozhu.search.XiaoZhuSearchActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p127dc.C1558u0;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p203fo.XiaoZhuApi;
import tencent.p222gc.BottomNavigationTab;
import tencent.p234go.C2207q;
import tencent.p265ho.XiaoZhuCollectionDashboardFragment;
import tencent.p486os.C4211b;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* compiled from: XiaoZhuMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.main.XiaoZhuMainActivity */
/* loaded from: classes.dex */
public final class XiaoZhuMainActivity extends AbstractActivityC1950f {

    /* renamed from: s */
    public static final /* synthetic */ int f3058s = 0;

    /* compiled from: XiaoZhuMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.main.XiaoZhuMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0528a extends BottomNavigationTab {
        public C0528a() {
            super(R.string.xiaozhu_nav_tab_index_title, R.drawable.xz_tab_index_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C2207q();
        }
    }

    /* compiled from: XiaoZhuMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.main.XiaoZhuMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0529b extends BottomNavigationTab {
        public C0529b() {
            super(R.string.xiaozhu_nav_tab_collection_title, R.drawable.xz_tab_hot_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new XiaoZhuCollectionDashboardFragment();
        }
    }

    public XiaoZhuMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.xz_toolbar));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.xz_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.xz_bottom_navigation_item_bg, null));
        return C4211b.m5270a(new C0528a(), new C0529b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.xz_toolbar));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        XiaoZhuApi.C2034a aVar = XiaoZhuApi.f9366a;
        String str = C1558u0.f7740b;
        C5964j.m2154d(str, "BASE_URL");
        aVar.m8540a(str);
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundColor(getResources().getColor(R.color.xz_toolbar));
        textView.setTextColor(getResources().getColor(R.color.white));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.nav_search);
        imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getResources().getColor(R.color.white)));
        imageView2.setVisibility(0);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: tencent.io.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiaoZhuMainActivity xiaoZhuMainActivity = XiaoZhuMainActivity.this;
                int i = XiaoZhuMainActivity.f3058s;
                C5964j.m2153e(xiaoZhuMainActivity, "this$0");
                C5964j.m2153e(xiaoZhuMainActivity, "activity");
                xiaoZhuMainActivity.startActivity(new Intent(xiaoZhuMainActivity, XiaoZhuSearchActivity.class));
            }
        });
    }
}
