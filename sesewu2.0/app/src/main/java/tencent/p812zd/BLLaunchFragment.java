package tencent.p812zd;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.bale.main.BaLeMainActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import tencent.p143ds.SingleFromCallable;
import tencent.p191fc.BaseFragment;
import tencent.p332jt.OkHttpClient;
import tencent.p362ks.Schedulers;
import tencent.p455ns.Unit;
import tencent.p562rb.OkHttpUtils;
import tencent.p609sr.AndroidSchedulers;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;

/* renamed from: tencent.zd.e */
/* loaded from: classes.dex */
public final class BLLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f27462h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f27463f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public final OkHttpClient f27464g0;

    public BLLaunchFragment() {
        OkHttpClient.C2775b bVar = new OkHttpClient.C2775b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.m7673c(5L, timeUnit);
        bVar.m7672d(10L, timeUnit);
        bVar.m7670f(5L, timeUnit);
        bVar.f12077w = true;
        bVar.m7674b(null);
        bVar.m7671e(OkHttpUtils.m3800B());
        this.f27464g0 = new OkHttpClient(bVar);
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f27463f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.bl_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        this.f9200e0.mo1729c(new SingleFromCallable(new Callable() { // from class: tencent.zd.a
            /* JADX WARN: Removed duplicated region for block: B:23:0x00ed  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00ef  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00f2 A[SYNTHETIC] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 247
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: tencent.p812zd.CallableC7207a.call():java.lang.Object");
            }
        }).m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a()).m3709f(new AbstractC5960c() { // from class: tencent.zd.c
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                BLLaunchFragment eVar = BLLaunchFragment.this;
                Unit mVar = (Unit) obj;
                int i = BLLaunchFragment.f27462h0;
                C5964j.m2153e(eVar, "this$0");
                eVar.m926W0(new Intent(eVar.m950K0(), BaLeMainActivity.class));
                eVar.m950K0().finish();
            }
        }, new AbstractC5960c() { // from class: tencent.zd.b
            @Override // tencent.p702vr.AbstractC5960c
            public final void accept(Object obj) {
                BLLaunchFragment eVar = BLLaunchFragment.this;
                int i = BLLaunchFragment.f27462h0;
                C5964j.m2153e(eVar, "this$0");
                ((Throwable) obj).printStackTrace();
                AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
                eVar.m950K0().finish();
            }
        }));
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f27463f0.clear();
    }
}
