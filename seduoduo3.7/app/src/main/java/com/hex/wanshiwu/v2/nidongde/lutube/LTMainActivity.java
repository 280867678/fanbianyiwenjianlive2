package com.hex.wanshiwu.v2.nidongde.lutube;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.category.LTAVCategoryMainFragment;
import com.hex.wanshiwu.v2.nidongde.lutube.category.LTCategoryListFragment;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.lutube.video.LTVideosMainFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LTMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.LTMainActivity */
/* loaded from: classes2.dex */
public final class LTMainActivity extends AbsBottomNavigationActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: w */
    public int f30605w;

    /* renamed from: x */
    public boolean f30606x = true;

    /* compiled from: LTMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.LTMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12418a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, LTMainActivity.class);
            intent.putExtra("key_activity_param_platform", i);
            return intent;
        }
    }

    /* compiled from: LTMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.LTMainActivity$WhenMappings */
    /* loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f30607a;

        static {
            int[] iArr = new int[Platform.values().length];
            iArr[Platform.LuTubeAv.ordinal()] = 1;
            iArr[Platform.NaNaAv.ordinal()] = 2;
            f30607a = iArr;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        Resources resources = getResources();
        boolean z = this.f30606x;
        int i = R.color.mm_default_bg_color;
        bnv.setBackgroundColor(resources.getColor(z ? R.color.mm_default_bg_color : R.color.nana_action_bar_bg));
        bnv.setItemTextColor(AppCompatResources.m42476b(this, this.f30606x ? R.color.xj_bottom_tab_text_color_selector : R.color.nana_bottom_tab_text_color_selector));
        Resources resources2 = getResources();
        if (!this.f30606x) {
            i = R.color.nana_action_bar_bg;
        }
        bnv.setItemBackground(ResourcesCompat.m40076a(resources2, i, null));
        return m12419b(this.f30605w);
    }

    /* renamed from: b */
    public final List<BottomNavigationTab> m12419b(final int i) {
        int i2 = WhenMappings.f30607a[LutubeHandler.f29618a.m13764m().ordinal()];
        final int i3 = R.drawable.lt_tab_category_selector;
        if (i2 == 1 || i2 == 2) {
            BottomNavigationTab[] bottomNavigationTabArr = new BottomNavigationTab[2];
            final int i4 = this.f30606x ? R.drawable.lt_tab_av_selector : R.drawable.nana_tab_av_selector;
            bottomNavigationTabArr[0] = new BottomNavigationTab(i4) { // from class: com.hex.wanshiwu.v2.nidongde.lutube.LTMainActivity$internalBuildTabs$1
                @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
                @NotNull
                /* renamed from: c */
                public Fragment mo9278c() {
                    return LTVideosMainFragment.f30781ea.m12218a(i);
                }
            };
            if (!this.f30606x) {
                i3 = R.drawable.nana_tab_category_selector;
            }
            bottomNavigationTabArr[1] = new BottomNavigationTab(i3) { // from class: com.hex.wanshiwu.v2.nidongde.lutube.LTMainActivity$internalBuildTabs$2
                @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
                @NotNull
                /* renamed from: c */
                public Fragment mo9278c() {
                    return LTAVCategoryMainFragment.f30638ea.m12375a(i);
                }
            };
            return CollectionsKt__CollectionsKt.m4210a((Object[]) bottomNavigationTabArr);
        }
        BottomNavigationTab[] bottomNavigationTabArr2 = new BottomNavigationTab[2];
        final int i5 = this.f30606x ? R.drawable.lt_tab_gc_selector : R.drawable.nana_tab_gc_selector;
        bottomNavigationTabArr2[0] = new BottomNavigationTab(i5) { // from class: com.hex.wanshiwu.v2.nidongde.lutube.LTMainActivity$internalBuildTabs$3
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return LTVideosMainFragment.f30781ea.m12218a(i);
            }
        };
        if (!this.f30606x) {
            i3 = R.drawable.nana_tab_category_selector;
        }
        bottomNavigationTabArr2[1] = new BottomNavigationTab(i3) { // from class: com.hex.wanshiwu.v2.nidongde.lutube.LTMainActivity$internalBuildTabs$4
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return LTCategoryListFragment.f30664fa.m12345a(i);
            }
        };
        return CollectionsKt__CollectionsKt.m4210a((Object[]) bottomNavigationTabArr2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: i */
    public void mo9882i() {
        super.mo9882i();
        this.f30605w = getIntent().getIntExtra("key_activity_param_platform", 0);
        this.f30606x = LTPlatformUtil.m12243a(this.f30605w);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(this.f30606x ? R.color.white : R.color.nana_action_bar_bg));
        if (this.f30606x) {
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }
}
