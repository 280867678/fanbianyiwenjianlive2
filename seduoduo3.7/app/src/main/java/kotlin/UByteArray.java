package kotlin;

import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.UIterators;
import kotlin.collections._Arrays;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: UByteArray.kt */
@JvmInline
@Unsigned
/* loaded from: classes.dex */
public final class UByteArray implements Collection<UByte>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final byte[] f40205a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UByteArray.kt */
    /* loaded from: classes.dex */
    public static final class Iterator extends UIterators {

        /* renamed from: a */
        public int f40206a;

        /* renamed from: b */
        public final byte[] f40207b;

        public Iterator(@NotNull byte[] array) {
            Intrinsics.m3923c(array, "array");
            this.f40207b = array;
        }

        @Override // kotlin.collections.UIterators
        /* renamed from: c */
        public byte mo4135c() {
            int i = this.f40206a;
            byte[] bArr = this.f40207b;
            if (i < bArr.length) {
                this.f40206a = i + 1;
                byte b = bArr[i];
                UByte.m4399c(b);
                return b;
            }
            throw new NoSuchElementException(String.valueOf(i));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f40206a < this.f40207b.length;
        }
    }

    /* renamed from: a */
    public static boolean m4391a(byte[] bArr, Object obj) {
        return (obj instanceof UByteArray) && Intrinsics.m3933a(bArr, ((UByteArray) obj).m4386e());
    }

    /* renamed from: b */
    public static int m4389b(byte[] bArr) {
        if (bArr != null) {
            return Arrays.hashCode(bArr);
        }
        return 0;
    }

    /* renamed from: c */
    public static boolean m4388c(byte[] bArr) {
        return bArr.length == 0;
    }

    @NotNull
    /* renamed from: d */
    public static java.util.Iterator<UByte> m4387d(byte[] bArr) {
        return new Iterator(bArr);
    }

    /* renamed from: e */
    public static String m4385e(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ")";
    }

    /* renamed from: a */
    public boolean m4395a(byte b) {
        return m4393a(this.f40205a, b);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean add(UByte uByte) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends UByte> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UByte) {
            return m4395a(((UByte) obj).m4404a());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return m4390a(this.f40205a, (Collection<UByte>) collection);
    }

    /* renamed from: e */
    public final /* synthetic */ byte[] m4386e() {
        return this.f40205a;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m4391a(this.f40205a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m4389b(this.f40205a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m4388c(this.f40205a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public java.util.Iterator<UByte> iterator() {
        return m4387d(this.f40205a);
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
        return m4396a();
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
        return m4385e(this.f40205a);
    }

    /* renamed from: a */
    public int m4396a() {
        return m4394a(this.f40205a);
    }

    /* renamed from: a */
    public static final byte m4392a(byte[] bArr, int i) {
        byte b = bArr[i];
        UByte.m4399c(b);
        return b;
    }

    /* renamed from: a */
    public static int m4394a(byte[] bArr) {
        return bArr.length;
    }

    /* renamed from: a */
    public static boolean m4393a(byte[] bArr, byte b) {
        return _Arrays.m4244a(bArr, b);
    }

    /* renamed from: a */
    public static boolean m4390a(byte[] bArr, @NotNull Collection<UByte> elements) {
        boolean z;
        Intrinsics.m3923c(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        for (Object obj : elements) {
            if (!(obj instanceof UByte) || !_Arrays.m4244a(bArr, ((UByte) obj).m4404a())) {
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
