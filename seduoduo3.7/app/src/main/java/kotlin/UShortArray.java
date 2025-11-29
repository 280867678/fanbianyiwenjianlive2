package kotlin;

import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.UShortIterator;
import kotlin.collections._Arrays;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: UShortArray.kt */
@JvmInline
@Unsigned
/* loaded from: classes.dex */
public final class UShortArray implements Collection<UShort>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final short[] f40221a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UShortArray.kt */
    /* loaded from: classes.dex */
    public static final class Iterator extends UShortIterator {

        /* renamed from: a */
        public int f40222a;

        /* renamed from: b */
        public final short[] f40223b;

        public Iterator(@NotNull short[] array) {
            Intrinsics.m3923c(array, "array");
            this.f40223b = array;
        }

        @Override // kotlin.collections.UShortIterator
        /* renamed from: c */
        public short mo4131c() {
            int i = this.f40222a;
            short[] sArr = this.f40223b;
            if (i < sArr.length) {
                this.f40222a = i + 1;
                short s = sArr[i];
                UShort.m4339c(s);
                return s;
            }
            throw new NoSuchElementException(String.valueOf(i));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f40222a < this.f40223b.length;
        }
    }

    /* renamed from: a */
    public static boolean m4332a(short[] sArr, Object obj) {
        return (obj instanceof UShortArray) && Intrinsics.m3933a(sArr, ((UShortArray) obj).m4326e());
    }

    /* renamed from: b */
    public static int m4329b(short[] sArr) {
        if (sArr != null) {
            return Arrays.hashCode(sArr);
        }
        return 0;
    }

    /* renamed from: c */
    public static boolean m4328c(short[] sArr) {
        return sArr.length == 0;
    }

    @NotNull
    /* renamed from: d */
    public static java.util.Iterator<UShort> m4327d(short[] sArr) {
        return new Iterator(sArr);
    }

    /* renamed from: e */
    public static String m4325e(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ")";
    }

    /* renamed from: a */
    public boolean m4335a(short s) {
        return m4330a(this.f40221a, s);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean add(UShort uShort) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends UShort> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UShort) {
            return m4335a(((UShort) obj).m4344a());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return m4331a(this.f40221a, (Collection<UShort>) collection);
    }

    /* renamed from: e */
    public final /* synthetic */ short[] m4326e() {
        return this.f40221a;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m4332a(this.f40221a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m4329b(this.f40221a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m4328c(this.f40221a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public java.util.Iterator<UShort> iterator() {
        return m4327d(this.f40221a);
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
        return m4336a();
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
        return m4325e(this.f40221a);
    }

    /* renamed from: a */
    public int m4336a() {
        return m4334a(this.f40221a);
    }

    /* renamed from: a */
    public static final short m4333a(short[] sArr, int i) {
        short s = sArr[i];
        UShort.m4339c(s);
        return s;
    }

    /* renamed from: a */
    public static int m4334a(short[] sArr) {
        return sArr.length;
    }

    /* renamed from: a */
    public static boolean m4330a(short[] sArr, short s) {
        return _Arrays.m4235a(sArr, s);
    }

    /* renamed from: a */
    public static boolean m4331a(short[] sArr, @NotNull Collection<UShort> elements) {
        boolean z;
        Intrinsics.m3923c(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        for (Object obj : elements) {
            if (!(obj instanceof UShort) || !_Arrays.m4235a(sArr, ((UShort) obj).m4344a())) {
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
