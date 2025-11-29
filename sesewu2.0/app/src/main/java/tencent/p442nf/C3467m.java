package tencent.p442nf;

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
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: HGVideosTabFragment.kt */
/* renamed from: tencent.nf.m */
/* loaded from: classes.dex */
public final class C3467m extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f14849k0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f14851i0;

    /* renamed from: h0 */
    public Map<Integer, View> f14850h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final List<HGChannelModel> f14852j0 = new ArrayList();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m6771e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m6771e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.nf.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3467m mVar = C3467m.this;
                int i = C3467m.f14849k0;
                C5964j.m2153e(mVar, "this$0");
                mVar.m950K0().finish();
            }
        });
        ((ImageView) m6771e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.nf.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3467m mVar = C3467m.this;
                int i = C3467m.f14849k0;
                C5964j.m2153e(mVar, "this$0");
                ActivityC6903p K0 = mVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                mVar.m926W0(new Intent(K0, HGSearchActivity.class));
            }
        });
        this.f14851i0 = new HGVideosTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m6771e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f14851i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f14851i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m6771e1(R.id.title_indicator)).setBackgroundResource(R.color.hg_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C3466l(this));
                ((MagicIndicator) m6771e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m6771e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m6771e1(R.id.view_pager);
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
        this.f14850h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        List<HGChannelModel> list = this.f14852j0;
        ArrayList parcelableArrayList = m948L0().getParcelableArrayList("key_activity_param_1");
        C5964j.m2155c(parcelableArrayList);
        C5964j.m2154d(parcelableArrayList, "requireArguments().getPa…t.KEY_ACTIVITY_PARAM_1)!!");
        ArrayList arrayList = new ArrayList();
        for (Object obj : parcelableArrayList) {
            HGChannelModel hGChannelModel = (HGChannelModel) obj;
            if (hGChannelModel.getHasSelection() != null && !hGChannelModel.getHasSelection().booleanValue() && !C5964j.m2157a(hGChannelModel.getName(), "付费专区")) {
                arrayList.add(obj);
            }
        }
        list.addAll(arrayList);
    }

    /* renamed from: e1 */
    public View m6771e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14850h0;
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
        this.f14850h0.clear();
    }
}
