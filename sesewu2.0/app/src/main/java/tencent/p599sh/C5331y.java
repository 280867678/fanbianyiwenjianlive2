package tencent.p599sh;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p444nh.LSJUtil;
import tencent.p486os.C4211b;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;

/* compiled from: LTCategoryDetailMainFragment.kt */
/* renamed from: tencent.sh.y */
/* loaded from: classes.dex */
public final class C5331y extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f20316o0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f20318i0;

    /* renamed from: l0 */
    public String f20321l0;

    /* renamed from: n0 */
    public int f20323n0;

    /* renamed from: h0 */
    public Map<Integer, View> f20317h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final ArrayList<String> f20319j0 = C4211b.m5270a("最新", "热门");

    /* renamed from: k0 */
    public String f20320k0 = "";

    /* renamed from: m0 */
    public boolean f20322m0 = true;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_category_detail;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        if (!this.f20322m0) {
            ((ConstraintLayout) m3506e1(R.id.root_container)).setBackgroundResource(R.color.nana_action_bar_bg);
        }
        ((TextView) m3506e1(R.id.nav_title)).setText(this.f20320k0);
        TextView textView = (TextView) m3506e1(R.id.nav_title);
        Resources Q = m939Q();
        boolean z = this.f20322m0;
        int i = R.color.black;
        textView.setTextColor(Q.getColor(z ? R.color.black : R.color.nana_normal_text_color));
        ImageView imageView = (ImageView) m3506e1(R.id.nav_back);
        Resources Q2 = m939Q();
        if (!this.f20322m0) {
            i = R.color.nana_normal_text_color;
        }
        imageView.setImageTintList(ColorStateList.valueOf(Q2.getColor(i)));
        ((ImageView) m3506e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.sh.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5331y yVar = C5331y.this;
                int i2 = C5331y.f20316o0;
                C5964j.m2153e(yVar, "this$0");
                yVar.m950K0().finish();
            }
        });
        this.f20318i0 = new LTCategoryDetailMainFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m3506e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f20318i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f20318i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                if (!this.f20322m0) {
                    ((MagicIndicator) m3506e1(R.id.title_indicator)).setBackgroundResource(R.color.nana_action_bar_bg);
                }
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C5330x(this));
                ((MagicIndicator) m3506e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m3506e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m3506e1(R.id.view_pager);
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
        this.f20317h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        String string = m948L0().getString("key_activity_param_1");
        C5964j.m2155c(string);
        C5964j.m2154d(string, "requireArguments().getSt…t.KEY_ACTIVITY_PARAM_1)!!");
        this.f20321l0 = string;
        String string2 = m948L0().getString("key_activity_param_title");
        C5964j.m2155c(string2);
        C5964j.m2154d(string2, "requireArguments().getSt…Y_ACTIVITY_PARAM_TITLE)!!");
        this.f20320k0 = string2;
        int i = m948L0().getInt("key_activity_param_platform");
        this.f20323n0 = i;
        this.f20322m0 = LSJUtil.m6734z(i);
    }

    /* renamed from: e1 */
    public View m3506e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f20317h0;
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
        this.f20317h0.clear();
    }
}
