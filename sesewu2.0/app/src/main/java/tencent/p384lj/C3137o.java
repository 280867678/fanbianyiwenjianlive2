package tencent.p384lj;

import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2NavInfo;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p291ij.MTApi;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: MTVideosMainFragment.kt */
/* renamed from: tencent.lj.o */
/* loaded from: classes.dex */
public final class C3137o extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f13458k0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f13459h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<MTV2NavInfo> f13460i0 = new ArrayList();

    /* renamed from: j0 */
    public FragmentStateAdapter f13461j0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_main;
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13459h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Objects.requireNonNull(MTApi.f10918a);
        MTApi eVar = MTApi.C2458a.f10920b;
        if (eVar != null) {
            this.f9200e0.mo1729c(eVar.m8105d().m3712c(C3134j.f13450a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.lj.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3137o oVar = C3137o.this;
                    List list = (List) obj;
                    int i = C3137o.f13458k0;
                    C5964j.m2153e(oVar, "this$0");
                    oVar.f13460i0.clear();
                    List<MTV2NavInfo> list2 = oVar.f13460i0;
                    C5964j.m2154d(list, "it");
                    list2.addAll(list);
                    if (oVar.f13460i0.size() == 0) {
                        AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                        oVar.m950K0().finish();
                        return;
                    }
                    oVar.f13461j0 = new MTVideosMainFragment(oVar);
                    ViewPager2 viewPager2 = (ViewPager2) oVar.m7142e1(R.id.view_pager);
                    FragmentStateAdapter fragmentStateAdapter = oVar.f13461j0;
                    if (fragmentStateAdapter != null) {
                        viewPager2.setAdapter(fragmentStateAdapter);
                        FragmentStateAdapter fragmentStateAdapter2 = oVar.f13461j0;
                        if (fragmentStateAdapter2 != null) {
                            viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                            CommonNavigator commonNavigator = new CommonNavigator(oVar.m946M0());
                            commonNavigator.setAdapter(new C3136n(oVar));
                            ((MagicIndicator) oVar.m7142e1(R.id.title_indicator)).setNavigator(commonNavigator);
                            MagicIndicator magicIndicator = (MagicIndicator) oVar.m7142e1(R.id.title_indicator);
                            C5964j.m2154d(magicIndicator, "title_indicator");
                            ViewPager2 viewPager22 = (ViewPager2) oVar.m7142e1(R.id.view_pager);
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
            }, new AbstractC5960c() { // from class: tencent.lj.g
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3137o oVar = C3137o.this;
                    Throwable th = (Throwable) obj;
                    int i = C3137o.f13458k0;
                    C5964j.m2153e(oVar, "this$0");
                    AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                    oVar.m950K0().finish();
                }
            }));
        }
    }

    /* renamed from: e1 */
    public View m7142e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13459h0;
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
        this.f13459h0.clear();
    }
}
