package com.hex.wanshiwu.v2.nidongde.p364sg.main;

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
import com.hex.wanshiwu.v2.nidongde.engine.common.Channel;
import com.hex.wanshiwu.v2.nidongde.p364sg.util.SGHandler;
import com.hex.wanshiwu.v2.nidongde.p364sg.video.SGVideoFragment;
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
import us.ljj.vip01.C5413R;

/* compiled from: SGMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.main.SGMainFragment */
/* loaded from: classes2.dex */
public final class SGMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31265ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final String f31266fa;

    /* renamed from: ha */
    public FragmentStateAdapter f31268ha;

    /* renamed from: ia */
    public int f31269ia;
    @NotNull

    /* renamed from: ga */
    public final List<Channel> f31267ga = new ArrayList();
    @NotNull

    /* renamed from: ja */
    public String f31270ja = "";

    /* compiled from: SGMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.sg.main.SGMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SGMainFragment m11271a(int i, @NotNull String title) {
            Intrinsics.m3923c(title, "title");
            SGMainFragment sGMainFragment = new SGMainFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_3", title);
            sGMainFragment.m38703m(bundle);
            return sGMainFragment;
        }
    }

    public SGMainFragment() {
        String simpleName = SGMainFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "SGMainFragment::class.java.simpleName");
        this.f31266fa = simpleName;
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
        m11282Oa();
        this.f29027ca.mo5602b(SGHandler.f31271a.m11270a().m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.z.b.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                SGMainFragment.m11275a(SGMainFragment.this, (List) obj);
            }
        }, new Consumer() { // from class: c.c.a.g.c.z.b.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                SGMainFragment.m11276a(SGMainFragment.this, (Throwable) obj);
            }
        }));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            this.f31269ia = j.getInt("key_activity_param_1");
            String string = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f31270ja = string;
        }
    }

    /* renamed from: Na */
    public final void m11283Na() {
        ToastUtils.m8718a((CharSequence) "获取平台信息失败,请稍后重试");
        m38814Ca().finish();
    }

    /* renamed from: Oa */
    public final void m11282Oa() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.xfb_tool_bar)).setBackgroundResource(R.color.wowo_toolbar);
        View R2 = m38794R();
        ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.z.b.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SGMainFragment.m11277a(SGMainFragment.this, view2);
            }
        });
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setText(this.f31270ja);
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R5 = m38794R();
        if (R5 != null) {
            view = R5.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
    }

    /* renamed from: Pa */
    public final void m11281Pa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31268ha;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31268ha;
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
    public final void m11280Qa() {
        this.f31268ha = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.sg.main.SGMainFragment$initViewPagerAdapter$1
            {
                super(SGMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = SGMainFragment.this.f31267ga;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                int i2;
                SGVideoFragment.Companion companion = SGVideoFragment.f31275fa;
                list = SGMainFragment.this.f31267ga;
                String a = ((Channel) list.get(i)).m13795a();
                i2 = SGMainFragment.this.f31269ia;
                return companion.m11247a(a, i2);
            }
        };
    }

    /* renamed from: Ra */
    public final void m11279Ra() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new SGMainFragment$initViewPagerIndicator$1(this));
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
    public static final void m11277a(SGMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: a */
    public static final void m11275a(SGMainFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        if (it.isEmpty()) {
            this$0.m11283Na();
            return;
        }
        this$0.f31267ga.clear();
        List<Channel> list = this$0.f31267ga;
        Intrinsics.m3926b(it, "it");
        list.addAll(it);
        this$0.m11280Qa();
        this$0.m11281Pa();
        this$0.m11279Ra();
    }

    /* renamed from: a */
    public static final void m11276a(SGMainFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        Log.e(this$0.f31266fa, "fetch channel failed", th);
        this$0.m11283Na();
    }
}
