package tencent.p191fc;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import tencent.p640tr.CompositeDisposable;
import tencent.p768y0.Fragment;

/* renamed from: tencent.fc.i */
/* loaded from: classes.dex */
public abstract class BaseFragment extends Fragment {

    /* renamed from: e0 */
    public CompositeDisposable f9200e0 = new CompositeDisposable();

    @Override // tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        mo93Z0();
        mo47a1();
    }

    /* renamed from: Y0 */
    public abstract int mo48Y0();

    /* renamed from: Z0 */
    public void mo93Z0() {
    }

    /* renamed from: a1 */
    public void mo47a1() {
    }

    /* renamed from: b1 */
    public boolean m8582b1() {
        return !this.f26019l && m898y() != null && !this.f26033z && m929V() && this.f25994P != null;
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        if (this.f25990B) {
            this.f25990B = false;
            if (m929V() && !this.f26032y) {
                this.f26026s.mo810l();
            }
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: j0 */
    public View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(mo48Y0(), viewGroup, false);
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        this.f9200e0.mo21f();
        this.f25992D = true;
    }
}
