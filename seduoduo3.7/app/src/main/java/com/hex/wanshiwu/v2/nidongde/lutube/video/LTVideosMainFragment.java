package com.hex.wanshiwu.v2.nidongde.lutube.video;

import android.os.Bundle;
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
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hjq.toast.ToastUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: LTVideosMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.video.LTVideosMainFragment */
/* loaded from: classes2.dex */
public final class LTVideosMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30781ea = new Companion(null);

    /* renamed from: ga */
    public FragmentStateAdapter f30783ga;

    /* renamed from: ha */
    public int f30784ha;
    @NotNull

    /* renamed from: fa */
    public final List<Channel> f30782fa = new ArrayList();

    /* renamed from: ia */
    public boolean f30785ia = true;

    /* compiled from: LTVideosMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.video.LTVideosMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LTVideosMainFragment m12218a(int i) {
            LTVideosMainFragment lTVideosMainFragment = new LTVideosMainFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            lTVideosMainFragment.m38703m(bundle);
            return lTVideosMainFragment;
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
        m12225Oa();
        m12226Na();
        m12224Pa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f30784ha = j.getInt("key_activity_param_platform");
            this.f30785ia = LTPlatformUtil.m12243a(this.f30784ha);
            int i = this.f30784ha;
            if (i == Platform.LuTubeAv.f31561ua) {
                List<String> LT_AV_TABS = AppConst.LutubeConfig.f28838g;
                Intrinsics.m3926b(LT_AV_TABS, "LT_AV_TABS");
                for (String it : LT_AV_TABS) {
                    List<Channel> list = this.f30782fa;
                    String a = RandomKeywords.m14655a(it);
                    Intrinsics.m3926b(a, "decodeRandomWord(it)");
                    Intrinsics.m3926b(it, "it");
                    list.add(new Channel(a, it));
                }
            } else if (i == Platform.LuTubeGuoNei.f31561ua) {
                List<String> LT_SP_TABS = AppConst.LutubeConfig.f28839h;
                Intrinsics.m3926b(LT_SP_TABS, "LT_SP_TABS");
                for (String it2 : LT_SP_TABS) {
                    List<Channel> list2 = this.f30782fa;
                    String a2 = RandomKeywords.m14655a(it2);
                    Intrinsics.m3926b(a2, "decodeRandomWord(it)");
                    Intrinsics.m3926b(it2, "it");
                    list2.add(new Channel(a2, it2));
                }
            } else if (i == Platform.NaNaGuoNei.f31561ua) {
                List<String> NANA_SP_TABS = AppConst.NaNaConfig.f28877h;
                Intrinsics.m3926b(NANA_SP_TABS, "NANA_SP_TABS");
                for (String it3 : NANA_SP_TABS) {
                    List<Channel> list3 = this.f30782fa;
                    String a3 = RandomKeywords.m14655a(it3);
                    Intrinsics.m3926b(a3, "decodeRandomWord(it)");
                    Intrinsics.m3926b(it3, "it");
                    list3.add(new Channel(a3, it3));
                }
            } else if (i == Platform.NaNaAv.f31561ua) {
                List<String> NANA_AV_TABS = AppConst.NaNaConfig.f28876g;
                Intrinsics.m3926b(NANA_AV_TABS, "NANA_AV_TABS");
                for (String it4 : NANA_AV_TABS) {
                    List<Channel> list4 = this.f30782fa;
                    String a4 = RandomKeywords.m14655a(it4);
                    Intrinsics.m3926b(a4, "decodeRandomWord(it)");
                    Intrinsics.m3926b(it4, "it");
                    list4.add(new Channel(a4, it4));
                }
            }
        }
        if (this.f30782fa.size() == 0) {
            ToastUtils.m8718a((CharSequence) "获取平台信息失败,请稍后重试");
            m38814Ca().finish();
        }
    }

    /* renamed from: Na */
    public final void m12226Na() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f30783ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f30783ga;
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
    public final void m12225Oa() {
        this.f30783ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.lutube.video.LTVideosMainFragment$initViewPagerAdapter$1
            {
                super(LTVideosMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = LTVideosMainFragment.this.f30782fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                int i2;
                LTVideosFragment.Companion companion = LTVideosFragment.f30774fa;
                list = LTVideosMainFragment.this.f30782fa;
                String a = ((Channel) list.get(i)).m13795a();
                list2 = LTVideosMainFragment.this.f30782fa;
                String b = ((Channel) list2.get(i)).m13794b();
                i2 = LTVideosMainFragment.this.f30784ha;
                return companion.m12227a(a, b, i2);
            }
        };
    }

    /* renamed from: Pa */
    public final void m12224Pa() {
        View view_pager = null;
        if (!this.f30785ia) {
            View R = m38794R();
            ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.nana_action_bar_bg);
        }
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new LTVideosMainFragment$initViewPagerIndicator$1(this));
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
