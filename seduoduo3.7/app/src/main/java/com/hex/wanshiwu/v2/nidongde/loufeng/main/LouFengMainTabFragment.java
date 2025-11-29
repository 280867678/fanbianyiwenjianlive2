package com.hex.wanshiwu.v2.nidongde.loufeng.main;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hjq.toast.ToastUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: LouFengMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.main.LouFengMainTabFragment */
/* loaded from: classes2.dex */
public final class LouFengMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30438ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<Triple<String, String, String>> f30439fa = new ArrayList();

    /* renamed from: ga */
    public FragmentStateAdapter f30440ga;

    /* compiled from: LouFengMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.main.LouFengMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LouFengMainTabFragment m12616a(@NotNull String config) {
            Intrinsics.m3923c(config, "config");
            LouFengMainTabFragment louFengMainTabFragment = new LouFengMainTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_pin_dao_config", config);
            louFengMainTabFragment.m38703m(bundle);
            return louFengMainTabFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_main;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m12621Oa();
        m12622Na();
        m12620Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("key_activity_param_pin_dao_config");
            Intrinsics.m3934a((Object) string);
            Intrinsics.m3926b(string, "getString(KEY_ACTIVITY_PARAM_PIN_DAO_CONFIG)!!");
            try {
                for (String str : StringsKt__StringsKt.m3686a((CharSequence) string, new String[]{"&"}, false, 0, 6, (Object) null)) {
                    List a = StringsKt__StringsKt.m3686a((CharSequence) StringsKt__StringsKt.m3686a((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null).get(1), new String[]{"-"}, false, 0, 6, (Object) null);
                    this.f30439fa.add(new Triple<>((String) StringsKt__StringsKt.m3686a((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null).get(0), a.get(0), a.get(1)));
                }
            } catch (Exception unused) {
            }
        }
        if (this.f30439fa.size() == 0) {
            ToastUtils.m8718a((CharSequence) "获取平台信息失败,请稍后重试");
            m38814Ca().finish();
        }
    }

    /* renamed from: Na */
    public final void m12622Na() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f30440ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f30440ga;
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
    public final void m12621Oa() {
        this.f30440ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.loufeng.main.LouFengMainTabFragment$initViewPagerAdapter$1
            {
                super(LouFengMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = LouFengMainTabFragment.this.f30439fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                LFListFragment.Companion companion = LFListFragment.f30431fa;
                list = LouFengMainTabFragment.this.f30439fa;
                list2 = LouFengMainTabFragment.this.f30439fa;
                return companion.m12626a((String) ((Triple) list.get(i)).m4407c(), (String) ((Triple) list2.get(i)).m4406d());
            }
        };
    }

    /* renamed from: Pa */
    public final void m12620Pa() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new LouFengMainTabFragment$initViewPagerIndicator$1(this));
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
}
