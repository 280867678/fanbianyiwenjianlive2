package com.hex.wanshiwu.v2.nidongde.yaojing.main;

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
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.YJApi;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJCategory;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJResponse;
import com.hex.wanshiwu.v2.nidongde.yaojing.util.YJHandler;
import com.hex.wanshiwu.v2.nidongde.yaojing.video.YJVideoFragment;
import com.hjq.toast.ToastUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p156P.p157a.C1516d;
import us.ljj.vip01.C5413R;

/* compiled from: YJMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.main.YJMainFragment */
/* loaded from: classes2.dex */
public final class YJMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f32026ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f32027fa;

    /* renamed from: ga */
    public FragmentStateAdapter f32028ga;

    /* renamed from: ha */
    public int f32029ha;
    @NotNull

    /* renamed from: ia */
    public String f32030ia = "";
    @NotNull

    /* renamed from: ja */
    public final List<YJCategory> f32031ja = new ArrayList();

    /* compiled from: YJMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.main.YJMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YJMainFragment m9645a(int i, @NotNull String title) {
            Intrinsics.m3923c(title, "title");
            YJMainFragment yJMainFragment = new YJMainFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_3", title);
            yJMainFragment.m38703m(bundle);
            return yJMainFragment;
        }
    }

    public YJMainFragment() {
        String simpleName = YJMainFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "YJMainFragment::class.java.simpleName");
        this.f32027fa = simpleName;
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
        m9657Oa();
        TreeMap param = new TreeMap();
        YJHandler.m9642a(param);
        YJApi a = YJApi.f32013a.m9663a();
        if (a != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            Intrinsics.m3926b(param, "param");
            compositeDisposable.mo5602b(a.m9665a(param).m5665a(C1516d.f7535a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.P.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YJMainFragment.m9649a(YJMainFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.P.a.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YJMainFragment.m9650a(YJMainFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f32029ha = j.getInt("key_activity_param_1");
            String string = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f32030ia = string;
        }
    }

    /* renamed from: Na */
    public final void m9658Na() {
        ToastUtils.m8718a((CharSequence) "获取平台信息失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m9657Oa() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.xfb_tool_bar)).setBackgroundResource(R.color.wowo_toolbar);
        View R2 = m38794R();
        ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.P.a.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                YJMainFragment.m9651a(YJMainFragment.this, view2);
            }
        });
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setText(this.f32030ia);
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
    }

    /* renamed from: Pa */
    public final void m9656Pa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f32028ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f32028ga;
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
    public final void m9655Qa() {
        this.f32028ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.yaojing.main.YJMainFragment$initViewPagerAdapter$1
            {
                super(YJMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = YJMainFragment.this.f32031ja;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                int i2;
                YJVideoFragment.Companion companion = YJVideoFragment.f32033fa;
                list = YJMainFragment.this.f32031ja;
                String cid = ((YJCategory) list.get(i)).getCid();
                i2 = YJMainFragment.this.f32029ha;
                return companion.m9628a(cid, i2);
            }
        };
    }

    /* renamed from: Ra */
    public final void m9654Ra() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new YJMainFragment$initViewPagerIndicator$1(this));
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
    public static final void m9651a(YJMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final List m9653a(YJResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getExt();
    }

    /* renamed from: a */
    public static final void m9649a(YJMainFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        if (it.isEmpty()) {
            this$0.m9658Na();
            return;
        }
        this$0.f32031ja.clear();
        List<YJCategory> list = this$0.f32031ja;
        Intrinsics.m3926b(it, "it");
        list.addAll(it);
        this$0.m9655Qa();
        this$0.m9656Pa();
        this$0.m9654Ra();
    }

    /* renamed from: a */
    public static final void m9650a(YJMainFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        Log.e(this$0.f32027fa, "fetch channel failed", th);
        this$0.m9658Na();
    }
}
