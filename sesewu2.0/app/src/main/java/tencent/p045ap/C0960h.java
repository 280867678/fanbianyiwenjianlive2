package tencent.p045ap;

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

/* compiled from: YJMainFragment.kt */
/* renamed from: tencent.ap.h */
/* loaded from: classes.dex */
public final class C0960h extends CommonNavigatorAdapter {
    public final /* synthetic */ C0961i this$0;

    public C0960h(C0961i iVar) {
        this.this$0 = iVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f5628j0;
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
        e0.setColors(Integer.valueOf(XJUtil.m3453y(R.color.yj_toolbar)));
        return e0;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        ScaleTransitionPagerTitleView l = outline.m3617l(context, UContent.f3484Q, context);
        l.setText(this.this$0.f5631m0.get(i).getName());
        l.setTextSize(20.0f);
        l.setNormalColor(-1);
        l.setSelectedColor(XJUtil.m3453y(R.color.white));
        final C0961i iVar = this.this$0;
        l.setOnClickListener(new View.OnClickListener() { // from class: tencent.ap.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0961i iVar2 = C0961i.this;
                int i2 = i;
                C5964j.m2153e(iVar2, "this$0");
                ((ViewPager2) iVar2.m9856e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return l;
    }
}
