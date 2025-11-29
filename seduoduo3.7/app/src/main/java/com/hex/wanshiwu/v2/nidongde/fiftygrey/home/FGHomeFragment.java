package com.hex.wanshiwu.v2.nidongde.fiftygrey.home;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.engine.common.Channel;
import com.hjq.toast.ToastUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: FGHomeFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.home.FGHomeFragment */
/* loaded from: classes2.dex */
public final class FGHomeFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29717ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<Channel> f29718fa = new ArrayList();

    /* renamed from: ga */
    public FragmentStateAdapter f29719ga;

    /* compiled from: FGHomeFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.home.FGHomeFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FGHomeFragment m13724a() {
            return new FGHomeFragment();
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
        m13729Oa();
        m13730Na();
        m13728Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        List<String> FG_TABS = AppConst.FGConfig.f28782i;
        Intrinsics.m3926b(FG_TABS, "FG_TABS");
        for (String it : FG_TABS) {
            List<Channel> list = this.f29718fa;
            String a = RandomKeywords.m14655a(it);
            Intrinsics.m3926b(a, "decodeRandomWord(it)");
            Intrinsics.m3926b(it, "it");
            list.add(new Channel(a, it));
        }
        if (this.f29718fa.size() == 0) {
            ToastUtils.m8718a((CharSequence) "获取平台信息失败,请稍后重试");
            m38814Ca().finish();
        }
    }

    /* renamed from: Na */
    public final void m13730Na() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f29719ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f29719ga;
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
    public final void m13729Oa() {
        this.f29719ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.fiftygrey.home.FGHomeFragment$initViewPagerAdapter$1
            {
                super(FGHomeFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = FGHomeFragment.this.f29718fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                FGVideosListFragment.Companion companion = FGVideosListFragment.f29721fa;
                list = FGHomeFragment.this.f29718fa;
                String a = ((Channel) list.get(i)).m13795a();
                list2 = FGHomeFragment.this.f29718fa;
                return companion.m13707a(a, ((Channel) list2.get(i)).m13794b());
            }
        };
    }

    /* renamed from: Pa */
    public final void m13728Pa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.fg_action_bar_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new FGHomeFragment$initViewPagerIndicator$1(this));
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
