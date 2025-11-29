package com.hex.wanshiwu.v2.nidongde.yumi.video;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;

import java.util.List;
import kotlin.Tuples;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: YuMiVideosMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.video.YuMiVideosMainFragment$initViewPagerIndicator$1 */
/* loaded from: classes2.dex */
public final class YuMiVideosMainFragment$initViewPagerIndicator$1 extends CommonNavigatorAdapter {
    public final /* synthetic */ YuMiVideosMainFragment this$0;

    public YuMiVideosMainFragment$initViewPagerIndicator$1(YuMiVideosMainFragment yuMiVideosMainFragment) {
        this.this$0 = yuMiVideosMainFragment;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo3472a() {
        FragmentStateAdapter fragmentStateAdapter;
        fragmentStateAdapter = this.this$0.f32149fa;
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
        List list;
        Intrinsics.m3923c(context, "context");
        ColorTransitionPagerTitleView colorTransitionPagerTitleView = new ColorTransitionPagerTitleView(context);
        list = this.this$0.f32150ga;
        colorTransitionPagerTitleView.setText((CharSequence) ((Tuples) list.get(i)).m4420d());
        colorTransitionPagerTitleView.setTextSize(18.0f);
        colorTransitionPagerTitleView.setNormalColor(this.this$0.m38807G().getColor(R.color.ym_indicator_color));
        colorTransitionPagerTitleView.setSelectedColor(this.this$0.m38807G().getColor(R.color.ym_indicator_sel_color));
        final YuMiVideosMainFragment yuMiVideosMainFragment = this.this$0;
        colorTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.S.c.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YuMiVideosMainFragment$initViewPagerIndicator$1.m9311a(YuMiVideosMainFragment.this, i, view);
            }
        });
        return colorTransitionPagerTitleView;
    }

    /* renamed from: a */
    public static final void m9311a(YuMiVideosMainFragment this$0, int i, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager))).setCurrentItem(i);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    @NotNull
    /* renamed from: a */
    public IPagerIndicator mo3471a(@NotNull Context context) {
        Intrinsics.m3923c(context, "context");
        BezierPagerIndicator bezierPagerIndicator = new BezierPagerIndicator(context);
        bezierPagerIndicator.setColors(Integer.valueOf(this.this$0.m38807G().getColor(R.color.ym_indicator_sel_color)));
        return bezierPagerIndicator;
    }
}
