package tencent.p380lf;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import tencent.p239gt.CommonNavigatorAdapter;
import tencent.p239gt.IPagerIndicator;
import tencent.p239gt.IPagerTitleView;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HGShouYeTabFragment.kt */
/* renamed from: tencent.lf.m */
/* loaded from: classes.dex */
public final class C3101m extends CommonNavigatorAdapter {
    public final /* synthetic */ C3102n this$0;

    public C3101m(C3102n nVar) {
        this.this$0 = nVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f13312i0;
        if (fragmentStateAdapter != null) {
            return fragmentStateAdapter.getItemCount();
        }
        C5964j.m2147k("pagerAdapter");
        throw null;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: b */
    public IPagerIndicator mo86b(Context context) {
        BezierPagerIndicator e0 = outline.m3630e0(context, UContent.f3484Q, context);
        e0.setColors(Integer.valueOf(this.this$0.m939Q().getColor(R.color.hg_text_selected_color)));
        return e0;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        C5964j.m2153e(context, UContent.f3484Q);
        ColorTransitionPagerTitleView colorTransitionPagerTitleView = new ColorTransitionPagerTitleView(context);
        colorTransitionPagerTitleView.setText(this.this$0.f13313j0.get(i).getName());
        colorTransitionPagerTitleView.setTextSize(18.0f);
        colorTransitionPagerTitleView.setNormalColor(this.this$0.m939Q().getColor(R.color.hg_text_normal_color));
        colorTransitionPagerTitleView.setSelectedColor(this.this$0.m939Q().getColor(R.color.black));
        final C3102n nVar = this.this$0;
        colorTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: tencent.lf.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3102n nVar2 = C3102n.this;
                int i2 = i;
                C5964j.m2153e(nVar2, "this$0");
                ((ViewPager2) nVar2.m7176e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return colorTransitionPagerTitleView;
    }
}
