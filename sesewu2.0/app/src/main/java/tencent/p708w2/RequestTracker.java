package tencent.p708w2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import tencent.p801z2.AbstractC7120c;

/* renamed from: tencent.w2.r */
/* loaded from: classes.dex */
public class RequestTracker {

    /* renamed from: a */
    public final Set<AbstractC7120c> f23228a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public final List<AbstractC7120c> f23229b = new ArrayList();

    /* renamed from: c */
    public boolean f23230c;

    /* renamed from: a */
    public boolean m1909a(AbstractC7120c cVar) {
        boolean z = true;
        if (cVar == null) {
            return true;
        }
        boolean remove = this.f23228a.remove(cVar);
        if (!this.f23229b.remove(cVar) && !remove) {
            z = false;
        }
        if (z) {
            cVar.clear();
        }
        return z;
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f23228a.size() + ", isPaused=" + this.f23230c + "}";
    }
}
