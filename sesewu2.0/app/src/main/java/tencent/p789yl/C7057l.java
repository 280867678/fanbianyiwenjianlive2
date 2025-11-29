package tencent.p789yl;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p049at.C0969e;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;

/* compiled from: SMTVideoTabFragment.kt */
/* renamed from: tencent.yl.l */
/* loaded from: classes.dex */
public final class C7057l extends BaseNiDongDeFragment {

    /* renamed from: i0 */
    public FragmentStateAdapter f26602i0;

    /* renamed from: h0 */
    public Map<Integer, View> f26601h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final List<KSTab> f26603j0 = new ArrayList();

    /* renamed from: k0 */
    public int f26604k0 = EnumC4689a.SMT.type;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_smt_video_tab;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m515e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f26602i0 = new SMTVideoTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m515e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f26602i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f26602i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m515e1(R.id.title_indicator)).setBackgroundResource(R.color.hg_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C7056k(this));
                ((MagicIndicator) m515e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m515e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m515e1(R.id.view_pager);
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
        this.f26601h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f26603j0.clear();
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("key_activity_param_1");
            C5964j.m2155c(parcelableArrayList);
            C5964j.m2154d(parcelableArrayList, "getParcelableArrayList<K…t.KEY_ACTIVITY_PARAM_1)!!");
            this.f26604k0 = bundle.getInt("key_activity_param_2");
            ArrayList<KSTab> arrayList = new ArrayList();
            for (Object obj : parcelableArrayList) {
                if (true ^ C0969e.m9850b(((KSTab) obj).getName(), "91", false, 2)) {
                    arrayList.add(obj);
                }
            }
            for (KSTab kSTab : arrayList) {
                String type = kSTab.getType();
                if (C5964j.m2157a(type, "feature")) {
                    List<KSTab> list = this.f26603j0;
                    C5964j.m2154d(kSTab, "it");
                    list.add(0, kSTab);
                } else if (C5964j.m2157a(type, "vip")) {
                    List<KSTab> list2 = this.f26603j0;
                    C5964j.m2154d(kSTab, "it");
                    list2.add(1, kSTab);
                } else {
                    List<KSTab> list3 = this.f26603j0;
                    C5964j.m2154d(kSTab, "it");
                    list3.add(kSTab);
                }
            }
        }
        if (this.f26603j0.isEmpty()) {
            AnimatorSetCompat.m2317s0("配置获取失败,请稍后重试");
            m950K0().finish();
        }
    }

    /* renamed from: e1 */
    public View m515e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f26601h0;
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
        this.f26601h0.clear();
    }
}
