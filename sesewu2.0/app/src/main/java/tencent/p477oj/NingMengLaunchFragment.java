package tencent.p477oj;

import android.view.View;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p191fc.BaseFragment;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;

/* renamed from: tencent.oj.c */
/* loaded from: classes.dex */
public final class NingMengLaunchFragment extends BaseFragment {

    /* renamed from: g0 */
    public static final /* synthetic */ int f16475g0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f16476f0 = new LinkedHashMap();

    public NingMengLaunchFragment() {
        C5964j.m2154d(NingMengLaunchFragment.class.getSimpleName(), "NingMengLaunchFragment::class.java.simpleName");
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_common_launch;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0109  */
    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo47a1() {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p477oj.NingMengLaunchFragment.mo47a1():void");
    }

    /* renamed from: c1 */
    public final void m5317c1() {
        AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
        m950K0().finish();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f16476f0.clear();
    }
}
