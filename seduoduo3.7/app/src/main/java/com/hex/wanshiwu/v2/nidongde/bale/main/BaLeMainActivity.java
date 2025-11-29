package com.hex.wanshiwu.v2.nidongde.bale.main;

import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.bale.api.BLApi;
import com.hex.wanshiwu.v2.nidongde.bale.tuijian.BLTuiJianTabFragment;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaLeMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.main.BaLeMainActivity */
/* loaded from: classes2.dex */
public final class BaLeMainActivity extends AbsBottomNavigationActivity {
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.bl_toolbar));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.bl_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.drawable.bl_bottom_navigation_item_bg, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.bale.main.BaLeMainActivity$initBottomTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return BLMainTabFragment.f29499ea.m14016a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.bale.main.BaLeMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return BLTuiJianTabFragment.f29513ea.m13973a();
            }
        }});
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
        BLApi.Companion companion = BLApi.f29470a;
        String API_URL = AppConst.BaLeConfig.f28764a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m14061a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.bl_toolbar));
    }
}
