package com.hex.wanshiwu.v2.nidongde.ningmeng.main;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.ningmeng.home.NingMengHomeFragment;
import com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStylesFragment;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NingMengMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.main.NingMengMainActivity */
/* loaded from: classes2.dex */
public final class NingMengMainActivity extends AbsBottomNavigationActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: NingMengMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.main.NingMengMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11778a(@NotNull Activity activity) {
            Intrinsics.m3923c(activity, "activity");
            return new Intent(activity, NingMengMainActivity.class);
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.fg_action_bar_bg));
        bnv.setItemTextColor(AppCompatResources.m42476b(this, R.color.fg_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.color.fg_action_bar_bg, null));
        return m11779j();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: j */
    public final List<BottomNavigationTab> m11779j() {
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.ningmeng.main.NingMengMainActivity$internalBuildTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return NingMengHomeFragment.f31057ea.m11805a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.ningmeng.main.NingMengMainActivity$internalBuildTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return NingMengStylesFragment.f31079ea.m11722a();
            }
        }});
    }
}
