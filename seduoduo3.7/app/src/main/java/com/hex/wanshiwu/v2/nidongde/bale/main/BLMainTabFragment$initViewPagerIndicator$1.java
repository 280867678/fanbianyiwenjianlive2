package com.hex.wanshiwu.v2.nidongde.bale.main;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLCategory;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: BLMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.main.BLMainTabFragment$initViewPagerIndicator$1 */
/* loaded from: classes2.dex */
public final class BLMainTabFragment$initViewPagerIndicator$1 extends CommonNavigatorAdapter {
    public final /* synthetic */ BLMainTabFragment this$0;

    public BLMainTabFragment$initViewPagerIndicator$1(BLMainTabFragment bLMainTabFragment) {
        this.this$0 = bLMainTabFragment;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo3472a() {
        FragmentStateAdapter fragmentStateAdapter;
        fragmentStateAdapter = this.this$0.f29501ga;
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
        list = this.this$0.f29500fa;
        colorTransitionPagerTitleView.setText(((BLCategory) list.get(i)).getTitle());
        colorTransitionPagerTitleView.setTextSize(18.0f);
        colorTransitionPagerTitleView.setNormalColor(this.this$0.m38807G().getColor(R.color.bl_text_normal_color));
        colorTransitionPagerTitleView.setSelectedColor(this.this$0.m38807G().getColor(R.color.bl_text_sel_color));
        final BLMainTabFragment bLMainTabFragment = this.this$0;
        colorTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.c.b.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BLMainTabFragment$initViewPagerIndicator$1.m14017a(BLMainTabFragment.this, i, view);
            }
        });
        return colorTransitionPagerTitleView;
    }

    /* renamed from: a */
    public static final void m14017a(BLMainTabFragment this$0, int i, View view) {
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
        bezierPagerIndicator.setColors(Integer.valueOf(this.this$0.m38807G().getColor(R.color.bl_text_sel_color)));
        return bezierPagerIndicator;
    }
}
