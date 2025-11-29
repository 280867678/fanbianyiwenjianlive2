package tencent.p725wj;

import android.os.Bundle;
import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.papa51.api.model.Papa_Pa_Id;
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

/* compiled from: PaPaCategoryTabFragment.kt */
/* renamed from: tencent.wj.j */
/* loaded from: classes.dex */
public final class C6224j extends BaseNiDongDeFragment {

    /* renamed from: h0 */
    public Map<Integer, View> f23775h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<Papa_Pa_Id> f23776i0 = new ArrayList();

    /* renamed from: j0 */
    public String f23777j0 = "";

    /* renamed from: k0 */
    public String f23778k0 = "";

    /* renamed from: l0 */
    public FragmentStateAdapter f23779l0;

    /* renamed from: m0 */
    public int f23780m0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_bl_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m1772e1(R.id.search_container).setVisibility(8);
        int i = 0;
        for (Object obj : this.f23776i0) {
            i++;
            if (i < 0) {
                C4211b.m5260k();
                throw null;
            } else if (C5964j.m2157a(((Papa_Pa_Id) obj).getPa_id(), this.f23777j0)) {
                this.f23780m0 = i;
            }
        }
        this.f23779l0 = new PaPaCategoryTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m1772e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f23779l0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f23779l0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C6223i(this));
                ((MagicIndicator) m1772e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m1772e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m1772e1(R.id.view_pager);
                C5964j.m2154d(viewPager22, "view_pager");
                OkHttpUtils.m3785j(magicIndicator, viewPager22);
                ((ViewPager2) m1772e1(R.id.view_pager)).setCurrentItem(this.f23780m0);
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
        this.f23775h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            String string = bundle.getString("key_activity_param_1", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_1, \"\")");
            this.f23777j0 = string;
            String string2 = bundle.getString("key_activity_param_2", "");
            C5964j.m2154d(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f23778k0 = string2;
            this.f23776i0.clear();
            List<Papa_Pa_Id> list = this.f23776i0;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("key_activity_param_3");
            C5964j.m2155c(parcelableArrayList);
            C5964j.m2154d(parcelableArrayList, "getParcelableArrayList(A…t.KEY_ACTIVITY_PARAM_3)!!");
            list.addAll(parcelableArrayList);
        }
    }

    /* renamed from: e1 */
    public View m1772e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23775h0;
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
        this.f23775h0.clear();
    }
}
