package tencent.p708w2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import tencent.p023a3.Target;
import tencent.p118d3.C1479j;

/* renamed from: tencent.w2.t */
/* loaded from: classes.dex */
public final class TargetTracker implements LifecycleListener {

    /* renamed from: a */
    public final Set<Target<?>> f23237a = Collections.newSetFromMap(new WeakHashMap());

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: d */
    public void mo1905d() {
        Iterator it = ((ArrayList) C1479j.m9252e(this.f23237a)).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).mo1905d();
        }
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: i */
    public void mo1904i() {
        Iterator it = ((ArrayList) C1479j.m9252e(this.f23237a)).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).mo1904i();
        }
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: k */
    public void mo1903k() {
        Iterator it = ((ArrayList) C1479j.m9252e(this.f23237a)).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).mo1903k();
        }
    }
}
