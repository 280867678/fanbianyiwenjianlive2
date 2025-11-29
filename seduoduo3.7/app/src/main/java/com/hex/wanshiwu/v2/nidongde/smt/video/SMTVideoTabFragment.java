package com.hex.wanshiwu.v2.nidongde.smt.video;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.smt.category.SMTVideoWithCategoryFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.util.ToastUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: SMTVideoTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideoTabFragment */
/* loaded from: classes2.dex */
public final class SMTVideoTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31355ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f31356fa;
    @NotNull

    /* renamed from: ga */
    public final List<KSTab> f31357ga = new ArrayList();

    /* renamed from: ha */
    public int f31358ha = Platform.SMT.f31561ua;

    /* compiled from: SMTVideoTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideoTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SMTVideoTabFragment m11045a(@NotNull ArrayList<KSTab> navInfoData, int i) {
            Intrinsics.m3923c(navInfoData, "navInfoData");
            SMTVideoTabFragment sMTVideoTabFragment = new SMTVideoTabFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", navInfoData);
            bundle.putInt("key_activity_param_2", i);
            sMTVideoTabFragment.m38703m(bundle);
            return sMTVideoTabFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_smt_video_tab;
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
        m11051Oa();
        m11052Na();
        m11050Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        this.f31357ga.clear();
        Bundle j = m38714j();
        if (j != null) {
            ArrayList parcelableArrayList = j.getParcelableArrayList("key_activity_param_1");
            Intrinsics.m3934a(parcelableArrayList);
            Intrinsics.m3926b(parcelableArrayList, "getParcelableArrayList<KSTab>(AppConst.KEY_ACTIVITY_PARAM_1)!!");
            this.f31358ha = j.getInt("key_activity_param_2");
            ArrayList<KSTab> arrayList = new ArrayList();
            Iterator it = parcelableArrayList.iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt__StringsKt.m3696a((CharSequence) ((KSTab) next).getName(), (CharSequence) "91", false, 2, (Object) null)) {
                    z = false;
                }
                if (z) {
                    arrayList.add(next);
                }
            }
            for (KSTab it2 : arrayList) {
                String type = it2.getType();
                if (Intrinsics.m3933a((Object) type, (Object) "feature")) {
                    List<KSTab> list = this.f31357ga;
                    Intrinsics.m3926b(it2, "it");
                    list.add(0, it2);
                } else if (Intrinsics.m3933a((Object) type, (Object) "vip")) {
                    List<KSTab> list2 = this.f31357ga;
                    Intrinsics.m3926b(it2, "it");
                    list2.add(1, it2);
                } else {
                    List<KSTab> list3 = this.f31357ga;
                    Intrinsics.m3926b(it2, "it");
                    list3.add(it2);
                }
            }
        }
        if (this.f31357ga.isEmpty()) {
            ToastUtil.m8893a("配置获取失败,请稍后重试");
            m38814Ca().finish();
        }
    }

    /* renamed from: Na */
    public final void m11052Na() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31356fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31356fa;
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

    /* renamed from: Oa */
    public final void m11051Oa() {
        this.f31356fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideoTabFragment$initViewPagerAdapter$1
            {
                super(SMTVideoTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = SMTVideoTabFragment.this.f31357ga;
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
                int i2;
                list = SMTVideoTabFragment.this.f31357ga;
                if (!Intrinsics.m3933a((Object) ((KSTab) list.get(i)).getType(), (Object) "feature")) {
                    list3 = SMTVideoTabFragment.this.f31357ga;
                    if (!Intrinsics.m3933a((Object) ((KSTab) list3.get(i)).getType(), (Object) "vip")) {
                        SMTVideoFragment.Companion companion = SMTVideoFragment.f31350fa;
                        list4 = SMTVideoTabFragment.this.f31357ga;
                        i2 = SMTVideoTabFragment.this.f31358ha;
                        return companion.m11053a((KSTab) list4.get(i), i2);
                    }
                }
                SMTVideoWithCategoryFragment.Companion companion2 = SMTVideoWithCategoryFragment.f31321fa;
                list2 = SMTVideoTabFragment.this.f31357ga;
                return companion2.m11158a((KSTab) list2.get(i));
            }
        };
    }

    /* renamed from: Pa */
    public final void m11050Pa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.hg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new SMTVideoTabFragment$initViewPagerIndicator$1(this));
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
}
