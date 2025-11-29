package tencent.p286ie;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.lsj.search.LSJSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: CLMainTabFragment.kt */
/* renamed from: tencent.ie.f */
/* loaded from: classes.dex */
public final class C2417f extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f10845k0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f10847i0;

    /* renamed from: h0 */
    public Map<Integer, View> f10846h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final ArrayList<String> f10848j0 = C4211b.m5270a("%E6%94%BE%E6%98%A0%E5%8E%85", "%E6%96%B0%E7%89%87%E5%8C%BA", "%E6%8E%A8%E8%8D%90", "%E7%83%AD%E9%97%A8");

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m8116e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m8116e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ie.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2417f fVar = C2417f.this;
                int i = C2417f.f10845k0;
                C5964j.m2153e(fVar, "this$0");
                fVar.m950K0().finish();
            }
        });
        ((ImageView) m8116e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ie.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2417f fVar = C2417f.this;
                int i = C2417f.f10845k0;
                C5964j.m2153e(fVar, "this$0");
                ActivityC6903p K0 = fVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                int i2 = EnumC4689a.CL.type;
                C5964j.m2153e(K0, "activity");
                Intent intent = new Intent(K0, LSJSearchActivity.class);
                intent.putExtra("key_activity_param_1", i2);
                fVar.m926W0(intent);
            }
        });
        this.f10847i0 = new CLMainTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m8116e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f10847i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f10847i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m8116e1(R.id.title_indicator)).setBackgroundResource(R.color.lsg_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C2416e(this));
                ((MagicIndicator) m8116e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m8116e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m8116e1(R.id.view_pager);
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
        this.f10846h0.clear();
    }

    /* renamed from: e1 */
    public View m8116e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10846h0;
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
        this.f10846h0.clear();
    }
}
