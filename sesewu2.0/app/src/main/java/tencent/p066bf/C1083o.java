package tencent.p066bf;

import android.view.View;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p063bc.AppApiUtil;
import tencent.p063bc.C1056f;
import tencent.p127dc.C1533i;
import tencent.p127dc.RandomKeywords;
import tencent.p159ec.InMemoryRepo;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p362ks.Schedulers;
import tencent.p562rb.OkHttpUtils;
import tencent.p627te.Channel;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* compiled from: FGHomeFragment.kt */
/* renamed from: tencent.bf.o */
/* loaded from: classes.dex */
public final class C1083o extends BaseNiDongDeFragment {

    /* renamed from: h0 */
    public Map<Integer, View> f6049h0 = new LinkedHashMap();

    /* renamed from: i0 */
    public final List<Channel> f6050i0 = new ArrayList();

    /* renamed from: j0 */
    public FragmentStateAdapter f6051j0;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        CompositeDisposable aVar = this.f9200e0;
        C5964j.m2154d(aVar, "disposables");
        if (!SPRepo.m1193e().m1192f()) {
            Objects.requireNonNull(AppApiService.f6004a);
            AppApiService dVar = AppApiService.C1054a.f6006b;
            if (dVar != null) {
                AppApiRequestBuilder cVar = AppApiRequestBuilder.f6002a;
                byte[] bArr = InMemoryRepo.m8890a().f8455g;
                C5964j.m2154d(bArr, "getInstance().videos");
                aVar.mo1729c(dVar.m9691e(cVar.m9696f(bArr)).m3707h(Schedulers.f12965b).m3709f(AppApiUtil.f6009a, C1056f.f6010a));
            }
        }
        this.f6051j0 = new FGHomeFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m9668e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f6051j0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f6051j0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m9668e1(R.id.title_indicator)).setBackgroundResource(R.color.fg_action_bar_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C1082n(this));
                ((MagicIndicator) m9668e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m9668e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m9668e1(R.id.view_pager);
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
        this.f6049h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        List<String> list = C1533i.f7605n;
        C5964j.m2154d(list, "FG_TABS");
        for (String str : list) {
            List<Channel> list2 = this.f6050i0;
            String a = RandomKeywords.m9086a(str);
            C5964j.m2154d(a, "decodeRandomWord(it)");
            C5964j.m2154d(str, "it");
            list2.add(new Channel(a, str));
        }
        if (this.f6050i0.size() == 0) {
            AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
            m950K0().finish();
        }
    }

    /* renamed from: e1 */
    public View m9668e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f6049h0;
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
        this.f6049h0.clear();
    }
}
