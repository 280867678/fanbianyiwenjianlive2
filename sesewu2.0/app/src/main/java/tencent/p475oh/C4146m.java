package tencent.p475oh;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p455ns.Tuples;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;

/* compiled from: LSJVideoMainTabFragment.kt */
/* renamed from: tencent.oh.m */
/* loaded from: classes.dex */
public final class C4146m extends BaseNiDongDeFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f16435m0 = 0;

    /* renamed from: j0 */
    public FragmentStateAdapter f16438j0;

    /* renamed from: k0 */
    public int f16439k0;

    /* renamed from: h0 */
    public Map<Integer, View> f16436h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<Tuples<String, Integer>> f16437i0 = new ArrayList();

    /* renamed from: l0 */
    public String f16440l0 = "";

    public C4146m() {
        C5964j.m2154d(C4146m.class.getSimpleName(), "LSJVideoMainTabFragment::class.java.simpleName");
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lsj_main_tab;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m5324e1(R.id.lsj_tool_bar).setBackgroundResource(R.color.lsg_bg);
        ((ImageView) m5324e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.oh.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4146m mVar = C4146m.this;
                int i = C4146m.f16435m0;
                C5964j.m2153e(mVar, "this$0");
                mVar.m950K0().finish();
            }
        });
        ((TextView) m5324e1(R.id.nav_title)).setText(this.f16440l0);
        ((TextView) m5324e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) m5324e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
        this.f16437i0.add(new Tuples<>("最新", 1));
        this.f16437i0.add(new Tuples<>("最热", 2));
        this.f16438j0 = new LSJVideoMainTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m5324e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f16438j0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f16438j0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C4145l(this));
                ((MagicIndicator) m5324e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m5324e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m5324e1(R.id.view_pager);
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
        this.f16436h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f16439k0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f16440l0 = string;
        }
    }

    /* renamed from: e1 */
    public View m5324e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f16436h0;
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
        this.f16436h0.clear();
    }
}
