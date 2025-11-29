package com.google.firebase.o;

import com.google.firebase.components.e;
import com.google.firebase.components.f;
import com.google.firebase.components.o;
import java.util.Iterator;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: a  reason: collision with root package name */
    private final String f7174a;

    /* renamed from: b  reason: collision with root package name */
    private final d f7175b;

    c(Set<e> set, d dVar) {
        this.f7174a = a(set);
        this.f7175b = dVar;
    }

    public static e<g> b() {
        return e.a(g.class).a(o.e(e.class)).a(b.a()).b();
    }

    @Override // com.google.firebase.o.g
    public String a() {
        if (this.f7175b.a().isEmpty()) {
            return this.f7174a;
        }
        return this.f7174a + ' ' + a(this.f7175b.a());
    }

    private static String a(Set<e> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<e> it = set.iterator();
        while (it.hasNext()) {
            e next = it.next();
            sb.append(next.a());
            sb.append('/');
            sb.append(next.b());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ g a(f fVar) {
        return new c(fVar.d(e.class), d.b());
    }
}
