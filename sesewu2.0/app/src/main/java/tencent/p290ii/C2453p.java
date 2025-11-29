package tencent.p290ii;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuDetailResponse;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p228gi.ManManLuApi;
import tencent.p362ks.Schedulers;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuMainDetailTabFragment.kt */
/* renamed from: tencent.ii.p */
/* loaded from: classes.dex */
public final class C2453p extends BaseNiDongDeFragment {

    /* renamed from: o0 */
    public static final /* synthetic */ int f10906o0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f10908i0;

    /* renamed from: k0 */
    public int f10910k0;

    /* renamed from: l0 */
    public int f10911l0;

    /* renamed from: h0 */
    public Map<Integer, View> f10907h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final List<String> f10909j0 = new ArrayList();

    /* renamed from: m0 */
    public final List<ManManLuComic> f10912m0 = new ArrayList();

    /* renamed from: n0 */
    public final List<ManManLuComic> f10913n0 = new ArrayList();

    public C2453p() {
        int i = EnumC4689a.ManManLu.type;
        this.f10910k0 = i;
        this.f10911l0 = i;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m8109e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Group) m8109e1(R.id.loading_container)).setVisibility(0);
        ((ImageView) m8109e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ii.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2453p pVar = C2453p.this;
                int i = C2453p.f10906o0;
                C5964j.m2153e(pVar, "this$0");
                pVar.m950K0().finish();
            }
        });
        ((ImageView) m8109e1(R.id.nav_search)).setVisibility(4);
        ((MagicIndicator) m8109e1(R.id.title_indicator)).setBackgroundResource(R.color.hg_bg);
        Objects.requireNonNull(ManManLuApi.f9900a);
        ManManLuApi aVar = ManManLuApi.C2165a.f9902b;
        if (aVar == null) {
            AnimatorSetCompat.m2317s0("获取详情失败,请稍后重试");
            m950K0().finish();
            return;
        }
        CompositeDisposable aVar2 = this.f9200e0;
        C5964j.m2155c(aVar);
        aVar2.mo1729c(aVar.m8408j(this.f10911l0).m3712c(C2450j.f10900a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.ii.g
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C2453p pVar = C2453p.this;
                ManManLuDetailResponse manManLuDetailResponse = (ManManLuDetailResponse) obj;
                int i = C2453p.f10906o0;
                C5964j.m2153e(pVar, "this$0");
                pVar.f10912m0.clear();
                pVar.f10912m0.addAll(manManLuDetailResponse.getDirectory());
                pVar.f10913n0.clear();
                pVar.f10913n0.addAll(manManLuDetailResponse.getSamelike());
                ((Group) pVar.m8109e1(R.id.loading_container)).setVisibility(8);
                pVar.f10908i0 = new ManManLuMainDetailTabFragment(pVar);
                ViewPager2 viewPager2 = (ViewPager2) pVar.m8109e1(R.id.view_pager);
                FragmentStateAdapter fragmentStateAdapter = pVar.f10908i0;
                if (fragmentStateAdapter != null) {
                    viewPager2.setAdapter(fragmentStateAdapter);
                    FragmentStateAdapter fragmentStateAdapter2 = pVar.f10908i0;
                    if (fragmentStateAdapter2 != null) {
                        viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                        CommonNavigator commonNavigator = new CommonNavigator(pVar.m946M0());
                        commonNavigator.setAdapter(new C2452o(pVar));
                        ((MagicIndicator) pVar.m8109e1(R.id.title_indicator)).setNavigator(commonNavigator);
                        MagicIndicator magicIndicator = (MagicIndicator) pVar.m8109e1(R.id.title_indicator);
                        C5964j.m2154d(magicIndicator, "title_indicator");
                        ViewPager2 viewPager22 = (ViewPager2) pVar.m8109e1(R.id.view_pager);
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
        }, new AbstractC5960c() { // from class: tencent.ii.f
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                C2453p pVar = C2453p.this;
                Throwable th = (Throwable) obj;
                int i = C2453p.f10906o0;
                C5964j.m2153e(pVar, "this$0");
                ((SmartRefreshLayout) pVar.m8109e1(R.id.refreshLayout)).m11329q();
                AnimatorSetCompat.m2317s0("漫画获取失败");
            }
        }));
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f10907h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f10910k0 = bundle.getInt("key_activity_param_1", EnumC4689a.ManManLu.type);
            this.f10911l0 = bundle.getInt("key_activity_param_2", 0);
            this.f10909j0.clear();
            this.f10909j0.add("作品列表");
            this.f10909j0.add("相似作品");
        }
    }

    /* renamed from: e1 */
    public View m8109e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f10907h0;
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
        this.f10907h0.clear();
    }
}
