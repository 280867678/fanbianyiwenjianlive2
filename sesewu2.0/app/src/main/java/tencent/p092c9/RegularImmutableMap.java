package tencent.p092c9;

import java.util.AbstractMap;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.m0 */
/* loaded from: classes.dex */
public final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {

    /* renamed from: g */
    public static final ImmutableMap<Object, Object> f6714g = new RegularImmutableMap(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final transient int[] f6715d;

    /* renamed from: e */
    public final transient Object[] f6716e;

    /* renamed from: f */
    public final transient int f6717f;

    /* compiled from: RegularImmutableMap.java */
    /* renamed from: tencent.c9.m0$a */
    /* loaded from: classes.dex */
    public static class C1312a<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        /* renamed from: d */
        public final transient ImmutableMap<K, V> f6718d;

        /* renamed from: e */
        public final transient Object[] f6719e;

        /* renamed from: f */
        public final transient int f6720f;

        /* renamed from: g */
        public final transient int f6721g;

        /* compiled from: RegularImmutableMap.java */
        /* renamed from: tencent.c9.m0$a$a */
        /* loaded from: classes.dex */
        public class C1313a extends ImmutableList<Map.Entry<K, V>> {
            public C1313a() {
            }

            @Override // java.util.List
            public Object get(int i) {
                AnimatorSetCompat.m2340h(i, C1312a.this.f6721g);
                C1312a aVar = C1312a.this;
                Object[] objArr = aVar.f6719e;
                int i2 = i * 2;
                int i3 = aVar.f6720f;
                return new AbstractMap.SimpleImmutableEntry(objArr[i2 + i3], objArr[i2 + (i3 ^ 1)]);
            }

            @Override // tencent.p092c9.ImmutableCollection
            /* renamed from: l */
            public boolean mo9389l() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return C1312a.this.f6721g;
            }
        }

        public C1312a(ImmutableMap<K, V> tVar, Object[] objArr, int i, int i2) {
            this.f6718d = tVar;
            this.f6719e = objArr;
            this.f6720f = i;
            this.f6721g = i2;
        }

        @Override // tencent.p092c9.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f6718d.get(key));
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: g */
        public int mo9390g(Object[] objArr, int i) {
            return mo9396f().mo9390g(objArr, i);
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: l */
        public boolean mo9389l() {
            return true;
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: m */
        public UnmodifiableIterator<Map.Entry<K, V>> iterator() {
            return mo9396f().listIterator();
        }

        @Override // tencent.p092c9.ImmutableSet
        /* renamed from: s */
        public ImmutableList<Map.Entry<K, V>> mo9387s() {
            return new C1313a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f6721g;
        }
    }

    /* compiled from: RegularImmutableMap.java */
    /* renamed from: tencent.c9.m0$b */
    /* loaded from: classes.dex */
    public static final class C1314b<K> extends ImmutableSet<K> {

        /* renamed from: d */
        public final transient ImmutableMap<K, ?> f6722d;

        /* renamed from: e */
        public final transient ImmutableList<K> f6723e;

        public C1314b(ImmutableMap<K, ?> tVar, ImmutableList<K> rVar) {
            this.f6722d = tVar;
            this.f6723e = rVar;
        }

        @Override // tencent.p092c9.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.f6722d.get(obj) != null;
        }

        @Override // tencent.p092c9.ImmutableSet, tencent.p092c9.ImmutableCollection
        /* renamed from: f */
        public ImmutableList<K> mo9396f() {
            return this.f6723e;
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: g */
        public int mo9390g(Object[] objArr, int i) {
            return this.f6723e.mo9390g(objArr, i);
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: l */
        public boolean mo9389l() {
            return true;
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: m */
        public UnmodifiableIterator<K> iterator() {
            return this.f6723e.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f6722d.size();
        }
    }

    /* compiled from: RegularImmutableMap.java */
    /* renamed from: tencent.c9.m0$c */
    /* loaded from: classes.dex */
    public static final class C1315c extends ImmutableList<Object> {

        /* renamed from: c */
        public final transient Object[] f6724c;

        /* renamed from: d */
        public final transient int f6725d;

        /* renamed from: e */
        public final transient int f6726e;

        public C1315c(Object[] objArr, int i, int i2) {
            this.f6724c = objArr;
            this.f6725d = i;
            this.f6726e = i2;
        }

        @Override // java.util.List
        public Object get(int i) {
            AnimatorSetCompat.m2340h(i, this.f6726e);
            return this.f6724c[(i * 2) + this.f6725d];
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: l */
        public boolean mo9389l() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6726e;
        }
    }

    public RegularImmutableMap(int[] iArr, Object[] objArr, int i) {
        this.f6715d = iArr;
        this.f6716e = objArr;
        this.f6717f = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
        r3[r8] = r6;
        r1 = r1 + 1;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <K, V> tencent.p092c9.RegularImmutableMap<K, V> m9439h(int r11, java.lang.Object[] r12) {
        /*
            if (r11 != 0) goto L7
            tencent.c9.t<java.lang.Object, java.lang.Object> r11 = tencent.p092c9.RegularImmutableMap.f6714g
            tencent.c9.m0 r11 = (tencent.p092c9.RegularImmutableMap) r11
            return r11
        L7:
            r0 = 0
            r1 = 0
            r2 = 1
            if (r11 != r2) goto L19
            r11 = r12[r1]
            r1 = r12[r2]
            tencent.p682v7.AnimatorSetCompat.m2336j(r11, r1)
            tencent.c9.m0 r11 = new tencent.c9.m0
            r11.<init>(r0, r12, r2)
            return r11
        L19:
            int r3 = r12.length
            int r3 = r3 >> r2
            tencent.p682v7.AnimatorSetCompat.m2332l(r11, r3)
            int r3 = tencent.p092c9.ImmutableSet.m9395o(r11)
            if (r11 != r2) goto L2c
            r1 = r12[r1]
            r2 = r12[r2]
            tencent.p682v7.AnimatorSetCompat.m2336j(r1, r2)
            goto L93
        L2c:
            int r0 = r3 + (-1)
            int[] r3 = new int[r3]
            r4 = -1
            java.util.Arrays.fill(r3, r4)
        L34:
            if (r1 >= r11) goto L92
            int r5 = r1 * 2
            int r6 = r5 + 0
            r7 = r12[r6]
            int r5 = r5 + r2
            r5 = r12[r5]
            tencent.p682v7.AnimatorSetCompat.m2336j(r7, r5)
            int r8 = r7.hashCode()
            int r8 = tencent.p682v7.AnimatorSetCompat.m2315t0(r8)
        L4a:
            r8 = r8 & r0
            r9 = r3[r8]
            if (r9 != r4) goto L54
            r3[r8] = r6
            int r1 = r1 + 1
            goto L34
        L54:
            r10 = r12[r9]
            boolean r10 = r10.equals(r7)
            if (r10 != 0) goto L5f
            int r8 = r8 + 1
            goto L4a
        L5f:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Multiple entries with same key: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = "="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r3 = " and "
            r0.append(r3)
            r3 = r12[r9]
            r0.append(r3)
            r0.append(r1)
            r1 = r9 ^ 1
            r12 = r12[r1]
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r11.<init>(r12)
            throw r11
        L92:
            r0 = r3
        L93:
            tencent.c9.m0 r1 = new tencent.c9.m0
            r1.<init>(r0, r12, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p092c9.RegularImmutableMap.m9439h(int, java.lang.Object[]):tencent.c9.m0");
    }

    @Override // tencent.p092c9.ImmutableMap
    /* renamed from: b */
    public ImmutableSet<Map.Entry<K, V>> mo9410b() {
        return new C1312a(this, this.f6716e, 0, this.f6717f);
    }

    @Override // tencent.p092c9.ImmutableMap
    /* renamed from: c */
    public ImmutableSet<K> mo9409c() {
        return new C1314b(this, new C1315c(this.f6716e, 0, this.f6717f));
    }

    @Override // tencent.p092c9.ImmutableMap
    /* renamed from: d */
    public ImmutableCollection<V> mo9408d() {
        return new C1315c(this.f6716e, 1, this.f6717f);
    }

    @Override // tencent.p092c9.ImmutableMap
    /* renamed from: f */
    public boolean mo9406f() {
        return false;
    }

    @Override // tencent.p092c9.ImmutableMap, java.util.Map
    @NullableDecl
    public V get(@NullableDecl Object obj) {
        int[] iArr = this.f6715d;
        Object[] objArr = this.f6716e;
        int i = this.f6717f;
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[0].equals(obj)) {
                return (V) objArr[1];
            }
            return null;
        } else if (iArr == null) {
            return null;
        } else {
            int length = iArr.length - 1;
            int t0 = AnimatorSetCompat.m2315t0(obj.hashCode());
            while (true) {
                int i2 = t0 & length;
                int i3 = iArr[i2];
                if (i3 == -1) {
                    return null;
                }
                if (objArr[i3].equals(obj)) {
                    return (V) objArr[i3 ^ 1];
                }
                t0 = i2 + 1;
            }
        }
    }

    @Override // java.util.Map
    public int size() {
        return this.f6717f;
    }
}
