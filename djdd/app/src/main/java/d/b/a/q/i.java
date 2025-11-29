package d.b.a.q;

import a.b.a.g0;
import android.content.Context;
import d.b.a.q.p.u;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: MultiTransformation.java */
/* loaded from: classes.dex */
public class i<T> implements n<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Collection<? extends n<T>> f6412a;

    @SafeVarargs
    public i(@g0 n<T>... nVarArr) {
        if (nVarArr.length != 0) {
            this.f6412a = Arrays.asList(nVarArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // d.b.a.q.n
    @g0
    public u<T> a(@g0 Context context, @g0 u<T> uVar, int i2, int i3) {
        Iterator<? extends n<T>> it = this.f6412a.iterator();
        u<T> uVar2 = uVar;
        while (it.hasNext()) {
            u<T> a2 = ((n) it.next()).a(context, uVar2, i2, i3);
            if (uVar2 != null && !uVar2.equals(uVar) && !uVar2.equals(a2)) {
                uVar2.a();
            }
            uVar2 = a2;
        }
        return uVar2;
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f6412a.equals(((i) obj).f6412a);
        }
        return false;
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return this.f6412a.hashCode();
    }

    public i(@g0 Collection<? extends n<T>> collection) {
        if (!collection.isEmpty()) {
            this.f6412a = collection;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        Iterator<? extends n<T>> it = this.f6412a.iterator();
        while (it.hasNext()) {
            ((n) it.next()).a(messageDigest);
        }
    }
}
