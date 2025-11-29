package com.hex.wanshiwu.v2.nidongde.tom.video;

import android.os.Bundle;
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
import com.hex.wanshiwu.v2.nidongde.tom.model.TomCategoryWrapper;
import com.hex.wanshiwu.v2.nidongde.tom.search.TomSearchActivity;
import com.hex.wanshiwu.v2.util.ToastUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: TomVideosTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosTabFragment */
/* loaded from: classes2.dex */
public final class TomVideosTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31479ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f31480fa;
    @NotNull

    /* renamed from: ga */
    public final List<TomCategoryWrapper> f31481ga = new ArrayList();

    /* compiled from: TomVideosTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TomVideosTabFragment m10785a(@NotNull ArrayList<TomCategoryWrapper> data) {
            Intrinsics.m3923c(data, "data");
            TomVideosTabFragment tomVideosTabFragment = new TomVideosTabFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", data);
            tomVideosTabFragment.m38703m(bundle);
            return tomVideosTabFragment;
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
        m10794Na();
        m10792Pa();
        m10793Oa();
        m10791Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        ArrayList parcelableArrayList;
        this.f31481ga.clear();
        Bundle j = m38714j();
        if (!(j == null || (parcelableArrayList = j.getParcelableArrayList("key_activity_param_1")) == null)) {
            this.f31481ga.addAll(parcelableArrayList);
        }
        if (this.f31481ga.isEmpty()) {
            ToastUtil.m8893a("配置获取失败,请稍后尝试");
            m38814Ca().finish();
        }
    }

    /* renamed from: Na */
    public final void m10794Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.E.c.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TomVideosTabFragment.m10789a(TomVideosTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.E.c.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TomVideosTabFragment.m10787b(TomVideosTabFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m10793Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31480fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31480fa;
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
    public final void m10792Pa() {
        this.f31480fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosTabFragment$initViewPagerAdapter$1
            {
                super(TomVideosTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = TomVideosTabFragment.this.f31481ga;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                TomVideosFragment.Companion companion = TomVideosFragment.f31474fa;
                list = TomVideosTabFragment.this.f31481ga;
                return companion.m10796a((TomCategoryWrapper) list.get(i));
            }
        };
    }

    /* renamed from: Qa */
    public final void m10791Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.hg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new TomVideosTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m10789a(TomVideosTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m10787b(TomVideosTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        TomSearchActivity.Companion companion = TomSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m10845a(Ca));
    }
}
