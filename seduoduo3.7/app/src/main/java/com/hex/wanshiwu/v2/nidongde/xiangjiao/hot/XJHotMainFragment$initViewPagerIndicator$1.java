package com.hex.wanshiwu.v2.nidongde.xiangjiao.hot;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.WrapPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: XJHotMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.hot.XJHotMainFragment$initViewPagerIndicator$1 */
/* loaded from: classes2.dex */
public final class XJHotMainFragment$initViewPagerIndicator$1 extends CommonNavigatorAdapter {

    /* renamed from: b */
    public final /* synthetic */ List<BottomNavigationTab> f31758b;
    public final /* synthetic */ XJHotMainFragment this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public XJHotMainFragment$initViewPagerIndicator$1(XJHotMainFragment xJHotMainFragment, List<? extends BottomNavigationTab> list) {
        this.this$0 = xJHotMainFragment;
        this.f31758b = list;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo3472a() {
        FragmentStateAdapter fragmentStateAdapter;
        fragmentStateAdapter = this.this$0.f31756fa;
        if (fragmentStateAdapter != null) {
            return fragmentStateAdapter.mo8888b();
        }
        Intrinsics.m3918f("pagerAdapter");
        throw null;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    @NotNull
    /* renamed from: a */
    public IPagerTitleView mo3470a(@NotNull Context context, final int i) {
        Intrinsics.m3923c(context, "context");
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText(this.f31758b.get(i).m14629b());
        simplePagerTitleView.setNormalColor(Color.parseColor("#818586"));
        simplePagerTitleView.setSelectedColor(Color.parseColor("#ed5871"));
        final XJHotMainFragment xJHotMainFragment = this.this$0;
        simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.K.c.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XJHotMainFragment$initViewPagerIndicator$1.m10278a(XJHotMainFragment.this, i, view);
            }
        });
        return simplePagerTitleView;
    }

    /* renamed from: a */
    public static final void m10278a(XJHotMainFragment this$0, int i, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager))).setCurrentItem(i);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    @NotNull
    /* renamed from: a */
    public IPagerIndicator mo3471a(@NotNull Context context) {
        Intrinsics.m3923c(context, "context");
        WrapPagerIndicator wrapPagerIndicator = new WrapPagerIndicator(context);
        wrapPagerIndicator.setFillColor(Color.parseColor("#ebe4e3"));
        return wrapPagerIndicator;
    }
}
