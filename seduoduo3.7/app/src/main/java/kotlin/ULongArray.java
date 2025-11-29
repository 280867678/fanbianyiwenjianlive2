package kotlin;

import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.ULongIterator;
import kotlin.collections._Arrays;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULongArray.kt */
@JvmInline
@Unsigned
/* loaded from: classes.dex */
public final class ULongArray implements Collection<ULong>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final long[] f40215a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ULongArray.kt */
    /* loaded from: classes.dex */
    public static final class Iterator extends ULongIterator {

        /* renamed from: a */
        public int f40216a;

        /* renamed from: b */
        public final long[] f40217b;

        public Iterator(@NotNull long[] array) {
            Intrinsics.m3923c(array, "array");
            this.f40217b = array;
        }

        @Override // kotlin.collections.ULongIterator
        /* renamed from: c */
        public long mo3833c() {
            int i = this.f40216a;
            long[] jArr = this.f40217b;
            if (i < jArr.length) {
                this.f40216a = i + 1;
                long j = jArr[i];
                ULong.m4359c(j);
                return j;
            }
            throw new NoSuchElementException(String.valueOf(i));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f40216a < this.f40217b.length;
        }
    }

    /* renamed from: a */
    public static boolean m4351a(long[] jArr, Object obj) {
        return (obj instanceof ULongArray) && Intrinsics.m3933a(jArr, ((ULongArray) obj).m4346e());
    }

    /* renamed from: b */
    public static int m4349b(long[] jArr) {
        if (jArr != null) {
            return Arrays.hashCode(jArr);
        }
        return 0;
    }

    /* renamed from: c */
    public static boolean m4348c(long[] jArr) {
        return jArr.length == 0;
    }

    @NotNull
    /* renamed from: d */
    public static java.util.Iterator<ULong> m4347d(long[] jArr) {
        return new Iterator(jArr);
    }

    /* renamed from: e */
    public static String m4345e(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ")";
    }

    /* renamed from: a */
    public boolean m4355a(long j) {
        return m4352a(this.f40215a, j);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean add(ULong uLong) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends ULong> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ULong) {
            return m4355a(((ULong) obj).m4364a());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return m4350a(this.f40215a, (Collection<ULong>) collection);
    }

    /* renamed from: e */
    public final /* synthetic */ long[] m4346e() {
        return this.f40215a;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m4351a(this.f40215a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m4349b(this.f40215a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m4348c(this.f40215a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public java.util.Iterator<ULong> iterator() {
        return m4347d(this.f40215a);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return m4356a();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.m3944a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.m3943a(this, tArr);
    }

    public String toString() {
        return m4345e(this.f40215a);
    }

    /* renamed from: a */
    public int m4356a() {
        return m4354a(this.f40215a);
    }

    /* renamed from: a */
    public static final long m4353a(long[] jArr, int i) {
        long j = jArr[i];
        ULong.m4359c(j);
        return j;
    }

    /* renamed from: a */
    public static int m4354a(long[] jArr) {
        return jArr.length;
    }

    /* renamed from: a */
    public static boolean m4352a(long[] jArr, long j) {
        return _Arrays.m4240a(jArr, j);
    }

    /* renamed from: a */
    public static boolean m4350a(long[] jArr, @NotNull Collection<ULong> elements) {
        boolean z;
        Intrinsics.m3923c(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        for (Object obj : elements) {
            if (!(obj instanceof ULong) || !_Arrays.m4240a(jArr, ((ULong) obj).m4364a())) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }
}
