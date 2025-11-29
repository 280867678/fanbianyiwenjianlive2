package tencent.p628tf;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.WrapPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import tencent.p222gc.BottomNavigationTab;
import tencent.p239gt.CommonNavigatorAdapter;
import tencent.p239gt.IPagerIndicator;
import tencent.p239gt.IPagerTitleView;
import tencent.p703vs.C5964j;

/* compiled from: HXTuiJianMainFragment.kt */
/* renamed from: tencent.tf.s */
/* loaded from: classes.dex */
public final class C5473s extends CommonNavigatorAdapter {

    /* renamed from: b */
    public final /* synthetic */ List<BottomNavigationTab> f20658b;
    public final /* synthetic */ C5474t this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public C5473s(C5474t tVar, List<? extends BottomNavigationTab> list) {
        this.this$0 = tVar;
        this.f20658b = list;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f20660i0;
        if (fragmentStateAdapter != null) {
            return fragmentStateAdapter.getItemCount();
        }
        C5964j.m2147k("pagerAdapter");
        throw null;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: b */
    public IPagerIndicator mo86b(Context context) {
        C5964j.m2153e(context, UContent.f3484Q);
        WrapPagerIndicator wrapPagerIndicator = new WrapPagerIndicator(context);
        wrapPagerIndicator.setFillColor(Color.parseColor("#ebe4e3"));
        return wrapPagerIndicator;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        C5964j.m2153e(context, UContent.f3484Q);
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText(this.f20658b.get(i).f9873a);
        simplePagerTitleView.setNormalColor(Color.parseColor("#818586"));
        simplePagerTitleView.setSelectedColor(Color.parseColor("#ed5871"));
        final C5474t tVar = this.this$0;
        simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: tencent.tf.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5474t tVar2 = C5474t.this;
                int i2 = i;
                C5964j.m2153e(tVar2, "this$0");
                ((ViewPager2) tVar2.m3340e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return simplePagerTitleView;
    }
}
