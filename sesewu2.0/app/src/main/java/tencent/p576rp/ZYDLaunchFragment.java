package tencent.p576rp;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1521c1;
import tencent.p191fc.BaseFragment;
import tencent.p362ks.Schedulers;
import tencent.p483op.ZYDApi;
import tencent.p542qm.EnumC4689a;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.rp.g */
/* loaded from: classes.dex */
public final class ZYDLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f20049g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f20050f0 = new LinkedHashMap();

    public ZYDLaunchFragment() {
        C5964j.m2154d(ZYDLaunchFragment.class.getSimpleName(), "ZYDLaunchFragment::class.java.simpleName");
        EnumC4689a aVar = EnumC4689a.ZYD;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f20050f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.zyd_luanch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ZYDApi.C4205a aVar = ZYDApi.f16538a;
        Objects.requireNonNull(aVar);
        if (ZYDApi.C4205a.f16540b == null) {
            m3735c1();
            return;
        }
        Objects.requireNonNull(aVar);
        ZYDApi aVar2 = ZYDApi.C4205a.f16540b;
        if (aVar2 == null) {
            m3735c1();
            return;
        }
        CompositeDisposable aVar3 = this.f9200e0;
        C5964j.m2155c(aVar2);
        String str = C1521c1.f7543a;
        C5964j.m2154d(str, "FETCH_IP_URL");
        aVar3.mo1729c(aVar2.m5294e(str).m3712c(C5230a.f20043a).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.rp.e
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0157, code lost:
                if (r14.length() > 0) goto L48;
             */
            @Override // tencent.p702vr.AbstractC5960c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void accept(java.lang.Object r14) {
                /*
                    Method dump skipped, instructions count: 465
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: tencent.p576rp.C5234e.accept(java.lang.Object):void");
            }
        }, new AbstractC5960c() { // from class: tencent.rp.f
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                ZYDLaunchFragment gVar = ZYDLaunchFragment.this;
                Throwable th = (Throwable) obj;
                int i = ZYDLaunchFragment.f20049g0;
                C5964j.m2153e(gVar, "this$0");
                gVar.m3735c1();
            }
        }));
    }

    /* renamed from: c1 */
    public final void m3735c1() {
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
        this.f20050f0.clear();
    }
}
