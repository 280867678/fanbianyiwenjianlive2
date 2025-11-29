package com.hex.wanshiwu.v2.nidongde.p354cl.main;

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
import com.hex.wanshiwu.v2.nidongde.lsj.search.LSJSearchActivity;
import com.hex.wanshiwu.v2.nidongde.p354cl.video.CLVideoFragment;
import com.hex.wanshiwu.v2.nidongde.p354cl.video.CLVideoWithCategoryFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: CLMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.cl.main.CLMainTabFragment */
/* loaded from: classes2.dex */
public final class CLMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29533ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f29534fa;
    @NotNull

    /* renamed from: ga */
    public final ArrayList<String> f29535ga = CollectionsKt__CollectionsKt.m4210a((Object[]) new String[]{"%E6%94%BE%E6%98%A0%E5%8E%85", "%E6%96%B0%E7%89%87%E5%8C%BA", "%E6%8E%A8%E8%8D%90", "%E7%83%AD%E9%97%A8"});

    /* compiled from: CLMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.cl.main.CLMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final CLMainTabFragment m13941a() {
            return new CLMainTabFragment();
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.lsg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m13950Na();
        m13948Pa();
        m13949Oa();
        m13947Qa();
    }

    /* renamed from: Na */
    public final void m13950Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.e.a.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CLMainTabFragment.m13945a(CLMainTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.e.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CLMainTabFragment.m13943b(CLMainTabFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m13949Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f29534fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f29534fa;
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
    public final void m13948Pa() {
        this.f29534fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.cl.main.CLMainTabFragment$initViewPagerAdapter$1
            {
                super(CLMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                ArrayList arrayList;
                arrayList = CLMainTabFragment.this.f29535ga;
                return arrayList.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                ArrayList arrayList;
                ArrayList arrayList2;
                ArrayList arrayList3;
                ArrayList arrayList4;
                arrayList = CLMainTabFragment.this.f29535ga;
                if (!Intrinsics.m3933a(arrayList.get(i), (Object) "%E7%83%AD%E9%97%A8")) {
                    arrayList3 = CLMainTabFragment.this.f29535ga;
                    if (!Intrinsics.m3933a(arrayList3.get(i), (Object) "%E6%8E%A8%E8%8D%90")) {
                        CLVideoWithCategoryFragment.Companion companion = CLVideoWithCategoryFragment.f29541fa;
                        arrayList4 = CLMainTabFragment.this.f29535ga;
                        Object obj = arrayList4.get(i);
                        Intrinsics.m3926b(obj, "navInfoData[position]");
                        return companion.m13912a((String) obj);
                    }
                }
                CLVideoFragment.Companion companion2 = CLVideoFragment.f29536fa;
                arrayList2 = CLMainTabFragment.this.f29535ga;
                Object obj2 = arrayList2.get(i);
                Intrinsics.m3926b(obj2, "navInfoData[position]");
                return companion2.m13929a((String) obj2, "");
            }
        };
    }

    /* renamed from: Qa */
    public final void m13947Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.lsg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new CLMainTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m13945a(CLMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m13943b(CLMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        LSJSearchActivity.Companion companion = LSJSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m12500a(Ca, Platform.CL.f31561ua));
    }
}
