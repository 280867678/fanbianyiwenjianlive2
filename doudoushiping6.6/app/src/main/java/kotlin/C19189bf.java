package kotlin;

import com.one.cucumber.constants.C8903d;
import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractC19253bt;
import kotlin.collections.C19273l;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19598t;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0014\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u0014\b\u0001\u0012\u0006\u0010\u0007\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u001b\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\u001b\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0004H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020#H\u0096\u0002¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0002H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\t\u0010+\u001a\u00020,HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, m10020e = {"Lkotlin/UShortArray;", "", "Lkotlin/UShort;", "size", "", "constructor-impl", "(I)[S", "storage", "", "([S)[S", "getSize-impl", "([S)I", "storage$annotations", "()V", "contains", "", "element", "contains-xj2QHRw", "([SS)Z", "containsAll", "elements", "containsAll-impl", "([SLjava/util/Collection;)Z", "equals", "other", "", "get", C8903d.f28972f, "get-impl", "([SI)S", "hashCode", "isEmpty", "isEmpty-impl", "([S)Z", "iterator", "Lkotlin/collections/UShortIterator;", "iterator-impl", "([S)Lkotlin/collections/UShortIterator;", "set", "", "value", "set-01HTLdE", "([SIS)V", "toString", "", "Iterator", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.3")
@AbstractC19432i
/* renamed from: kotlin.bf */
/* loaded from: classes.dex */
public final class C19189bf implements Collection<C19187be>, AbstractC19550a {
    @AbstractC21186d

    /* renamed from: a */
    private final short[] f59807a;

    /* renamed from: a */
    public static boolean m14106a(short[] sArr, @AbstractC21187e Object obj) {
        return (obj instanceof C19189bf) && C19563ae.m10758a(sArr, ((C19189bf) obj).m14097d());
    }

    /* renamed from: a */
    public static final boolean m14103a(@AbstractC21186d short[] p1, @AbstractC21186d short[] p2) {
        C19563ae.m10736f(p1, "p1");
        C19563ae.m10736f(p2, "p2");
        throw null;
    }

    @AbstractC19145ae
    /* renamed from: c */
    public static /* synthetic */ void m14099c() {
    }

    @AbstractC21186d
    @AbstractC19145ae
    /* renamed from: d */
    public static short[] m14096d(@AbstractC21186d short[] storage) {
        C19563ae.m10736f(storage, "storage");
        return storage;
    }

    @AbstractC21186d
    /* renamed from: f */
    public static String m14094f(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ")";
    }

    /* renamed from: g */
    public static int m14093g(short[] sArr) {
        if (sArr != null) {
            return Arrays.hashCode(sArr);
        }
        return 0;
    }

    /* renamed from: a */
    public int m14112a() {
        return m14109a(this.f59807a);
    }

    /* renamed from: a */
    public boolean m14110a(short s) {
        return m14104a(this.f59807a, s);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean add(C19187be beVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C19187be> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19253bt iterator() {
        return m14100b(this.f59807a);
    }

    /* renamed from: b */
    public boolean m14101b(short s) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean containsAll(@AbstractC21186d Collection<? extends Object> collection) {
        return m14105a(this.f59807a, (Collection<C19187be>) collection);
    }

    @AbstractC21186d
    /* renamed from: d */
    public final /* synthetic */ short[] m14097d() {
        return this.f59807a;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m14106a(this.f59807a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m14093g(this.f59807a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m14098c(this.f59807a);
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
        return m14094f(this.f59807a);
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof C19187be) {
            return m14110a(((C19187be) obj).m14155b());
        }
        return false;
    }

    @Override // java.util.Collection
    public final int size() {
        return m14112a();
    }

    @AbstractC19145ae
    private /* synthetic */ C19189bf(@AbstractC21186d short[] storage) {
        C19563ae.m10736f(storage, "storage");
        this.f59807a = storage;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static short[] m14111a(int i) {
        return m14096d(new short[i]);
    }

    /* renamed from: a */
    public static final short m14108a(short[] sArr, int i) {
        return C19187be.m14154b(sArr[i]);
    }

    /* renamed from: a */
    public static final void m14107a(short[] sArr, int i, short s) {
        sArr[i] = s;
    }

    /* renamed from: a */
    public static int m14109a(short[] sArr) {
        return sArr.length;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static AbstractC19253bt m14100b(short[] sArr) {
        return new C19190a(sArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u0010\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m10020e = {"Lkotlin/UShortArray$Iterator;", "Lkotlin/collections/UShortIterator;", "array", "", "([S)V", C8903d.f28972f, "", "hasNext", "", "nextUShort", "Lkotlin/UShort;", "()S", "kotlin-stdlib"})
    /* renamed from: kotlin.bf$a */
    /* loaded from: classes.dex */
    public static final class C19190a extends AbstractC19253bt {

        /* renamed from: a */
        private int f59808a;

        /* renamed from: b */
        private final short[] f59809b;

        public C19190a(@AbstractC21186d short[] array) {
            C19563ae.m10736f(array, "array");
            this.f59809b = array;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f59808a < this.f59809b.length;
        }

        @Override // kotlin.collections.AbstractC19253bt
        /* renamed from: a */
        public short mo13575a() {
            int i = this.f59808a;
            short[] sArr = this.f59809b;
            if (i < sArr.length) {
                this.f59808a = i + 1;
                return C19187be.m14154b(sArr[i]);
            }
            throw new NoSuchElementException(String.valueOf(i));
        }
    }

    /* renamed from: a */
    public static boolean m14104a(short[] sArr, short s) {
        return C19273l.m12695b(sArr, s);
    }

    /* renamed from: a */
    public static boolean m14105a(short[] sArr, @AbstractC21186d Collection<C19187be> elements) {
        boolean z;
        C19563ae.m10736f(elements, "elements");
        Collection<C19187be> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C19187be) || !C19273l.m12695b(sArr, ((C19187be) obj).m14155b())) {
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
    public static boolean m14098c(short[] sArr) {
        return sArr.length == 0;
    }
}
