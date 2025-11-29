package com.hex.wanshiwu.v2.nidongde.bale.category;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLCategory;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: BLCategoryTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.category.BLCategoryTabFragment */
/* loaded from: classes2.dex */
public final class BLCategoryTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29482ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<BLCategory> f29483fa = new ArrayList();
    @NotNull

    /* renamed from: ga */
    public String f29484ga = "";
    @NotNull

    /* renamed from: ha */
    public String f29485ha = "";

    /* renamed from: ia */
    public FragmentStateAdapter f29486ia;

    /* renamed from: ja */
    public int f29487ja;

    /* compiled from: BLCategoryTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.bale.category.BLCategoryTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final BLCategoryTabFragment m14049a(@NotNull String tagId, @NotNull String sortId, @NotNull ArrayList<BLCategory> sortIds) {
            Intrinsics.m3923c(tagId, "tagId");
            Intrinsics.m3923c(sortId, "sortId");
            Intrinsics.m3923c(sortIds, "sortIds");
            BLCategoryTabFragment bLCategoryTabFragment = new BLCategoryTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", tagId);
            bundle.putString("key_activity_param_2", sortId);
            bundle.putParcelableArrayList("key_activity_param_3", sortIds);
            bLCategoryTabFragment.m38703m(bundle);
            return bLCategoryTabFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_bl_videos_main;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m14057Oa();
        m14058Na();
        m14055Qa();
        m14056Pa();
        m14054Ra();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("key_activity_param_1", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_1, \"\")");
            this.f29484ga = string;
            String string2 = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f29485ha = string2;
            this.f29483fa.clear();
            List<BLCategory> list = this.f29483fa;
            ArrayList parcelableArrayList = j.getParcelableArrayList("key_activity_param_3");
            Intrinsics.m3934a(parcelableArrayList);
            Intrinsics.m3926b(parcelableArrayList, "getParcelableArrayList(AppConst.KEY_ACTIVITY_PARAM_3)!!");
            list.addAll(parcelableArrayList);
        }
    }

    /* renamed from: Na */
    public final void m14058Na() {
        int i = 0;
        for (Object obj : this.f29483fa) {
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.m4206c();
                throw null;
            } else if (Intrinsics.m3933a((Object) String.valueOf(((BLCategory) obj).getId()), (Object) this.f29485ha)) {
                this.f29487ja = i;
            }
        }
    }

    /* renamed from: Oa */
    public final void m14057Oa() {
        View R = m38794R();
        (R == null ? null : R.findViewById(C5413R.C5417id.search_container)).setVisibility(8);
    }

    /* renamed from: Pa */
    public final void m14056Pa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f29486ia;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f29486ia;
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

    /* renamed from: Qa */
    public final void m14055Qa() {
        this.f29486ia = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.bale.category.BLCategoryTabFragment$initViewPagerAdapter$1
            {
                super(BLCategoryTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = BLCategoryTabFragment.this.f29483fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                String str;
                List list;
                BLCategoryVideosFragment.Companion companion = BLCategoryVideosFragment.f29488fa;
                str = BLCategoryTabFragment.this.f29484ga;
                list = BLCategoryTabFragment.this.f29483fa;
                return companion.m14041a(str, String.valueOf(((BLCategory) list.get(i)).getId()));
            }
        };
    }

    /* renamed from: Ra */
    public final void m14054Ra() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new BLCategoryTabFragment$initViewPagerIndicator$1(this));
        View R = m38794R();
        View view = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setNavigator(commonNavigator);
        View R2 = m38794R();
        View title_indicator = R2 == null ? null : R2.findViewById(C5413R.C5417id.title_indicator);
        Intrinsics.m3926b(title_indicator, "title_indicator");
        MagicIndicator magicIndicator = (MagicIndicator) title_indicator;
        View R3 = m38794R();
        View view_pager = R3 == null ? null : R3.findViewById(C5413R.C5417id.view_pager);
        Intrinsics.m3926b(view_pager, "view_pager");
        ViewPagerIndicatorExt.m14721a(magicIndicator, (ViewPager2) view_pager);
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.view_pager);
        }
        ((ViewPager2) view).setCurrentItem(this.f29487ja);
    }
}
