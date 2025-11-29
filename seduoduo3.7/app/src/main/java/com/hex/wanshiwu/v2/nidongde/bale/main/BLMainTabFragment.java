package com.hex.wanshiwu.v2.nidongde.bale.main;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.bale.api.BLApi;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLCategory;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLResponse;
import com.hex.wanshiwu.v2.nidongde.bale.search.BLSearchActivity;
import com.hjq.toast.ToastUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Tuples;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p195c.p197b.C1746a;
import us.ljj.vip01.C5413R;

/* compiled from: BLMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.main.BLMainTabFragment */
/* loaded from: classes2.dex */
public final class BLMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29499ea = new Companion(null);

    /* renamed from: ga */
    public FragmentStateAdapter f29501ga;
    @NotNull

    /* renamed from: fa */
    public final List<BLCategory> f29500fa = new ArrayList();
    @NotNull

    /* renamed from: ha */
    public final List<BLCategory> f29502ha = new ArrayList();
    @NotNull

    /* renamed from: ia */
    public final List<BLCategory> f29503ia = new ArrayList();

    /* compiled from: BLMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.bale.main.BLMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final BLMainTabFragment m14016a() {
            return new BLMainTabFragment();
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
        m14029Oa();
        m14030Na();
    }

    /* renamed from: Na */
    public final void m14030Na() {
        BLApi a = BLApi.f29470a.m14062a();
        if (a != null) {
            this.f29027ca.mo5602b(Observable.m5706a(a.m14069a(), a.m14063c(), new BiFunction<BLResponse<List<? extends BLCategory>>, BLResponse<List<? extends BLCategory>>, Tuples<? extends List<? extends BLCategory>, ? extends List<? extends BLCategory>>>() { // from class: com.hex.wanshiwu.v2.nidongde.bale.main.BLMainTabFragment$fetchCategories$1$1
                @NotNull
                /* renamed from: a */
                public Tuples<List<BLCategory>, List<BLCategory>> apply(@NotNull BLResponse<List<BLCategory>> firstCategories, @NotNull BLResponse<List<BLCategory>> secondCategories) {
                    Intrinsics.m3923c(firstCategories, "firstCategories");
                    Intrinsics.m3923c(secondCategories, "secondCategories");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : firstCategories.getResult()) {
                        BLCategory bLCategory = (BLCategory) obj;
                        if (!Intrinsics.m3933a((Object) bLCategory.getTitle(), (Object) "体液") && !Intrinsics.m3933a((Object) bLCategory.getTitle(), (Object) "剧情") && !Intrinsics.m3933a((Object) bLCategory.getTitle(), (Object) "痉挛")) {
                            arrayList.add(obj);
                        }
                    }
                    return new Tuples<>(arrayList, secondCategories.getResult());
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.c.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BLMainTabFragment.m14023a(BLMainTabFragment.this, (Tuples) obj);
                }
            }, C1746a.f7788a));
        }
    }

    /* renamed from: Oa */
    public final void m14029Oa() {
        View R = m38794R();
        View findViewById = (R == null ? null : R.findViewById(C5413R.C5417id.search_container)).findViewById(R.id.bl_search_cover_view);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.c.b.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BLMainTabFragment.m14024a(BLMainTabFragment.this, view);
            }
        });
    }

    /* renamed from: Pa */
    public final void m14028Pa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f29501ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f29501ga;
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
    public final void m14027Qa() {
        this.f29501ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.bale.main.BLMainTabFragment$initViewPagerAdapter$1
            {
                super(BLMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = BLMainTabFragment.this.f29500fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                List list2;
                List<BLCategory> list3;
                BLMainTabContentFragment.Companion companion = BLMainTabContentFragment.f29493fa;
                list = BLMainTabFragment.this.f29500fa;
                int id = ((BLCategory) list.get(i)).getId();
                list2 = BLMainTabFragment.this.f29500fa;
                String title = ((BLCategory) list2.get(i)).getTitle();
                list3 = BLMainTabFragment.this.f29502ha;
                return companion.m14031a(id, title, list3);
            }
        };
    }

    /* renamed from: Ra */
    public final void m14026Ra() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new BLMainTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m14024a(BLMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        BLSearchActivity.Companion companion = BLSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m14013a(Ca));
    }

    /* renamed from: a */
    public static final void m14023a(BLMainTabFragment this$0, Tuples pair) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.f29502ha.clear();
        this$0.f29503ia.clear();
        this$0.f29503ia.addAll((Collection) pair.m4420d());
        this$0.f29502ha.addAll((Collection) pair.m4419e());
        this$0.m14021a(this$0.f29503ia);
    }

    /* renamed from: a */
    public static final void m14022a(Throwable th) {
        ToastUtils.m8718a((CharSequence) "配置获取失败,请稍后重试");
    }

    /* renamed from: a */
    public final void m14021a(List<BLCategory> list) {
        if (!list.isEmpty()) {
            this.f29500fa.clear();
            this.f29500fa.add(new BLCategory(-1, "全部"));
            this.f29500fa.addAll(list);
            m14027Qa();
            m14028Pa();
            m14026Ra();
        }
    }
}
