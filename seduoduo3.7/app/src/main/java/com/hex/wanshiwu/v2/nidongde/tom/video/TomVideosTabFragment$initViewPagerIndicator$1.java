package com.hex.wanshiwu.v2.nidongde.tom.video;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.tom.model.TomCategoryWrapper;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.widget.ScaleTransitionPagerTitleView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: TomVideosTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosTabFragment$initViewPagerIndicator$1 */
/* loaded from: classes2.dex */
public final class TomVideosTabFragment$initViewPagerIndicator$1 extends CommonNavigatorAdapter {
    public final /* synthetic */ TomVideosTabFragment this$0;

    public TomVideosTabFragment$initViewPagerIndicator$1(TomVideosTabFragment tomVideosTabFragment) {
        this.this$0 = tomVideosTabFragment;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo3472a() {
        FragmentStateAdapter fragmentStateAdapter;
        fragmentStateAdapter = this.this$0.f31480fa;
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
        ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
        list = this.this$0.f31481ga;
        scaleTransitionPagerTitleView.setText(RandomKeywords.m14655a(((TomCategoryWrapper) list.get(i)).getTitle()));
        scaleTransitionPagerTitleView.setTextSize(18.0f);
        scaleTransitionPagerTitleView.setNormalColor(-7829368);
        scaleTransitionPagerTitleView.setSelectedColor(ResUtil.m8910a(R.color.zyd_text_selected_color));
        final TomVideosTabFragment tomVideosTabFragment = this.this$0;
        scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.E.c.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TomVideosTabFragment$initViewPagerIndicator$1.m10786a(TomVideosTabFragment.this, i, view);
            }
        });
        return scaleTransitionPagerTitleView;
    }

    /* renamed from: a */
    public static final void m10786a(TomVideosTabFragment this$0, int i, View view) {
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
        bezierPagerIndicator.setColors(Integer.valueOf(ResUtil.m8910a(R.color.zyd_text_selected_color)));
        return bezierPagerIndicator;
    }
}
