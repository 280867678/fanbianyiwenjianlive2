package tencent.p786yi;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.widget.ScaleTransitionPagerTitleView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.net.URLDecoder;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import tencent.p239gt.CommonNavigatorAdapter;
import tencent.p239gt.IPagerIndicator;
import tencent.p239gt.IPagerTitleView;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* compiled from: MieHuoGuanMainFragment.kt */
/* renamed from: tencent.yi.h */
/* loaded from: classes.dex */
public final class C7022h extends CommonNavigatorAdapter {
    public final /* synthetic */ C7023i this$0;

    public C7022h(C7023i iVar) {
        this.this$0 = iVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f26550k0;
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
        e0.setColors(Integer.valueOf(XJUtil.m3453y(R.color.wowo_toolbar)));
        return e0;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        ScaleTransitionPagerTitleView l = outline.m3617l(context, UContent.f3484Q, context);
        l.setText(URLDecoder.decode(this.this$0.f26549j0.get(i).f20630a));
        l.setTextSize(18.0f);
        l.setNormalColor(-7829368);
        l.setSelectedColor(XJUtil.m3453y(R.color.wowo_toolbar));
        final C7023i iVar = this.this$0;
        l.setOnClickListener(new View.OnClickListener() { // from class: tencent.yi.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C7023i iVar2 = C7023i.this;
                int i2 = i;
                C5964j.m2153e(iVar2, "this$0");
                ((ViewPager2) iVar2.m529e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return l;
    }
}
