package com.hex.wanshiwu.v2.nidongde.aiqu.main;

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
import com.hex.wanshiwu.v2.nidongde.aiqu.api.AiQuApi;
import com.hex.wanshiwu.v2.nidongde.aiqu.category.AiQuCategoryListFragment;
import com.hex.wanshiwu.v2.nidongde.aiqu.hot.AiQuHotFragment;
import com.hex.wanshiwu.v2.nidongde.aiqu.index.AiQuIndexFragment;
import com.hex.wanshiwu.v2.nidongde.aiqu.search.AiQuSearchActivity;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AiQuMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.main.AiQuMainActivity */
/* loaded from: classes2.dex */
public final class AiQuMainActivity extends AbsBottomNavigationWithToolBarActivity {
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationWithToolBarActivity
    /* renamed from: a */
    public void mo9281a(@NotNull View toolBarContainer, @NotNull TextView titleView, @NotNull ImageView navBackView) {
        Intrinsics.m3923c(toolBarContainer, "toolBarContainer");
        Intrinsics.m3923c(titleView, "titleView");
        Intrinsics.m3923c(navBackView, "navBackView");
        toolBarContainer.setBackgroundColor(getResources().getColor(R.color.aq_toolbar));
        titleView.setTextColor(getResources().getColor(R.color.aq_navigator_text_color));
        navBackView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.aq_navigator_text_color)));
        ImageView imageView = (ImageView) toolBarContainer.findViewById(R.id.nav_search);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.aq_navigator_text_color)));
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.a.e.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiQuMainActivity.m14293a(AiQuMainActivity.this, view);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
        AiQuApi.Companion companion = AiQuApi.f29269a;
        String BASE_URL = AppConst.AiQuConfig.f28762a;
        Intrinsics.m3926b(BASE_URL, "BASE_URL");
        companion.m14367a(BASE_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.aq_toolbar));
    }

    /* renamed from: a */
    public static final void m14293a(AiQuMainActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.startActivity(AiQuSearchActivity.Companion.m14292a(this$0));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.aq_bn_color));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.aq_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.drawable.aq_bottom_navigation_item_bg, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.aiqu.main.AiQuMainActivity$initBottomTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return AiQuIndexFragment.f29299ea.m14294a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.aiqu.main.AiQuMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return AiQuHotFragment.f29295fa.m14310a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.aiqu.main.AiQuMainActivity$initBottomTabs$3
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return AiQuCategoryListFragment.f29279ea.m14333a();
            }
        }});
    }
}
