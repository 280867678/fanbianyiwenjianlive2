package android.support.constraint.p012a.p013a;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: android.support.constraint.a.a.o */
/* loaded from: classes.dex */
public class ResolutionNode {

    /* renamed from: h */
    HashSet<ResolutionNode> f447h = new HashSet<>(2);

    /* renamed from: i */
    int f448i = 0;

    /* renamed from: a */
    public void mo25931a() {
    }

    /* renamed from: a */
    public void m25930a(ResolutionNode oVar) {
        this.f447h.add(oVar);
    }

    /* renamed from: b */
    public void mo25929b() {
        this.f448i = 0;
        this.f447h.clear();
    }

    /* renamed from: e */
    public void m25928e() {
        this.f448i = 0;
        Iterator<ResolutionNode> it2 = this.f447h.iterator();
        while (it2.hasNext()) {
            it2.next().m25928e();
        }
    }

    /* renamed from: f */
    public void m25927f() {
        this.f448i = 1;
        Iterator<ResolutionNode> it2 = this.f447h.iterator();
        while (it2.hasNext()) {
            it2.next().mo25931a();
        }
    }

    /* renamed from: g */
    public boolean m25926g() {
        return this.f448i == 1;
    }
}
