package com.hex.wanshiwu.v2.nidongde.shanque.main;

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
import com.hex.wanshiwu.v2.nidongde.shanque.search.ShanQueSearchActivity;
import com.hex.wanshiwu.v2.nidongde.shanque.video.ShanQueVideoFragment;
import java.util.ArrayList;
import kotlin.Tuples;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: ShanQueMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.main.ShanQueMainTabFragment */
/* loaded from: classes2.dex */
public final class ShanQueMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31291ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f31292fa;

    /* renamed from: ga */
    public ArrayList<Tuples<String, String>> f31293ga;

    /* compiled from: ShanQueMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.main.ShanQueMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ShanQueMainTabFragment m11231a() {
            return new ShanQueMainTabFragment();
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
        m11240Na();
        m11238Pa();
        m11239Oa();
        m11237Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        this.f31293ga = CollectionsKt__CollectionsKt.m4210a((Object[]) new Tuples[]{new Tuples("推荐", "Video.getRecommendVideos"), new Tuples("热门", "Video.getVideoList"), new Tuples("原创", "Video.getOriginalVideo")});
    }

    /* renamed from: Na */
    public final void m11240Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.A.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ShanQueMainTabFragment.m11235a(ShanQueMainTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.A.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ShanQueMainTabFragment.m11233b(ShanQueMainTabFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m11239Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31292fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31292fa;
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
    public final void m11238Pa() {
        this.f31292fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.shanque.main.ShanQueMainTabFragment$initViewPagerAdapter$1
            {
                super(ShanQueMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                ArrayList arrayList;
                arrayList = ShanQueMainTabFragment.this.f31293ga;
                if (arrayList != null) {
                    return arrayList.size();
                }
                Intrinsics.m3918f("navInfoData");
                throw null;
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                ArrayList arrayList;
                ShanQueVideoFragment.Companion companion = ShanQueVideoFragment.f31300fa;
                arrayList = ShanQueMainTabFragment.this.f31293ga;
                if (arrayList != null) {
                    return companion.m11189a("SHAN_QUE_DATE_FROM_DASHBOARD", (String) ((Tuples) arrayList.get(i)).m4419e());
                }
                Intrinsics.m3918f("navInfoData");
                throw null;
            }
        };
    }

    /* renamed from: Qa */
    public final void m11237Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.hg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new ShanQueMainTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m11235a(ShanQueMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m11233b(ShanQueMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        ShanQueSearchActivity.Companion companion = ShanQueSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m11230a(Ca));
    }
}
