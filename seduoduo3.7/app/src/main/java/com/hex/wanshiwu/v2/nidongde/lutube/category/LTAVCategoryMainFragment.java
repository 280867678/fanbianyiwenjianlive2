package com.hex.wanshiwu.v2.nidongde.lutube.category;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: LTAVCategoryMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTAVCategoryMainFragment */
/* loaded from: classes2.dex */
public final class LTAVCategoryMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30638ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f30639fa;
    @NotNull

    /* renamed from: ga */
    public final ArrayList<String> f30640ga = CollectionsKt__CollectionsKt.m4210a((Object[]) new String[]{"女优列表", "AV分类"});

    /* renamed from: ha */
    public boolean f30641ha = true;

    /* renamed from: ia */
    public int f30642ia;

    /* compiled from: LTAVCategoryMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTAVCategoryMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LTAVCategoryMainFragment m12375a(int i) {
            LTAVCategoryMainFragment lTAVCategoryMainFragment = new LTAVCategoryMainFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            lTAVCategoryMainFragment.m38703m(bundle);
            return lTAVCategoryMainFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_main;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m12382Oa();
        m12383Na();
        m12381Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f30642ia = j.getInt("key_activity_param_platform");
            this.f30641ha = LTPlatformUtil.m12243a(this.f30642ia);
        }
    }

    /* renamed from: Na */
    public final void m12383Na() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f30639fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f30639fa;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.mo8888b());
            } else {
                Intrinsics.m3918f("pagerAdapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("pagerAdapter");
            throw null;
        }
    }

    /* renamed from: Oa */
    public final void m12382Oa() {
        this.f30639fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.lutube.category.LTAVCategoryMainFragment$initViewPagerAdapter$1
            {
                super(LTAVCategoryMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                ArrayList arrayList;
                arrayList = LTAVCategoryMainFragment.this.f30640ga;
                return arrayList.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                int i2;
                int i3;
                if (i == 0) {
                    LTAVActorListFragment.Companion companion = LTAVActorListFragment.f30633fa;
                    i3 = LTAVCategoryMainFragment.this.f30642ia;
                    return companion.m12384a(i3);
                }
                LTCategoryListFragment.Companion companion2 = LTCategoryListFragment.f30664fa;
                i2 = LTAVCategoryMainFragment.this.f30642ia;
                return companion2.m12345a(i2);
            }
        };
    }

    /* renamed from: Pa */
    public final void m12381Pa() {
        View view_pager = null;
        if (!this.f30641ha) {
            View R = m38794R();
            ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.nana_action_bar_bg);
        }
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new LTAVCategoryMainFragment$initViewPagerIndicator$1(this));
        View R2 = m38794R();
        ((MagicIndicator) (R2 == null ? null : R2.findViewById(C5413R.C5417id.title_indicator))).setNavigator(commonNavigator);
        View R3 = m38794R();
        View title_indicator = R3 == null ? null : R3.findViewById(C5413R.C5417id.title_indicator);
        Intrinsics.m3926b(title_indicator, "title_indicator");
        MagicIndicator magicIndicator = (MagicIndicator) title_indicator;
        View R4 = m38794R();
        if (R4 != null) {
            view_pager = R4.findViewById(C5413R.C5417id.view_pager);
        }
        Intrinsics.m3926b(view_pager, "view_pager");
        ViewPagerIndicatorExt.m14721a(magicIndicator, (ViewPager2) view_pager);
    }
}
