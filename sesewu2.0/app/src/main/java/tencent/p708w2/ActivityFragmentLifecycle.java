package tencent.p708w2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import tencent.p118d3.C1479j;

/* renamed from: tencent.w2.a */
/* loaded from: classes.dex */
public class ActivityFragmentLifecycle implements AbstractC6041l {

    /* renamed from: a */
    public final Set<LifecycleListener> f23207a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public boolean f23208b;

    /* renamed from: c */
    public boolean f23209c;

    @Override // tencent.p708w2.AbstractC6041l
    /* renamed from: a */
    public void mo1922a(LifecycleListener mVar) {
        this.f23207a.add(mVar);
        if (this.f23209c) {
            mVar.mo1903k();
        } else if (this.f23208b) {
            mVar.mo1904i();
        } else {
            mVar.mo1905d();
        }
    }

    @Override // tencent.p708w2.AbstractC6041l
    /* renamed from: b */
    public void mo1921b(LifecycleListener mVar) {
        this.f23207a.remove(mVar);
    }

    /* renamed from: c */
    public void m1927c() {
        this.f23209c = true;
        Iterator it = ((ArrayList) C1479j.m9252e(this.f23207a)).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).mo1903k();
        }
    }

    /* renamed from: d */
    public void m1926d() {
        this.f23208b = true;
        Iterator it = ((ArrayList) C1479j.m9252e(this.f23207a)).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).mo1904i();
        }
    }

    /* renamed from: e */
    public void m1925e() {
        this.f23208b = false;
        Iterator it = ((ArrayList) C1479j.m9252e(this.f23207a)).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).mo1905d();
        }
    }
}
