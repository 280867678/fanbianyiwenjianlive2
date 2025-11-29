package kotlin;

import com.one.cucumber.constants.C8903d;
import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractC19251br;
import kotlin.collections.C19273l;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19598t;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0014\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u0014\b\u0001\u0012\u0006\u0010\u0007\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u001b\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\u001b\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0004H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020#H\u0096\u0002¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0002H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\t\u0010+\u001a\u00020,HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, m10020e = {"Lkotlin/UIntArray;", "", "Lkotlin/UInt;", "size", "", "constructor-impl", "(I)[I", "storage", "", "([I)[I", "getSize-impl", "([I)I", "storage$annotations", "()V", "contains", "", "element", "contains-WZ4Q5Ns", "([II)Z", "containsAll", "elements", "containsAll-impl", "([ILjava/util/Collection;)Z", "equals", "other", "", "get", C8903d.f28972f, "get-impl", "([II)I", "hashCode", "isEmpty", "isEmpty-impl", "([I)Z", "iterator", "Lkotlin/collections/UIntIterator;", "iterator-impl", "([I)Lkotlin/collections/UIntIterator;", "set", "", "value", "set-VXSXFK8", "([III)V", "toString", "", "Iterator", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.3")
@AbstractC19432i
/* renamed from: kotlin.av */
/* loaded from: classes.dex */
public final class C19169av implements Collection<C19167au>, AbstractC19550a {
    @AbstractC21186d

    /* renamed from: a */
    private final int[] f59786a;

    /* renamed from: a */
    public static boolean m14315a(int[] iArr, @AbstractC21187e Object obj) {
        return (obj instanceof C19169av) && C19563ae.m10758a(iArr, ((C19169av) obj).m14305d());
    }

    /* renamed from: a */
    public static final boolean m14313a(@AbstractC21186d int[] p1, @AbstractC21186d int[] p2) {
        C19563ae.m10736f(p1, "p1");
        C19563ae.m10736f(p2, "p2");
        throw null;
    }

    @AbstractC19145ae
    /* renamed from: c */
    public static /* synthetic */ void m14308c() {
    }

    @AbstractC21186d
    @AbstractC19145ae
    /* renamed from: d */
    public static int[] m14304d(@AbstractC21186d int[] storage) {
        C19563ae.m10736f(storage, "storage");
        return storage;
    }

    @AbstractC21186d
    /* renamed from: f */
    public static String m14302f(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ")";
    }

    /* renamed from: g */
    public static int m14301g(int[] iArr) {
        if (iArr != null) {
            return Arrays.hashCode(iArr);
        }
        return 0;
    }

    /* renamed from: a */
    public int m14320a() {
        return m14318a(this.f59786a);
    }

    /* renamed from: a */
    public boolean m14319a(int i) {
        return m14309b(this.f59786a, i);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean add(C19167au auVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C19167au> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19251br iterator() {
        return m14310b(this.f59786a);
    }

    /* renamed from: c */
    public boolean m14307c(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean containsAll(@AbstractC21186d Collection<? extends Object> collection) {
        return m14314a(this.f59786a, (Collection<C19167au>) collection);
    }

    @AbstractC21186d
    /* renamed from: d */
    public final /* synthetic */ int[] m14305d() {
        return this.f59786a;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m14315a(this.f59786a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m14301g(this.f59786a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m14306c(this.f59786a);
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
        return m14302f(this.f59786a);
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof C19167au) {
            return m14319a(((C19167au) obj).m14365b());
        }
        return false;
    }

    @Override // java.util.Collection
    public final int size() {
        return m14320a();
    }

    @AbstractC19145ae
    private /* synthetic */ C19169av(@AbstractC21186d int[] storage) {
        C19563ae.m10736f(storage, "storage");
        this.f59786a = storage;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static int[] m14311b(int i) {
        return m14304d(new int[i]);
    }

    /* renamed from: a */
    public static final int m14317a(int[] iArr, int i) {
        return C19167au.m14364b(iArr[i]);
    }

    /* renamed from: a */
    public static final void m14316a(int[] iArr, int i, int i2) {
        iArr[i] = i2;
    }

    /* renamed from: a */
    public static int m14318a(int[] iArr) {
        return iArr.length;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static AbstractC19251br m14310b(int[] iArr) {
        return new C19170a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u0010\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m10020e = {"Lkotlin/UIntArray$Iterator;", "Lkotlin/collections/UIntIterator;", "array", "", "([I)V", C8903d.f28972f, "", "hasNext", "", "nextUInt", "Lkotlin/UInt;", "()I", "kotlin-stdlib"})
    /* renamed from: kotlin.av$a */
    /* loaded from: classes.dex */
    public static final class C19170a extends AbstractC19251br {

        /* renamed from: a */
        private int f59787a;

        /* renamed from: b */
        private final int[] f59788b;

        public C19170a(@AbstractC21186d int[] array) {
            C19563ae.m10736f(array, "array");
            this.f59788b = array;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f59787a < this.f59788b.length;
        }

        @Override // kotlin.collections.AbstractC19251br
        /* renamed from: a */
        public int mo11049a() {
            int i = this.f59787a;
            int[] iArr = this.f59788b;
            if (i < iArr.length) {
                this.f59787a = i + 1;
                return C19167au.m14364b(iArr[i]);
            }
            throw new NoSuchElementException(String.valueOf(i));
        }
    }

    /* renamed from: b */
    public static boolean m14309b(int[] iArr, int i) {
        return C19273l.m12769b(iArr, i);
    }

    /* renamed from: a */
    public static boolean m14314a(int[] iArr, @AbstractC21186d Collection<C19167au> elements) {
        boolean z;
        C19563ae.m10736f(elements, "elements");
        Collection<C19167au> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C19167au) || !C19273l.m12769b(iArr, ((C19167au) obj).m14365b())) {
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
    public static boolean m14306c(int[] iArr) {
        return iArr.length == 0;
    }
}
