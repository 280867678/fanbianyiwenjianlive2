package tencent.p503pe;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJNavInfo;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJResponse;
import com.qq.ssw.v2.nidongde.daxiaojie.search.DXJSearchActivity;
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
import tencent.p127dc.C1531h;
import tencent.p159ec.InMemoryRepo;
import tencent.p191fc.BaseNiDongDeFragment;
import tencent.p362ks.Schedulers;
import tencent.p472oe.DXJApi;
import tencent.p542qm.EnumC4689a;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;
import tencent.p768y0.ActivityC6903p;

/* compiled from: DXJMainFragment.kt */
/* renamed from: tencent.pe.i */
/* loaded from: classes.dex */
public final class C4319i extends BaseNiDongDeFragment {

    /* renamed from: n0 */
    public static final /* synthetic */ int f17201n0 = 0;

    /* renamed from: i0 */
    public final String f17203i0;

    /* renamed from: j0 */
    public FragmentStateAdapter f17204j0;

    /* renamed from: k0 */
    public int f17205k0;

    /* renamed from: h0 */
    public Map<Integer, View> f17202h0 = new LinkedHashMap();

    /* renamed from: l0 */
    public String f17206l0 = "";

    /* renamed from: m0 */
    public final List<DXJNavInfo> f17207m0 = new ArrayList();

    public C4319i() {
        String simpleName = C4319i.class.getSimpleName();
        C5964j.m2154d(simpleName, "DXJMainFragment::class.java.simpleName");
        this.f17203i0 = simpleName;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_xfb_main;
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
        m4910e1(R.id.xfb_tool_bar).setBackgroundResource(R.color.wowo_toolbar);
        ((ImageView) m4910e1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.pe.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4319i iVar = C4319i.this;
                int i = C4319i.f17201n0;
                C5964j.m2153e(iVar, "this$0");
                iVar.m950K0().finish();
            }
        });
        ((TextView) m4910e1(R.id.nav_title)).setText(this.f17206l0);
        ((TextView) m4910e1(R.id.nav_title)).setTextColor(m939Q().getColor(R.color.white));
        ((ImageView) m4910e1(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(m939Q().getColor(R.color.white)));
        ImageView imageView = (ImageView) m4910e1(R.id.nav_search);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.pe.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4319i iVar = C4319i.this;
                int i = C4319i.f17201n0;
                C5964j.m2153e(iVar, "this$0");
                ActivityC6903p K0 = iVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                iVar.m926W0(new Intent(K0, DXJSearchActivity.class));
            }
        });
        String str = C1531h.f7581a + "/rar.ashx?action=menulist&time=" + System.currentTimeMillis();
        Objects.requireNonNull(DXJApi.f16400a);
        DXJApi iVar = DXJApi.C4119a.f16402b;
        if (iVar != null) {
            this.f9200e0.mo1729c(iVar.m5343d(str).m3712c(new AbstractC5961d() { // from class: tencent.pe.e
                @Override // tencent.p702vr.AbstractC5961d
                public final Object apply(Object obj) {
                    C4319i iVar2 = C4319i.this;
                    DXJResponse dXJResponse = (DXJResponse) obj;
                    int i = C4319i.f17201n0;
                    C5964j.m2153e(iVar2, "this$0");
                    C5964j.m2153e(dXJResponse, "it");
                    String str2 = iVar2.f17205k0 == EnumC4689a.DXJ_AV.type ? "长片" : "短片";
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : (Iterable) dXJResponse.getData()) {
                        if (C5964j.m2157a(((DXJNavInfo) obj2).getDes(), str2)) {
                            arrayList.add(obj2);
                        }
                    }
                    return arrayList;
                }
            }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.pe.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4319i iVar2 = C4319i.this;
                    List list = (List) obj;
                    int i = C4319i.f17201n0;
                    C5964j.m2153e(iVar2, "this$0");
                    if (list.isEmpty()) {
                        AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                        iVar2.m950K0().finish();
                        return;
                    }
                    iVar2.f17207m0.clear();
                    List<DXJNavInfo> list2 = iVar2.f17207m0;
                    C5964j.m2154d(list, "it");
                    list2.addAll(list);
                    iVar2.f17204j0 = new DXJMainFragment(iVar2);
                    ViewPager2 viewPager2 = (ViewPager2) iVar2.m4910e1(R.id.view_pager);
                    FragmentStateAdapter fragmentStateAdapter = iVar2.f17204j0;
                    if (fragmentStateAdapter != null) {
                        viewPager2.setAdapter(fragmentStateAdapter);
                        FragmentStateAdapter fragmentStateAdapter2 = iVar2.f17204j0;
                        if (fragmentStateAdapter2 != null) {
                            viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.getItemCount());
                            CommonNavigator commonNavigator = new CommonNavigator(iVar2.m946M0());
                            commonNavigator.setAdapter(new C4318h(iVar2));
                            ((MagicIndicator) iVar2.m4910e1(R.id.title_indicator)).setNavigator(commonNavigator);
                            MagicIndicator magicIndicator = (MagicIndicator) iVar2.m4910e1(R.id.title_indicator);
                            C5964j.m2154d(magicIndicator, "title_indicator");
                            ViewPager2 viewPager22 = (ViewPager2) iVar2.m4910e1(R.id.view_pager);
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
            }, new AbstractC5960c() { // from class: tencent.pe.c
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    C4319i iVar2 = C4319i.this;
                    int i = C4319i.f17201n0;
                    C5964j.m2153e(iVar2, "this$0");
                    Log.e(iVar2.f17203i0, "fetch channel failed", (Throwable) obj);
                    AnimatorSetCompat.m2317s0("获取平台信息失败,请稍后重试");
                    iVar2.m950K0().finish();
                }
            }));
        }
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: c1 */
    public void mo45c1() {
        this.f17202h0.clear();
    }

    @Override // tencent.p191fc.BaseNiDongDeFragment
    /* renamed from: d1 */
    public void mo44d1() {
        Bundle bundle = this.f26013f;
        if (bundle != null) {
            this.f17205k0 = bundle.getInt("key_activity_param_1");
            String string = bundle.getString("key_activity_param_3", "");
            C5964j.m2154d(string, "getString(KEY_ACTIVITY_PARAM_3, \"\")");
            this.f17206l0 = string;
        }
    }

    /* renamed from: e1 */
    public View m4910e1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f17202h0;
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
        this.f17202h0.clear();
    }
}
