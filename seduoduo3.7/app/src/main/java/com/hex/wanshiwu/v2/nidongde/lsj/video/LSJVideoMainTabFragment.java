package com.hex.wanshiwu.v2.nidongde.lsj.video;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;

import java.util.ArrayList;
import java.util.List;
import kotlin.Tuples;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: LSJVideoMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideoMainTabFragment */
/* loaded from: classes2.dex */
public final class LSJVideoMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30589ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f30590fa;

    /* renamed from: ha */
    public FragmentStateAdapter f30592ha;

    /* renamed from: ia */
    public int f30593ia;
    @NotNull

    /* renamed from: ga */
    public final List<Tuples<String, Integer>> f30591ga = new ArrayList();
    @NotNull

    /* renamed from: ja */
    public String f30594ja = "";

    /* compiled from: LSJVideoMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideoMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LSJVideoMainTabFragment m12437a(int i, @NotNull String title) {
            Intrinsics.m3923c(title, "title");
            LSJVideoMainTabFragment lSJVideoMainTabFragment = new LSJVideoMainTabFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_3", title);
            lSJVideoMainTabFragment.m38703m(bundle);
            return lSJVideoMainTabFragment;
        }
    }

    public LSJVideoMainTabFragment() {
        String simpleName = LSJVideoMainTabFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "LSJVideoMainTabFragment::class.java.simpleName");
        this.f30590fa = simpleName;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lsj_main_tab;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m12446Na();
        this.f30591ga.add(new Tuples<>("最新", 1));
        this.f30591ga.add(new Tuples<>("最热", 2));
        m12444Pa();
        m12445Oa();
        m12443Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f30593ia = j.getInt("key_activity_param_1");
            String string = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f30594ja = string;
        }
    }

    /* renamed from: Na */
    public final void m12446Na() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.lsj_tool_bar)).setBackgroundResource(R.color.lsg_bg);
        View R2 = m38794R();
        ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.p.f.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LSJVideoMainTabFragment.m12441a(LSJVideoMainTabFragment.this, view2);
            }
        });
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setText(this.f30594ja);
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
    }

    /* renamed from: Oa */
    public final void m12445Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f30592ha;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f30592ha;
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
    public final void m12444Pa() {
        this.f30592ha = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideoMainTabFragment$initViewPagerAdapter$1
            {
                super(LSJVideoMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = LSJVideoMainTabFragment.this.f30591ga;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                int i2;
                List list;
                LSJVideosFragment.Companion companion = LSJVideosFragment.f30599fa;
                i2 = LSJVideoMainTabFragment.this.f30593ia;
                list = LSJVideoMainTabFragment.this.f30591ga;
                return companion.m12420a("LSJ_CATEGORY_DETAIL_TYPE", i2, ((Number) ((Tuples) list.get(i)).m4419e()).intValue());
            }
        };
    }

    /* renamed from: Qa */
    public final void m12443Qa() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new LSJVideoMainTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m12441a(LSJVideoMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }
}
