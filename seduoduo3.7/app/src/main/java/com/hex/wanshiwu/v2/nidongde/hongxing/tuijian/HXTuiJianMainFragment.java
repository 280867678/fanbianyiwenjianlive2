package com.hex.wanshiwu.v2.nidongde.hongxing.tuijian;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: HXTuiJianMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXTuiJianMainFragment */
/* loaded from: classes2.dex */
public final class HXTuiJianMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29968ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f29969fa;

    /* compiled from: HXTuiJianMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXTuiJianMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HXTuiJianMainFragment m13302a() {
            return new HXTuiJianMainFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.hx_tui_jian_main_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        List<BottomNavigationTab> Na = m13308Na();
        m13305a(Na);
        m13307Oa();
        m13304b(Na);
    }

    /* renamed from: Na */
    public final List<BottomNavigationTab> m13308Na() {
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXTuiJianMainFragment$initTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return HXLiveListFragment.f29960fa.m13320a();
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXTuiJianMainFragment$initTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return HXReDianListFragment.f29964fa.m13309a(2);
            }
        }});
    }

    /* renamed from: Oa */
    public final void m13307Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f29969fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f29969fa;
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

    /* renamed from: b */
    public final void m13304b(List<? extends BottomNavigationTab> list) {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setScrollPivotX(0.35f);
        commonNavigator.setAdapter(new HXTuiJianMainFragment$initViewPagerIndicator$1(this, list));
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

    /* renamed from: a */
    public final void m13305a(final List<? extends BottomNavigationTab> list) {
        this.f29969fa = new FragmentStateAdapter(list, this) { // from class: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXTuiJianMainFragment$initViewPagerAdapter$1

            /* renamed from: k */
            public final /* synthetic */ List<BottomNavigationTab> f29970k;
            public final /* synthetic */ HXTuiJianMainFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(this);
                this.this$0 = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                return this.f29970k.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                return this.f29970k.get(i).mo9278c();
            }
        };
    }
}
