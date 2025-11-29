package com.google.firebase.p237g;

import com.google.firebase.components.AbstractC4411f;
import com.google.firebase.components.C4405b;
import com.google.firebase.components.C4426o;
import java.util.Iterator;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.g.b */
/* loaded from: classes2.dex */
public class C4440b implements AbstractC4445g {

    /* renamed from: a */
    private final String f25115a;

    /* renamed from: b */
    private final C4442d f25116b;

    C4440b(Set<AbstractC4443e> set, C4442d dVar) {
        this.f25115a = m16688a(set);
        this.f25116b = dVar;
    }

    @Override // com.google.firebase.p237g.AbstractC4445g
    /* renamed from: a */
    public String mo16678a() {
        if (this.f25116b.m16685a().isEmpty()) {
            return this.f25115a;
        }
        return this.f25115a + ' ' + m16688a(this.f25116b.m16685a());
    }

    /* renamed from: a */
    private static String m16688a(Set<AbstractC4443e> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<AbstractC4443e> it = set.iterator();
        while (it.hasNext()) {
            AbstractC4443e next = it.next();
            sb.append(next.mo16682a());
            sb.append('/');
            sb.append(next.mo16680b());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static C4405b<AbstractC4445g> m16687b() {
        return C4405b.m16776a(AbstractC4445g.class).m16756a(C4426o.m16716c(AbstractC4443e.class)).m16757a(C4441c.m16686a()).m16752c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ AbstractC4445g m16689a(AbstractC4411f fVar) {
        return new C4440b(fVar.mo16702b(AbstractC4443e.class), C4442d.m16683b());
    }
}
