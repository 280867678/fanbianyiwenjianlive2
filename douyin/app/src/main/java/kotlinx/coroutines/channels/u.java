package kotlinx.coroutines.channels;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.c;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.internal.k;
import kotlinx.coroutines.selects.f;
import kotlinx.coroutines.selects.g;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConflatedChannel.kt */
/* loaded from: classes2.dex */
public class u<E> extends a<E> {
    private final d0<?> f(E e) {
        k kVar;
        c.a<? extends E> aVar = new c.a<>(e);
        i m = m();
        do {
            Object j = m.j();
            if (j != null) {
                kVar = (k) j;
                if (kVar instanceof d0) {
                    return (d0) kVar;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!kVar.a(aVar, m));
        a((c.a) aVar);
        return null;
    }

    @Override // kotlinx.coroutines.channels.c
    protected void a(@NotNull k closed) {
        Intrinsics.checkParameterIsNotNull(closed, "closed");
        k k = closed.k();
        if (!(k instanceof c.a)) {
            k = null;
        }
        c.a<? extends E> aVar = (c.a) k;
        if (aVar != null) {
            a((c.a) aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.c
    @NotNull
    public Object d(E e) {
        d0<?> f;
        do {
            Object d2 = super.d((u<E>) e);
            Object obj = b.f9850d;
            if (d2 == obj) {
                return obj;
            }
            if (d2 == b.e) {
                f = f((u<E>) e);
                if (f == null) {
                    return b.f9850d;
                }
            } else if (d2 instanceof s) {
                return d2;
            } else {
                throw new IllegalStateException(("Invalid offerInternal result " + d2).toString());
            }
        } while (!(f instanceof s));
        return f;
    }

    @Override // kotlinx.coroutines.channels.c
    protected final boolean n() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.c
    protected final boolean o() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean u() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean v() {
        return true;
    }

    private final void a(c.a<? extends E> aVar) {
        for (k k = aVar.k(); k instanceof c.a; k = k.k()) {
            if (!k.o()) {
                k.m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.c
    @NotNull
    public Object a(E e, @NotNull f<?> select) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(select, "select");
        do {
            if (t()) {
                obj = super.a((u<E>) e, select);
            } else {
                obj = select.a(b((u<E>) e));
                if (obj == null) {
                    obj = b.f9850d;
                }
            }
            if (obj == g.f()) {
                return g.f();
            }
            Object obj2 = b.f9850d;
            if (obj == obj2) {
                return obj2;
            }
        } while (obj == b.e);
        if (obj instanceof s) {
            return obj;
        }
        throw new IllegalStateException(("Invalid result " + obj).toString());
    }
}
