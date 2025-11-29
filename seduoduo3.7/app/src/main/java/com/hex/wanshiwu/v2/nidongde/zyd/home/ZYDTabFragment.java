package com.hex.wanshiwu.v2.nidongde.zyd.home;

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
import com.hex.wanshiwu.v2.nidongde.zyd.category.ZYDCategoryFragment;
import com.hex.wanshiwu.v2.nidongde.zyd.search.ZYDSearchActivity;
import com.hex.wanshiwu.v2.nidongde.zyd.video.ZYDVideosFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Tuples;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: ZYDTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.home.ZYDTabFragment */
/* loaded from: classes2.dex */
public final class ZYDTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32192ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<Tuples<String, Boolean>> f32193fa = new ArrayList();

    /* renamed from: ga */
    public FragmentStateAdapter f32194ga;

    /* compiled from: ZYDTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.home.ZYDTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ZYDTabFragment m9244a() {
            return new ZYDTabFragment();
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
        m9254Na();
        m9252Pa();
        m9253Oa();
        m9251Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        List<String> ZYD_HOME_TABS = AppConst.ZYDConfig.f29003e;
        Intrinsics.m3926b(ZYD_HOME_TABS, "ZYD_HOME_TABS");
        for (String str : ZYD_HOME_TABS) {
            this.f32193fa.add(new Tuples<>(str, false));
        }
        List<String> ZYD_CATEGORY_TABS = AppConst.ZYDConfig.f29004f;
        Intrinsics.m3926b(ZYD_CATEGORY_TABS, "ZYD_CATEGORY_TABS");
        for (String str2 : ZYD_CATEGORY_TABS) {
            this.f32193fa.add(new Tuples<>(str2, true));
        }
    }

    /* renamed from: Na */
    public final void m9254Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.U.b.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ZYDTabFragment.m9249a(ZYDTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.U.b.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ZYDTabFragment.m9247b(ZYDTabFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m9253Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f32194ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f32194ga;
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
    public final void m9252Pa() {
        this.f32194ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.zyd.home.ZYDTabFragment$initViewPagerAdapter$1
            {
                super(ZYDTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = ZYDTabFragment.this.f32193fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                List list3;
                list = ZYDTabFragment.this.f32193fa;
                if (((Boolean) ((Tuples) list.get(i)).m4419e()).booleanValue()) {
                    ZYDCategoryFragment.Companion companion = ZYDCategoryFragment.f32189fa;
                    list3 = ZYDTabFragment.this.f32193fa;
                    return companion.m9256a((String) ((Tuples) list3.get(i)).m4420d());
                }
                ZYDVideosFragment.Companion companion2 = ZYDVideosFragment.f32210fa;
                list2 = ZYDTabFragment.this.f32193fa;
                return companion2.m9158a((String) ((Tuples) list2.get(i)).m4420d());
            }
        };
    }

    /* renamed from: Qa */
    public final void m9251Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.hg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new ZYDTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m9249a(ZYDTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m9247b(ZYDTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        ZYDSearchActivity.Companion companion = ZYDSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m9224a(Ca));
    }
}
