package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.j */
/* loaded from: classes.dex */
public class StartWorkRunnable implements Runnable {

    /* renamed from: a */
    private WorkManagerImpl f9989a;

    /* renamed from: b */
    private String f9990b;

    /* renamed from: c */
    private WorkerParameters.C1295a f9991c;

    public StartWorkRunnable(WorkManagerImpl jVar, String str, WorkerParameters.C1295a aVar) {
        this.f9989a = jVar;
        this.f9990b = str;
        this.f9991c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9989a.m34557k().m34629a(this.f9990b, this.f9991c);
    }
}
