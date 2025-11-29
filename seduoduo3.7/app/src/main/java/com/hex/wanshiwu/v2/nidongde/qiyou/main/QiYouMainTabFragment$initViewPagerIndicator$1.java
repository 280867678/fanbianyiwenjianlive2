package com.hex.wanshiwu.v2.nidongde.qiyou.main;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouNavInfo;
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

/* compiled from: QiYouMainTabFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.main.QiYouMainTabFragment$initViewPagerIndicator$1 */
/* loaded from: classes2.dex */
public final class QiYouMainTabFragment$initViewPagerIndicator$1 extends CommonNavigatorAdapter {
    public final /* synthetic */ QiYouMainTabFragment this$0;

    public QiYouMainTabFragment$initViewPagerIndicator$1(QiYouMainTabFragment qiYouMainTabFragment) {
        this.this$0 = qiYouMainTabFragment;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo3472a() {
        FragmentStateAdapter fragmentStateAdapter;
        fragmentStateAdapter = this.this$0.f31144fa;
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
        Intrinsics.m3923c(context, "context");
        ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
        arrayList = this.this$0.f31145ga;
        if (arrayList != null) {
            scaleTransitionPagerTitleView.setText(RandomKeywords.m14655a(((QiYouNavInfo) arrayList.get(i)).getName()));
            scaleTransitionPagerTitleView.setTextSize(18.0f);
            scaleTransitionPagerTitleView.setNormalColor(this.this$0.m38807G().getColor(R.color.white));
            scaleTransitionPagerTitleView.setSelectedColor(this.this$0.m38807G().getColor(R.color.qiyou_indication_selected));
            final QiYouMainTabFragment qiYouMainTabFragment = this.this$0;
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.x.b.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QiYouMainTabFragment$initViewPagerIndicator$1.m11579a(QiYouMainTabFragment.this, i, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }
        Intrinsics.m3918f("navInfoData");
        throw null;
    }

    /* renamed from: a */
    public static final void m11579a(QiYouMainTabFragment this$0, int i, View view) {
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
        bezierPagerIndicator.setColors(Integer.valueOf(ResUtil.m8910a(R.color.qiyou_indication_selected)));
        return bezierPagerIndicator;
    }
}
