package com.hex.wanshiwu.v2.nidongde.ningmeng.home;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.engine.common.Channel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengApi;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengChannel;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p284v.p285a.C2313l;
import us.ljj.vip01.C5413R;

/* compiled from: NingMengHomeFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.home.NingMengHomeFragment */
/* loaded from: classes2.dex */
public final class NingMengHomeFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31057ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final List<Channel> f31058fa = new ArrayList();

    /* renamed from: ga */
    public FragmentStateAdapter f31059ga;

    /* compiled from: NingMengHomeFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.home.NingMengHomeFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final NingMengHomeFragment m11805a() {
            return new NingMengHomeFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_main;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        super.mo9255Ja();
        View R = m38794R();
        View view = null;
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.title_indicator);
        }
        ((MagicIndicator) view).setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        NingMengApi a = NingMengApi.f31044a.m11818a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m11826a().m5665a(C2313l.f8420a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.v.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NingMengHomeFragment.m11808a(NingMengHomeFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.v.a.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NingMengHomeFragment.m11809a(NingMengHomeFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Na */
    public final void m11815Na() {
        m11813Pa();
        m11814Oa();
        m11812Qa();
    }

    /* renamed from: Oa */
    public final void m11814Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31059ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31059ga;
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
    public final void m11813Pa() {
        this.f31059ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.ningmeng.home.NingMengHomeFragment$initViewPagerAdapter$1
            {
                super(NingMengHomeFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = NingMengHomeFragment.this.f31058fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                NingMengVideosListFragment.Companion companion = NingMengVideosListFragment.f31061fa;
                list = NingMengHomeFragment.this.f31058fa;
                int parseInt = Integer.parseInt(((Channel) list.get(i)).m13795a());
                list2 = NingMengHomeFragment.this.f31058fa;
                return companion.m11788a(parseInt, ((Channel) list2.get(i)).m13794b());
            }
        };
    }

    /* renamed from: Qa */
    public final void m11812Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.fg_action_bar_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new NingMengHomeFragment$initViewPagerIndicator$1(this));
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
    public static final List m11811a(NMResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (!Intrinsics.m3933a((Object) ((NingMengChannel) obj).getName(), (Object) "专题")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11808a(NingMengHomeFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            NingMengChannel ningMengChannel = (NingMengChannel) it2.next();
            this$0.f31058fa.add(new Channel(ningMengChannel.getName(), String.valueOf(ningMengChannel.getId())));
        }
        this$0.m11815Na();
    }

    /* renamed from: a */
    public static final void m11809a(NingMengHomeFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        ToastUtils.m8718a((CharSequence) "获取平台信息失败,请稍后重试");
        this$0.m38814Ca().finish();
    }
}
