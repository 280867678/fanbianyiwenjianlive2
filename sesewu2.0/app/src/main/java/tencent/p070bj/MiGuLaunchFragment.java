package tencent.p070bj;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.migu.main.MiGuMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p039aj.MiGuApi;
import tencent.p063bc.AppApiService;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1561w;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
import tencent.p542qm.EnumC4689a;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.bj.e */
/* loaded from: classes.dex */
public final class MiGuLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f6078g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f6079f0 = new LinkedHashMap();

    public MiGuLaunchFragment() {
        C5964j.m2154d(MiGuLaunchFragment.class.getSimpleName(), "MiGuLaunchFragment::class.java.simpleName");
        EnumC4689a aVar = EnumC4689a.MiGu;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f6079f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.mg_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        MiGuApi.C0915a aVar = MiGuApi.f5538a;
        String str = C1561w.f7764a;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = MiGuApi.C0915a.f5541c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        MiGuApi.C0915a.f5540b = (MiGuApi) bVar.m9604b().m9610b(MiGuApi.class);
        Objects.requireNonNull(aVar);
        if (MiGuApi.C0915a.f5540b == null) {
            AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
            m950K0().finish();
            return;
        }
        CompositeDisposable aVar2 = this.f9200e0;
        AppApiService.C1054a aVar3 = AppApiService.f6004a;
        SingleFromCallable bVar2 = new SingleFromCallable(CallableC1095c.f6076a);
        C5964j.m2154d(bVar2, "fromCallable {\n         …).data.info\n            }");
        aVar2.mo1729c(aVar3.m9673a(bVar2).m3709f(new AbstractC5960c() { // from class: tencent.bj.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                MiGuLaunchFragment eVar = MiGuLaunchFragment.this;
                List list = (List) obj;
                int i = MiGuLaunchFragment.f6078g0;
                C5964j.m2153e(eVar, "this$0");
                C5964j.m2154d(list, "it");
                ActivityC6903p K0 = eVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list);
                C5964j.m2153e(K0, "activity");
                C5964j.m2153e(arrayList, "data");
                Intent intent = new Intent(K0, MiGuMainActivity.class);
                intent.putParcelableArrayListExtra("key_activity_param_1", arrayList);
                eVar.m926W0(intent);
                eVar.m950K0().finish();
            }
        }, new AbstractC5960c() { // from class: tencent.bj.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                MiGuLaunchFragment eVar = MiGuLaunchFragment.this;
                Throwable th = (Throwable) obj;
                int i = MiGuLaunchFragment.f6078g0;
                C5964j.m2153e(eVar, "this$0");
                AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                eVar.m950K0().finish();
            }
        }));
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        m948L0().getInt("key_activity_param_platform");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f6079f0.clear();
    }
}
