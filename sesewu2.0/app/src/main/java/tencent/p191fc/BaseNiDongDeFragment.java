package tencent.p191fc;

import android.os.Bundle;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p468oa.C4098j;

/* renamed from: tencent.fc.j */
/* loaded from: classes.dex */
public abstract class BaseNiDongDeFragment extends BaseFragment {

    /* renamed from: f0 */
    public Map<Integer, View> f9201f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public final C4098j f9202g0 = new C4098j();

    /* renamed from: c1 */
    public void mo45c1() {
        this.f9201f0.clear();
    }

    /* renamed from: d1 */
    public void mo44d1() {
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        mo44d1();
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public /* synthetic */ void mo39l0() {
        super.mo39l0();
        mo45c1();
    }
}
