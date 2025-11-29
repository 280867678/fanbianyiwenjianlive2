package com.hex.wanshiwu.v2.nidongde.p363mt.main;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.p363mt.actor.MTActorsFragment;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.MTApi;
import com.hex.wanshiwu.v2.nidongde.p363mt.video.MTVideosMainFragment;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MTMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.main.MTMainActivity */
/* loaded from: classes2.dex */
public final class MTMainActivity extends AbsBottomNavigationActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: w */
    public int f31023w;

    /* compiled from: MTMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.mt.main.MTMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11884a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, MTMainActivity.class);
            intent.putExtra("key_activity_param_platform", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.mm_default_bg_color));
        bnv.setItemTextColor(AppCompatResources.m42476b(this, R.color.xj_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.color.mm_default_bg_color, null));
        return m11885b(this.f31023w);
    }

    /* renamed from: b */
    public final List<BottomNavigationTab> m11885b(final int i) {
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.mt.main.MTMainActivity$internalBuildTabs$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(R.string.lt_nav_tab_index_title, R.drawable.lt_tab_gc_selector);
            }

            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return MTVideosMainFragment.f31041ea.m11827a(i);
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.mt.main.MTMainActivity$internalBuildTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return MTActorsFragment.f31012fa.m11892a();
            }
        }});
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
        MTApi.Companion companion = MTApi.f31015a;
        String API_URL = AppConst.MTConfig.f28850a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m11887a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: i */
    public void mo9882i() {
        super.mo9882i();
        this.f31023w = getIntent().getIntExtra("key_activity_param_platform", 0);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }
}
