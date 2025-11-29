package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.WorkerParameters;

/* compiled from: StartWorkRunnable.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class j implements Runnable {
    private androidx.work.impl.j o0;
    private String p0;
    private WorkerParameters.a q0;

    public j(androidx.work.impl.j jVar, String str, WorkerParameters.a aVar) {
        this.o0 = jVar;
        this.p0 = str;
        this.q0 = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.o0.i().a(this.p0, this.q0);
    }
}
