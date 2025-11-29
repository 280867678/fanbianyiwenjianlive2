package tencent.p599sh;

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
import tencent.p444nh.LSJUtil;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* compiled from: LTAVCategoryMainFragment.kt */
/* renamed from: tencent.sh.v */
/* loaded from: classes.dex */
public final class C5329v extends CommonNavigatorAdapter {
    public final /* synthetic */ LTAVCategoryMainFragment this$0;

    public C5329v(LTAVCategoryMainFragment tVar) {
        this.this$0 = tVar;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: a */
    public int mo87a() {
        FragmentStateAdapter fragmentStateAdapter = this.this$0.f20313i0;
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
        Integer[] numArr = new Integer[1];
        numArr[0] = Integer.valueOf(XJUtil.m3453y((LSJUtil.m6737w() || LSJUtil.m6735y()) ? R.color.lt_selected_text_color : R.color.nana_selected_text_color));
        e0.setColors(numArr);
        return e0;
    }

    @Override // tencent.p239gt.CommonNavigatorAdapter
    /* renamed from: c */
    public IPagerTitleView mo85c(Context context, final int i) {
        ScaleTransitionPagerTitleView l = outline.m3617l(context, UContent.f3484Q, context);
        l.setText(this.this$0.f20314j0.get(i));
        l.setTextSize(18.0f);
        l.setNormalColor((LSJUtil.m6737w() || LSJUtil.m6735y()) ? -7829368 : XJUtil.m3453y(R.color.nana_normal_text_color));
        l.setSelectedColor(XJUtil.m3453y((LSJUtil.m6737w() || LSJUtil.m6735y()) ? R.color.lt_selected_text_color : R.color.nana_selected_text_color));
        final LTAVCategoryMainFragment tVar = this.this$0;
        l.setOnClickListener(new View.OnClickListener() { // from class: tencent.sh.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LTAVCategoryMainFragment tVar2 = LTAVCategoryMainFragment.this;
                int i2 = i;
                C5964j.m2153e(tVar2, "this$0");
                ((ViewPager2) tVar2.m3508e1(R.id.view_pager)).setCurrentItem(i2);
            }
        });
        return l;
    }
}
