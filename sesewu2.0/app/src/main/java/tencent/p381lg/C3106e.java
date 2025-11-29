package tencent.p381lg;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw.v2.widget.ScaleTransitionPagerTitleView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.ArrayList;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import tencent.p127dc.RandomKeywords;
import tencent.p239gt.CommonNavigatorAdapter;
import tencent.p239gt.IPagerIndicator;
import tencent.p239gt.IPagerTitleView;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* compiled from: KSMainTabFragment.kt */
/* renamed from: tencent.lg.e */
/* loaded from: classes.dex */
public final class C3106e extends CommonNavigatorAdapter {
    public final /* synthetic */ C3107f this$0;

    public C3106e(C3107f fVar) {
        this.this$0 = fVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f13321i0;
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
        e0.setColors(Integer.valueOf(XJUtil.m3453y(R.color.ks_tab_title_selected)));
        return e0;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        ScaleTransitionPagerTitleView l = outline.m3617l(context, UContent.f3484Q, context);
        ArrayList<KSTab> arrayList = this.this$0.f13322j0;
        if (arrayList != null) {
            l.setText(RandomKeywords.m9086a(arrayList.get(i).getName()));
            l.setTextSize(18.0f);
            l.setNormalColor(-7829368);
            l.setSelectedColor(XJUtil.m3453y(R.color.ks_tab_indicator_selected));
            final C3107f fVar = this.this$0;
            l.setOnClickListener(new View.OnClickListener() { // from class: tencent.lg.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C3107f fVar2 = C3107f.this;
                    int i2 = i;
                    C5964j.m2153e(fVar2, "this$0");
                    ((ViewPager2) fVar2.m7175e1(R.id.view_pager)).setCurrentItem(i2);
                }
            });
            return l;
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }
}
