package com.google.firebase.p217g;

import com.google.firebase.components.AbstractC4048f;
import com.google.firebase.components.C4042b;
import com.google.firebase.components.C4063o;
import java.util.Iterator;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.g.b */
/* loaded from: classes.dex */
public class C4077b implements AbstractC4082g {

    /* renamed from: a */
    private final String f23089a;

    /* renamed from: b */
    private final C4079d f23090b;

    C4077b(Set<AbstractC4080e> set, C4079d dVar) {
        this.f23089a = m14103a(set);
        this.f23090b = dVar;
    }

    @Override // com.google.firebase.p217g.AbstractC4082g
    /* renamed from: a */
    public String mo14093a() {
        if (this.f23090b.m14100a().isEmpty()) {
            return this.f23089a;
        }
        return this.f23089a + ' ' + m14103a(this.f23090b.m14100a());
    }

    /* renamed from: a */
    private static String m14103a(Set<AbstractC4080e> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<AbstractC4080e> it = set.iterator();
        while (it.hasNext()) {
            AbstractC4080e next = it.next();
            sb.append(next.mo14097a());
            sb.append('/');
            sb.append(next.mo14095b());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static C4042b<AbstractC4082g> m14102b() {
        return C4042b.m14191a(AbstractC4082g.class).m14171a(C4063o.m14131c(AbstractC4080e.class)).m14172a(C4078c.m14101a()).m14167c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ AbstractC4082g m14104a(AbstractC4048f fVar) {
        return new C4077b(fVar.mo14117b(AbstractC4080e.class), C4079d.m14098b());
    }
}
