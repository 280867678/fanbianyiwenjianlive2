package kotlin.coroutines;

import java.io.Serializable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoroutineContextImpl.kt */
/* loaded from: classes.dex */
public final class CombinedContext implements CoroutineContext, Serializable {

    /* renamed from: a */
    public final CoroutineContext f40418a;

    /* renamed from: b */
    public final CoroutineContext.Element f40419b;

    /* compiled from: CoroutineContextImpl.kt */
    /* loaded from: classes.dex */
    private static final class Serialized implements Serializable {
        @NotNull

        /* renamed from: a */
        public static final Companion f40420a = new Companion(null);

        /* compiled from: CoroutineContextImpl.kt */
        /* loaded from: classes.dex */
        public static final class Companion {
            public Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }

    public CombinedContext(@NotNull CoroutineContext left, @NotNull CoroutineContext.Element element) {
        Intrinsics.m3923c(left, "left");
        Intrinsics.m3923c(element, "element");
        this.f40418a = left;
        this.f40419b = element;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @Nullable
    /* renamed from: a */
    public <E extends CoroutineContext.Element> E mo4018a(@NotNull CoroutineContext.Key<E> key) {
        Intrinsics.m3923c(key, "key");
        CombinedContext combinedContext = this;
        while (true) {
            E e = (E) combinedContext.f40419b.mo4018a(key);
            if (e != null) {
                return e;
            }
            CoroutineContext coroutineContext = combinedContext.f40418a;
            if (!(coroutineContext instanceof CombinedContext)) {
                return (E) coroutineContext.mo4018a(key);
            }
            combinedContext = (CombinedContext) coroutineContext;
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    /* renamed from: b */
    public CoroutineContext mo4017b(@NotNull CoroutineContext.Key<?> key) {
        Intrinsics.m3923c(key, "key");
        if (this.f40419b.mo4018a(key) != null) {
            return this.f40418a;
        }
        CoroutineContext b = this.f40418a.mo4017b(key);
        return b == this.f40418a ? this : b == EmptyCoroutineContext.f40429a ? this.f40419b : new CombinedContext(b, this.f40419b);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof CombinedContext) {
                CombinedContext combinedContext = (CombinedContext) obj;
                if (combinedContext.m4028b() != m4028b() || !combinedContext.m4030a(this)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f40418a.hashCode() + this.f40419b.hashCode();
    }

    @NotNull
    public String toString() {
        return "[" + ((String) mo4019a("", CombinedContext$toString$1.f40421b)) + "]";
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* renamed from: a */
    public <R> R mo4019a(R r, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        Intrinsics.m3923c(operation, "operation");
        return operation.mo3665b((Object) this.f40418a.mo4019a(r, operation), this.f40419b);
    }

    /* renamed from: b */
    public final int m4028b() {
        int i = 2;
        CombinedContext combinedContext = this;
        while (true) {
            CoroutineContext coroutineContext = combinedContext.f40418a;
            if (!(coroutineContext instanceof CombinedContext)) {
                coroutineContext = null;
            }
            combinedContext = (CombinedContext) coroutineContext;
            if (combinedContext == null) {
                return i;
            }
            i++;
        }
    }

    /* renamed from: a */
    public final boolean m4029a(CoroutineContext.Element element) {
        return Intrinsics.m3933a(mo4018a((CoroutineContext.Key<CoroutineContext.Element>) element.getKey()), element);
    }

    /* renamed from: a */
    public final boolean m4030a(CombinedContext combinedContext) {
        while (m4029a(combinedContext.f40419b)) {
            CoroutineContext coroutineContext = combinedContext.f40418a;
            if (coroutineContext instanceof CombinedContext) {
                combinedContext = (CombinedContext) coroutineContext;
            } else if (coroutineContext != null) {
                return m4029a((CoroutineContext.Element) coroutineContext);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
            }
        }
        return false;
    }
}
