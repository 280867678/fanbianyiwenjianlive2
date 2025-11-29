package com.hex.wanshiwu.v2.nidongde.madou.main;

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
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfo;
import com.hex.wanshiwu.v2.nidongde.madou.search.MDSearchActivity;
import com.hex.wanshiwu.v2.nidongde.madou.video.MDVideoFragment;
import com.hex.wanshiwu.v2.nidongde.madou.video.MDVideoWithCategoryFragment;
import com.hex.wanshiwu.v2.util.ToastUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: MDMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.main.MDMainTabFragment */
/* loaded from: classes2.dex */
public final class MDMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30806ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f30807fa;

    /* renamed from: ga */
    public ArrayList<MDNavInfo> f30808ga;

    /* compiled from: MDMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.main.MDMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MDMainTabFragment m12169a(@NotNull ArrayList<MDNavInfo> navInfoData) {
            Intrinsics.m3923c(navInfoData, "navInfoData");
            MDMainTabFragment mDMainTabFragment = new MDMainTabFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", navInfoData);
            mDMainTabFragment.m38703m(bundle);
            return mDMainTabFragment;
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
        m12178Na();
        m12176Pa();
        m12177Oa();
        m12175Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Object obj;
        Bundle j = m38714j();
        if (j != null) {
            ArrayList<MDNavInfo> parcelableArrayList = j.getParcelableArrayList("key_activity_param_1");
            Intrinsics.m3934a(parcelableArrayList);
            Intrinsics.m3926b(parcelableArrayList, "getParcelableArrayList(com.hex.wanshiwu.v2.repository.AppConst.KEY_ACTIVITY_PARAM_1)!!");
            this.f30808ga = parcelableArrayList;
        }
        ArrayList<MDNavInfo> arrayList = this.f30808ga;
        if (arrayList == null) {
            Intrinsics.m3918f("navInfoData");
            throw null;
        } else if (arrayList.isEmpty()) {
            ToastUtil.m8893a("配置获取失败,请稍后重试");
            m38814Ca().finish();
        } else {
            ArrayList<MDNavInfo> arrayList2 = this.f30808ga;
            if (arrayList2 != null) {
                Iterator<T> it = arrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (StringsKt__StringsKt.m3696a((CharSequence) ((MDNavInfo) obj).getNav_title(), (CharSequence) "推荐", false, 2, (Object) null)) {
                        break;
                    }
                }
                MDNavInfo mDNavInfo = (MDNavInfo) obj;
                ArrayList<MDNavInfo> arrayList3 = this.f30808ga;
                if (arrayList3 != null) {
                    TypeIntrinsics.m3885a(arrayList3).remove(mDNavInfo);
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
    public final void m12178Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.r.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MDMainTabFragment.m12173a(MDMainTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.r.c.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MDMainTabFragment.m12171b(MDMainTabFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m12177Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f30807fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f30807fa;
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
    public final void m12176Pa() {
        this.f30807fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.madou.main.MDMainTabFragment$initViewPagerAdapter$1
            {
                super(MDMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                ArrayList arrayList;
                arrayList = MDMainTabFragment.this.f30808ga;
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
                ArrayList arrayList2;
                ArrayList arrayList3;
                arrayList = MDMainTabFragment.this.f30808ga;
                if (arrayList == null) {
                    Intrinsics.m3918f("navInfoData");
                    throw null;
                } else if (((MDNavInfo) arrayList.get(i)).getFnav().isEmpty()) {
                    MDVideoFragment.Companion companion = MDVideoFragment.f30901fa;
                    arrayList3 = MDMainTabFragment.this.f30808ga;
                    if (arrayList3 != null) {
                        Object obj = arrayList3.get(i);
                        Intrinsics.m3926b(obj, "navInfoData[position]");
                        return companion.m12073a((MDNavInfo) obj);
                    }
                    Intrinsics.m3918f("navInfoData");
                    throw null;
                } else {
                    MDVideoWithCategoryFragment.Companion companion2 = MDVideoWithCategoryFragment.f30905fa;
                    arrayList2 = MDMainTabFragment.this.f30808ga;
                    if (arrayList2 != null) {
                        Object obj2 = arrayList2.get(i);
                        Intrinsics.m3926b(obj2, "navInfoData[position]");
                        return companion2.m12060a((MDNavInfo) obj2);
                    }
                    Intrinsics.m3918f("navInfoData");
                    throw null;
                }
            }
        };
    }

    /* renamed from: Qa */
    public final void m12175Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.hg_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new MDMainTabFragment$initViewPagerIndicator$1(this));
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
    public static final void m12173a(MDMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m12171b(MDMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        MDSearchActivity.Companion companion = MDSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m12123a(Ca));
    }
}
