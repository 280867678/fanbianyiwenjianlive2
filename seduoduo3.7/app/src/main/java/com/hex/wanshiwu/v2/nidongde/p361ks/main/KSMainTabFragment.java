package com.hex.wanshiwu.v2.nidongde.p361ks.main;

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
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.p361ks.search.KSSearchActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.video.KSVideoFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.util.ToastUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: KSMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.main.KSMainTabFragment */
/* loaded from: classes2.dex */
public final class KSMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30227ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f30228fa;

    /* renamed from: ga */
    public ArrayList<KSTab> f30229ga;

    /* renamed from: ha */
    public int f30230ha = Platform.KS.f31561ua;

    /* compiled from: KSMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.main.KSMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KSMainTabFragment m12905a(@NotNull ArrayList<KSTab> navInfoData, int i) {
            Intrinsics.m3923c(navInfoData, "navInfoData");
            KSMainTabFragment kSMainTabFragment = new KSMainTabFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", navInfoData);
            bundle.putInt("key_activity_param_2", i);
            kSMainTabFragment.m38703m(bundle);
            return kSMainTabFragment;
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
        m12915Na();
        m12913Pa();
        m12914Oa();
        m12912Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Object obj;
        Bundle j = m38714j();
        if (j != null) {
            ArrayList<KSTab> parcelableArrayList = j.getParcelableArrayList("key_activity_param_1");
            Intrinsics.m3934a(parcelableArrayList);
            Intrinsics.m3926b(parcelableArrayList, "getParcelableArrayList(AppConst.KEY_ACTIVITY_PARAM_1)!!");
            this.f30229ga = parcelableArrayList;
            this.f30230ha = j.getInt("key_activity_param_2");
        }
        ArrayList<KSTab> arrayList = this.f30229ga;
        if (arrayList == null) {
            Intrinsics.m3918f("navInfoData");
            throw null;
        } else if (arrayList.isEmpty()) {
            ToastUtil.m8893a("配置获取失败,请稍后重试");
            m38814Ca().finish();
        } else {
            ArrayList<KSTab> arrayList2 = this.f30229ga;
            if (arrayList2 != null) {
                Iterator<T> it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.m3933a((Object) ((KSTab) obj).getName(), (Object) "关注")) {
                        break;
                    }
                }
                KSTab kSTab = (KSTab) obj;
                ArrayList<KSTab> arrayList3 = this.f30229ga;
                if (arrayList3 != null) {
                    TypeIntrinsics.m3885a(arrayList3).remove(kSTab);
                } else {
                    Intrinsics.m3918f("navInfoData");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("navInfoData");
                throw null;
            }
        }
    }

    /* renamed from: Na */
    public final void m12915Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.m.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KSMainTabFragment.m12910a(KSMainTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.m.c.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KSMainTabFragment.m12908b(KSMainTabFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m12914Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f30228fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f30228fa;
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
    public final void m12913Pa() {
        this.f30228fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.ks.main.KSMainTabFragment$initViewPagerAdapter$1
            {
                super(KSMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                ArrayList arrayList;
                arrayList = KSMainTabFragment.this.f30229ga;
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
                int i2;
                KSVideoFragment.Companion companion = KSVideoFragment.f30350fa;
                arrayList = KSMainTabFragment.this.f30229ga;
                if (arrayList != null) {
                    Object obj = arrayList.get(i);
                    Intrinsics.m3926b(obj, "navInfoData[position]");
                    i2 = KSMainTabFragment.this.f30230ha;
                    return companion.m12776a((KSTab) obj, i2);
                }
                Intrinsics.m3918f("navInfoData");
                throw null;
            }
        };
    }

    /* renamed from: Qa */
    public final void m12912Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.hg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new KSMainTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m12910a(KSMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m12908b(KSMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        KSSearchActivity.Companion companion = KSSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m12858a(Ca));
    }
}
