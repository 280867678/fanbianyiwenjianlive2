package com.hex.wanshiwu.v2.nidongde.manmanlu.main;

import android.os.Bundle;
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
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.manmanlu.comics.ManManLuComicsFragment;
import com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.yingtao.search.YTSearchActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: ManManLuMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.main.ManManLuMainTabFragment */
/* loaded from: classes2.dex */
public final class ManManLuMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30963ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f30964fa;
    @NotNull

    /* renamed from: ga */
    public final List<Pair<String, Integer>> f30965ga = new ArrayList();

    /* renamed from: ha */
    public int f30966ha = Platform.ManManLu.f31561ua;

    /* compiled from: ManManLuMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.main.ManManLuMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ManManLuMainTabFragment m11978a(int i) {
            ManManLuMainTabFragment manManLuMainTabFragment = new ManManLuMainTabFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            manManLuMainTabFragment.m38703m(bundle);
            return manManLuMainTabFragment;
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m11988Na();
        m11986Pa();
        m11987Oa();
        m11985Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f30966ha = j.getInt("key_activity_param_1", Platform.ManManLu.f31561ua);
            this.f30965ga.clear();
            this.f30965ga.addAll(ManManLuHandler.f30967a.m11971b());
        }
    }

    /* renamed from: Na */
    public final void m11988Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.s.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ManManLuMainTabFragment.m11983a(ManManLuMainTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.s.c.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ManManLuMainTabFragment.m11981b(ManManLuMainTabFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m11987Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f30964fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f30964fa;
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
    public final void m11986Pa() {
        this.f30964fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.manmanlu.main.ManManLuMainTabFragment$initViewPagerAdapter$1
            {
                super(ManManLuMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = ManManLuMainTabFragment.this.f30965ga;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                int i2;
                List list;
                ManManLuComicsFragment.Companion companion = ManManLuComicsFragment.f30951fa;
                i2 = ManManLuMainTabFragment.this.f30966ha;
                list = ManManLuMainTabFragment.this.f30965ga;
                Object obj = ((Pair) list.get(i)).second;
                Intrinsics.m3926b(obj, "channels[position].second");
                return companion.m12016a(i2, ((Number) obj).intValue());
            }
        };
    }

    /* renamed from: Qa */
    public final void m11985Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.hg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new ManManLuMainTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m11983a(ManManLuMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m11981b(ManManLuMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        YTSearchActivity.Companion companion = YTSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m9591a(Ca));
    }
}
