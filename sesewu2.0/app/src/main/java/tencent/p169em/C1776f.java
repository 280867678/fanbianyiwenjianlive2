package tencent.p169em;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.tianmei_fake.video.search.TianMeiFakeSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p127dc.C1538k0;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: TianMeiFakeMainFragment.kt */
/* renamed from: tencent.em.f */
/* loaded from: classes.dex */
public final class C1776f extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f8541k0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f8542h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<String> f8543i0 = new ArrayList();

    /* renamed from: j0 */
    public FragmentStateAdapter f8544j0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m8876e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.you_shou_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m8876e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.em.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1776f fVar = C1776f.this;
                int i = C1776f.f8541k0;
                C5964j.m2153e(fVar, "this$0");
                fVar.m950K0().finish();
            }
        });
        ((ImageView) m8876e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.em.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1776f fVar = C1776f.this;
                int i = C1776f.f8541k0;
                C5964j.m2153e(fVar, "this$0");
                ActivityC6903p K0 = fVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                fVar.m926W0(new Intent(K0, TianMeiFakeSearchActivity.class));
            }
        });
        this.f8544j0 = new TianMeiFakeMainFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m8876e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f8544j0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f8544j0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m8876e1(R.id.title_indicator)).setBackgroundResource(R.color.you_shou_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C1775e(this));
                ((MagicIndicator) m8876e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m8876e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m8876e1(R.id.view_pager);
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
        this.f8542h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        List<String> list = C1538k0.f7633h;
        C5964j.m2154d(list, "TABS");
        for (String str : list) {
            List<String> list2 = this.f8543i0;
            C5964j.m2154d(str, "it");
            list2.add(str);
        }
    }

    /* renamed from: e1 */
    public View m8876e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f8542h0;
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
        this.f8542h0.clear();
    }
}
