package com.hex.wanshiwu.v2.nidongde.p357hg.main;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGApi;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGChannelModel;
import com.hex.wanshiwu.v2.nidongde.p357hg.shouye.HGShouYeTabFragment;
import com.hex.wanshiwu.v2.nidongde.p357hg.videos.HGVideosTabFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HGMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.main.HGMainActivity */
/* loaded from: classes2.dex */
public final class HGMainActivity extends AbsBottomNavigationActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: w */
    public ArrayList<HGChannelModel> f29878w;

    /* compiled from: HGMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.main.HGMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Intent m13522a(@NotNull Context context, @NotNull ArrayList<HGChannelModel> params) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(params, "params");
            Intent intent = new Intent(context, HGMainActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", params);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull ArrayList<HGChannelModel> arrayList) {
        return Companion.m13522a(context, arrayList);
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.hg_bg));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.hg_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.color.hg_bg, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.hg.main.HGMainActivity$initBottomTabs$1
            {
                super(R.string.hg_nav_tab_index_title, R.drawable.hg_tab_shou_ye_selector);
            }

            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                ArrayList<HGChannelModel> arrayList;
                HGShouYeTabFragment.Companion companion = HGShouYeTabFragment.f29893ea;
                arrayList = HGMainActivity.this.f29878w;
                if (arrayList != null) {
                    return companion.m13469a(arrayList);
                }
                Intrinsics.m3918f("hgChannels");
                throw null;
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.hg.main.HGMainActivity$initBottomTabs$2
            {
                super(R.string.hg_nav_tab_pin_dao_title, R.drawable.hg_tab_pin_dao_selector);
            }

            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                ArrayList<HGChannelModel> arrayList;
                HGVideosTabFragment.Companion companion = HGVideosTabFragment.f29909ea;
                arrayList = HGMainActivity.this.f29878w;
                if (arrayList != null) {
                    return companion.m13442a(arrayList);
                }
                Intrinsics.m3918f("hgChannels");
                throw null;
            }
        }});
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: h */
    public void mo9279h() {
        HGApi.Companion companion = HGApi.f29856a;
        String BASE_URL = AppConst.HGConfig.f28786a;
        Intrinsics.m3926b(BASE_URL, "BASE_URL");
        companion.m13542a(BASE_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: i */
    public void mo9882i() {
        super.mo9882i();
        ArrayList<HGChannelModel> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        Intrinsics.m3934a(parcelableArrayListExtra);
        this.f29878w = parcelableArrayListExtra;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.hg_bg));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }
}
