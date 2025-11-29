package tencent.p446nj;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengChannel;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p362ks.Schedulers;
import tencent.p415mj.NingMengApi;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p627te.Channel;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: NingMengHomeFragment.kt */
/* renamed from: tencent.nj.q */
/* loaded from: classes.dex */
public final class C3501q extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f14903k0 = 0;

    /* renamed from: h0 */
    public Map<Integer, View> f14904h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<Channel> f14905i0 = new ArrayList();

    /* renamed from: j0 */
    public FragmentStateAdapter f14906j0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m6726e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
        ((MagicIndicator) m6726e1(R.id.title_indicator)).setBackgroundColor(m939Q().getColor(R.color.fg_action_bar_bg));
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f14904h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Objects.requireNonNull(NingMengApi.f13895a);
        NingMengApi iVar = NingMengApi.C3268a.f13897b;
        if (iVar != null) {
            this.f9200e0.mo1729c(iVar.m7015d().m3712c(C3487b.f14888a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.nj.a
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3501q qVar = C3501q.this;
                    List<NingMengChannel> list = (List) obj;
                    int i = C3501q.f14903k0;
                    C5964j.m2153e(qVar, "this$0");
                    C5964j.m2154d(list, "it");
                    for (NingMengChannel ningMengChannel : list) {
                        qVar.f14905i0.add(new Channel(ningMengChannel.getName(), String.valueOf(ningMengChannel.getId())));
                    }
                    qVar.f14906j0 = new NingMengHomeFragment(qVar);
                    ViewPager2 viewPager2 = (ViewPager2) qVar.m6726e1(R.id.view_pager);
                    FragmentStateAdapter fragmentStateAdapter = qVar.f14906j0;
                    if (fragmentStateAdapter != null) {
                        viewPager2.setAdapter(fragmentStateAdapter);
                        FragmentStateAdapter fragmentStateAdapter2 = qVar.f14906j0;
                        if (fragmentStateAdapter2 != null) {
                            viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                            ((MagicIndicator) qVar.m6726e1(R.id.title_indicator)).setBackgroundResource(R.color.fg_action_bar_bg);
                            CommonNavigator commonNavigator = new CommonNavigator(qVar.m946M0());
                            commonNavigator.setAdapter(new C3500p(qVar));
                            ((MagicIndicator) qVar.m6726e1(R.id.title_indicator)).setNavigator(commonNavigator);
                            MagicIndicator magicIndicator = (MagicIndicator) qVar.m6726e1(R.id.title_indicator);
                            C5964j.m2154d(magicIndicator, "title_indicator");
                            ViewPager2 viewPager22 = (ViewPager2) qVar.m6726e1(R.id.view_pager);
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
            }, new AbstractC5960c() { // from class: tencent.nj.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3501q qVar = C3501q.this;
                    Throwable th = (Throwable) obj;
                    int i = C3501q.f14903k0;
                    C5964j.m2153e(qVar, "this$0");
                    AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                    qVar.m950K0().finish();
                }
            }));
        }
    }

    /* renamed from: e1 */
    public View m6726e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f14904h0;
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
        this.f14904h0.clear();
    }
}
