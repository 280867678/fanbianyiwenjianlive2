package com.qq.ssw.v2.nidongde.hongxing.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.hongxing.search.HXSearchActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1539l;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p473of.HXApi;
import tencent.p486os.C4211b;
import tencent.p504pf.C4340w;
import tencent.p535qf.HXIndexFragment;
import tencent.p566rf.HXChangeToCategoryEvent;
import tencent.p628tf.C5474t;
import tencent.p703vs.C5964j;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p768y0.Fragment;

/* compiled from: HXMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.main.HXMainActivity */
/* loaded from: classes.dex */
public final class HXMainActivity extends AbstractActivityC1950f {

    /* renamed from: s */
    public static final /* synthetic */ int f2767s = 0;

    /* compiled from: HXMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.hongxing.main.HXMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0485a extends BottomNavigationTab {
        public C0485a() {
            super(R.string.hx_nav_tab_first_title, R.drawable.hx_tab_index_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new HXIndexFragment();
        }
    }

    /* compiled from: HXMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.hongxing.main.HXMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0486b extends BottomNavigationTab {
        public C0486b() {
            super(R.string.hx_nav_tab_second_title, R.drawable.xj_tab_re_dian_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C5474t();
        }
    }

    /* compiled from: HXMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.hongxing.main.HXMainActivity$c */
    /* loaded from: classes.dex */
    public static final class C0487c extends BottomNavigationTab {
        public C0487c() {
            super(R.string.hx_nav_tab_third_title, R.drawable.xj_tab_fen_lei_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C4340w();
        }
    }

    public HXMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.xj_toolbar));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.xj_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.xj_bottom_navigation_item_bg, null));
        return C4211b.m5270a(new C0485a(), new C0486b(), new C0487c());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.xj_toolbar));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        HXApi.C4133a aVar = HXApi.f16417a;
        String str = C1539l.f7637b;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = HXApi.C4133a.f16420c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        HXApi.C4133a.f16419b = (HXApi) bVar.m9604b().m9610b(HXApi.class);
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
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.rf.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HXMainActivity hXMainActivity = HXMainActivity.this;
                int i = HXMainActivity.f2767s;
                C5964j.m2153e(hXMainActivity, "this$0");
                C5964j.m2153e(hXMainActivity, "activity");
                hXMainActivity.startActivity(new Intent(hXMainActivity, HXSearchActivity.class));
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
    public final void onReceiveChangeToCategoryEvent(HXChangeToCategoryEvent bVar) {
        C5964j.m2153e(bVar, "event");
        this.f9194q.setSelectedItemId(R.drawable.xj_tab_fen_lei_selector);
    }
}
