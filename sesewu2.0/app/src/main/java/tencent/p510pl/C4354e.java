package tencent.p510pl;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.widget.ScaleTransitionPagerTitleView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.ArrayList;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.BezierPagerIndicator;
import tencent.p127dc.RandomKeywords;
import tencent.p239gt.CommonNavigatorAdapter;
import tencent.p239gt.IPagerIndicator;
import tencent.p239gt.IPagerTitleView;
import tencent.p455ns.Tuples;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* compiled from: ShanQueMainTabFragment.kt */
/* renamed from: tencent.pl.e */
/* loaded from: classes.dex */
public final class C4354e extends CommonNavigatorAdapter {
    public final /* synthetic */ C4355f this$0;

    public C4354e(C4355f fVar) {
        this.this$0 = fVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f17269i0;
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
        ArrayList<Tuples<String, String>> arrayList = this.this$0.f17270j0;
        if (arrayList != null) {
            l.setText(RandomKeywords.m9086a(arrayList.get(i).m6700c()));
            l.setTextSize(18.0f);
            l.setNormalColor(this.this$0.m939Q().getColor(R.color.hg_text_normal_color));
            l.setSelectedColor(this.this$0.m939Q().getColor(R.color.black));
            final C4355f fVar = this.this$0;
            l.setOnClickListener(new View.OnClickListener() { // from class: tencent.pl.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C4355f fVar2 = C4355f.this;
                    int i2 = i;
                    C5964j.m2153e(fVar2, "this$0");
                    ((ViewPager2) fVar2.m4901e1(R.id.view_pager)).setCurrentItem(i2);
                }
            });
            return l;
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }
}
