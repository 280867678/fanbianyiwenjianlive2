package kotlin;

import com.one.cucumber.constants.C8903d;
import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractC19248bo;
import kotlin.collections.C19273l;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19598t;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0014\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u0014\b\u0001\u0012\u0006\u0010\u0007\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u001b\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\u001b\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0004H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020#H\u0096\u0002¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0002H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\t\u0010+\u001a\u00020,HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, m10020e = {"Lkotlin/UByteArray;", "", "Lkotlin/UByte;", "size", "", "constructor-impl", "(I)[B", "storage", "", "([B)[B", "getSize-impl", "([B)I", "storage$annotations", "()V", "contains", "", "element", "contains-7apg3OU", "([BB)Z", "containsAll", "elements", "containsAll-impl", "([BLjava/util/Collection;)Z", "equals", "other", "", "get", C8903d.f28972f, "get-impl", "([BI)B", "hashCode", "isEmpty", "isEmpty-impl", "([B)Z", "iterator", "Lkotlin/collections/UByteIterator;", "iterator-impl", "([B)Lkotlin/collections/UByteIterator;", "set", "", "value", "set-VurrAj0", "([BIB)V", "toString", "", "Iterator", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.3")
@AbstractC19432i
/* renamed from: kotlin.ar */
/* loaded from: classes.dex */
public final class C19163ar implements Collection<C19161aq>, AbstractC19550a {
    @AbstractC21186d

    /* renamed from: a */
    private final byte[] f59777a;

    /* renamed from: a */
    public static boolean m14391a(byte[] bArr, @AbstractC21187e Object obj) {
        return (obj instanceof C19163ar) && C19563ae.m10758a(bArr, ((C19163ar) obj).m14383d());
    }

    /* renamed from: a */
    public static final boolean m14389a(@AbstractC21186d byte[] p1, @AbstractC21186d byte[] p2) {
        C19563ae.m10736f(p1, "p1");
        C19563ae.m10736f(p2, "p2");
        throw null;
    }

    @AbstractC19145ae
    /* renamed from: c */
    public static /* synthetic */ void m14385c() {
    }

    @AbstractC21186d
    @AbstractC19145ae
    /* renamed from: d */
    public static byte[] m14382d(@AbstractC21186d byte[] storage) {
        C19563ae.m10736f(storage, "storage");
        return storage;
    }

    @AbstractC21186d
    /* renamed from: f */
    public static String m14380f(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ")";
    }

    /* renamed from: g */
    public static int m14379g(byte[] bArr) {
        if (bArr != null) {
            return Arrays.hashCode(bArr);
        }
        return 0;
    }

    /* renamed from: a */
    public int m14398a() {
        return m14395a(this.f59777a);
    }

    /* renamed from: a */
    public boolean m14397a(byte b) {
        return m14394a(this.f59777a, b);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean add(C19161aq aqVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C19161aq> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19248bo iterator() {
        return m14386b(this.f59777a);
    }

    /* renamed from: b */
    public boolean m14387b(byte b) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean containsAll(@AbstractC21186d Collection<? extends Object> collection) {
        return m14390a(this.f59777a, (Collection<C19161aq>) collection);
    }

    @AbstractC21186d
    /* renamed from: d */
    public final /* synthetic */ byte[] m14383d() {
        return this.f59777a;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m14391a(this.f59777a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m14379g(this.f59777a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m14384c(this.f59777a);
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
    public Object[] toArray() {
        return C19598t.m10575a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) C19598t.m10573a(this, tArr);
    }

    public String toString() {
        return m14380f(this.f59777a);
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof C19161aq) {
            return m14397a(((C19161aq) obj).m14441b());
        }
        return false;
    }

    @Override // java.util.Collection
    public final int size() {
        return m14398a();
    }

    @AbstractC19145ae
    private /* synthetic */ C19163ar(@AbstractC21186d byte[] storage) {
        C19563ae.m10736f(storage, "storage");
        this.f59777a = storage;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static byte[] m14396a(int i) {
        return m14382d(new byte[i]);
    }

    /* renamed from: a */
    public static final byte m14393a(byte[] bArr, int i) {
        return C19161aq.m14440b(bArr[i]);
    }

    /* renamed from: a */
    public static final void m14392a(byte[] bArr, int i, byte b) {
        bArr[i] = b;
    }

    /* renamed from: a */
    public static int m14395a(byte[] bArr) {
        return bArr.length;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static AbstractC19248bo m14386b(byte[] bArr) {
        return new C19164a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u0010\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m10020e = {"Lkotlin/UByteArray$Iterator;", "Lkotlin/collections/UByteIterator;", "array", "", "([B)V", C8903d.f28972f, "", "hasNext", "", "nextUByte", "Lkotlin/UByte;", "()B", "kotlin-stdlib"})
    /* renamed from: kotlin.ar$a */
    /* loaded from: classes.dex */
    public static final class C19164a extends AbstractC19248bo {

        /* renamed from: a */
        private int f59778a;

        /* renamed from: b */
        private final byte[] f59779b;

        public C19164a(@AbstractC21186d byte[] array) {
            C19563ae.m10736f(array, "array");
            this.f59779b = array;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f59778a < this.f59779b.length;
        }

        @Override // kotlin.collections.AbstractC19248bo
        /* renamed from: a */
        public byte mo13587a() {
            int i = this.f59778a;
            byte[] bArr = this.f59779b;
            if (i < bArr.length) {
                this.f59778a = i + 1;
                return C19161aq.m14440b(bArr[i]);
            }
            throw new NoSuchElementException(String.valueOf(i));
        }
    }

    /* renamed from: a */
    public static boolean m14394a(byte[] bArr, byte b) {
        return C19273l.m12841b(bArr, b);
    }

    /* renamed from: a */
    public static boolean m14390a(byte[] bArr, @AbstractC21186d Collection<C19161aq> elements) {
        boolean z;
        C19563ae.m10736f(elements, "elements");
        Collection<C19161aq> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C19161aq) || !C19273l.m12841b(bArr, ((C19161aq) obj).m14441b())) {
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

    /* renamed from: c */
    public static boolean m14384c(byte[] bArr) {
        return bArr.length == 0;
    }
}
