package kotlin.collections;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IndexedValue.kt */
/* loaded from: classes.dex */
public final class IndexedValue<T> {

    /* renamed from: a */
    public final int f40313a;

    /* renamed from: b */
    public final T f40314b;

    public IndexedValue(int i, T t) {
        this.f40313a = i;
        this.f40314b = t;
    }

    /* renamed from: a */
    public final int m4167a() {
        return this.f40313a;
    }

    /* renamed from: b */
    public final T m4166b() {
        return this.f40314b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndexedValue)) {
            return false;
        }
        IndexedValue indexedValue = (IndexedValue) obj;
        return this.f40313a == indexedValue.f40313a && Intrinsics.m3933a(this.f40314b, indexedValue.f40314b);
    }

    public int hashCode() {
        int i = this.f40313a * 31;
        T t = this.f40314b;
        return i + (t != null ? t.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IndexedValue(index=" + this.f40313a + ", value=" + this.f40314b + ")";
    }
}
