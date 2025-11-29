package com.hex.wanshiwu.v2.nidongde.yumi.main;

import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.yumi.api.YuMiApi;
import com.hex.wanshiwu.v2.nidongde.yumi.category.YMCategoryListFragment;
import com.hex.wanshiwu.v2.nidongde.yumi.video.YuMiVideosMainFragment;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: YuMiMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.main.YuMiMainActivity */
/* loaded from: classes2.dex */
public final class YuMiMainActivity extends AbsBottomNavigationActivity {
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.xj_toolbar));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.xj_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.drawable.xj_bottom_navigation_item_bg, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.yumi.main.YuMiMainActivity$initBottomTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return YuMiVideosMainFragment.f32148ea.m9310a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.yumi.main.YuMiMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return YMCategoryListFragment.f32119ea.m9367a();
            }
        }});
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
        YuMiApi.Companion companion = YuMiApi.f32113a;
        String API_URL = AppConst.YuMiConfig.f28997a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m9417a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.xj_bg));
    }
}
