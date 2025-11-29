package tencent.p510pl;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.shanque.search.ShanQueSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p455ns.Tuples;
import tencent.p486os.C4211b;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: ShanQueMainTabFragment.kt */
/* renamed from: tencent.pl.f */
/* loaded from: classes.dex */
public final class C4355f extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f17267k0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f17268h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public FragmentStateAdapter f17269i0;

    /* renamed from: j0 */
    public ArrayList<Tuples<String, String>> f17270j0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m4901e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m4901e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.pl.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4355f fVar = C4355f.this;
                int i = C4355f.f17267k0;
                C5964j.m2153e(fVar, "this$0");
                fVar.m950K0().finish();
            }
        });
        ((ImageView) m4901e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.pl.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4355f fVar = C4355f.this;
                int i = C4355f.f17267k0;
                C5964j.m2153e(fVar, "this$0");
                ActivityC6903p K0 = fVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                fVar.m926W0(new Intent(K0, ShanQueSearchActivity.class));
            }
        });
        this.f17269i0 = new ShanQueMainTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m4901e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f17269i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f17269i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m4901e1(R.id.title_indicator)).setBackgroundResource(R.color.hg_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C4354e(this));
                ((MagicIndicator) m4901e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m4901e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m4901e1(R.id.view_pager);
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
        this.f17268h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f17270j0 = C4211b.m5270a(new Tuples("推荐", "Video.getRecommendVideos"), new Tuples("热门", "Video.getVideoList"), new Tuples("原创", "Video.getOriginalVideo"));
    }

    /* renamed from: e1 */
    public View m4901e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f17268h0;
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
        this.f17268h0.clear();
    }
}
