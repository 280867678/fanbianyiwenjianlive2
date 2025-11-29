package tencent.p628tf;

import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p486os.C4211b;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;

/* compiled from: HXTuiJianMainFragment.kt */
/* renamed from: tencent.tf.t */
/* loaded from: classes.dex */
public final class C5474t extends BaseNiDongDeFragment {

    /* renamed from: h0 */
    public Map<Integer, View> f20659h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public FragmentStateAdapter f20660i0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.hx_tui_jian_main_fragment;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ArrayList a = C4211b.m5270a(new HXTuiJianMainFragment(), new C5471q());
        this.f20660i0 = new C5472r(this, a);
        ViewPager2 viewPager2 = (ViewPager2) m3340e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f20660i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f20660i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setScrollPivotX(0.35f);
                commonNavigator.setAdapter(new C5473s(this, a));
                ((MagicIndicator) m3340e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m3340e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m3340e1(R.id.view_pager);
                C5964j.m2154d(viewPager22, "view_pager");
                OkHttpUtils.m3785j(magicIndicator, viewPager22);
                return;
            }
            C5964j.m2147k("pagerAdapter");
            throw null;
        }
        C5964j.m2147k("pagerAdapter");
        throw null;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f20659h0.clear();
    }

    /* renamed from: e1 */
    public View m3340e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20659h0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment, tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20659h0.clear();
    }
}
