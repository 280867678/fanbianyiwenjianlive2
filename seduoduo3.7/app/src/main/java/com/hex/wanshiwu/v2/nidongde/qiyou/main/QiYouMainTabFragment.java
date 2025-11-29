package com.hex.wanshiwu.v2.nidongde.qiyou.main;

import android.content.res.ColorStateList;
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
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSDeviceUtil;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouApi;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouNavInfo;
import com.hex.wanshiwu.v2.nidongde.qiyou.event.QiYouUserExpiredEvent;
import com.hex.wanshiwu.v2.nidongde.qiyou.search.QiYouSearchActivity;
import com.hex.wanshiwu.v2.nidongde.qiyou.util.QiYouHandler;
import com.hex.wanshiwu.v2.util.ToastUtil;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p295x.p297b.C2378g;
import p013c.p059c.p060a.p072g.p077c.p295x.p297b.C2379h;
import us.ljj.vip01.C5413R;

/* compiled from: QiYouMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.main.QiYouMainTabFragment */
/* loaded from: classes2.dex */
public final class QiYouMainTabFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31143ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f31144fa;

    /* renamed from: ga */
    public ArrayList<QiYouNavInfo> f31145ga;

    /* compiled from: QiYouMainTabFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.main.QiYouMainTabFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final QiYouMainTabFragment m11578a(@NotNull ArrayList<QiYouNavInfo> navInfoData) {
            Intrinsics.m3923c(navInfoData, "navInfoData");
            QiYouMainTabFragment qiYouMainTabFragment = new QiYouMainTabFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", navInfoData);
            qiYouMainTabFragment.m38703m(bundle);
            return qiYouMainTabFragment;
        }
    }

    /* renamed from: a */
    public static final void m11585a(KSResponse kSResponse) {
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
        ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.qiyou_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m11589Na();
        m11587Pa();
        m11588Oa();
        m11586Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            ArrayList<QiYouNavInfo> parcelableArrayList = j.getParcelableArrayList("key_activity_param_1");
            Intrinsics.m3934a(parcelableArrayList);
            Intrinsics.m3926b(parcelableArrayList, "getParcelableArrayList(com.hex.wanshiwu.v2.repository.AppConst.KEY_ACTIVITY_PARAM_1)!!");
            this.f31145ga = parcelableArrayList;
        }
        ArrayList<QiYouNavInfo> arrayList = this.f31145ga;
        if (arrayList == null) {
            Intrinsics.m3918f("navInfoData");
            throw null;
        } else if (arrayList.isEmpty()) {
            ToastUtil.m8893a("配置获取失败,请稍后重试");
            m38814Ca().finish();
        }
    }

    /* renamed from: Na */
    public final void m11589Na() {
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.x.b.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QiYouMainTabFragment.m11583a(QiYouMainTabFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_search))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.x.b.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QiYouMainTabFragment.m11580b(QiYouMainTabFragment.this, view2);
            }
        });
        View R3 = m38794R();
        ((ImageView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_back))).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_search);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
    }

    /* renamed from: Oa */
    public final void m11588Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31144fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31144fa;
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
    public final void m11587Pa() {
        this.f31144fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.qiyou.main.QiYouMainTabFragment$initViewPagerAdapter$1
            {
                super(QiYouMainTabFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                ArrayList arrayList;
                arrayList = QiYouMainTabFragment.this.f31145ga;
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
                QiYouVideoWithCategoryFragment.Companion companion = QiYouVideoWithCategoryFragment.f31146fa;
                arrayList = QiYouMainTabFragment.this.f31145ga;
                if (arrayList != null) {
                    Object obj = arrayList.get(i);
                    Intrinsics.m3926b(obj, "navInfoData[position]");
                    return companion.m11562a((QiYouNavInfo) obj);
                }
                Intrinsics.m3918f("navInfoData");
                throw null;
            }
        };
    }

    /* renamed from: Qa */
    public final void m11586Qa() {
        View R = m38794R();
        View view_pager = null;
        ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.qiyou_bg);
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new QiYouMainTabFragment$initViewPagerIndicator$1(this));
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

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        EventBus.m420a().m407b(this);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: ja */
    public void mo10742ja() {
        EventBus.m420a().m404c(this);
        super.mo10742ja();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onReceiveQiYouUserExpireEvent(@NotNull QiYouUserExpiredEvent event) {
        Intrinsics.m3923c(event, "event");
        AppConst.QiYouConfig.f28889c = KSDeviceUtil.m12826b();
        QiYouApi a = QiYouApi.f31126a.m11604a();
        if (a != null) {
            QiYouRequest a2 = QiYouHandler.f31159a.m11522a();
            this.f29027ca.mo5602b(a.m11605c(a2.getTimestamp(), a2.getData(), a2.getSign()).m5660b(Schedulers.m4529b()).m5666a(C2379h.f8491a, C2378g.f8490a));
        }
    }

    /* renamed from: a */
    public static final void m11583a(QiYouMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m11580b(QiYouMainTabFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        QiYouSearchActivity.Companion companion = QiYouSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m11559a(Ca));
    }

    /* renamed from: a */
    public static final void m11582a(Throwable th) {
        th.printStackTrace();
    }
}
