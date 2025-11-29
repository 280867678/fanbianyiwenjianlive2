package com.hex.wanshiwu.v2.nidongde.wqsq.main;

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
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.hex.wanshiwu.v2.nidongde.wqsq.category.WQSQCategoryListFragment;
import com.hex.wanshiwu.v2.nidongde.wqsq.recommend.WQSQRecommendVideoFragment;
import com.hex.wanshiwu.v2.nidongde.wqsq.search.WQSQSearchActivity;
import com.hex.wanshiwu.v2.nidongde.wqsq.video.WQSQVideosFragment;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: WQSQMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.main.WQSQMainTabFragment */
/* loaded from: classes2.dex */
public final class WQSQMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31664ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f31665fa;

    /* renamed from: ga */
    public ArrayList<WQSQNavInfo> f31666ga;

    /* compiled from: WQSQMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.main.WQSQMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WQSQMainTabFragment m10512a(@NotNull ArrayList<WQSQNavInfo> navInfos) {
            Intrinsics.m3923c(navInfos, "navInfos");
            WQSQMainTabFragment wQSQMainTabFragment = new WQSQMainTabFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", navInfos);
            Unit unit = Unit.f40224a;
            wQSQMainTabFragment.m38703m(bundle);
            return wQSQMainTabFragment;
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
        m10521Na();
        m10519Pa();
        m10520Oa();
        m10518Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            ArrayList<WQSQNavInfo> parcelableArrayList = j.getParcelableArrayList("key_activity_param_1");
            Intrinsics.m3934a(parcelableArrayList);
            Intrinsics.m3926b(parcelableArrayList, "getParcelableArrayList(com.hex.wanshiwu.v2.repository.AppConst.KEY_ACTIVITY_PARAM_1)!!");
            this.f31666ga = parcelableArrayList;
        }
    }

    /* renamed from: Na */
    public final void m10521Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.I.c.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WQSQMainTabFragment.m10516a(WQSQMainTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.I.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WQSQMainTabFragment.m10514b(WQSQMainTabFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m10520Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31665fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31665fa;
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
    public final void m10519Pa() {
        this.f31665fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.wqsq.main.WQSQMainTabFragment$initViewPagerAdapter$1
            {
                super(WQSQMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                ArrayList arrayList;
                arrayList = WQSQMainTabFragment.this.f31666ga;
                if (arrayList != null) {
                    return arrayList.size();
                }
                Intrinsics.m3918f("navInfos");
                throw null;
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                ArrayList arrayList;
                ArrayList arrayList2;
                ArrayList arrayList3;
                ArrayList arrayList4;
                ArrayList arrayList5;
                arrayList = WQSQMainTabFragment.this.f31666ga;
                if (arrayList == null) {
                    Intrinsics.m3918f("navInfos");
                    throw null;
                } else if (((WQSQNavInfo) arrayList.get(i)).getType() == 39) {
                    WQSQRecommendVideoFragment.Companion companion = WQSQRecommendVideoFragment.f31668fa;
                    arrayList5 = WQSQMainTabFragment.this.f31666ga;
                    if (arrayList5 != null) {
                        Object obj = arrayList5.get(i);
                        Intrinsics.m3926b(obj, "navInfos[position]");
                        return companion.m10499a((WQSQNavInfo) obj);
                    }
                    Intrinsics.m3918f("navInfos");
                    throw null;
                } else {
                    arrayList2 = WQSQMainTabFragment.this.f31666ga;
                    if (arrayList2 == null) {
                        Intrinsics.m3918f("navInfos");
                        throw null;
                    } else if (((WQSQNavInfo) arrayList2.get(i)).getType() == 9) {
                        WQSQCategoryListFragment.Companion companion2 = WQSQCategoryListFragment.f31657fa;
                        arrayList4 = WQSQMainTabFragment.this.f31666ga;
                        if (arrayList4 != null) {
                            Object obj2 = arrayList4.get(i);
                            Intrinsics.m3926b(obj2, "navInfos[position]");
                            return companion2.m10533a((WQSQNavInfo) obj2);
                        }
                        Intrinsics.m3918f("navInfos");
                        throw null;
                    } else {
                        WQSQVideosFragment.Companion companion3 = WQSQVideosFragment.f31685fa;
                        arrayList3 = WQSQMainTabFragment.this.f31666ga;
                        if (arrayList3 != null) {
                            Object obj3 = arrayList3.get(i);
                            Intrinsics.m3926b(obj3, "navInfos[position]");
                            return companion3.m10439a("DATA_FROM_NAV", (WQSQNavInfo) obj3);
                        }
                        Intrinsics.m3918f("navInfos");
                        throw null;
                    }
                }
            }
        };
    }

    /* renamed from: Qa */
    public final void m10518Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.hg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new WQSQMainTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m10516a(WQSQMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m10514b(WQSQMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        WQSQSearchActivity.Companion companion = WQSQSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m10498a(Ca));
    }
}
