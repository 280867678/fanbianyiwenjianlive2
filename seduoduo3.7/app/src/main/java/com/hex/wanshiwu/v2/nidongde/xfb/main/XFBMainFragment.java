package com.hex.wanshiwu.v2.nidongde.xfb.main;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.engine.common.Channel;
import com.hex.wanshiwu.v2.nidongde.xfb.search.XFBSearchActivity;
import com.hex.wanshiwu.v2.nidongde.xfb.video.XFBVideoFragment;
import com.hjq.toast.ToastUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: XFBMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.main.XFBMainFragment */
/* loaded from: classes2.dex */
public final class XFBMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31700ea = new Companion(null);

    /* renamed from: ga */
    public FragmentStateAdapter f31702ga;

    /* renamed from: ha */
    public int f31703ha;
    @NotNull

    /* renamed from: fa */
    public final List<Channel> f31701fa = new ArrayList();
    @NotNull

    /* renamed from: ia */
    public String f31704ia = "";

    /* compiled from: XFBMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.main.XFBMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XFBMainFragment m10421a(int i, @NotNull String channels, @NotNull String title) {
            Intrinsics.m3923c(channels, "channels");
            Intrinsics.m3923c(title, "title");
            XFBMainFragment xFBMainFragment = new XFBMainFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", channels);
            bundle.putString("key_activity_param_3", title);
            xFBMainFragment.m38703m(bundle);
            return xFBMainFragment;
        }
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
        m10431Na();
        m10429Pa();
        m10430Oa();
        m10428Qa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        List<String> a;
        Bundle j = m38714j();
        if (j != null) {
            this.f31703ha = j.getInt("key_activity_param_1");
            String string = j.getString("key_activity_param_2");
            if (!(string == null || (a = StringsKt__StringsKt.m3686a((CharSequence) string, new String[]{"&"}, false, 0, 6, (Object) null)) == null)) {
                for (String str : a) {
                    List a2 = StringsKt__StringsKt.m3686a((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
                    this.f31701fa.add(new Channel((String) a2.get(0), (String) a2.get(1)));
                }
            }
            String string2 = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string2, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f31704ia = string2;
        }
        if (this.f31701fa.size() == 0) {
            ToastUtils.m8718a((CharSequence) "获取平台信息失败,请稍后重试");
            m38814Ca().finish();
        }
    }

    /* renamed from: Na */
    public final void m10431Na() {
        View R = m38794R();
        View view = null;
        (R == null ? null : R.findViewById(C5413R.C5417id.xfb_tool_bar)).setBackgroundResource(R.color.wowo_toolbar);
        View R2 = m38794R();
        ((ImageView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.J.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XFBMainFragment.m10426a(XFBMainFragment.this, view2);
            }
        });
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setText(this.f31704ia);
        View R4 = m38794R();
        ((TextView) (R4 == null ? null : R4.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R5 = m38794R();
        ((ImageView) (R5 == null ? null : R5.findViewById(C5413R.C5417id.nav_back))).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
        View R6 = m38794R();
        if (R6 != null) {
            view = R6.findViewById(C5413R.C5417id.nav_search);
        }
        ImageView imageView = (ImageView) view;
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.J.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                XFBMainFragment.m10424b(XFBMainFragment.this, view2);
            }
        });
    }

    /* renamed from: Oa */
    public final void m10430Oa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f31702ga;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f31702ga;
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
    public final void m10429Pa() {
        this.f31702ga = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.xfb.main.XFBMainFragment$initViewPagerAdapter$1
            {
                super(XFBMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                List list;
                list = XFBMainFragment.this.f31701fa;
                return list.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                List list;
                int i2;
                XFBVideoFragment.Companion companion = XFBVideoFragment.f31712fa;
                list = XFBMainFragment.this.f31701fa;
                String a = ((Channel) list.get(i)).m13795a();
                i2 = XFBMainFragment.this.f31703ha;
                return companion.m10383a(a, i2);
            }
        };
    }

    /* renamed from: Qa */
    public final void m10428Qa() {
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new XFBMainFragment$initViewPagerIndicator$1(this));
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
    public static final void m10426a(XFBMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    /* renamed from: b */
    public static final void m10424b(XFBMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        XFBSearchActivity.Companion companion = XFBSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m10420a(Ca));
    }
}
