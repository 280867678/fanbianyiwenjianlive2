package com.hex.wanshiwu.v2.nidongde.lutube.category;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.widget.ScaleTransitionPagerTitleView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: LTCategoryDetailMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTCategoryDetailMainFragment$initViewPagerIndicator$1 */
/* loaded from: classes2.dex */
public final class LTCategoryDetailMainFragment$initViewPagerIndicator$1 extends CommonNavigatorAdapter {
    public final /* synthetic */ LTCategoryDetailMainFragment this$0;

    public LTCategoryDetailMainFragment$initViewPagerIndicator$1(LTCategoryDetailMainFragment lTCategoryDetailMainFragment) {
        this.this$0 = lTCategoryDetailMainFragment;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo3472a() {
        FragmentStateAdapter fragmentStateAdapter;
        fragmentStateAdapter = this.this$0.f30648fa;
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
        ArrayList arrayList;
        boolean z;
        boolean z2;
        Intrinsics.m3923c(context, "context");
        ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
        arrayList = this.this$0.f30649ga;
        scaleTransitionPagerTitleView.setText((CharSequence) arrayList.get(i));
        scaleTransitionPagerTitleView.setTextSize(18.0f);
        z = this.this$0.f30652ja;
        scaleTransitionPagerTitleView.setNormalColor(z ? -7829368 : ResUtil.m8910a(R.color.nana_normal_text_color));
        z2 = this.this$0.f30652ja;
        scaleTransitionPagerTitleView.setSelectedColor(ResUtil.m8910a(z2 ? R.color.lt_selected_text_color : R.color.nana_selected_text_color));
        final LTCategoryDetailMainFragment lTCategoryDetailMainFragment = this.this$0;
        scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.q.b.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LTCategoryDetailMainFragment$initViewPagerIndicator$1.m12361a(LTCategoryDetailMainFragment.this, i, view);
            }
        });
        return scaleTransitionPagerTitleView;
    }

    /* renamed from: a */
    public static final void m12361a(LTCategoryDetailMainFragment this$0, int i, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager))).setCurrentItem(i);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    @NotNull
    /* renamed from: a */
    public IPagerIndicator mo3471a(@NotNull Context context) {
        boolean z;
        Intrinsics.m3923c(context, "context");
        BezierPagerIndicator bezierPagerIndicator = new BezierPagerIndicator(context);
        Integer[] numArr = new Integer[1];
        z = this.this$0.f30652ja;
        numArr[0] = Integer.valueOf(ResUtil.m8910a(z ? R.color.lt_selected_text_color : R.color.nana_selected_text_color));
        bezierPagerIndicator.setColors(numArr);
        return bezierPagerIndicator;
    }
}
