package tencent.p295in;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.xfb.search.XFBSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p049at.C0969e;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p562rb.OkHttpUtils;
import tencent.p627te.Channel;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: XFBMainFragment.kt */
/* renamed from: tencent.in.f */
/* loaded from: classes.dex */
public final class C2476f extends BaseNiDongDeFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f10946m0 = 0;

    /* renamed from: j0 */
    public FragmentStateAdapter f10949j0;

    /* renamed from: k0 */
    public int f10950k0;

    /* renamed from: h0 */
    public Map<Integer, View> f10947h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<Channel> f10948i0 = new ArrayList();

    /* renamed from: l0 */
    public String f10951l0 = "";

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_xfb_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        m8096e1(R.id.xfb_tool_bar).setBackgroundResource(R.color.wowo_toolbar);
        ((ImageView) m8096e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.in.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2476f fVar = C2476f.this;
                int i = C2476f.f10946m0;
                C5964j.m2153e(fVar, "this$0");
                fVar.m950K0().finish();
            }
        });
        ((TextView) m8096e1(R.id.nav_title)).setText(this.f10951l0);
        ((TextView) m8096e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) m8096e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
        ImageView imageView = (ImageView) m8096e1(R.id.nav_search);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.in.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2476f fVar = C2476f.this;
                int i = C2476f.f10946m0;
                C5964j.m2153e(fVar, "this$0");
                ActivityC6903p K0 = fVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                fVar.m926W0(new Intent(K0, XFBSearchActivity.class));
            }
        });
        this.f10949j0 = new XFBMainFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m8096e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f10949j0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f10949j0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C2475e(this));
                ((MagicIndicator) m8096e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m8096e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m8096e1(R.id.view_pager);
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
        this.f10947h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f10950k0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_2");
            if (string != null) {
                for (String str : C0969e.m9836p(string, new String[]{"&"}, false, 0, 6)) {
                    List p = C0969e.m9836p(str, new String[]{","}, false, 0, 6);
                    this.f10948i0.add(new Channel((String) p.get(0), (String) p.get(1)));
                }
            }
            String string2 = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string2, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f10951l0 = string2;
        }
        if (this.f10948i0.size() == 0) {
            AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
            m950K0().finish();
        }
    }

    /* renamed from: e1 */
    public View m8096e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10947h0;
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
        this.f10947h0.clear();
    }
}
