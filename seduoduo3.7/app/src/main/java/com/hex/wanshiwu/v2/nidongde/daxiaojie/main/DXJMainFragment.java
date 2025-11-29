package com.hex.wanshiwu.v2.nidongde.daxiaojie.main;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.DXJApi;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJNavInfo;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJResponse;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.video.DXJVideoFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: DXJMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.main.DXJMainFragment */
/* loaded from: classes2.dex */
public final class DXJMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29577ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f29578fa;

    /* renamed from: ga */
    public FragmentStateAdapter f29579ga;

    /* renamed from: ha */
    public int f29580ha;
    @NotNull

    /* renamed from: ia */
    public String f29581ia = "";
    @NotNull

    /* renamed from: ja */
    public final List<DXJNavInfo> f29582ja = new ArrayList();

    /* compiled from: DXJMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.main.DXJMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DXJMainFragment m13806a(int i, @NotNull String title) {
            Intrinsics.m3923c(title, "title");
            DXJMainFragment dXJMainFragment = new DXJMainFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_3", title);
            dXJMainFragment.m38703m(bundle);
            return dXJMainFragment;
        }
    }

    public DXJMainFragment() {
        String simpleName = DXJMainFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "DXJMainFragment::class.java.simpleName");
        this.f29578fa = simpleName;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_xfb_main;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m13818Oa();
        String str = AppConst.DXJConfig.f28771a + "/rar.ashx?action=menulist&time=" + System.currentTimeMillis();
        DXJApi a = DXJApi.f29567a.m13824a();
        if (a != null) {
            this.f29027ca.mo5602b(a.m13825b(str).m5665a(new Function() { // from class: c.c.a.g.c.g.a.b
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return DXJMainFragment.m13812a(DXJMainFragment.this, (DXJResponse) obj);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.g.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    DXJMainFragment.m13810a(DXJMainFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.g.a.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    DXJMainFragment.m13811a(DXJMainFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f29580ha = j.getInt("key_activity_param_1");
            String string = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f29581ia = string;
        }
    }

    /* renamed from: Na */
    public final void m13819Na() {
        ToastUtils.m8718a((CharSequence) "获取平台信息失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m13818Oa() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.xfb_tool_bar)).setBackgroundResource(R.color.wowo_toolbar);
        View R2 = m38794R();
        ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.g.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DXJMainFragment.m13813a(DXJMainFragment.this, view2);
            }
        });
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setText(this.f29581ia);
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
    }

    /* renamed from: Pa */
    public final void m13817Pa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f29579ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f29579ga;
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
    public final void m13816Qa() {
        this.f29579ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.daxiaojie.main.DXJMainFragment$initViewPagerAdapter$1
            {
                super(DXJMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = DXJMainFragment.this.f29582ja;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                int i2;
                DXJVideoFragment.Companion companion = DXJVideoFragment.f29584fa;
                list = DXJMainFragment.this.f29582ja;
                String valueOf = String.valueOf(((DXJNavInfo) list.get(i)).getId());
                i2 = DXJMainFragment.this.f29580ha;
                return companion.m13796a(valueOf, i2);
            }
        };
    }

    /* renamed from: Ra */
    public final void m13815Ra() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new DXJMainFragment$initViewPagerIndicator$1(this));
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
    public static final void m13813a(DXJMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final List m13812a(DXJMainFragment this$0, DXJResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        String str = this$0.f29580ha == Platform.DXJ_AV.f31561ua ? "长片" : "短片";
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (Intrinsics.m3933a((Object) ((DXJNavInfo) obj).getDes(), (Object) str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m13810a(DXJMainFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        if (it.isEmpty()) {
            this$0.m13819Na();
            return;
        }
        this$0.f29582ja.clear();
        List<DXJNavInfo> list = this$0.f29582ja;
        Intrinsics.m3926b(it, "it");
        list.addAll(it);
        this$0.m13816Qa();
        this$0.m13817Pa();
        this$0.m13815Ra();
    }

    /* renamed from: a */
    public static final void m13811a(DXJMainFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        Log.e(this$0.f29578fa, "fetch channel failed", th);
        this$0.m13819Na();
    }
}
