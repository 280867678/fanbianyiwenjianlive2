package com.hex.wanshiwu.v2.nidongde.avfan.main;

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
import com.hex.wanshiwu.v2.nidongde.avfan.category.AVFCategoryListFragment;
import com.hex.wanshiwu.v2.nidongde.avfan.search.AVFSearchActivity;
import com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFYuanChuangFragment;
import com.hex.wanshiwu.v2.nidongde.tjj.fenlei.TJJFenLeiFragment;
import com.hex.wanshiwu.v2.nidongde.tjj.home.TJJHomeFragment;
import com.hex.wanshiwu.v2.nidongde.tjj.style.TJJStyleFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AVFMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.main.AVFMainActivity */
/* loaded from: classes2.dex */
public final class AVFMainActivity extends AbsBottomNavigationWithToolBarActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: x */
    public int f29338x = Platform.AVF.f31561ua;

    /* compiled from: AVFMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.main.AVFMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m14181a(@NotNull Activity activity, @NotNull String title, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(activity, AVFMainActivity.class);
            intent.putExtra(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE, title);
            intent.putExtra("key_activity_param_1", i);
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
        toolBarContainer.setBackgroundResource(R.color.avf_bg);
        titleView.setTextColor(getResources().getColor(R.color.white));
        navBackView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView = (ImageView) toolBarContainer.findViewById(R.id.nav_search);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.white)));
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.b.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AVFMainActivity.m14182a(AVFMainActivity.this, view);
            }
        });
    }

    public final int getPlatform() {
        return this.f29338x;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: i */
    public void mo9882i() {
        super.mo9882i();
        this.f29338x = getIntent().getIntExtra("key_activity_param_1", Platform.AVF.f31561ua);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.avf_bg));
    }

    public final void setPlatform(int i) {
        this.f29338x = i;
    }

    /* renamed from: a */
    public static final void m14182a(AVFMainActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.startActivity(AVFSearchActivity.Companion.m14135a(this$0, this$0.getPlatform()));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.avf_bottom_navigation_bar));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.avf_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.drawable.avf_bottom_navigation_item_bg, null));
        if (this.f29338x == Platform.AVF.f31561ua) {
            return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.avfan.main.AVFMainActivity$initBottomTabs$1
                @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
                @NotNull
                /* renamed from: c */
                public Fragment mo9278c() {
                    return AVFCategoryListFragment.f29321ea.m14202a();
                }
            }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.avfan.main.AVFMainActivity$initBottomTabs$2
                @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
                @NotNull
                /* renamed from: c */
                public Fragment mo9278c() {
                    return AVFYuanChuangFragment.f29467fa.m14070a();
                }
            }});
        }
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.avfan.main.AVFMainActivity$initBottomTabs$3
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return TJJHomeFragment.f31442fa.m10877a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.avfan.main.AVFMainActivity$initBottomTabs$4
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return TJJFenLeiFragment.f31439fa.m10888a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.avfan.main.AVFMainActivity$initBottomTabs$5
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return TJJStyleFragment.f31445fa.m10868a();
            }
        }});
    }
}
