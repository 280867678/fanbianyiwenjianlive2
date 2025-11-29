package com.hex.wanshiwu.v2.nidongde.bale.tuijian;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;

import java.util.List;
import kotlin.Tuples;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: BLTuiJianTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.tuijian.BLTuiJianTabFragment */
/* loaded from: classes2.dex */
public final class BLTuiJianTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29513ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<Tuples<String, String>> f29514fa = CollectionsKt__CollectionsKt.m4205c(new Tuples("播放数", "views"), new Tuples("点赞数", "zans"), new Tuples("下载数", "downloads"), new Tuples("评论数", "comments"));

    /* renamed from: ga */
    public FragmentStateAdapter f29515ga;

    /* compiled from: BLTuiJianTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.bale.tuijian.BLTuiJianTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final BLTuiJianTabFragment m13973a() {
            return new BLTuiJianTabFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_bl_tuijian_main;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m13978Oa();
        m13979Na();
        m13977Pa();
    }

    /* renamed from: Na */
    public final void m13979Na() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f29515ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f29515ga;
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
    public final void m13978Oa() {
        this.f29515ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.bale.tuijian.BLTuiJianTabFragment$initViewPagerAdapter$1
            {
                super(BLTuiJianTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = BLTuiJianTabFragment.this.f29514fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                BLTuiJianVideosFragment.Companion companion = BLTuiJianVideosFragment.f29516fa;
                list = BLTuiJianTabFragment.this.f29514fa;
                list2 = BLTuiJianTabFragment.this.f29514fa;
                return companion.m13964a((String) ((Tuples) list.get(i)).m4420d(), (String) ((Tuples) list2.get(i)).m4419e());
            }
        };
    }

    /* renamed from: Pa */
    public final void m13977Pa() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new BLTuiJianTabFragment$initViewPagerIndicator$1(this));
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setNavigator(commonNavigator);
        View R2 = m38794R();
        View title_indicator = R2 == null ? null : R2.findViewById(C5413R.C5417id.title_indicator);
        Intrinsics.m3926b(title_indicator, "title_indicator");
        MagicIndicator magicIndicator = (MagicIndicator) title_indicator;
        View R3 = m38794R();
        if (R3 != null) {
            view_pager = R3.findViewById(C5413R.C5417id.view_pager);
        }
        Intrinsics.m3926b(view_pager, "view_pager");
        ViewPagerIndicatorExt.m14721a(magicIndicator, (ViewPager2) view_pager);
    }
}
