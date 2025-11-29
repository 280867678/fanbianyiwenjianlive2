package tencent.p818zj;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaNav;
import com.qq.ssw.v2.nidongde.papa51.search.PaPaSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p562rb.OkHttpUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: PaPaMainTabFragment.kt */
/* renamed from: tencent.zj.n */
/* loaded from: classes.dex */
public final class C7249n extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f27534k0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f27535h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<PaPaNav> f27536i0 = new ArrayList();

    /* renamed from: j0 */
    public FragmentStateAdapter f27537j0;

    public C7249n() {
        new ArrayList();
        new ArrayList();
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_bl_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m84e1(R.id.platform_title)).setText("51Pa");
        View findViewById = m84e1(R.id.search_container).findViewById(R.id.bl_search_cover_view);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.zj.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C7249n nVar = C7249n.this;
                int i = C7249n.f27534k0;
                C5964j.m2153e(nVar, "this$0");
                ActivityC6903p K0 = nVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                nVar.m926W0(new Intent(K0, PaPaSearchActivity.class));
            }
        });
        this.f27537j0 = new PaPaMainTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m84e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f27537j0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f27537j0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C7248m(this));
                ((MagicIndicator) m84e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m84e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m84e1(R.id.view_pager);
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
        this.f27535h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        ArrayList<PaPaNav> parcelableArrayList;
        Bundle bundle = this.f26013f;
        if (!(bundle == null || (parcelableArrayList = bundle.getParcelableArrayList("key_activity_param_1")) == null)) {
            for (PaPaNav paPaNav : parcelableArrayList) {
                List<PaPaNav> list = this.f27536i0;
                C5964j.m2154d(paPaNav, "it");
                list.add(paPaNav);
            }
        }
        if (this.f27536i0.size() == 0) {
            AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
            m950K0().finish();
        }
    }

    /* renamed from: e1 */
    public View m84e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f27535h0;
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
        this.f27535h0.clear();
    }
}
