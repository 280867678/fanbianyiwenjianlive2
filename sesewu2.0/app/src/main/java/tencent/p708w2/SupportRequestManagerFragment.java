package tencent.p708w2;

import android.content.Context;
import android.util.Log;
import java.util.HashSet;
import java.util.Set;
import tencent.p085c2.Glide;
import tencent.p085c2.RequestManager;
import tencent.p768y0.Fragment;
import tencent.p768y0.FragmentManager;

/* renamed from: tencent.w2.s */
/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: e0 */
    public final ActivityFragmentLifecycle f23231e0;

    /* renamed from: f0 */
    public final RequestManagerTreeNode f23232f0 = new C6045a();

    /* renamed from: g0 */
    public final Set<SupportRequestManagerFragment> f23233g0 = new HashSet();

    /* renamed from: h0 */
    public SupportRequestManagerFragment f23234h0;

    /* renamed from: i0 */
    public RequestManager f23235i0;

    /* renamed from: j0 */
    public Fragment f23236j0;

    /* compiled from: SupportRequestManagerFragment.java */
    /* renamed from: tencent.w2.s$a */
    /* loaded from: classes.dex */
    public class C6045a implements RequestManagerTreeNode {
        public C6045a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }

    public SupportRequestManagerFragment() {
        ActivityFragmentLifecycle aVar = new ActivityFragmentLifecycle();
        this.f23231e0 = aVar;
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: B0 */
    public void mo967B0() {
        this.f25992D = true;
        this.f23231e0.m1926d();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: C0 */
    public void mo965C0() {
        this.f25992D = true;
        this.f23231e0.m1925e();
    }

    /* renamed from: Y0 */
    public final Fragment m1908Y0() {
        Fragment mVar = this.f26028u;
        return mVar != null ? mVar : this.f23236j0;
    }

    /* renamed from: Z0 */
    public final void m1907Z0(Context context, FragmentManager b0Var) {
        m1906a1();
        SupportRequestManagerFragment f = Glide.m9552b(context).f6422f.m1913f(b0Var, null);
        this.f23234h0 = f;
        if (!equals(f)) {
            this.f23234h0.f23233g0.add(this);
        }
    }

    /* renamed from: a1 */
    public final void m1906a1() {
        SupportRequestManagerFragment sVar = this.f23234h0;
        if (sVar != null) {
            sVar.f23233g0.remove(this);
            this.f23234h0 = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [tencent.y0.m] */
    @Override // tencent.p768y0.Fragment
    /* renamed from: c0 */
    public void mo919c0(Context context) {
        super.mo919c0(context);
        SupportRequestManagerFragment sVar = this;
        while (true) {
            ?? r0 = sVar.f26028u;
            if (r0 == 0) {
                break;
            }
            sVar = r0;
        }
        FragmentManager b0Var = sVar.f26025r;
        if (b0Var != null) {
            try {
                m1907Z0(m968B(), b0Var);
            } catch (IllegalStateException e) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e);
                }
            }
        } else if (Log.isLoggable("SupportRMFragment", 5)) {
            Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
        }
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: k0 */
    public void mo913k0() {
        this.f25992D = true;
        this.f23231e0.m1927c();
        m1906a1();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: m0 */
    public void mo912m0() {
        this.f25992D = true;
        this.f23236j0 = null;
        m1906a1();
    }

    @Override // tencent.p768y0.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m1908Y0() + "}";
    }
}
