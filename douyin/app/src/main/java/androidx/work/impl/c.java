package androidx.work.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.n;
import androidx.work.l;
import c.c.b.a.a.a;

/* compiled from: OperationImpl.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class c implements l {

    /* renamed from: c  reason: collision with root package name */
    private final n<l.b> f2217c = new n<>();

    /* renamed from: d  reason: collision with root package name */
    private final androidx.work.impl.utils.r.c<l.b.c> f2218d = androidx.work.impl.utils.r.c.e();

    public c() {
        a(l.f2407b);
    }

    @Override // androidx.work.l
    @NonNull
    public a<l.b.c> a() {
        return this.f2218d;
    }

    @Override // androidx.work.l
    @NonNull
    public LiveData<l.b> getState() {
        return this.f2217c;
    }

    public void a(@NonNull l.b bVar) {
        this.f2217c.a((n<l.b>) bVar);
        if (bVar instanceof l.b.c) {
            this.f2218d.a((androidx.work.impl.utils.r.c<l.b.c>) ((l.b.c) bVar));
        } else if (bVar instanceof l.b.a) {
            this.f2218d.a(((l.b.a) bVar).a());
        }
    }
}
