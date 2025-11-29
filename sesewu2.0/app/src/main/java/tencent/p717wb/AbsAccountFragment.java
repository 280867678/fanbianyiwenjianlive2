package tencent.p717wb;

import android.os.Bundle;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p191fc.BaseFragment;
import tencent.p614t1.AwesomeProgressDialog;
import tencent.p703vs.C5964j;
import tencent.p768y0.ActivityC6903p;

/* renamed from: tencent.wb.a */
/* loaded from: classes.dex */
public abstract class AbsAccountFragment extends BaseFragment {

    /* renamed from: f0 */
    public Map<Integer, View> f23690f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public AwesomeProgressDialog f23691g0;

    /* renamed from: c1 */
    public void mo105c1() {
        this.f23690f0.clear();
    }

    /* renamed from: d1 */
    public final void m1798d1() {
        AwesomeProgressDialog iVar = this.f23691g0;
        if (iVar != null) {
            iVar.m3423c();
        } else {
            C5964j.m2147k("loadingDialog");
            throw null;
        }
    }

    /* renamed from: e1 */
    public final void m1797e1() {
        AwesomeProgressDialog iVar = this.f23691g0;
        if (iVar != null) {
            iVar.m3419g();
        } else {
            C5964j.m2147k("loadingDialog");
            throw null;
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        ActivityC6903p K0 = m950K0();
        C5964j.m2154d(K0, "requireActivity()");
        AwesomeProgressDialog iVar = new AwesomeProgressDialog(K0);
        iVar.m3420f("请稍候,马上就好啦～");
        AwesomeProgressDialog iVar2 = iVar;
        iVar2.m3422d(false);
        this.f23691g0 = iVar2;
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public /* synthetic */ void mo39l0() {
        super.mo39l0();
        mo105c1();
    }
}
