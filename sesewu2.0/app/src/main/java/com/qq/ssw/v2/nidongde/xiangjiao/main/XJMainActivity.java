package com.qq.ssw.v2.nidongde.xiangjiao.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.xiangjiao.search.XJSearchActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1552r0;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p388ln.XJApi;
import tencent.p419mn.C3302y;
import tencent.p450nn.XJPinDaoListFragment;
import tencent.p481on.C4197n;
import tencent.p486os.C4211b;
import tencent.p512pn.XJIndexFragment;
import tencent.p543qn.XJChangeToCategoryEvent;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p768y0.Fragment;

/* compiled from: XJMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.main.XJMainActivity */
/* loaded from: classes.dex */
public final class XJMainActivity extends AbstractActivityC1950f {

    /* renamed from: s */
    public static final /* synthetic */ int f3029s = 0;

    /* compiled from: XJMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.main.XJMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0517a extends BottomNavigationTab {
        public C0517a() {
            super(R.string.xj_nav_tab_index_title, R.drawable.xj_tab_index_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new XJIndexFragment();
        }
    }

    /* compiled from: XJMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.main.XJMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0518b extends BottomNavigationTab {
        public C0518b() {
            super(R.string.xj_nav_tab_pin_dao_title, R.drawable.xj_tab_pin_dao_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new XJPinDaoListFragment();
        }
    }

    /* compiled from: XJMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.main.XJMainActivity$c */
    /* loaded from: classes.dex */
    public static final class C0519c extends BottomNavigationTab {
        public C0519c() {
            super(R.string.xj_nav_tab_hot_title, R.drawable.xj_tab_re_dian_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C4197n();
        }
    }

    /* compiled from: XJMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.main.XJMainActivity$d */
    /* loaded from: classes.dex */
    public static final class C0520d extends BottomNavigationTab {
        public C0520d() {
            super(R.string.xj_nav_tab_collection_title, R.drawable.xj_tab_fen_lei_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C3302y();
        }
    }

    public XJMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.xj_toolbar));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.xj_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.xj_bottom_navigation_item_bg, null));
        return C4211b.m5270a(new C0517a(), new C0518b(), new C0519c(), new C0520d());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.xj_toolbar));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        XJApi.C3171a aVar = XJApi.f13512a;
        String str = C1552r0.f7703b;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = XJApi.C3171a.f13515c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        XJApi.C3171a.f13514b = (XJApi) bVar.m9604b().m9610b(XJApi.class);
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundColor(getResources().getColor(R.color.xj_toolbar));
        textView.setTextColor(getResources().getColor(R.color.white));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        View findViewById = view.findViewById(R.id.nav_search);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.qn.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XJMainActivity xJMainActivity = XJMainActivity.this;
                int i = XJMainActivity.f3029s;
                C5964j.m2153e(xJMainActivity, "this$0");
                C5964j.m2153e(xJMainActivity, "activity");
                xJMainActivity.startActivity(new Intent(xJMainActivity, XJSearchActivity.class));
            }
        });
    }

    @Override // tencent.p191fc.AbstractActivityC1950f, tencent.p191fc.AbstractActivityC1949d, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C6308c.m1725b().m1717j(this);
    }

    @Override // tencent.p302j.ActivityC2501f, tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        C6308c.m1725b().m1715l(this);
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveChangeToCategoryEvent(XJChangeToCategoryEvent bVar) {
        C5964j.m2153e(bVar, "event");
        this.f9194q.setSelectedItemId(R.drawable.xj_tab_fen_lei_selector);
    }
}
