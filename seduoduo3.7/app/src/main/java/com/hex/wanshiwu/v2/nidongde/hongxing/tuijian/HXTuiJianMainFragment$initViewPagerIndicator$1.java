package com.hex.wanshiwu.v2.nidongde.hongxing.tuijian;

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

/* compiled from: HXTuiJianMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXTuiJianMainFragment$initViewPagerIndicator$1 */
/* loaded from: classes2.dex */
public final class HXTuiJianMainFragment$initViewPagerIndicator$1 extends CommonNavigatorAdapter {

    /* renamed from: b */
    public final /* synthetic */ List<BottomNavigationTab> f29971b;
    public final /* synthetic */ HXTuiJianMainFragment this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public HXTuiJianMainFragment$initViewPagerIndicator$1(HXTuiJianMainFragment hXTuiJianMainFragment, List<? extends BottomNavigationTab> list) {
        this.this$0 = hXTuiJianMainFragment;
        this.f29971b = list;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo3472a() {
        FragmentStateAdapter fragmentStateAdapter;
        fragmentStateAdapter = this.this$0.f29969fa;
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
        simplePagerTitleView.setText(this.f29971b.get(i).m14629b());
        simplePagerTitleView.setNormalColor(Color.parseColor("#818586"));
        simplePagerTitleView.setSelectedColor(Color.parseColor("#ed5871"));
        final HXTuiJianMainFragment hXTuiJianMainFragment = this.this$0;
        simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.j.e.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HXTuiJianMainFragment$initViewPagerIndicator$1.m13303a(HXTuiJianMainFragment.this, i, view);
            }
        });
        return simplePagerTitleView;
    }

    /* renamed from: a */
    public static final void m13303a(HXTuiJianMainFragment this$0, int i, View view) {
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
