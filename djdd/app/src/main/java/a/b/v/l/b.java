package a.b.v.l;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.o0;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: ArraySet.java */
/* loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {

    /* renamed from: e  reason: collision with root package name */
    private static final boolean f579e = false;

    /* renamed from: f  reason: collision with root package name */
    private static final String f580f = "ArraySet";

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f581g = new int[0];

    /* renamed from: h  reason: collision with root package name */
    private static final Object[] f582h = new Object[0];

    /* renamed from: i  reason: collision with root package name */
    private static final int f583i = 4;

    /* renamed from: j  reason: collision with root package name */
    private static final int f584j = 10;
    @h0

    /* renamed from: k  reason: collision with root package name */
    private static Object[] f585k;
    private static int l;
    @h0
    private static Object[] m;
    private static int n;

    /* renamed from: a  reason: collision with root package name */
    private int[] f586a;

    /* renamed from: b  reason: collision with root package name */
    Object[] f587b;

    /* renamed from: c  reason: collision with root package name */
    int f588c;

    /* renamed from: d  reason: collision with root package name */
    private l<E, E> f589d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ArraySet.java */
    /* loaded from: classes.dex */
    public class a extends l<E, E> {
        a() {
        }

        @Override // a.b.v.l.l
        protected Object a(int i2, int i3) {
            return b.this.f587b[i2];
        }

        @Override // a.b.v.l.l
        protected int b(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // a.b.v.l.l
        protected int c() {
            return b.this.f588c;
        }

        @Override // a.b.v.l.l
        protected int a(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // a.b.v.l.l
        protected Map<E, E> b() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // a.b.v.l.l
        protected void a(E e2, E e3) {
            b.this.add(e2);
        }

        @Override // a.b.v.l.l
        protected E a(int i2, E e2) {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // a.b.v.l.l
        protected void a(int i2) {
            b.this.b(i2);
        }

        @Override // a.b.v.l.l
        protected void a() {
            b.this.clear();
        }
    }

    public b() {
        this(0);
    }

    private int a(Object obj, int i2) {
        int i3 = this.f588c;
        if (i3 == 0) {
            return -1;
        }
        int a2 = g.a(this.f586a, i3, i2);
        if (a2 < 0 || obj.equals(this.f587b[a2])) {
            return a2;
        }
        int i4 = a2 + 1;
        while (i4 < i3 && this.f586a[i4] == i2) {
            if (obj.equals(this.f587b[i4])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = a2 - 1; i5 >= 0 && this.f586a[i5] == i2; i5--) {
            if (obj.equals(this.f587b[i5])) {
                return i5;
            }
        }
        return i4 ^ (-1);
    }

    private int b() {
        int i2 = this.f588c;
        if (i2 == 0) {
            return -1;
        }
        int a2 = g.a(this.f586a, i2, 0);
        if (a2 < 0 || this.f587b[a2] == null) {
            return a2;
        }
        int i3 = a2 + 1;
        while (i3 < i2 && this.f586a[i3] == 0) {
            if (this.f587b[i3] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a2 - 1; i4 >= 0 && this.f586a[i4] == 0; i4--) {
            if (this.f587b[i4] == null) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    private void d(int i2) {
        if (i2 == 8) {
            synchronized (b.class) {
                if (m != null) {
                    Object[] objArr = m;
                    this.f587b = objArr;
                    m = (Object[]) objArr[0];
                    this.f586a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    n--;
                    return;
                }
            }
        } else if (i2 == 4) {
            synchronized (b.class) {
                if (f585k != null) {
                    Object[] objArr2 = f585k;
                    this.f587b = objArr2;
                    f585k = (Object[]) objArr2[0];
                    this.f586a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    l--;
                    return;
                }
            }
        }
        this.f586a = new int[i2];
        this.f587b = new Object[i2];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(@h0 E e2) {
        int i2;
        int i3;
        if (e2 == null) {
            i3 = b();
            i2 = 0;
        } else {
            int hashCode = e2.hashCode();
            i2 = hashCode;
            i3 = a(e2, hashCode);
        }
        if (i3 >= 0) {
            return false;
        }
        int i4 = i3 ^ (-1);
        int i5 = this.f588c;
        if (i5 >= this.f586a.length) {
            int i6 = 4;
            if (i5 >= 8) {
                i6 = (i5 >> 1) + i5;
            } else if (i5 >= 4) {
                i6 = 8;
            }
            int[] iArr = this.f586a;
            Object[] objArr = this.f587b;
            d(i6);
            int[] iArr2 = this.f586a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f587b, 0, objArr.length);
            }
            a(iArr, objArr, this.f588c);
        }
        int i7 = this.f588c;
        if (i4 < i7) {
            int[] iArr3 = this.f586a;
            int i8 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i8, i7 - i4);
            Object[] objArr2 = this.f587b;
            System.arraycopy(objArr2, i4, objArr2, i8, this.f588c - i4);
        }
        this.f586a[i4] = i2;
        this.f587b[i4] = e2;
        this.f588c++;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@g0 Collection<? extends E> collection) {
        a(this.f588c + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    @h0
    public E c(int i2) {
        return (E) this.f587b[i2];
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i2 = this.f588c;
        if (i2 != 0) {
            a(this.f586a, this.f587b, i2);
            this.f586a = f581g;
            this.f587b = f582h;
            this.f588c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(@h0 Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@g0 Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.f588c; i2++) {
                try {
                    if (!set.contains(c(i2))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f586a;
        int i2 = this.f588c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    public int indexOf(@h0 Object obj) {
        return obj == null ? b() : a(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f588c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return a().e().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(@h0 Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        b(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@g0 Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@g0 Collection<?> collection) {
        boolean z = false;
        for (int i2 = this.f588c - 1; i2 >= 0; i2--) {
            if (!collection.contains(this.f587b[i2])) {
                b(i2);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f588c;
    }

    @Override // java.util.Collection, java.util.Set
    @g0
    public Object[] toArray() {
        int i2 = this.f588c;
        Object[] objArr = new Object[i2];
        System.arraycopy(this.f587b, 0, objArr, 0, i2);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f588c * 14);
        sb.append('{');
        for (int i2 = 0; i2 < this.f588c; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            E c2 = c(i2);
            if (c2 != this) {
                sb.append(c2);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public b(int i2) {
        if (i2 == 0) {
            this.f586a = f581g;
            this.f587b = f582h;
        } else {
            d(i2);
        }
        this.f588c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    @g0
    public <T> T[] toArray(@g0 T[] tArr) {
        if (tArr.length < this.f588c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f588c));
        }
        System.arraycopy(this.f587b, 0, tArr, 0, this.f588c);
        int length = tArr.length;
        int i2 = this.f588c;
        if (length > i2) {
            tArr[i2] = null;
        }
        return tArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@h0 b<E> bVar) {
        this();
        if (bVar != 0) {
            a((b) bVar);
        }
    }

    private static void a(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (n < 10) {
                    objArr[0] = m;
                    objArr[1] = iArr;
                    for (int i3 = i2 - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    m = objArr;
                    n++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (b.class) {
                if (l < 10) {
                    objArr[0] = f585k;
                    objArr[1] = iArr;
                    for (int i4 = i2 - 1; i4 >= 2; i4--) {
                        objArr[i4] = null;
                    }
                    f585k = objArr;
                    l++;
                }
            }
        }
    }

    public E b(int i2) {
        Object[] objArr = this.f587b;
        E e2 = (E) objArr[i2];
        int i3 = this.f588c;
        if (i3 <= 1) {
            a(this.f586a, objArr, i3);
            this.f586a = f581g;
            this.f587b = f582h;
            this.f588c = 0;
        } else {
            int[] iArr = this.f586a;
            int i4 = 8;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                this.f588c--;
                int i5 = this.f588c;
                if (i2 < i5) {
                    int[] iArr2 = this.f586a;
                    int i6 = i2 + 1;
                    System.arraycopy(iArr2, i6, iArr2, i2, i5 - i2);
                    Object[] objArr2 = this.f587b;
                    System.arraycopy(objArr2, i6, objArr2, i2, this.f588c - i2);
                }
                this.f587b[this.f588c] = null;
            } else {
                if (i3 > 8) {
                    i4 = i3 + (i3 >> 1);
                }
                int[] iArr3 = this.f586a;
                Object[] objArr3 = this.f587b;
                d(i4);
                this.f588c--;
                if (i2 > 0) {
                    System.arraycopy(iArr3, 0, this.f586a, 0, i2);
                    System.arraycopy(objArr3, 0, this.f587b, 0, i2);
                }
                int i7 = this.f588c;
                if (i2 < i7) {
                    int i8 = i2 + 1;
                    System.arraycopy(iArr3, i8, this.f586a, i2, i7 - i2);
                    System.arraycopy(objArr3, i8, this.f587b, i2, this.f588c - i2);
                }
            }
        }
        return e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@h0 Collection<E> collection) {
        this();
        if (collection != 0) {
            addAll(collection);
        }
    }

    public void a(int i2) {
        int[] iArr = this.f586a;
        if (iArr.length < i2) {
            Object[] objArr = this.f587b;
            d(i2);
            int i3 = this.f588c;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f586a, 0, i3);
                System.arraycopy(objArr, 0, this.f587b, 0, this.f588c);
            }
            a(iArr, objArr, this.f588c);
        }
    }

    public boolean b(@g0 b<? extends E> bVar) {
        int i2 = bVar.f588c;
        int i3 = this.f588c;
        for (int i4 = 0; i4 < i2; i4++) {
            remove(bVar.c(i4));
        }
        return i3 != this.f588c;
    }

    @o0({o0.a.LIBRARY_GROUP})
    public void a(E e2) {
        int i2 = this.f588c;
        int hashCode = e2 == null ? 0 : e2.hashCode();
        int[] iArr = this.f586a;
        if (i2 >= iArr.length) {
            throw new IllegalStateException("Array is full");
        } else if (i2 <= 0 || iArr[i2 - 1] <= hashCode) {
            this.f588c = i2 + 1;
            this.f586a[i2] = hashCode;
            this.f587b[i2] = e2;
        } else {
            add(e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@g0 b<? extends E> bVar) {
        int i2 = bVar.f588c;
        a(this.f588c + i2);
        if (this.f588c != 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                add(bVar.c(i3));
            }
        } else if (i2 > 0) {
            System.arraycopy(bVar.f586a, 0, this.f586a, 0, i2);
            System.arraycopy(bVar.f587b, 0, this.f587b, 0, i2);
            this.f588c = i2;
        }
    }

    private l<E, E> a() {
        if (this.f589d == null) {
            this.f589d = new a();
        }
        return this.f589d;
    }
}
