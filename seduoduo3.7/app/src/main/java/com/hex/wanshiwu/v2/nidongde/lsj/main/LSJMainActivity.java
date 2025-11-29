package com.hex.wanshiwu.v2.nidongde.lsj.main;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.lsj.actor.LSJActorsFragment;
import com.hex.wanshiwu.v2.nidongde.lsj.category.LSJCategoriesFragment;
import com.hex.wanshiwu.v2.nidongde.lsj.search.LSJSearchActivity;
import com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideosFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.main.LSJMainActivity */
/* loaded from: classes2.dex */
public final class LSJMainActivity extends AbsBottomNavigationWithToolBarActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: LSJMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.main.LSJMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        /* renamed from: a */
        public final Intent m12549a(@NotNull Activity activity, @NotNull String title) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(activity, LSJMainActivity.class);
            intent.putExtra(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE, title);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationWithToolBarActivity
    /* renamed from: a */
    public void mo9281a(@NotNull View toolBarContainer, @NotNull TextView titleView, @NotNull ImageView navBackView) {
        Intrinsics.m3923c(toolBarContainer, "toolBarContainer");
        Intrinsics.m3923c(titleView, "titleView");
        Intrinsics.m3923c(navBackView, "navBackView");
        toolBarContainer.setBackgroundColor(getResources().getColor(R.color.lsg_bg));
        titleView.setTextColor(getResources().getColor(R.color.white));
        navBackView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        View findViewById = toolBarContainer.findViewById(R.id.nav_search);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.p.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LSJMainActivity.m12550a(LSJMainActivity.this, view);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
    }

    /* renamed from: a */
    public static final void m12550a(LSJMainActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.startActivity(LSJSearchActivity.Companion.m12500a(this$0, Platform.LSJ.f31561ua));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.lsj_bottom_navigation_color));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.lsj_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.drawable.lsj_bottom_navigation_item_bg, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.lsj.main.LSJMainActivity$initBottomTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return LSJVideosFragment.Companion.m12421a(LSJVideosFragment.f30599fa, "LSJ_RECOMMEND_TYPE", 0, 0, 6, null);
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.lsj.main.LSJMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return LSJCategoriesFragment.f30455fa.m12575a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.lsj.main.LSJMainActivity$initBottomTabs$3
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return LSJActorsFragment.f30442fa.m12607a();
            }
        }});
    }
}
