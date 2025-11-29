package tencent.p389lo;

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

/* compiled from: XiongMaoMainTabFragment.kt */
/* renamed from: tencent.lo.j */
/* loaded from: classes.dex */
public final class C3180j extends CommonNavigatorAdapter {
    public final /* synthetic */ C3181k this$0;

    public C3180j(C3181k kVar) {
        this.this$0 = kVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f13534i0;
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
        e0.setColors(Integer.valueOf(XJUtil.m3453y(R.color.hg_text_selected_color)));
        return e0;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        ScaleTransitionPagerTitleView l = outline.m3617l(context, UContent.f3484Q, context);
        l.setText(RandomKeywords.m9086a(this.this$0.f13535j0.get(i).f13525b));
        l.setTextSize(18.0f);
        l.setNormalColor(this.this$0.m939Q().getColor(R.color.hg_text_normal_color));
        l.setSelectedColor(this.this$0.m939Q().getColor(R.color.black));
        final C3181k kVar = this.this$0;
        l.setOnClickListener(new View.OnClickListener() { // from class: tencent.lo.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3181k kVar2 = C3181k.this;
                int i2 = i;
                C5964j.m2153e(kVar2, "this$0");
                ((ViewPager2) kVar2.m7124e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return l;
    }
}
