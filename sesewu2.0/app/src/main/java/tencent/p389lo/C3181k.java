package tencent.p389lo;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassify;
import com.qq.ssw.v2.nidongde.xiongmao.p018av.search.XiongMaoAVSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p358ko.XiongMaoApi;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* compiled from: XiongMaoMainTabFragment.kt */
/* renamed from: tencent.lo.k */
/* loaded from: classes.dex */
public final class C3181k extends BaseNiDongDeFragment {

    /* renamed from: k0 */
    public static final /* synthetic */ int f13532k0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f13534i0;

    /* renamed from: h0 */
    public Map<Integer, View> f13533h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public List<XiongMaoAVTabType> f13535j0 = new ArrayList();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m7124e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((ImageView) m7124e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.lo.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3181k kVar = C3181k.this;
                int i = C3181k.f13532k0;
                C5964j.m2153e(kVar, "this$0");
                kVar.m950K0().finish();
            }
        });
        ((ImageView) m7124e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.lo.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3181k kVar = C3181k.this;
                int i = C3181k.f13532k0;
                C5964j.m2153e(kVar, "this$0");
                ActivityC6903p K0 = kVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                kVar.m926W0(new Intent(K0, XiongMaoAVSearchActivity.class));
            }
        });
        ((MagicIndicator) m7124e1(R.id.title_indicator)).setBackgroundResource(R.color.hg_bg);
        Objects.requireNonNull(XiongMaoApi.f12943a);
        XiongMaoApi aVar = XiongMaoApi.C2979a.f12945b;
        if (aVar != null) {
            this.f9200e0.mo1729c(aVar.m7326k(1, 6, 0).m3712c(C3177e.f13522a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.lo.f
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3181k kVar = C3181k.this;
                    List<XiongMaoVideoClassify> list = (List) obj;
                    int i = C3181k.f13532k0;
                    C5964j.m2153e(kVar, "this$0");
                    C5964j.m2154d(list, "it");
                    for (XiongMaoVideoClassify xiongMaoVideoClassify : list) {
                        kVar.f13535j0.add(new XiongMaoAVTabType(EnumC3179h.PU_TONG, xiongMaoVideoClassify.getName(), String.valueOf(xiongMaoVideoClassify.getId())));
                    }
                    kVar.f13534i0 = new XiongMaoMainTabFragment(kVar);
                    ViewPager2 viewPager2 = (ViewPager2) kVar.m7124e1(R.id.view_pager);
                    FragmentStateAdapter fragmentStateAdapter = kVar.f13534i0;
                    if (fragmentStateAdapter != null) {
                        viewPager2.setAdapter(fragmentStateAdapter);
                        FragmentStateAdapter fragmentStateAdapter2 = kVar.f13534i0;
                        if (fragmentStateAdapter2 != null) {
                            viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                            CommonNavigator commonNavigator = new CommonNavigator(kVar.m946M0());
                            commonNavigator.setAdapter(new C3180j(kVar));
                            ((MagicIndicator) kVar.m7124e1(R.id.title_indicator)).setNavigator(commonNavigator);
                            MagicIndicator magicIndicator = (MagicIndicator) kVar.m7124e1(R.id.title_indicator);
                            C5964j.m2154d(magicIndicator, "title_indicator");
                            ViewPager2 viewPager22 = (ViewPager2) kVar.m7124e1(R.id.view_pager);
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
            }, new AbstractC5960c() { // from class: tencent.lo.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C3181k kVar = C3181k.this;
                    Throwable th = (Throwable) obj;
                    int i = C3181k.f13532k0;
                    C5964j.m2153e(kVar, "this$0");
                    AnimatorSetCompat.m2317s0("配置获取失败,请稍后重试");
                    kVar.m950K0().finish();
                }
            }));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f13533h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        this.f13535j0.add(new XiongMaoAVTabType(EnumC3179h.TUI_JIAN, "推荐", ""));
        this.f13535j0.add(new XiongMaoAVTabType(EnumC3179h.ZHUAN_TI, "专题", ""));
        this.f13535j0.add(new XiongMaoAVTabType(EnumC3179h.PAI_HANG, "排行", ""));
    }

    /* renamed from: e1 */
    public View m7124e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f13533h0;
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
        this.f13533h0.clear();
    }
}
