package com.qq.ssw.v2.nidongde.wowo.main;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw.v2.nidongde.wowo.search.WoWoSearchActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1546o0;
import tencent.p191fc.AbstractActivityC1950f;
import tencent.p222gc.BottomNavigationTab;
import tencent.p486os.C4211b;
import tencent.p666um.WoWoApi;
import tencent.p697vm.C5928l;
import tencent.p703vs.C5964j;
import tencent.p728wm.WoWoIndexFragment;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p759xm.WoWoChangeToCategoryEvent;
import tencent.p768y0.Fragment;

/* compiled from: WoWoMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.main.WoWoMainActivity */
/* loaded from: classes.dex */
public final class WoWoMainActivity extends AbstractActivityC1950f {

    /* renamed from: s */
    public static final /* synthetic */ int f3016s = 0;

    /* compiled from: WoWoMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.wowo.main.WoWoMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0515a extends BottomNavigationTab {
        public C0515a() {
            super(R.string.aiqu_nav_tab_index_title, R.drawable.wowo_tab_index_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new WoWoIndexFragment();
        }
    }

    /* compiled from: WoWoMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.wowo.main.WoWoMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0516b extends BottomNavigationTab {
        public C0516b() {
            super(R.string.aiqu_nav_tab_collection_title, R.drawable.wowo_tab_category_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C5928l();
        }
    }

    public WoWoMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.white));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.aq_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.wowo_bottom_navigation_item_bg, null));
        return C4211b.m5270a(new C0515a(), new C0516b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.wowo_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        WoWoApi.C5640a aVar = WoWoApi.f21528a;
        String str = C1546o0.f7672b;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = WoWoApi.C5640a.f21531c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        WoWoApi.C5640a.f21530b = (WoWoApi) bVar.m9604b().m9610b(WoWoApi.class);
    }

    @Override // tencent.p191fc.AbstractActivityC1950f
    /* renamed from: F */
    public void mo8585F(View view, TextView textView, ImageView imageView) {
        C5964j.m2153e(view, "toolBarContainer");
        C5964j.m2153e(textView, "titleView");
        C5964j.m2153e(imageView, "navBackView");
        view.setBackgroundResource(R.color.wowo_toolbar);
        textView.setTextColor(getResources().getColor(R.color.white));
        imageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView2 = (ImageView) view.findViewById(R.id.nav_search);
        imageView2.setImageTintList(ColorStateList.valueOf(imageView2.getResources().getColor(R.color.white)));
        imageView2.setVisibility(0);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: tencent.xm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WoWoMainActivity woWoMainActivity = WoWoMainActivity.this;
                int i = WoWoMainActivity.f3016s;
                C5964j.m2153e(woWoMainActivity, "this$0");
                C5964j.m2153e(woWoMainActivity, "activity");
                woWoMainActivity.startActivity(new Intent(woWoMainActivity, WoWoSearchActivity.class));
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
    public final void onReceiveChangeToCategoryEvent(WoWoChangeToCategoryEvent bVar) {
        C5964j.m2153e(bVar, "event");
        this.f9194q.setSelectedItemId(R.drawable.wowo_tab_category_selector);
    }
}
