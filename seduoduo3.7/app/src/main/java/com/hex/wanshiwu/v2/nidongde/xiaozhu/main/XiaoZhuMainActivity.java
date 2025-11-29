package com.hex.wanshiwu.v2.nidongde.xiaozhu.main;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.api.XiaoZhuApi;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.category.XiaoZhuGroupListFragment;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionDashboardFragment;
import com.hex.wanshiwu.v2.nidongde.xiaozhu.search.XiaoZhuSearchActivity;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiaoZhuMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.main.XiaoZhuMainActivity */
/* loaded from: classes2.dex */
public final class XiaoZhuMainActivity extends AbsBottomNavigationWithToolBarActivity {
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationWithToolBarActivity
    /* renamed from: a */
    public void mo9281a(@NotNull View toolBarContainer, @NotNull TextView titleView, @NotNull ImageView navBackView) {
        Intrinsics.m3923c(toolBarContainer, "toolBarContainer");
        Intrinsics.m3923c(titleView, "titleView");
        Intrinsics.m3923c(navBackView, "navBackView");
        toolBarContainer.setBackgroundColor(getResources().getColor(R.color.xz_toolbar));
        titleView.setTextColor(getResources().getColor(R.color.white));
        navBackView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView = (ImageView) toolBarContainer.findViewById(R.id.nav_search);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.white)));
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.M.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiaoZhuMainActivity.m10023a(XiaoZhuMainActivity.this, view);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
        XiaoZhuApi.Companion companion = XiaoZhuApi.f31834a;
        String BASE_URL = AppConst.XiaoZhuConfig.f28947a;
        Intrinsics.m3926b(BASE_URL, "BASE_URL");
        companion.m10080a(BASE_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.xz_toolbar));
    }

    /* renamed from: a */
    public static final void m10023a(XiaoZhuMainActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.startActivity(XiaoZhuSearchActivity.Companion.m10022a(this$0));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.xz_toolbar));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.xz_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.drawable.xz_bottom_navigation_item_bg, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.xiaozhu.main.XiaoZhuMainActivity$initBottomTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return XiaoZhuGroupListFragment.f31844ea.m10041a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.xiaozhu.main.XiaoZhuMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return XiaoZhuCollectionDashboardFragment.f31867fa.m10025a();
            }
        }});
    }
}
