package tencent.p034ae;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.bale.api.model.BLCategory;
import com.qq.ssw.v2.nidongde.bale.search.BLSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Tuples;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.Observable;
import tencent.p609sr.AndroidSchedulers;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p750xd.BLApi;
import tencent.p764xr.C6840a;
import tencent.p768y0.ActivityC6903p;

/* compiled from: BLMainTabFragment.kt */
/* renamed from: tencent.ae.o */
/* loaded from: classes.dex */
public final class C0884o extends BaseNiDongDeFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f5486m0 = 0;

    /* renamed from: j0 */
    public FragmentStateAdapter f5489j0;

    /* renamed from: h0 */
    public Map<Integer, View> f5487h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<BLCategory> f5488i0 = new ArrayList();

    /* renamed from: k0 */
    public final List<BLCategory> f5490k0 = new ArrayList();

    /* renamed from: l0 */
    public final List<BLCategory> f5491l0 = new ArrayList();

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_bl_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m9885e1(R.id.platform_title)).setText("芭乐视频");
        View findViewById = m9885e1(R.id.search_container).findViewById(R.id.bl_search_cover_view);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: tencent.ae.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0884o oVar = C0884o.this;
                int i = C0884o.f5486m0;
                C5964j.m2153e(oVar, "this$0");
                ActivityC6903p K0 = oVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                oVar.m926W0(new Intent(K0, BLSearchActivity.class));
            }
        });
        Objects.requireNonNull(BLApi.f25411a);
        BLApi iVar = BLApi.C6762a.f25413b;
        if (iVar != null) {
            this.f9200e0.mo1729c(Observable.m3718m(iVar.m1242e(), iVar.m1239h(), new BLMainTabFragment()).m3719l(Schedulers.f12965b).m3722i(AndroidSchedulers.m3436a()).m3721j(new AbstractC5960c() { // from class: tencent.ae.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C0884o oVar = C0884o.this;
                    Tuples fVar = (Tuples) obj;
                    int i = C0884o.f5486m0;
                    C5964j.m2153e(oVar, "this$0");
                    oVar.f5490k0.clear();
                    oVar.f5491l0.clear();
                    oVar.f5491l0.addAll((Collection) fVar.m6700c());
                    oVar.f5490k0.addAll((Collection) fVar.m6699d());
                    List<BLCategory> list = oVar.f5491l0;
                    if (!list.isEmpty()) {
                        oVar.f5488i0.clear();
                        oVar.f5488i0.add(new BLCategory(-1, "全部"));
                        oVar.f5488i0.addAll(list);
                        oVar.f5489j0 = new C0882m(oVar);
                        ViewPager2 viewPager2 = (ViewPager2) oVar.m9885e1(R.id.view_pager);
                        FragmentStateAdapter fragmentStateAdapter = oVar.f5489j0;
                        if (fragmentStateAdapter != null) {
                            viewPager2.setAdapter(fragmentStateAdapter);
                            FragmentStateAdapter fragmentStateAdapter2 = oVar.f5489j0;
                            if (fragmentStateAdapter2 != null) {
                                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                                CommonNavigator commonNavigator = new CommonNavigator(oVar.m946M0());
                                commonNavigator.setAdapter(new C0883n(oVar));
                                ((MagicIndicator) oVar.m9885e1(R.id.title_indicator)).setNavigator(commonNavigator);
                                MagicIndicator magicIndicator = (MagicIndicator) oVar.m9885e1(R.id.title_indicator);
                                C5964j.m2154d(magicIndicator, "title_indicator");
                                ViewPager2 viewPager22 = (ViewPager2) oVar.m9885e1(R.id.view_pager);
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
                }
            }, C0881j.f5478a, C6840a.f25595b, C6840a.f25596c));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f5487h0.clear();
    }

    /* renamed from: e1 */
    public View m9885e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f5487h0;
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
        this.f5487h0.clear();
    }
}
