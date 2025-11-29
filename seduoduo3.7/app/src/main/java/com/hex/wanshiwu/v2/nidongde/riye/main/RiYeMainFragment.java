package com.hex.wanshiwu.v2.nidongde.riye.main;

import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.riye.category.RiYeCategoryFragment;
import com.hex.wanshiwu.v2.nidongde.riye.search.RiYeSearchActivity;
import com.hex.wanshiwu.v2.nidongde.riye.video.RiYeVideosFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: RiYeMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.main.RiYeMainFragment */
/* loaded from: classes2.dex */
public final class RiYeMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31192ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<Pair<String, Integer>> f31193fa = new ArrayList();

    /* renamed from: ga */
    public FragmentStateAdapter f31194ga;

    /* compiled from: RiYeMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.riye.main.RiYeMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RiYeMainFragment m11446a() {
            return new RiYeMainFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        super.mo9255Ja();
        View R = m38794R();
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m11455Na();
        m11453Pa();
        m11454Oa();
        m11452Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        List<Pair<String, Integer>> TABS = AppConst.RiYeConfig.f28904f;
        Intrinsics.m3926b(TABS, "TABS");
        for (Pair<String, Integer> it : TABS) {
            List<Pair<String, Integer>> list = this.f31193fa;
            Intrinsics.m3926b(it, "it");
            list.add(it);
        }
    }

    /* renamed from: Na */
    public final void m11455Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.y.c.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RiYeMainFragment.m11450a(RiYeMainFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.y.c.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RiYeMainFragment.m11448b(RiYeMainFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m11454Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31194ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31194ga;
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

    /* renamed from: Pa */
    public final void m11453Pa() {
        this.f31194ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.riye.main.RiYeMainFragment$initViewPagerAdapter$1
            {
                super(RiYeMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = RiYeMainFragment.this.f31193fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                List list3;
                List list4;
                list = RiYeMainFragment.this.f31193fa;
                Object obj = ((Pair) list.get(i)).second;
                Intrinsics.m3926b(obj, "channels[position].second");
                if (((Number) obj).intValue() < 0) {
                    RiYeCategoryFragment.Companion companion = RiYeCategoryFragment.f31183fa;
                    list4 = RiYeMainFragment.this.f31193fa;
                    Object obj2 = ((Pair) list4.get(i)).first;
                    Intrinsics.m3926b(obj2, "channels[position].first");
                    return companion.m11479a((String) obj2);
                }
                RiYeVideosFragment.Companion companion2 = RiYeVideosFragment.f31205fa;
                StringBuilder sb = new StringBuilder();
                list2 = RiYeMainFragment.this.f31193fa;
                sb.append(((Pair) list2.get(i)).first);
                sb.append(',');
                list3 = RiYeMainFragment.this.f31193fa;
                sb.append(((Pair) list3.get(i)).second);
                return companion2.m11389a(sb.toString());
            }
        };
    }

    /* renamed from: Qa */
    public final void m11452Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.you_shou_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new RiYeMainFragment$initViewPagerIndicator$1(this));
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

    /* renamed from: a */
    public static final void m11450a(RiYeMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m11448b(RiYeMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        RiYeSearchActivity.Companion companion = RiYeSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m11445a(Ca));
    }
}
