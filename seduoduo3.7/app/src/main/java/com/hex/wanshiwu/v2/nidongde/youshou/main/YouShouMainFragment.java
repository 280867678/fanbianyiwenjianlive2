package com.hex.wanshiwu.v2.nidongde.youshou.main;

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
import com.hex.wanshiwu.v2.nidongde.youshou.category.YouShouCategoryFragment;
import com.hex.wanshiwu.v2.nidongde.youshou.search.YouShouSearchActivity;
import com.hex.wanshiwu.v2.nidongde.youshou.video.YouShouVideosFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: YouShouMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.main.YouShouMainFragment */
/* loaded from: classes2.dex */
public final class YouShouMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32093ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<String> f32094fa = new ArrayList();

    /* renamed from: ga */
    public FragmentStateAdapter f32095ga;

    /* compiled from: YouShouMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.main.YouShouMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YouShouMainFragment m9494a() {
            return new YouShouMainFragment();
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
        m9503Na();
        m9501Pa();
        m9502Oa();
        m9500Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        List<String> TABS = AppConst.YouShouConfig.f28996g;
        Intrinsics.m3926b(TABS, "TABS");
        for (String it : TABS) {
            List<String> list = this.f32094fa;
            Intrinsics.m3926b(it, "it");
            list.add(it);
        }
    }

    /* renamed from: Na */
    public final void m9503Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.R.b.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YouShouMainFragment.m9498a(YouShouMainFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.R.b.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YouShouMainFragment.m9496b(YouShouMainFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m9502Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f32095ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f32095ga;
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
    public final void m9501Pa() {
        this.f32095ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.youshou.main.YouShouMainFragment$initViewPagerAdapter$1
            {
                super(YouShouMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = YouShouMainFragment.this.f32094fa;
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
                list = YouShouMainFragment.this.f32094fa;
                if (!Intrinsics.m3933a(list.get(i), (Object) "%E7%B2%BE%E9%80%89")) {
                    list3 = YouShouMainFragment.this.f32094fa;
                    if (!Intrinsics.m3933a(list3.get(i), (Object) "%E7%83%AD%E9%97%A8")) {
                        YouShouVideosFragment.Companion companion = YouShouVideosFragment.f32109fa;
                        list4 = YouShouMainFragment.this.f32094fa;
                        return companion.m9423a((String) list4.get(i));
                    }
                }
                YouShouCategoryFragment.Companion companion2 = YouShouCategoryFragment.f32085fa;
                list2 = YouShouMainFragment.this.f32094fa;
                return companion2.m9512a((String) list2.get(i));
            }
        };
    }

    /* renamed from: Qa */
    public final void m9500Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.you_shou_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new YouShouMainFragment$initViewPagerIndicator$1(this));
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
    public static final void m9498a(YouShouMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m9496b(YouShouMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        YouShouSearchActivity.Companion companion = YouShouSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m9493a(Ca));
    }
}
