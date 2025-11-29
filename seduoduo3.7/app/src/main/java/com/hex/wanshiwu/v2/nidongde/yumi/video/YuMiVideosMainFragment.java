package com.hex.wanshiwu.v2.nidongde.yumi.video;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.yumi.search.YMSearchActivity;

import java.util.List;
import kotlin.Tuples;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: YuMiVideosMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.video.YuMiVideosMainFragment */
/* loaded from: classes2.dex */
public final class YuMiVideosMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32148ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f32149fa;
    @NotNull

    /* renamed from: ga */
    public final List<Tuples<String, String>> f32150ga = CollectionsKt__CollectionsKt.m4207b(new Tuples("推荐", "/rj/index?"), new Tuples("无码", "/rj/area/-1/index?"), new Tuples("国产", "/rj/area/2/index?"));

    /* compiled from: YuMiVideosMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.video.YuMiVideosMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YuMiVideosMainFragment m9310a() {
            return new YuMiVideosMainFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m9319Na();
        m9317Pa();
        m9318Oa();
        m9316Qa();
    }

    /* renamed from: Na */
    public final void m9319Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.S.c.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YuMiVideosMainFragment.m9314a(YuMiVideosMainFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.S.c.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YuMiVideosMainFragment.m9312b(YuMiVideosMainFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m9318Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f32149fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f32149fa;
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
    public final void m9317Pa() {
        this.f32149fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.yumi.video.YuMiVideosMainFragment$initViewPagerAdapter$1
            {
                super(YuMiVideosMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = YuMiVideosMainFragment.this.f32150ga;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                YuMiVideosFragment.Companion companion = YuMiVideosFragment.f32143fa;
                list = YuMiVideosMainFragment.this.f32150ga;
                list2 = YuMiVideosMainFragment.this.f32150ga;
                return companion.m9320a((String) ((Tuples) list.get(i)).m4419e(), (String) ((Tuples) list2.get(i)).m4420d());
            }
        };
    }

    /* renamed from: Qa */
    public final void m9316Qa() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new YuMiVideosMainFragment$initViewPagerIndicator$1(this));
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
    public static final void m9314a(YuMiVideosMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m9312b(YuMiVideosMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        YMSearchActivity.Companion companion = YMSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m9365a(Ca));
    }
}
