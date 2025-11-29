package com.hex.wanshiwu.v2.nidongde.p357hg.shouye;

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
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGChannelModel;
import com.hex.wanshiwu.v2.nidongde.p357hg.search.HGSearchActivity;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: HGShouYeTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.shouye.HGShouYeTabFragment */
/* loaded from: classes2.dex */
public final class HGShouYeTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29893ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f29894fa;
    @NotNull

    /* renamed from: ga */
    public final List<HGChannelModel> f29895ga = CollectionsKt__CollectionsKt.m4205c(new HGChannelModel(true, -1, "精选", 2));

    /* compiled from: HGShouYeTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.shouye.HGShouYeTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HGShouYeTabFragment m13469a(@NotNull ArrayList<HGChannelModel> params) {
            Intrinsics.m3923c(params, "params");
            HGShouYeTabFragment hGShouYeTabFragment = new HGShouYeTabFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", params);
            hGShouYeTabFragment.m38703m(bundle);
            return hGShouYeTabFragment;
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
        m13478Na();
        m13476Pa();
        m13477Oa();
        m13475Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        List<HGChannelModel> list = this.f29895ga;
        ArrayList parcelableArrayList = m38812Da().getParcelableArrayList("key_activity_param_1");
        Intrinsics.m3934a(parcelableArrayList);
        Intrinsics.m3926b(parcelableArrayList, "requireArguments().getParcelableArrayList<HGChannelModel>(AppConst.KEY_ACTIVITY_PARAM_1)!!");
        ArrayList arrayList = new ArrayList();
        for (Object obj : parcelableArrayList) {
            HGChannelModel hGChannelModel = (HGChannelModel) obj;
            if (hGChannelModel.getHasSelection() != null && hGChannelModel.getHasSelection().booleanValue() && !Intrinsics.m3933a((Object) hGChannelModel.getName(), (Object) "付费专区") && !Intrinsics.m3933a((Object) hGChannelModel.getName(), (Object) "黄瓜合作机构")) {
                arrayList.add(obj);
            }
        }
        list.addAll(arrayList);
    }

    /* renamed from: Na */
    public final void m13478Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.i.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HGShouYeTabFragment.m13473a(HGShouYeTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.i.d.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HGShouYeTabFragment.m13471b(HGShouYeTabFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m13477Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f29894fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f29894fa;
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
    public final void m13476Pa() {
        this.f29894fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.hg.shouye.HGShouYeTabFragment$initViewPagerAdapter$1
            {
                super(HGShouYeTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = HGShouYeTabFragment.this.f29895ga;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                HGShouYeTabContentFragment.Companion companion = HGShouYeTabContentFragment.f29888fa;
                list = HGShouYeTabFragment.this.f29895ga;
                int id = ((HGChannelModel) list.get(i)).getId();
                list2 = HGShouYeTabFragment.this.f29895ga;
                return companion.m13479a(id, ((HGChannelModel) list2.get(i)).getName());
            }
        };
    }

    /* renamed from: Qa */
    public final void m13475Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.hg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new HGShouYeTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m13473a(HGShouYeTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m13471b(HGShouYeTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        HGSearchActivity.Companion companion = HGSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m13521a(Ca));
    }
}
