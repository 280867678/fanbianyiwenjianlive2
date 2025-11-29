package androidx.work.impl.utils;

import androidx.annotation.RestrictTo;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.h */
/* loaded from: classes.dex */
public class StartWorkRunnable implements Runnable {

    /* renamed from: a */
    private WorkManagerImpl f8512a;

    /* renamed from: b */
    private String f8513b;

    /* renamed from: c */
    private WorkerParameters.C1112a f8514c;

    public StartWorkRunnable(WorkManagerImpl hVar, String str, WorkerParameters.C1112a aVar) {
        this.f8512a = hVar;
        this.f8513b = str;
        this.f8514c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8512a.m30650k().m30689a(this.f8513b, this.f8514c);
    }
}
