package tencent.p384lj;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.widget.ScaleTransitionPagerTitleView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import tencent.p239gt.CommonNavigatorAdapter;
import tencent.p239gt.IPagerIndicator;
import tencent.p239gt.IPagerTitleView;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* compiled from: MTVideosMainFragment.kt */
/* renamed from: tencent.lj.n */
/* loaded from: classes.dex */
public final class C3136n extends CommonNavigatorAdapter {
    public final /* synthetic */ C3137o this$0;

    public C3136n(C3137o oVar) {
        this.this$0 = oVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f13461j0;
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
        e0.setColors(Integer.valueOf(XJUtil.m3453y(R.color.lt_selected_text_color)));
        return e0;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        ScaleTransitionPagerTitleView l = outline.m3617l(context, UContent.f3484Q, context);
        l.setText(this.this$0.f13460i0.get(i).getType_name());
        l.setTextSize(18.0f);
        l.setNormalColor(-7829368);
        l.setSelectedColor(XJUtil.m3453y(R.color.lt_selected_text_color));
        final C3137o oVar = this.this$0;
        l.setOnClickListener(new View.OnClickListener() { // from class: tencent.lj.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3137o oVar2 = C3137o.this;
                int i2 = i;
                C5964j.m2153e(oVar2, "this$0");
                ((ViewPager2) oVar2.m7142e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return l;
    }
}
