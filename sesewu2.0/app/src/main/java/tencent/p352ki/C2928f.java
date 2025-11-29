package tencent.p352ki;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.manmanlu.search.ManManLuSearchActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Collection;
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
import tencent.p127dc.C1557u;
import tencent.p159ec.InMemoryRepo;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p362ks.Schedulers;
import tencent.p444nh.LSJUtil;
import tencent.p507pi.ManManLuHandler;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p640tr.CompositeDisposable;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* compiled from: ManManLuMainTabFragment.kt */
/* renamed from: tencent.ki.f */
/* loaded from: classes.dex */
public final class C2928f extends BaseNiDongDeFragment {

    /* renamed from: l0 */
    public static final /* synthetic */ int f12850l0 = 0;

    /* renamed from: i0 */
    public FragmentStateAdapter f12852i0;

    /* renamed from: h0 */
    public Map<Integer, View> f12851h0 = new LinkedHashMap();

    /* renamed from: j0 */
    public final List<Pair<String, String>> f12853j0 = new ArrayList();

    /* renamed from: k0 */
    public int f12854k0 = EnumC4689a.ManManLu.type;

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_yumi_videos_main;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Z0 */
    public void mo93Z0() {
        ((ConstraintLayout) m7351e1(R.id.root_container)).setBackgroundColor(m939Q().getColor(R.color.hg_bg));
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
        ((ImageView) m7351e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ki.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2928f fVar = C2928f.this;
                int i = C2928f.f12850l0;
                C5964j.m2153e(fVar, "this$0");
                fVar.m950K0().finish();
            }
        });
        ((ImageView) m7351e1(R.id.nav_search)).setOnClickListener(new View.OnClickListener() { // from class: tencent.ki.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2928f fVar = C2928f.this;
                int i = C2928f.f12850l0;
                C5964j.m2153e(fVar, "this$0");
                ActivityC6903p K0 = fVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                int i2 = fVar.f12854k0;
                C5964j.m2153e(K0, "activity");
                Intent intent = new Intent(K0, ManManLuSearchActivity.class);
                intent.putExtra("key_activity_param_1", i2);
                fVar.m926W0(intent);
            }
        });
        this.f12852i0 = new ManManLuMainTabFragment(this);
        ViewPager2 viewPager2 = (ViewPager2) m7351e1(R.id.view_pager);
        FragmentStateAdapter fragmentStateAdapter = this.f12852i0;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f12852i0;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                ((MagicIndicator) m7351e1(R.id.title_indicator)).setBackgroundResource(R.color.hg_bg);
                CommonNavigator commonNavigator = new CommonNavigator(m946M0());
                commonNavigator.setAdapter(new C2927e(this));
                ((MagicIndicator) m7351e1(R.id.title_indicator)).setNavigator(commonNavigator);
                MagicIndicator magicIndicator = (MagicIndicator) m7351e1(R.id.title_indicator);
                C5964j.m2154d(magicIndicator, "title_indicator");
                ViewPager2 viewPager22 = (ViewPager2) m7351e1(R.id.view_pager);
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
        this.f12851h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Collection<? extends Pair<String, String>> collection;
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f12854k0 = bundle.getInt("key_activity_param_1", EnumC4689a.ManManLu.type);
            this.f12853j0.clear();
            List<Pair<String, String>> list = this.f12853j0;
            ManManLuHandler aVar = ManManLuHandler.f17258a;
            if (LSJUtil.m6764B(ManManLuHandler.f17259b.type)) {
                collection = C1557u.f7737l;
                C5964j.m2154d(collection, "COMIC_TABS");
            } else {
                collection = new ArrayList<>();
            }
            list.addAll(collection);
        }
    }

    /* renamed from: e1 */
    public View m7351e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f12851h0;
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
        this.f12851h0.clear();
    }
}
