package kotlin;

import com.one.cucumber.constants.C8903d;
import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractC19252bs;
import kotlin.collections.C19273l;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19598t;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0014\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006B\u0014\b\u0001\u0012\u0006\u0010\u0007\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u001b\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0013\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\u001b\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0004H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020#H\u0096\u0002¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0002H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\t\u0010+\u001a\u00020,HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, m10020e = {"Lkotlin/ULongArray;", "", "Lkotlin/ULong;", "size", "", "constructor-impl", "(I)[J", "storage", "", "([J)[J", "getSize-impl", "([J)I", "storage$annotations", "()V", "contains", "", "element", "contains-VKZWuLQ", "([JJ)Z", "containsAll", "elements", "containsAll-impl", "([JLjava/util/Collection;)Z", "equals", "other", "", "get", C8903d.f28972f, "get-impl", "([JI)J", "hashCode", "isEmpty", "isEmpty-impl", "([J)Z", "iterator", "Lkotlin/collections/ULongIterator;", "iterator-impl", "([J)Lkotlin/collections/ULongIterator;", "set", "", "value", "set-k8EXiF4", "([JIJ)V", "toString", "", "Iterator", "kotlin-stdlib"})
@AbstractC19148ah(m14484a = "1.3")
@AbstractC19432i
/* renamed from: kotlin.az */
/* loaded from: classes.dex */
public final class C19175az implements Collection<C19173ay>, AbstractC19550a {
    @AbstractC21186d

    /* renamed from: a */
    private final long[] f59795a;

    /* renamed from: a */
    public static boolean m14233a(long[] jArr, @AbstractC21187e Object obj) {
        return (obj instanceof C19175az) && C19563ae.m10758a(jArr, ((C19175az) obj).m14225d());
    }

    /* renamed from: a */
    public static final boolean m14231a(@AbstractC21186d long[] p1, @AbstractC21186d long[] p2) {
        C19563ae.m10736f(p1, "p1");
        C19563ae.m10736f(p2, "p2");
        throw null;
    }

    @AbstractC19145ae
    /* renamed from: c */
    public static /* synthetic */ void m14227c() {
    }

    @AbstractC21186d
    @AbstractC19145ae
    /* renamed from: d */
    public static long[] m14224d(@AbstractC21186d long[] storage) {
        C19563ae.m10736f(storage, "storage");
        return storage;
    }

    @AbstractC21186d
    /* renamed from: f */
    public static String m14222f(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ")";
    }

    /* renamed from: g */
    public static int m14221g(long[] jArr) {
        if (jArr != null) {
            return Arrays.hashCode(jArr);
        }
        return 0;
    }

    /* renamed from: a */
    public int m14240a() {
        return m14237a(this.f59795a);
    }

    /* renamed from: a */
    public boolean m14238a(long j) {
        return m14234a(this.f59795a, j);
    }

    @Override // java.util.Collection
    public /* synthetic */ boolean add(C19173ay ayVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C19173ay> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19252bs iterator() {
        return m14228b(this.f59795a);
    }

    /* renamed from: b */
    public boolean m14229b(long j) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean containsAll(@AbstractC21186d Collection<? extends Object> collection) {
        return m14232a(this.f59795a, (Collection<C19173ay>) collection);
    }

    @AbstractC21186d
    /* renamed from: d */
    public final /* synthetic */ long[] m14225d() {
        return this.f59795a;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m14233a(this.f59795a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m14221g(this.f59795a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m14226c(this.f59795a);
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
        return m14222f(this.f59795a);
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof C19173ay) {
            return m14238a(((C19173ay) obj).m14285b());
        }
        return false;
    }

    @Override // java.util.Collection
    public final int size() {
        return m14240a();
    }

    @AbstractC19145ae
    private /* synthetic */ C19175az(@AbstractC21186d long[] storage) {
        C19563ae.m10736f(storage, "storage");
        this.f59795a = storage;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static long[] m14239a(int i) {
        return m14224d(new long[i]);
    }

    /* renamed from: a */
    public static final long m14236a(long[] jArr, int i) {
        return C19173ay.m14284b(jArr[i]);
    }

    /* renamed from: a */
    public static final void m14235a(long[] jArr, int i, long j) {
        jArr[i] = j;
    }

    /* renamed from: a */
    public static int m14237a(long[] jArr) {
        return jArr.length;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static AbstractC19252bs m14228b(long[] jArr) {
        return new C19176a(jArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u0010\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m10020e = {"Lkotlin/ULongArray$Iterator;", "Lkotlin/collections/ULongIterator;", "array", "", "([J)V", C8903d.f28972f, "", "hasNext", "", "nextULong", "Lkotlin/ULong;", "()J", "kotlin-stdlib"})
    /* renamed from: kotlin.az$a */
    /* loaded from: classes.dex */
    public static final class C19176a extends AbstractC19252bs {

        /* renamed from: a */
        private int f59796a;

        /* renamed from: b */
        private final long[] f59797b;

        public C19176a(@AbstractC21186d long[] array) {
            C19563ae.m10736f(array, "array");
            this.f59797b = array;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f59796a < this.f59797b.length;
        }

        @Override // kotlin.collections.AbstractC19252bs
        /* renamed from: a */
        public long mo11038a() {
            int i = this.f59796a;
            long[] jArr = this.f59797b;
            if (i < jArr.length) {
                this.f59796a = i + 1;
                return C19173ay.m14284b(jArr[i]);
            }
            throw new NoSuchElementException(String.valueOf(i));
        }
    }

    /* renamed from: a */
    public static boolean m14234a(long[] jArr, long j) {
        return C19273l.m12750b(jArr, j);
    }

    /* renamed from: a */
    public static boolean m14232a(long[] jArr, @AbstractC21186d Collection<C19173ay> elements) {
        boolean z;
        C19563ae.m10736f(elements, "elements");
        Collection<C19173ay> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C19173ay) || !C19273l.m12750b(jArr, ((C19173ay) obj).m14285b())) {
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
    public static boolean m14226c(long[] jArr) {
        return jArr.length == 0;
    }
}
