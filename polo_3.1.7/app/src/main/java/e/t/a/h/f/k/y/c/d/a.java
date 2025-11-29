package e.t.a.h.f.k.y.c.d;

import android.support.annotation.NonNull;
import android.util.SparseArray;

/* compiled from: AnimationApi.java */
/* loaded from: classes2.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public SparseArray<c> f13809a;

    /* JADX WARN: Multi-variable type inference failed */
    public T a(@NonNull d dVar) {
        a((c) dVar);
        return this;
    }

    public void a(@NonNull c cVar) {
        if (this.f13809a == null) {
            this.f13809a = new SparseArray<>();
        }
        this.f13809a.delete(cVar.b());
        this.f13809a.append(cVar.b(), cVar);
    }
}
