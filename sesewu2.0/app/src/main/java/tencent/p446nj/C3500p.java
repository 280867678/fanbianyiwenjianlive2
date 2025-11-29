package tencent.p446nj;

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

/* compiled from: NingMengHomeFragment.kt */
/* renamed from: tencent.nj.p */
/* loaded from: classes.dex */
public final class C3500p extends CommonNavigatorAdapter {
    public final /* synthetic */ C3501q this$0;

    public C3500p(C3501q qVar) {
        this.this$0 = qVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f14906j0;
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
        e0.setColors(Integer.valueOf(XJUtil.m3453y(R.color.fg_selected_text_color)));
        return e0;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        ScaleTransitionPagerTitleView l = outline.m3617l(context, UContent.f3484Q, context);
        l.setText(this.this$0.f14905i0.get(i).f20630a);
        l.setTextSize(22.0f);
        l.setNormalColor(XJUtil.m3453y(R.color.fg_normal_text_color));
        l.setSelectedColor(XJUtil.m3453y(R.color.fg_selected_text_color));
        final C3501q qVar = this.this$0;
        l.setOnClickListener(new View.OnClickListener() { // from class: tencent.nj.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3501q qVar2 = C3501q.this;
                int i2 = i;
                C5964j.m2153e(qVar2, "this$0");
                ((ViewPager2) qVar2.m6726e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return l;
    }
}
