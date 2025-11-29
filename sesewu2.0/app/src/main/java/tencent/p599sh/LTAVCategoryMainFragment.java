package tencent.p599sh;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p127dc.C1551r;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p444nh.LSJUtil;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* renamed from: tencent.sh.t */
/* loaded from: classes.dex */
public final class LTAVCategoryMainFragment extends BaseNiDongDeFragment {

    /* renamed from: l0 */
    public static final C5327a f20311l0 = new C5327a(null);

    /* renamed from: i0 */
    public FragmentStateAdapter f20313i0;

    /* renamed from: k0 */
    public int f20315k0;

    /* renamed from: h0 */
    public Map<Integer, View> f20312h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final List<String> f20314j0 = new ArrayList();

    /* compiled from: LTAVCategoryMainFragment.kt */
    /* renamed from: tencent.sh.t$a */
    /* loaded from: classes.dex */
    public static final class C5327a {
        public C5327a(DefaultConstructorMarker fVar) {
        }

        /* renamed from: a */
        public final LTAVCategoryMainFragment m3507a(int i, ArrayList<String> arrayList) {
            LTAVCategoryMainFragment tVar = new LTAVCategoryMainFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            if (arrayList == null) {
                arrayList = C1551r.f7701j;
            }
            bundle.putStringArrayList("key_activity_param_1", arrayList);
            tVar.m936R0(bundle);
            return tVar;
        }
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f20313i0 = new C5328u(this);
        ViewPager2 viewPager2 = (ViewPager2) m3508e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f20313i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f20313i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                if (LSJUtil.m6763C()) {
                    ((MagicIndicator) m3508e1(R.id.title_indicator)).setBackgroundResource(R.color.nana_action_bar_bg);
                    ((ConstraintLayout) m3508e1(R.id.root_container)).setBackgroundColor(XJUtil.m3453y(R.color.nana_action_bar_bg));
                }
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C5329v(this));
                ((MagicIndicator) m3508e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m3508e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m3508e1(R.id.view_pager);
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
        this.f20312h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f20315k0 = bundle.getInt("key_activity_param_platform");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("key_activity_param_1");
            if (stringArrayList != null) {
                for (String str : stringArrayList) {
                    List<String> list = this.f20314j0;
                    C5964j.m2154d(str, "it");
                    list.add(str);
                }
            }
        }
    }

    /* renamed from: e1 */
    public View m3508e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20312h0;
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
        this.f20312h0.clear();
    }
}
