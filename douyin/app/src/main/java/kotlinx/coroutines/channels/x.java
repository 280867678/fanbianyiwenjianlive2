package kotlinx.coroutines.channels;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.selects.f;
import kotlinx.coroutines.selects.g;
import org.jetbrains.annotations.NotNull;

/* compiled from: LinkedListChannel.kt */
/* loaded from: classes2.dex */
public class x<E> extends a<E> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.c
    @NotNull
    public Object a(E e, @NotNull f<?> select) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(select, "select");
        do {
            if (t()) {
                obj = super.a((x<E>) e, select);
            } else {
                obj = select.a(a((x<E>) e));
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.c
    @NotNull
    public Object d(E e) {
        d0<?> e2;
        do {
            Object d2 = super.d((x<E>) e);
            Object obj = b.f9850d;
            if (d2 == obj) {
                return obj;
            }
            if (d2 == b.e) {
                e2 = e((x<E>) e);
                if (e2 == null) {
                    return b.f9850d;
                }
            } else if (d2 instanceof s) {
                return d2;
            } else {
                throw new IllegalStateException(("Invalid offerInternal result " + d2).toString());
            }
        } while (!(e2 instanceof s));
        return e2;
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
}
