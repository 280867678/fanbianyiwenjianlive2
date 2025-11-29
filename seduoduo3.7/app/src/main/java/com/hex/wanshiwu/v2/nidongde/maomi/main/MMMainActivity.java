package com.hex.wanshiwu.v2.nidongde.maomi.main;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.maomi.api.MMApi;
import com.hex.wanshiwu.v2.nidongde.maomi.collection.MMCollectionDashboardFragment;
import com.hex.wanshiwu.v2.nidongde.maomi.index.MMIndexFragment;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.main.MMMainActivity */
/* loaded from: classes2.dex */
public final class MMMainActivity extends AbsBottomNavigationWithToolBarActivity {
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationWithToolBarActivity
    /* renamed from: a */
    public void mo9281a(@NotNull View toolBarContainer, @NotNull TextView titleView, @NotNull ImageView navBackView) {
        Intrinsics.m3923c(toolBarContainer, "toolBarContainer");
        Intrinsics.m3923c(titleView, "titleView");
        Intrinsics.m3923c(navBackView, "navBackView");
        toolBarContainer.setBackgroundColor(getResources().getColor(R.color.white));
        titleView.setTextColor(getResources().getColor(R.color.black));
        navBackView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.black)));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
        MMApi.Companion companion = MMApi.f30970a;
        String a = AppConst.MaoMiConfig.m14667a();
        Intrinsics.m3926b(a, "fetchMaoMiBaseUrl()");
        companion.m11957a(a);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().getDecorView().setSystemUiVisibility(8192);
        getWindow().setStatusBarColor(getColor(R.color.comm_background_color));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @Nullable
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.maomi.main.MMMainActivity$initBottomTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return MMIndexFragment.f30991ea.m11920a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.maomi.main.MMMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return MMCollectionDashboardFragment.f30986fa.m11937a();
            }
        }});
    }
}
