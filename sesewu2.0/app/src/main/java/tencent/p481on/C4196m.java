package tencent.p481on;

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

/* compiled from: XJHotMainFragment.kt */
/* renamed from: tencent.on.m */
/* loaded from: classes.dex */
public final class C4196m extends CommonNavigatorAdapter {

    /* renamed from: b */
    public final /* synthetic */ List<BottomNavigationTab> f16521b;
    public final /* synthetic */ C4197n this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public C4196m(C4197n nVar, List<? extends BottomNavigationTab> list) {
        this.this$0 = nVar;
        this.f16521b = list;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f16523i0;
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
        simplePagerTitleView.setText(this.f16521b.get(i).f9873a);
        simplePagerTitleView.setNormalColor(Color.parseColor("#818586"));
        simplePagerTitleView.setSelectedColor(Color.parseColor("#ed5871"));
        final C4197n nVar = this.this$0;
        simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: tencent.on.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4197n nVar2 = C4197n.this;
                int i2 = i;
                C5964j.m2153e(nVar2, "this$0");
                ((ViewPager2) nVar2.m5301e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return simplePagerTitleView;
    }
}
