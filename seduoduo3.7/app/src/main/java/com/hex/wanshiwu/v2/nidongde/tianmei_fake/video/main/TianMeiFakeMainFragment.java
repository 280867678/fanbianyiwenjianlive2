package com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.main;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.fenlei.TianMeiFenLeiFragment;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.search.TianMeiFakeSearchActivity;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.shipin.TianMeiShiPinFragment;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.zhuanti.TianMeiZhuanTiFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: TianMeiFakeMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.main.TianMeiFakeMainFragment */
/* loaded from: classes2.dex */
public final class TianMeiFakeMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31412ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<String> f31413fa = new ArrayList();

    /* renamed from: ga */
    public FragmentStateAdapter f31414ga;

    /* compiled from: TianMeiFakeMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.main.TianMeiFakeMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TianMeiFakeMainFragment m10953a() {
            return new TianMeiFakeMainFragment();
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m10962Na();
        m10960Pa();
        m10961Oa();
        m10959Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        List<String> TABS = AppConst.TianMeiFakeConfig.f28925d;
        Intrinsics.m3926b(TABS, "TABS");
        for (String it : TABS) {
            List<String> list = this.f31413fa;
            Intrinsics.m3926b(it, "it");
            list.add(it);
        }
    }

    /* renamed from: Na */
    public final void m10962Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.C.c.b.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TianMeiFakeMainFragment.m10957a(TianMeiFakeMainFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.C.c.b.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TianMeiFakeMainFragment.m10955b(TianMeiFakeMainFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m10961Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31414ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31414ga;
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
    public final void m10960Pa() {
        this.f31414ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.main.TianMeiFakeMainFragment$initViewPagerAdapter$1
            {
                super(TianMeiFakeMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = TianMeiFakeMainFragment.this.f31413fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                list = TianMeiFakeMainFragment.this.f31413fa;
                String str = (String) list.get(i);
                if (Intrinsics.m3933a((Object) str, (Object) "%E6%8E%A8%E8%8D%90")) {
                    return TianMeiShiPinFragment.f31421fa.m10917a();
                }
                if (Intrinsics.m3933a((Object) str, (Object) "%E7%B2%BE%E9%80%89")) {
                    return TianMeiZhuanTiFragment.f31434fa.m10898a();
                }
                return TianMeiFenLeiFragment.f31408fa.m10964a();
            }
        };
    }

    /* renamed from: Qa */
    public final void m10959Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.you_shou_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new TianMeiFakeMainFragment$initViewPagerIndicator$1(this));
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
    public static final void m10957a(TianMeiFakeMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m10955b(TianMeiFakeMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        TianMeiFakeSearchActivity.Companion companion = TianMeiFakeSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m10952a(Ca));
    }
}
