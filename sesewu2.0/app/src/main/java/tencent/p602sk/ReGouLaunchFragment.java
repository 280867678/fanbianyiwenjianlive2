package tencent.p602sk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qq.ssw.v2.nidongde.regou.dsp.main.ReGouDSPMainActivity;
import com.qq.ssw.v2.nidongde.regou.video.main.ReGouGuoNeiMainActivity;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p191fc.BaseFragment;
import tencent.p478ok.ReGouAccountRepo;
import tencent.p542qm.EnumC4689a;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.sk.b */
/* loaded from: classes.dex */
public final class ReGouLaunchFragment extends BaseFragment {

    /* renamed from: h0 */
    public static final /* synthetic */ int f20335h0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f20336f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public int f20337g0 = EnumC4689a.ReGouDSP.type;

    /* compiled from: ReGouLaunchFragment.kt */
    /* renamed from: tencent.sk.b$a */
    /* loaded from: classes.dex */
    public static final class C5332a implements ReGouAccountRepo.AbstractC4178a {
        public C5332a() {
        }

        @Override // tencent.p478ok.ReGouAccountRepo.AbstractC4178a
        /* renamed from: a */
        public void mo3503a() {
            ReGouLaunchFragment bVar = ReGouLaunchFragment.this;
            int i = ReGouLaunchFragment.f20335h0;
            Objects.requireNonNull(bVar);
            AnimatorSetCompat.m2317s0("获取配置失败,请稍后重试");
            bVar.m950K0().finish();
        }

        @Override // tencent.p478ok.ReGouAccountRepo.AbstractC4178a
        /* renamed from: b */
        public void mo3502b() {
            Intent intent;
            ReGouLaunchFragment bVar = ReGouLaunchFragment.this;
            int i = bVar.f20337g0;
            EnumC4689a aVar = EnumC4689a.ReGouDSP;
            if (i == aVar.type) {
                ActivityC6903p K0 = bVar.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                int i2 = aVar.type;
                C5964j.m2153e(K0, "activity");
                intent = new Intent(K0, ReGouDSPMainActivity.class);
                intent.putExtra("key_activity_param_1", i2);
            } else {
                ActivityC6903p K02 = bVar.m950K0();
                C5964j.m2154d(K02, "requireActivity()");
                C5964j.m2153e(K02, "activity");
                intent = new Intent(K02, ReGouGuoNeiMainActivity.class);
            }
            bVar.m926W0(intent);
            bVar.m950K0().finish();
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        Map<Integer, View> map = this.f20336f0;
        View view2 = map.get(Integer.valueOf((int) R.id.root));
        view2 = null;
        if (view2 == null) {
            View view3 = this.f25994P;
            if (view3 != null && (view2 = view3.findViewById(R.id.root)) != null) {
                map.put(Integer.valueOf((int) R.id.root), view2);
            }
        }
        ((ConstraintLayout) view2).setBackgroundResource(R.drawable.jj_launch);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_lt_launch;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ReGouAccountRepo mVar = ReGouAccountRepo.f16490a;
        CompositeDisposable aVar = this.f9200e0;
        C5964j.m2154d(aVar, "disposables");
        mVar.m5316a(aVar, new C5332a());
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f20337g0 = m948L0().getInt("key_activity_param_platform");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f20336f0.clear();
    }
}
