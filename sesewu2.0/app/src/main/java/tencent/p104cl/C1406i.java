package tencent.p104cl;

import android.content.Intent;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.riye.search.RiYeSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p127dc.C1528f0;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: RiYeMainFragment.kt */
/* renamed from: tencent.cl.i */
/* loaded from: classes.dex */
public final class C1406i extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f6984k0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f6985h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<Pair<String, Integer>> f6986i0 = new ArrayList();

    /* renamed from: j0 */
    public FragmentStateAdapter f6987j0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m9343e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m9343e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.cl.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1406i iVar = C1406i.this;
                int i = C1406i.f6984k0;
                C5964j.m2153e(iVar, "this$0");
                iVar.m950K0().finish();
            }
        });
        ((ImageView) m9343e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.cl.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1406i iVar = C1406i.this;
                int i = C1406i.f6984k0;
                C5964j.m2153e(iVar, "this$0");
                ActivityC6903p K0 = iVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                iVar.m926W0(new Intent(K0, RiYeSearchActivity.class));
            }
        });
        this.f6987j0 = new RiYeMainFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m9343e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f6987j0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f6987j0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m9343e1(R.id.title_indicator)).setBackgroundResource(R.color.you_shou_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C1405h(this));
                ((MagicIndicator) m9343e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m9343e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m9343e1(R.id.view_pager);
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
        this.f6985h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        List<Pair<String, Integer>> list = C1528f0.f7574f;
        C5964j.m2154d(list, "TABS");
        for (Pair<String, Integer> pair : list) {
            List<Pair<String, Integer>> list2 = this.f6986i0;
            C5964j.m2154d(pair, "it");
            list2.add(pair);
        }
    }

    /* renamed from: e1 */
    public View m9343e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6985h0;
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
        this.f6985h0.clear();
    }
}
