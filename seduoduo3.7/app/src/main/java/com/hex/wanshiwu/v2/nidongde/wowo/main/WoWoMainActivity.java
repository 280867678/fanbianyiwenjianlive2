package com.hex.wanshiwu.v2.nidongde.wowo.main;

import android.content.res.ColorStateList;
import android.os.Bundle;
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
import com.hex.wanshiwu.v2.nidongde.wowo.api.WoWoApi;
import com.hex.wanshiwu.v2.nidongde.wowo.category.WoWoCategoryListFragment;
import com.hex.wanshiwu.v2.nidongde.wowo.index.WoWoIndexFragment;
import com.hex.wanshiwu.v2.nidongde.wowo.search.WoWoSearchActivity;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WoWoMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.main.WoWoMainActivity */
/* loaded from: classes2.dex */
public final class WoWoMainActivity extends AbsBottomNavigationWithToolBarActivity {
    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationWithToolBarActivity
    /* renamed from: a */
    public void mo9281a(@NotNull View toolBarContainer, @NotNull TextView titleView, @NotNull ImageView navBackView) {
        Intrinsics.m3923c(toolBarContainer, "toolBarContainer");
        Intrinsics.m3923c(titleView, "titleView");
        Intrinsics.m3923c(navBackView, "navBackView");
        toolBarContainer.setBackgroundResource(R.color.wowo_toolbar);
        titleView.setTextColor(getResources().getColor(R.color.white));
        navBackView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView = (ImageView) toolBarContainer.findViewById(R.id.nav_search);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.white)));
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.H.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WoWoMainActivity.m10578a(WoWoMainActivity.this, view);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
        WoWoApi.Companion companion = WoWoApi.f31612a;
        String API_URL = AppConst.WoWoConfig.f28934a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m10628a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.wowo_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationWithToolBarActivity, com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        EventBus.m420a().m407b(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.m420a().m404c(this);
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveChangeToCategoryEvent(@NotNull WoWoChangeToCategoryEvent event) {
        Intrinsics.m3923c(event, "event");
        this.f29021v.setSelectedItemId(R.drawable.wowo_tab_category_selector);
    }

    /* renamed from: a */
    public static final void m10578a(WoWoMainActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.startActivity(WoWoSearchActivity.Companion.m10577a(this$0));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.white));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.aq_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.drawable.wowo_bottom_navigation_item_bg, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.wowo.main.WoWoMainActivity$initBottomTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return WoWoIndexFragment.f31633ea.m10579a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.wowo.main.WoWoMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return WoWoCategoryListFragment.f31621ea.m10599a();
            }
        }});
    }
}
