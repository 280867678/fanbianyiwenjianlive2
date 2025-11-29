package com.hex.wanshiwu.v2.nidongde.p363mt.video;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.MTApi;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2NavInfo;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2NavInfoResponse;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p280u.p283c.C2294c;
import us.ljj.vip01.C5413R;

/* compiled from: MTVideosMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.video.MTVideosMainFragment */
/* loaded from: classes2.dex */
public final class MTVideosMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31041ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<MTV2NavInfo> f31042fa = new ArrayList();

    /* renamed from: ga */
    public FragmentStateAdapter f31043ga;

    /* compiled from: MTVideosMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.mt.video.MTVideosMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MTVideosMainFragment m11827a(int i) {
            MTVideosMainFragment mTVideosMainFragment = new MTVideosMainFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            mTVideosMainFragment.m38703m(bundle);
            return mTVideosMainFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_main;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        MTApi a = MTApi.f31015a.m11888a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m11889c().m5665a(C2294c.f8398a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.u.c.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MTVideosMainFragment.m11830a(MTVideosMainFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.u.c.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MTVideosMainFragment.m11831a(MTVideosMainFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Na */
    public final void m11838Na() {
        ToastUtils.m8718a((CharSequence) "获取平台信息失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m11837Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31043ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31043ga;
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
    public final void m11836Pa() {
        this.f31043ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.mt.video.MTVideosMainFragment$initViewPagerAdapter$1
            {
                super(MTVideosMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = MTVideosMainFragment.this.f31042fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                MTVideosFragment.Companion companion = MTVideosFragment.f31036fa;
                list = MTVideosMainFragment.this.f31042fa;
                return MTVideosFragment.Companion.m11839a(companion, ((MTV2NavInfo) list.get(i)).getType_id(), null, 2, null);
            }
        };
    }

    /* renamed from: Qa */
    public final void m11835Qa() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new MTVideosMainFragment$initViewPagerIndicator$1(this));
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

    /* renamed from: Ra */
    public final void m11834Ra() {
        m11836Pa();
        m11837Oa();
        m11835Qa();
    }

    /* renamed from: a */
    public static final List m11833a(MTV2NavInfoResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getNavInfo();
    }

    /* renamed from: a */
    public static final void m11830a(MTVideosMainFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.f31042fa.clear();
        List<MTV2NavInfo> list = this$0.f31042fa;
        Intrinsics.m3926b(it, "it");
        list.addAll(it);
        if (this$0.f31042fa.size() == 0) {
            this$0.m11838Na();
        } else {
            this$0.m11834Ra();
        }
    }

    /* renamed from: a */
    public static final void m11831a(MTVideosMainFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11838Na();
    }
}
