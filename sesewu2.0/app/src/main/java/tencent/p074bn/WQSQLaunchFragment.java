package tencent.p074bn;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.wqsq.main.WQSQMainActivity;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p191fc.BaseFragment;
import tencent.p362ks.Schedulers;
import tencent.p542qm.EnumC4689a;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;
import tencent.p821zm.WQSQApi;

/* renamed from: tencent.bn.d */
/* loaded from: classes.dex */
public final class WQSQLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f6124g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f6125f0 = new LinkedHashMap();

    public WQSQLaunchFragment() {
        EnumC4689a aVar = EnumC4689a.WQSQ;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f6125f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.wqsq_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        WQSQApi.C7269a aVar = WQSQApi.f27567a;
        Objects.requireNonNull(aVar);
        if (WQSQApi.C7269a.f27569b == null) {
            m9654c1();
            return;
        }
        Objects.requireNonNull(aVar);
        WQSQApi eVar = WQSQApi.C7269a.f27569b;
        if (eVar == null) {
            m9654c1();
            return;
        }
        CompositeDisposable aVar2 = this.f9200e0;
        C5964j.m2155c(eVar);
        aVar2.mo1729c(eVar.m65d().m3712c(C1126b.f6122a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.bn.a
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                WQSQLaunchFragment dVar = WQSQLaunchFragment.this;
                List list = (List) obj;
                int i = WQSQLaunchFragment.f6124g0;
                C5964j.m2153e(dVar, "this$0");
                C5964j.m2154d(list, "it");
                ActivityC6903p K0 = dVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                C5964j.m2153e(K0, "activity");
                C5964j.m2153e(list, "navInfos");
                Intent intent = new Intent(K0, WQSQMainActivity.class);
                intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(list));
                dVar.m926W0(intent);
                dVar.m950K0().finish();
            }
        }, new AbstractC5960c() { // from class: tencent.bn.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                WQSQLaunchFragment dVar = WQSQLaunchFragment.this;
                Throwable th = (Throwable) obj;
                int i = WQSQLaunchFragment.f6124g0;
                C5964j.m2153e(dVar, "this$0");
                dVar.m9654c1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m9654c1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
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
        this.f6125f0.clear();
    }
}
