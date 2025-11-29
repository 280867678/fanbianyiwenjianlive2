package tencent.p380lf;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGChannelModel;
import com.qq.ssw.v2.nidongde.p009hg.search.HGSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p486os.C4211b;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: HGShouYeTabFragment.kt */
/* renamed from: tencent.lf.n */
/* loaded from: classes.dex */
public final class C3102n extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f13310k0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f13312i0;

    /* renamed from: h0 */
    public Map<Integer, View> f13311h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final List<HGChannelModel> f13313j0 = C4211b.m5264g(new HGChannelModel(Boolean.TRUE, -1, "精选", 2));

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m7176e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m7176e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.lf.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3102n nVar = C3102n.this;
                int i = C3102n.f13310k0;
                C5964j.m2153e(nVar, "this$0");
                nVar.m950K0().finish();
            }
        });
        ((ImageView) m7176e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.lf.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3102n nVar = C3102n.this;
                int i = C3102n.f13310k0;
                C5964j.m2153e(nVar, "this$0");
                ActivityC6903p K0 = nVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                nVar.m926W0(new Intent(K0, HGSearchActivity.class));
            }
        });
        this.f13312i0 = new HGShouYeTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m7176e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f13312i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f13312i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m7176e1(R.id.title_indicator)).setBackgroundResource(R.color.hg_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C3101m(this));
                ((MagicIndicator) m7176e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m7176e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m7176e1(R.id.view_pager);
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
        this.f13311h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        List<HGChannelModel> list = this.f13313j0;
        ArrayList parcelableArrayList = m948L0().getParcelableArrayList("key_activity_param_1");
        C5964j.m2155c(parcelableArrayList);
        C5964j.m2154d(parcelableArrayList, "requireArguments().getPa…t.KEY_ACTIVITY_PARAM_1)!!");
        ArrayList arrayList = new ArrayList();
        for (Object obj : parcelableArrayList) {
            HGChannelModel hGChannelModel = (HGChannelModel) obj;
            if (hGChannelModel.getHasSelection() != null && hGChannelModel.getHasSelection().booleanValue() && !C5964j.m2157a(hGChannelModel.getName(), "付费专区") && !C5964j.m2157a(hGChannelModel.getName(), "黄瓜合作机构")) {
                arrayList.add(obj);
            }
        }
        list.addAll(arrayList);
    }

    /* renamed from: e1 */
    public View m7176e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13311h0;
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
        this.f13311h0.clear();
    }
}
