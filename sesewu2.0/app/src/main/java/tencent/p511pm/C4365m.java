package tencent.p511pm;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.widget.ScaleTransitionPagerTitleView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import tencent.p127dc.RandomKeywords;
import tencent.p239gt.CommonNavigatorAdapter;
import tencent.p239gt.IPagerIndicator;
import tencent.p239gt.IPagerTitleView;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* compiled from: TomVideosTabFragment.kt */
/* renamed from: tencent.pm.m */
/* loaded from: classes.dex */
public final class C4365m extends CommonNavigatorAdapter {
    public final /* synthetic */ C4366n this$0;

    public C4365m(C4366n nVar) {
        this.this$0 = nVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f17290i0;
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
        e0.setColors(Integer.valueOf(XJUtil.m3453y(R.color.zyd_text_selected_color)));
        return e0;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        ScaleTransitionPagerTitleView l = outline.m3617l(context, UContent.f3484Q, context);
        l.setText(RandomKeywords.m9086a(this.this$0.f17291j0.get(i).f13913b));
        l.setTextSize(18.0f);
        l.setNormalColor(-7829368);
        l.setSelectedColor(XJUtil.m3453y(R.color.zyd_text_selected_color));
        final C4366n nVar = this.this$0;
        l.setOnClickListener(new View.OnClickListener() { // from class: tencent.pm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4366n nVar2 = C4366n.this;
                int i2 = i;
                C5964j.m2153e(nVar2, "this$0");
                ((ViewPager2) nVar2.m4899e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return l;
    }
}
