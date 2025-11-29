package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.Comparable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C7025as;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ThreadSafeHeap.kt */
@InternalCoroutinesApi
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\u000bJ.\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000e0\rH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0007J\u0011\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ&\u0010 \u001a\u0004\u0018\u00018\u00002\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\rH\u0086\b¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\"\u0010\u0014J\u0018\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001bH\u0082\u0010¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001bH\u0082\u0010¢\u0006\u0004\b&\u0010%J\u001f\u0010(\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0002¢\u0006\u0004\b(\u0010)R \u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0013\u0010,\u001a\u00020\u000e8F@\u0006¢\u0006\u0006\u001a\u0004\b,\u0010-R$\u00102\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001b8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u0010%¨\u00063"}, m3940d2 = {"Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", ExifInterface.f6164ex, "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "node", "", "addImpl", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V", "addLast", "Lkotlin/Function1;", "", "cond", "addLastIf", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;Lkotlin/jvm/functions/Function1;)Z", "clear", "firstImpl", "()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "peek", "", "realloc", "()[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "remove", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)Z", "", FirebaseAnalytics.C4375b.f24937Y, "removeAtImpl", "(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "predicate", "removeFirstIf", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "removeFirstOrNull", "i", "siftDownFrom", "(I)V", "siftUpFrom", "j", "swap", "(II)V", "a", "[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "isEmpty", "()Z", "value", "getSize", "()I", "setSize", "size", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.ak  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>> {
    private volatile int _size = 0;

    /* renamed from: a */
    private T[] f36055a;

    /* renamed from: a */
    public final int m2407a() {
        return this._size;
    }

    /* renamed from: b */
    private final void m2400b(int i) {
        this._size = i;
    }

    /* renamed from: b */
    public final boolean m2401b() {
        return m2407a() == 0;
    }

    @PublishedApi
    @Nullable
    /* renamed from: f */
    public final T m2392f() {
        T[] tArr = this.f36055a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @PublishedApi
    @NotNull
    /* renamed from: a */
    public final T m2406a(int i) {
        boolean z = false;
        if (C7025as.m3837a()) {
            if (!(m2407a() > 0)) {
                throw new AssertionError();
            }
        }
        T[] tArr = this.f36055a;
        if (tArr == null) {
            Intrinsics.throwNpe();
        }
        m2400b(m2407a() - 1);
        if (i < m2407a()) {
            m2405a(i, m2407a());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                Object[] objArr = tArr[i];
                if (objArr == 0) {
                    Intrinsics.throwNpe();
                }
                Comparable comparable = (Comparable) objArr;
                Object[] objArr2 = tArr[i2];
                if (objArr2 == 0) {
                    Intrinsics.throwNpe();
                }
                if (comparable.compareTo(objArr2) < 0) {
                    m2405a(i, i2);
                    m2397c(i2);
                }
            }
            m2394d(i);
        }
        T t = tArr[m2407a()];
        if (t == null) {
            Intrinsics.throwNpe();
        }
        if (C7025as.m3837a()) {
            if (t.mo2388b() == this) {
                z = true;
            }
            if (!z) {
                throw new AssertionError();
            }
        }
        t.mo2389a(null);
        t.mo2390a(-1);
        tArr[m2407a()] = null;
        return t;
    }

    @PublishedApi
    /* renamed from: c */
    public final void m2396c(@NotNull T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        if (C7025as.m3837a()) {
            if (!(node.mo2388b() == null)) {
                throw new AssertionError();
            }
        }
        node.mo2389a(this);
        T[] g = m2391g();
        int a = m2407a();
        m2400b(a + 1);
        g[a] = node;
        node.mo2390a(a);
        m2397c(a);
    }

    /* renamed from: c */
    private final void m2397c(int i) {
        while (i > 0) {
            T[] tArr = this.f36055a;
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
                m2405a(i, i2);
                i = i2;
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    private final void m2394d(int i) {
        while (true) {
            int i2 = (i * 2) + 1;
            if (i2 < m2407a()) {
                T[] tArr = this.f36055a;
                if (tArr == null) {
                    Intrinsics.throwNpe();
                }
                int i3 = i2 + 1;
                if (i3 < m2407a()) {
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
                    m2405a(i, i2);
                    i = i2;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: g */
    private final T[] m2391g() {
        T[] tArr = this.f36055a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new ThreadSafeHeapNode[4];
            this.f36055a = tArr2;
            return tArr2;
        } else if (m2407a() < tArr.length) {
            return tArr;
        } else {
            Object[] copyOf = Arrays.copyOf(tArr, m2407a() * 2);
            Intrinsics.checkExpressionValueIsNotNull(copyOf, "java.util.Arrays.copyOf(this, newSize)");
            T[] tArr3 = (T[]) ((ThreadSafeHeapNode[]) copyOf);
            this.f36055a = tArr3;
            return tArr3;
        }
    }

    /* renamed from: a */
    private final void m2405a(int i, int i2) {
        T[] tArr = this.f36055a;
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
        t.mo2390a(i);
        t2.mo2390a(i2);
    }

    /* renamed from: c */
    public final void m2398c() {
        synchronized (this) {
            T[] tArr = this.f36055a;
            if (tArr != null) {
                ArraysKt.fill$default(tArr, (Object) null, 0, 0, 6, (Object) null);
            }
            this._size = 0;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Nullable
    /* renamed from: d */
    public final T m2395d() {
        T f;
        synchronized (this) {
            f = m2392f();
        }
        return f;
    }

    @Nullable
    /* renamed from: e */
    public final T m2393e() {
        T a;
        synchronized (this) {
            a = m2407a() > 0 ? m2406a(0) : null;
        }
        return a;
    }

    @Nullable
    /* renamed from: a */
    public final T m2404a(@NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        synchronized (this) {
            try {
                T f = m2392f();
                T t = null;
                if (f != null) {
                    if (predicate.invoke(f).booleanValue()) {
                        t = m2406a(0);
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

    /* renamed from: a */
    public final void m2403a(@NotNull T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        synchronized (this) {
            m2396c((ThreadSafeHeap<T>) node);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* renamed from: a */
    public final boolean m2402a(@NotNull T node, @NotNull Function1<? super T, Boolean> cond) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(cond, "cond");
        synchronized (this) {
            try {
                if (cond.invoke(m2392f()).booleanValue()) {
                    m2396c((ThreadSafeHeap<T>) node);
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

    /* renamed from: b */
    public final boolean m2399b(@NotNull T node) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(node, "node");
        synchronized (this) {
            z = true;
            boolean z2 = false;
            if (node.mo2388b() == null) {
                z = false;
            } else {
                int c = node.mo2387c();
                if (C7025as.m3837a()) {
                    if (c >= 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        throw new AssertionError();
                    }
                }
                m2406a(c);
            }
        }
        return z;
    }
}
