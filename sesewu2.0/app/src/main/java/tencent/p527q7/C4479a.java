package tencent.p527q7;

import android.os.BadParcelableException;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import java.util.Objects;
import tencent.p465o7.BinderC3729e2;
import tencent.p465o7.C3684b2;
import tencent.p465o7.C3879o2;
import tencent.p558r7.AbstractC4867i6;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.q7.a */
/* loaded from: classes.dex */
public class C4479a {

    /* renamed from: a */
    public final C3879o2 f17753a;

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
    /* renamed from: tencent.q7.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4480a extends AbstractC4867i6 {
    }

    public C4479a(C3879o2 o2Var) {
        this.f17753a = o2Var;
    }

    /* renamed from: a */
    public void m4712a(AbstractC4480a aVar) {
        C3879o2 o2Var = this.f17753a;
        Objects.requireNonNull(o2Var);
        synchronized (o2Var.f15974e) {
            for (int i = 0; i < o2Var.f15974e.size(); i++) {
                if (aVar.equals(((Pair) o2Var.f15974e.get(i)).first)) {
                    Log.w(o2Var.f15970a, "OnEventListener already registered.");
                    return;
                }
            }
            BinderC3729e2 e2Var = new BinderC3729e2(aVar);
            o2Var.f15974e.add(new Pair(aVar, e2Var));
            if (o2Var.f15977h != null) {
                try {
                    o2Var.f15977h.registerOnMeasurementEventListener(e2Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(o2Var.f15970a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            o2Var.f15972c.execute(new C3684b2(o2Var, e2Var));
        }
    }
}
