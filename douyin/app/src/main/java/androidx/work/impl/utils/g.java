package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.impl.c;
import androidx.work.impl.j;
import androidx.work.l;

/* compiled from: PruneWorkRunnable.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class g implements Runnable {
    private final j o0;
    private final c p0 = new c();

    public g(j jVar) {
        this.o0 = jVar;
    }

    public l a() {
        return this.p0;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.o0.k().g().b();
            this.p0.a(l.f2406a);
        } catch (Throwable th) {
            this.p0.a(new l.b.a(th));
        }
    }
}
