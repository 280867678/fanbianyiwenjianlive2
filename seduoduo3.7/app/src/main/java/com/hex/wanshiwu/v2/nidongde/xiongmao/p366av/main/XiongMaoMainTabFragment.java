package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.main;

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
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoApi;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassify;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassifyResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.recommend.XiongMaoAVRecommendFragment;
import com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.search.XiongMaoAVSearchActivity;
import com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.video_list.XiongMaoAVVideosFragment;
import com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.zhuanti.XiongMaoAVZhuanTiFragment;
import com.hex.wanshiwu.v2.util.ToastUtil;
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
import p013c.p059c.p060a.p072g.p077c.p142N.p143a.p144a.C1415f;
import us.ljj.vip01.C5413R;

/* compiled from: XiongMaoMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.main.XiongMaoMainTabFragment */
/* loaded from: classes2.dex */
public final class XiongMaoMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31899ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f31900fa;
    @NotNull

    /* renamed from: ga */
    public List<XiongMaoAVTabModel> f31901ga = new ArrayList();

    /* compiled from: XiongMaoMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.main.XiongMaoMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XiongMaoMainTabFragment m9955a() {
            return new XiongMaoMainTabFragment();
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
        m9968Oa();
        m9969Na();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        this.f31901ga.add(new XiongMaoAVTabModel(XiongMaoAVTabType.TUI_JIAN, "推荐", ""));
        this.f31901ga.add(new XiongMaoAVTabModel(XiongMaoAVTabType.ZHUAN_TI, "专题", ""));
        this.f31901ga.add(new XiongMaoAVTabModel(XiongMaoAVTabType.PAI_HANG, "排行", ""));
    }

    /* renamed from: Na */
    public final void m9969Na() {
        XiongMaoApi a = XiongMaoApi.f31878a.m9980a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m9989a(1, 6, 0).m5665a(C1415f.f7426a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.N.a.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoMainTabFragment.m9959a(XiongMaoMainTabFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.N.a.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XiongMaoMainTabFragment.m9960a(XiongMaoMainTabFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m9968Oa() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.N.a.a.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiongMaoMainTabFragment.m9961a(XiongMaoMainTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_search))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.N.a.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XiongMaoMainTabFragment.m9957b(XiongMaoMainTabFragment.this, view2);
            }
        });
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.title_indicator);
        }
        ((MagicIndicator) view).setBackgroundResource(R.color.hg_bg);
    }

    /* renamed from: Pa */
    public final void m9967Pa() {
        m9965Ra();
        m9966Qa();
        m9964Sa();
    }

    /* renamed from: Qa */
    public final void m9966Qa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31900fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31900fa;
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

    /* renamed from: Ra */
    public final void m9965Ra() {
        this.f31900fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.xiongmao.av.main.XiongMaoMainTabFragment$initViewPagerAdapter$1

            /* compiled from: XiongMaoMainTabFragment.kt */
            /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.main.XiongMaoMainTabFragment$initViewPagerAdapter$1$WhenMappings */
            /* loaded from: classes2.dex */
            public /* synthetic */ class WhenMappings {

                /* renamed from: a */
                public static final /* synthetic */ int[] f31902a;

                static {
                    int[] iArr = new int[XiongMaoAVTabType.values().length];
                    iArr[XiongMaoAVTabType.TUI_JIAN.ordinal()] = 1;
                    iArr[XiongMaoAVTabType.PAI_HANG.ordinal()] = 2;
                    iArr[XiongMaoAVTabType.ZHUAN_TI.ordinal()] = 3;
                    f31902a = iArr;
                }
            }

            {
                super(XiongMaoMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = XiongMaoMainTabFragment.this.f31901ga;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                list = XiongMaoMainTabFragment.this.f31901ga;
                int i2 = WhenMappings.f31902a[((XiongMaoAVTabModel) list.get(i)).m9972c().ordinal()];
                if (i2 == 1) {
                    return XiongMaoAVRecommendFragment.f31904fa.m9942a();
                }
                if (i2 == 2) {
                    return XiongMaoAVVideosFragment.f31915fa.m9894a("");
                }
                if (i2 == 3) {
                    return XiongMaoAVZhuanTiFragment.f31920fa.m9884a();
                }
                XiongMaoAVVideosFragment.Companion companion = XiongMaoAVVideosFragment.f31915fa;
                list2 = XiongMaoMainTabFragment.this.f31901ga;
                return companion.m9894a(((XiongMaoAVTabModel) list2.get(i)).m9973b());
            }
        };
    }

    /* renamed from: Sa */
    public final void m9964Sa() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new XiongMaoMainTabFragment$initViewPagerIndicator$1(this));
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

    /* renamed from: a */
    public static final List m9963a(XiongMaoResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((XiongMaoVideoClassifyResponse) it.getData()).getList();
    }

    /* renamed from: b */
    public static final void m9957b(XiongMaoMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        XiongMaoAVSearchActivity.Companion companion = XiongMaoAVSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m9941a(Ca));
    }

    /* renamed from: a */
    public static final void m9959a(XiongMaoMainTabFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            XiongMaoVideoClassify xiongMaoVideoClassify = (XiongMaoVideoClassify) it2.next();
            this$0.f31901ga.add(new XiongMaoAVTabModel(XiongMaoAVTabType.PU_TONG, xiongMaoVideoClassify.getName(), String.valueOf(xiongMaoVideoClassify.getId())));
        }
        this$0.m9967Pa();
    }

    /* renamed from: a */
    public static final void m9960a(XiongMaoMainTabFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        ToastUtil.m8893a("配置获取失败,请稍后重试");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final void m9961a(XiongMaoMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }
}
