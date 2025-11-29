package kotlin;

import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.UIntIterator;
import kotlin.collections._Arrays;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: UIntArray.kt */
@JvmInline
@Unsigned
/* loaded from: classes.dex */
public final class UIntArray implements Collection<UInt>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final int[] f40210a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UIntArray.kt */
    /* loaded from: classes.dex */
    public static final class Iterator extends UIntIterator {

        /* renamed from: a */
        public int f40211a;

        /* renamed from: b */
        public final int[] f40212b;

        public Iterator(@NotNull int[] array) {
            Intrinsics.m3923c(array, "array");
            this.f40212b = array;
        }

        @Override // kotlin.collections.UIntIterator
        /* renamed from: c */
        public int mo3838c() {
            int i = this.f40211a;
            int[] iArr = this.f40212b;
            if (i < iArr.length) {
                this.f40211a = i + 1;
                int i2 = iArr[i];
                UInt.m4379c(i2);
                return i2;
            }
            throw new NoSuchElementException(String.valueOf(i));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f40211a < this.f40212b.length;
        }
    }

    /* renamed from: a */
    public static boolean m4373a(int[] iArr, Object obj) {
        return (obj instanceof UIntArray) && Intrinsics.m3933a(iArr, ((UIntArray) obj).m4366e());
    }

    /* renamed from: b */
    public static int m4371b(int[] iArr) {
        if (iArr != null) {
            return Arrays.hashCode(iArr);
        }
        return 0;
    }

    /* renamed from: b */
    public static final int m4370b(int[] iArr, int i) {
        int i2 = iArr[i];
        UInt.m4379c(i2);
        return i2;
    }

    /* renamed from: c */
    public static boolean m4369c(int[] iArr) {
        return iArr.length == 0;
    }

    /* renamed from: e */
    public static String m4365e(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ")";
    }

    /* renamed from: a */
    public int m4376a() {
        return m4375a(this.f40210a);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean add(UInt uInt) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends UInt> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UInt) {
            return m4368d(((UInt) obj).m4384a());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return m4372a(this.f40210a, (Collection<UInt>) collection);
    }

    /* renamed from: d */
    public boolean m4368d(int i) {
        return m4374a(this.f40210a, i);
    }

    /* renamed from: e */
    public final /* synthetic */ int[] m4366e() {
        return this.f40210a;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m4373a(this.f40210a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m4371b(this.f40210a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m4369c(this.f40210a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public java.util.Iterator<UInt> iterator() {
        return m4367d(this.f40210a);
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
        return m4376a();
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
        return m4365e(this.f40210a);
    }

    /* renamed from: a */
    public static int m4375a(int[] iArr) {
        return iArr.length;
    }

    @NotNull
    /* renamed from: d */
    public static java.util.Iterator<UInt> m4367d(int[] iArr) {
        return new Iterator(iArr);
    }

    /* renamed from: a */
    public static boolean m4374a(int[] iArr, int i) {
        return _Arrays.m4241a(iArr, i);
    }

    /* renamed from: a */
    public static boolean m4372a(int[] iArr, @NotNull Collection<UInt> elements) {
        boolean z;
        Intrinsics.m3923c(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        for (Object obj : elements) {
            if (!(obj instanceof UInt) || !_Arrays.m4241a(iArr, ((UInt) obj).m4384a())) {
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
