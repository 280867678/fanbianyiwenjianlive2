package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.k0;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ThreadSafeHeap.kt */
@InternalCoroutinesApi
/* loaded from: classes2.dex */
public class j0<T extends k0 & Comparable<? super T>> {
    private volatile int _size = 0;

    /* renamed from: a  reason: collision with root package name */
    private T[] f10175a;

    private final void b(int i) {
        this._size = i;
    }

    private final T[] g() {
        T[] tArr = this.f10175a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new k0[4];
            this.f10175a = tArr2;
            return tArr2;
        } else if (c() < tArr.length) {
            return tArr;
        } else {
            Object[] copyOf = Arrays.copyOf(tArr, c() * 2);
            Intrinsics.checkExpressionValueIsNotNull(copyOf, "java.util.Arrays.copyOf(this, newSize)");
            T[] tArr3 = (T[]) ((k0[]) copyOf);
            this.f10175a = tArr3;
            return tArr3;
        }
    }

    @PublishedApi
    @NotNull
    public final T a(int i) {
        boolean z = false;
        if (s0.a()) {
            if (!(c() > 0)) {
                throw new AssertionError();
            }
        }
        T[] tArr = this.f10175a;
        if (tArr == null) {
            Intrinsics.throwNpe();
        }
        b(c() - 1);
        if (i < c()) {
            a(i, c());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                T t = tArr[i];
                if (t == null) {
                    Intrinsics.throwNpe();
                }
                Comparable comparable = (Comparable) t;
                T t2 = tArr[i2];
                if (t2 == null) {
                    Intrinsics.throwNpe();
                }
                if (comparable.compareTo(t2) < 0) {
                    a(i, i2);
                    d(i2);
                }
            }
            c(i);
        }
        T t3 = tArr[c()];
        if (t3 == null) {
            Intrinsics.throwNpe();
        }
        if (s0.a()) {
            if (t3.a() == this) {
                z = true;
            }
            if (!z) {
                throw new AssertionError();
            }
        }
        t3.a(null);
        t3.a(-1);
        tArr[c()] = null;
        return t3;
    }

    public final int c() {
        return this._size;
    }

    public final boolean d() {
        return c() == 0;
    }

    @Nullable
    public final T e() {
        T b2;
        synchronized (this) {
            b2 = b();
        }
        return b2;
    }

    @Nullable
    public final T f() {
        T a2;
        synchronized (this) {
            a2 = c() > 0 ? a(0) : null;
        }
        return a2;
    }

    private final void c(int i) {
        while (true) {
            int i2 = (i * 2) + 1;
            if (i2 < c()) {
                T[] tArr = this.f10175a;
                if (tArr == null) {
                    Intrinsics.throwNpe();
                }
                int i3 = i2 + 1;
                if (i3 < c()) {
                    T t = tArr[i3];
                    if (t == null) {
                        Intrinsics.throwNpe();
                    }
                    Comparable comparable = (Comparable) t;
                    T t2 = tArr[i2];
                    if (t2 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (comparable.compareTo(t2) < 0) {
                        i2 = i3;
                    }
                }
                T t3 = tArr[i];
                if (t3 == null) {
                    Intrinsics.throwNpe();
                }
                Comparable comparable2 = (Comparable) t3;
                T t4 = tArr[i2];
                if (t4 == null) {
                    Intrinsics.throwNpe();
                }
                if (comparable2.compareTo(t4) > 0) {
                    a(i, i2);
                    i = i2;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void d(int i) {
        while (i > 0) {
            T[] tArr = this.f10175a;
            if (tArr == null) {
                Intrinsics.throwNpe();
            }
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            if (t == null) {
                Intrinsics.throwNpe();
            }
            Comparable comparable = (Comparable) t;
            T t2 = tArr[i];
            if (t2 == null) {
                Intrinsics.throwNpe();
            }
            if (comparable.compareTo(t2) > 0) {
                a(i, i2);
                i = i2;
            } else {
                return;
            }
        }
    }

    @PublishedApi
    @Nullable
    public final T b() {
        T[] tArr = this.f10175a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final void b(@NotNull T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        synchronized (this) {
            a((j0<T>) node);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean c(@NotNull T node) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(node, "node");
        synchronized (this) {
            z = true;
            boolean z2 = false;
            if (node.a() == null) {
                z = false;
            } else {
                int index = node.getIndex();
                if (s0.a()) {
                    if (index >= 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        throw new AssertionError();
                    }
                }
                a(index);
            }
        }
        return z;
    }

    @PublishedApi
    public final void a(@NotNull T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        if (s0.a()) {
            if (!(node.a() == null)) {
                throw new AssertionError();
            }
        }
        node.a(this);
        T[] g = g();
        int c2 = c();
        b(c2 + 1);
        g[c2] = node;
        node.a(c2);
        d(c2);
    }

    private final void a(int i, int i2) {
        T[] tArr = this.f10175a;
        if (tArr == null) {
            Intrinsics.throwNpe();
        }
        T t = tArr[i2];
        if (t == null) {
            Intrinsics.throwNpe();
        }
        T t2 = tArr[i];
        if (t2 == null) {
            Intrinsics.throwNpe();
        }
        tArr[i] = t;
        tArr[i2] = t2;
        t.a(i);
        t2.a(i2);
    }

    public final void a() {
        synchronized (this) {
            T[] tArr = this.f10175a;
            if (tArr != null) {
                ArraysKt___ArraysJvmKt.fill$default(tArr, (Object) null, 0, 0, 6, (Object) null);
            }
            this._size = 0;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Nullable
    public final T a(@NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        synchronized (this) {
            try {
                T b2 = b();
                T t = null;
                if (b2 != null) {
                    if (predicate.invoke(b2).booleanValue()) {
                        t = a(0);
                    }
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                    return t;
                }
                InlineMarker.finallyStart(2);
                InlineMarker.finallyEnd(2);
                return null;
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
    }

    public final boolean a(@NotNull T node, @NotNull Function1<? super T, Boolean> cond) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(cond, "cond");
        synchronized (this) {
            try {
                if (cond.invoke(b()).booleanValue()) {
                    a((j0<T>) node);
                    z = true;
                } else {
                    z = false;
                }
                InlineMarker.finallyStart(1);
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
        InlineMarker.finallyEnd(1);
        return z;
    }
}
