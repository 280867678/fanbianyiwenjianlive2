package tencent.p255he;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangTabConfig;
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

/* compiled from: BangBangTangVideoTabFragment.kt */
/* renamed from: tencent.he.j */
/* loaded from: classes.dex */
public final class C2272j extends BaseNiDongDeFragment {

    /* renamed from: i0 */
    public FragmentStateAdapter f10261i0;

    /* renamed from: h0 */
    public Map<Integer, View> f10260h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final List<BangBangTangTabConfig> f10262j0 = new ArrayList();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_smt_video_tab;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m8278e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f10261i0 = new BangBangTangVideoTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m8278e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f10261i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f10261i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m8278e1(R.id.title_indicator)).setBackgroundResource(R.color.hg_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C2271i(this));
                ((MagicIndicator) m8278e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m8278e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m8278e1(R.id.view_pager);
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
        this.f10260h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f10262j0.clear();
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("key_activity_param_1");
            C5964j.m2155c(parcelableArrayList);
            C5964j.m2154d(parcelableArrayList, "getParcelableArrayList<B…t.KEY_ACTIVITY_PARAM_1)!!");
            this.f10262j0.addAll(parcelableArrayList);
        }
        if (this.f10262j0.isEmpty()) {
            AnimatorSetCompat.m2317s0("配置获取失败,请稍后重试");
            m950K0().finish();
        }
    }

    /* renamed from: e1 */
    public View m8278e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10260h0;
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
        this.f10260h0.clear();
    }
}
