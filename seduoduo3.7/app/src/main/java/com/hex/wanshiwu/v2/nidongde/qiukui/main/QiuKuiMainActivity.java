package com.hex.wanshiwu.v2.nidongde.qiukui.main;

import android.app.Activity;
import android.content.Intent;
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
import com.hex.wanshiwu.v2.nidongde.qiukui.api.QiuKuiApi;
import com.hex.wanshiwu.v2.nidongde.qiukui.category.QiuKuiCategoryListFragment;
import com.hex.wanshiwu.v2.nidongde.qiukui.hot.QiuKuiHotFragment;
import com.hex.wanshiwu.v2.nidongde.qiukui.index.QiuKuiIndexFragment;
import com.hex.wanshiwu.v2.nidongde.qiukui.search.QiuKuiSearchActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiuKuiMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.main.QiuKuiMainActivity */
/* loaded from: classes2.dex */
public final class QiuKuiMainActivity extends AbsBottomNavigationWithToolBarActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: x */
    public Platform f31117x = Platform.CM;

    /* compiled from: QiuKuiMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.main.QiuKuiMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11641a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, QiuKuiMainActivity.class);
            intent.putExtra("key_activity_param_platform", i);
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
        toolBarContainer.setBackgroundColor(getResources().getColor(R.color.qk_toolbar));
        titleView.setTextColor(getResources().getColor(R.color.white));
        navBackView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView = (ImageView) toolBarContainer.findViewById(R.id.nav_search);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.white)));
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.w.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QiuKuiMainActivity.m11642a(QiuKuiMainActivity.this, view);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
        QiuKuiApi.Companion companion = QiuKuiApi.f31085a;
        String API_URL = AppConst.CMConfig.f28767a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m11703a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: i */
    public void mo9882i() {
        super.mo9882i();
        Platform a = Platform.m10779a(getIntent().getIntExtra("key_activity_param_platform", Platform.CM.f31561ua));
        Intrinsics.m3926b(a, "of(intent.getIntExtra(KEY_ACTIVITY_PARAM_PLATFORM, Platform.CM.type))");
        this.f31117x = a;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.qk_toolbar));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationWithToolBarActivity
    /* renamed from: j */
    public void mo11139j() {
        this.f29024w = "草莓视频";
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
    public final void onReceiveChangeToCategoryEvent(@NotNull QiuKuiChangeToCategoryEvent event) {
        Intrinsics.m3923c(event, "event");
        this.f29021v.setSelectedItemId(R.drawable.qk_tab_fenlei_selector);
    }

    /* renamed from: a */
    public static final void m11642a(QiuKuiMainActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.startActivity(QiuKuiSearchActivity.Companion.m11640a(this$0, this$0.f31117x.f31561ua));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.qk_bottom_navigation_color));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.qk_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.drawable.qk_bottom_navigation_item_bg, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.qiukui.main.QiuKuiMainActivity$initBottomTabs$1
            {
                super(R.string.aiqu_nav_tab_index_title, R.drawable.qk_tab_index_selector);
            }

            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                Platform platform;
                QiuKuiIndexFragment.Companion companion = QiuKuiIndexFragment.f31110ea;
                platform = QiuKuiMainActivity.this.f31117x;
                return companion.m11643a(platform);
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.qiukui.main.QiuKuiMainActivity$initBottomTabs$2
            {
                super(R.string.aiqu_nav_tab_hot_title, R.drawable.qk_tab_tuijian_selector);
            }

            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                Platform platform;
                QiuKuiHotFragment.Companion companion = QiuKuiHotFragment.f31104fa;
                platform = QiuKuiMainActivity.this.f31117x;
                return companion.m11661a(platform);
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.qiukui.main.QiuKuiMainActivity$initBottomTabs$3
            {
                super(R.string.aiqu_nav_tab_collection_title, R.drawable.qk_tab_fenlei_selector);
            }

            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                Platform platform;
                QiuKuiCategoryListFragment.Companion companion = QiuKuiCategoryListFragment.f31094ea;
                platform = QiuKuiMainActivity.this.f31117x;
                return companion.m11671a(platform);
            }
        }});
    }
}
