package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2041a;
import com.p042a.p043a.p044a.AbstractC2070al;
import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p044a.AbstractC2101bd;
import com.p042a.p043a.p044a.AbstractC2102be;
import com.p042a.p043a.p044a.AbstractC2103bf;
import com.p042a.p043a.p044a.AbstractC2104bg;
import com.p042a.p043a.p044a.AbstractC2107c;
import com.p042a.p043a.p044a.AbstractC2111d;
import com.p042a.p043a.p044a.AbstractC2138m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.a.a.b */
/* loaded from: classes2.dex */
public final class C2179b {

    /* renamed from: a */
    private static final AbstractC2078am<long[]> f4107a = new AbstractC2078am<long[]>() { // from class: com.a.a.b.1
        /* renamed from: a */
        public long[] mo68267b() {
            return new long[]{0, 0};
        }
    };

    /* renamed from: b */
    private static final AbstractC2078am<double[]> f4108b = new AbstractC2078am<double[]>() { // from class: com.a.a.b.12
        /* renamed from: a */
        public double[] mo68267b() {
            return new double[]{0.0d, 0.0d};
        }
    };

    private C2179b() {
    }

    /* renamed from: a */
    public static <T, R extends Collection<T>> AbstractC2040a<T, ?, R> m68321a(AbstractC2078am<R> amVar) {
        return new C2219a(amVar, new AbstractC2041a<R, T>() { // from class: com.a.a.b.23
            /* JADX WARN: Incorrect types in method signature: (TR;TT;)V */
            /* renamed from: a */
            public void mo68263a(Collection collection, Object obj) {
                collection.add(obj);
            }
        });
    }

    /* renamed from: a */
    public static <T> AbstractC2040a<T, ?, List<T>> m68324a() {
        return new C2219a(new AbstractC2078am<List<T>>() { // from class: com.a.a.b.33
            /* renamed from: a */
            public List<T> mo68267b() {
                return new ArrayList();
            }
        }, new AbstractC2041a<List<T>, T>() { // from class: com.a.a.b.34
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(Object obj, Object obj2) {
                m68272a((List<List>) obj, (List) obj2);
            }

            /* renamed from: a */
            public void m68272a(List<T> list, T t) {
                list.add(t);
            }
        });
    }

    /* renamed from: b */
    public static <T> AbstractC2040a<T, ?, Set<T>> m68306b() {
        return new C2219a(new AbstractC2078am<Set<T>>() { // from class: com.a.a.b.35
            /* renamed from: a */
            public Set<T> mo68267b() {
                return new HashSet();
            }
        }, new AbstractC2041a<Set<T>, T>() { // from class: com.a.a.b.36
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(Object obj, Object obj2) {
                m68270a((Set<Set>) obj, (Set) obj2);
            }

            /* renamed from: a */
            public void m68270a(Set<T> set, T t) {
                set.add(t);
            }
        });
    }

    /* renamed from: a */
    public static <T, K> AbstractC2040a<T, ?, Map<K, T>> m68317a(AbstractC2138m<? super T, ? extends K> mVar) {
        return m68315a(mVar, AbstractC2104bg.C2105a.m68380a());
    }

    /* renamed from: a */
    public static <T, K, V> AbstractC2040a<T, ?, Map<K, V>> m68315a(AbstractC2138m<? super T, ? extends K> mVar, AbstractC2138m<? super T, ? extends V> mVar2) {
        return m68314a(mVar, mVar2, m68295f());
    }

    /* renamed from: a */
    public static <T, K, V, M extends Map<K, V>> AbstractC2040a<T, ?, M> m68314a(final AbstractC2138m<? super T, ? extends K> mVar, final AbstractC2138m<? super T, ? extends V> mVar2, AbstractC2078am<M> amVar) {
        return new C2219a(amVar, new AbstractC2041a<M, T>() { // from class: com.a.a.b.37
            /* JADX WARN: Incorrect types in method signature: (TM;TT;)V */
            /* renamed from: a */
            public void mo68263a(Map map, Object obj) {
                Object a = AbstractC2138m.this.mo61126a(obj);
                Object a2 = mVar2.mo61126a(obj);
                Object obj2 = map.get(a);
                if (obj2 != null) {
                    a2 = obj2;
                }
                if (a2 == null) {
                    map.remove(a);
                } else {
                    map.put(a, a2);
                }
            }
        });
    }

    /* renamed from: c */
    public static AbstractC2040a<CharSequence, ?, String> m68300c() {
        return m68311a("");
    }

    /* renamed from: a */
    public static AbstractC2040a<CharSequence, ?, String> m68311a(CharSequence charSequence) {
        return m68310a(charSequence, "", "");
    }

    /* renamed from: a */
    public static AbstractC2040a<CharSequence, ?, String> m68310a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        return m68309a(charSequence, charSequence2, charSequence3, charSequence2.toString() + charSequence3.toString());
    }

    /* renamed from: a */
    public static AbstractC2040a<CharSequence, ?, String> m68309a(final CharSequence charSequence, final CharSequence charSequence2, final CharSequence charSequence3, final String str) {
        return new C2219a(new AbstractC2078am<StringBuilder>() { // from class: com.a.a.b.38
            /* renamed from: a */
            public StringBuilder mo68267b() {
                return new StringBuilder();
            }
        }, new AbstractC2041a<StringBuilder, CharSequence>() { // from class: com.a.a.b.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo68263a(StringBuilder sb, CharSequence charSequence4) {
                if (sb.length() > 0) {
                    sb.append(charSequence);
                } else {
                    sb.append(charSequence2);
                }
                sb.append(charSequence4);
            }
        }, new AbstractC2138m<StringBuilder, String>() { // from class: com.a.a.b.3
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public String mo61126a(StringBuilder sb) {
                if (sb.length() == 0) {
                    return str;
                }
                sb.append(charSequence3);
                return sb.toString();
            }
        });
    }

    @Deprecated
    /* renamed from: b */
    public static <T> AbstractC2040a<T, ?, Double> m68302b(final AbstractC2138m<? super T, Double> mVar) {
        return m68320a(new AbstractC2101bd<T>() { // from class: com.a.a.b.4
            @Override // com.p042a.p043a.p044a.AbstractC2101bd
            /* renamed from: a */
            public double mo68137a(T t) {
                return ((Double) AbstractC2138m.this.mo61126a(t)).doubleValue();
            }
        });
    }

    /* renamed from: a */
    public static <T> AbstractC2040a<T, ?, Double> m68319a(final AbstractC2102be<? super T> beVar) {
        return m68323a(new AbstractC2041a<long[], T>() { // from class: com.a.a.b.5
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(long[] jArr, Object obj) {
                m68266a(jArr, (long[]) obj);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void m68266a(long[] jArr, T t) {
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + AbstractC2102be.this.mo68053a(t);
            }
        });
    }

    /* renamed from: a */
    public static <T> AbstractC2040a<T, ?, Double> m68318a(final AbstractC2103bf<? super T> bfVar) {
        return m68323a(new AbstractC2041a<long[], T>() { // from class: com.a.a.b.6
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(long[] jArr, Object obj) {
                m68265a(jArr, (long[]) obj);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void m68265a(long[] jArr, T t) {
                jArr[0] = jArr[0] + 1;
                jArr[1] = jArr[1] + AbstractC2103bf.this.mo68002a(t);
            }
        });
    }

    /* renamed from: a */
    private static <T> AbstractC2040a<T, ?, Double> m68323a(AbstractC2041a<long[], T> aVar) {
        return new C2219a(f4107a, aVar, new AbstractC2138m<long[], Double>() { // from class: com.a.a.b.7
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Double mo61126a(long[] jArr) {
                if (jArr[0] == 0) {
                    return Double.valueOf(0.0d);
                }
                double d = jArr[1];
                double d2 = jArr[0];
                Double.isNaN(d);
                Double.isNaN(d2);
                return Double.valueOf(d / d2);
            }
        });
    }

    /* renamed from: a */
    public static <T> AbstractC2040a<T, ?, Double> m68320a(final AbstractC2101bd<? super T> bdVar) {
        return new C2219a(f4108b, new AbstractC2041a<double[], T>() { // from class: com.a.a.b.8
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(double[] dArr, Object obj) {
                m68262a(dArr, (double[]) obj);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void m68262a(double[] dArr, T t) {
                dArr[0] = dArr[0] + 1.0d;
                dArr[1] = dArr[1] + AbstractC2101bd.this.mo68137a(t);
            }
        }, new AbstractC2138m<double[], Double>() { // from class: com.a.a.b.9
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Double mo61126a(double[] dArr) {
                return dArr[0] == 0.0d ? Double.valueOf(0.0d) : Double.valueOf(dArr[1] / dArr[0]);
            }
        });
    }

    /* renamed from: b */
    public static <T> AbstractC2040a<T, ?, Integer> m68304b(final AbstractC2102be<? super T> beVar) {
        return new C2219a(new AbstractC2078am<int[]>() { // from class: com.a.a.b.10
            /* renamed from: a */
            public int[] mo68267b() {
                return new int[]{0};
            }
        }, new AbstractC2041a<int[], T>() { // from class: com.a.a.b.11
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(int[] iArr, Object obj) {
                m68292a(iArr, (int[]) obj);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void m68292a(int[] iArr, T t) {
                iArr[0] = iArr[0] + AbstractC2102be.this.mo68053a(t);
            }
        }, new AbstractC2138m<int[], Integer>() { // from class: com.a.a.b.13
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Integer mo61126a(int[] iArr) {
                return Integer.valueOf(iArr[0]);
            }
        });
    }

    /* renamed from: b */
    public static <T> AbstractC2040a<T, ?, Long> m68303b(final AbstractC2103bf<? super T> bfVar) {
        return new C2219a(f4107a, new AbstractC2041a<long[], T>() { // from class: com.a.a.b.14
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(long[] jArr, Object obj) {
                m68289a(jArr, (long[]) obj);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void m68289a(long[] jArr, T t) {
                jArr[0] = jArr[0] + AbstractC2103bf.this.mo68002a(t);
            }
        }, new AbstractC2138m<long[], Long>() { // from class: com.a.a.b.15
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Long mo61126a(long[] jArr) {
                return Long.valueOf(jArr[0]);
            }
        });
    }

    /* renamed from: b */
    public static <T> AbstractC2040a<T, ?, Double> m68305b(final AbstractC2101bd<? super T> bdVar) {
        return new C2219a(f4108b, new AbstractC2041a<double[], T>() { // from class: com.a.a.b.16
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(double[] dArr, Object obj) {
                m68287a(dArr, (double[]) obj);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void m68287a(double[] dArr, T t) {
                dArr[0] = dArr[0] + AbstractC2101bd.this.mo68137a(t);
            }
        }, new AbstractC2138m<double[], Double>() { // from class: com.a.a.b.17
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Double mo61126a(double[] dArr) {
                return Double.valueOf(dArr[0]);
            }
        });
    }

    /* renamed from: d */
    public static <T> AbstractC2040a<T, ?, Long> m68297d() {
        return m68303b(new AbstractC2103bf<T>() { // from class: com.a.a.b.18
            @Override // com.p042a.p043a.p044a.AbstractC2103bf
            /* renamed from: a */
            public long mo68002a(T t) {
                return 1L;
            }
        });
    }

    /* renamed from: a */
    public static <T> AbstractC2040a<T, ?, T> m68308a(final T t, final AbstractC2107c<T> cVar) {
        return new C2219a(new AbstractC2078am<C2220b<T>>() { // from class: com.a.a.b.19
            /* renamed from: a */
            public C2220b<T> mo68267b() {
                return new C2220b<>(t);
            }
        }, new AbstractC2041a<C2220b<T>, T>() { // from class: com.a.a.b.20
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(Object obj, Object obj2) {
                m68283a((C2220b<C2220b>) obj, (C2220b) obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v1, types: [A, java.lang.Object] */
            /* renamed from: a */
            public void m68283a(C2220b<T> bVar, T t2) {
                bVar.f4141a = AbstractC2107c.this.mo68377a(bVar.f4141a, t2);
            }
        }, new AbstractC2138m<C2220b<T>, T>() { // from class: com.a.a.b.21
            @Override // com.p042a.p043a.p044a.AbstractC2138m
            /* renamed from: a */
            public /* bridge */ /* synthetic */ Object mo61126a(Object obj) {
                return m68282a((C2220b<Object>) obj);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [A, T] */
            /* renamed from: a */
            public T m68282a(C2220b<T> bVar) {
                return bVar.f4141a;
            }
        });
    }

    /* renamed from: a */
    public static <T, R> AbstractC2040a<T, ?, R> m68307a(final R r, final AbstractC2138m<? super T, ? extends R> mVar, final AbstractC2107c<R> cVar) {
        return new C2219a(new AbstractC2078am<C2220b<R>>() { // from class: com.a.a.b.22
            /* renamed from: a */
            public C2220b<R> mo68267b() {
                return new C2220b<>(r);
            }
        }, new AbstractC2041a<C2220b<R>, T>() { // from class: com.a.a.b.24
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(Object obj, Object obj2) {
                m68279a((C2220b) obj, (C2220b) obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v2, types: [A, java.lang.Object] */
            /* renamed from: a */
            public void m68279a(C2220b<R> bVar, T t) {
                bVar.f4141a = AbstractC2107c.this.mo68377a(bVar.f4141a, mVar.mo61126a(t));
            }
        }, new AbstractC2138m<C2220b<R>, R>() { // from class: com.a.a.b.25
            @Override // com.p042a.p043a.p044a.AbstractC2138m
            /* renamed from: a */
            public /* bridge */ /* synthetic */ Object mo61126a(Object obj) {
                return m68278a((C2220b<Object>) obj);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [A, R] */
            /* renamed from: a */
            public R m68278a(C2220b<R> bVar) {
                return bVar.f4141a;
            }
        });
    }

    /* renamed from: a */
    public static <T, A, R> AbstractC2040a<T, ?, R> m68322a(final AbstractC2070al<? super T> alVar, AbstractC2040a<? super T, A, R> aVar) {
        final AbstractC2041a<A, ? super T> b = aVar.mo68255b();
        return new C2219a(aVar.mo68260a(), new AbstractC2041a<A, T>() { // from class: com.a.a.b.26
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public void mo68263a(A a, T t) {
                if (AbstractC2070al.this.mo61213a(t)) {
                    b.mo68263a(a, t);
                }
            }
        }, aVar.mo68254c());
    }

    /* renamed from: a */
    public static <T, U, A, R> AbstractC2040a<T, ?, R> m68313a(final AbstractC2138m<? super T, ? extends U> mVar, AbstractC2040a<? super U, A, R> aVar) {
        final AbstractC2041a<A, ? super U> b = aVar.mo68255b();
        return new C2219a(aVar.mo68260a(), new AbstractC2041a<A, T>() { // from class: com.a.a.b.27
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public void mo68263a(A a, T t) {
                AbstractC2041a.this.mo68263a(a, mVar.mo61126a(t));
            }
        }, aVar.mo68254c());
    }

    /* renamed from: b */
    public static <T, U, A, R> AbstractC2040a<T, ?, R> m68301b(final AbstractC2138m<? super T, ? extends C2375o<? extends U>> mVar, AbstractC2040a<? super U, A, R> aVar) {
        final AbstractC2041a<A, ? super U> b = aVar.mo68255b();
        return new C2219a(aVar.mo68260a(), new AbstractC2041a<A, T>() { // from class: com.a.a.b.28
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public void mo68263a(final A a, T t) {
                C2375o oVar = (C2375o) AbstractC2138m.this.mo61126a(t);
                if (oVar != null) {
                    oVar.m67855b((AbstractC2111d) new AbstractC2111d<U>() { // from class: com.a.a.b.28.1
                        @Override // com.p042a.p043a.p044a.AbstractC2111d
                        /* renamed from: a */
                        public void mo61113a(U u) {
                            b.mo68263a(a, u);
                        }
                    });
                }
            }
        }, aVar.mo68254c());
    }

    /* renamed from: a */
    public static <T, A, IR, OR> AbstractC2040a<T, A, OR> m68312a(AbstractC2040a<T, A, IR> aVar, AbstractC2138m<IR, OR> mVar) {
        AbstractC2138m<A, IR> c = aVar.mo68254c();
        if (c == null) {
            c = m68296e();
        }
        return new C2219a(aVar.mo68260a(), aVar.mo68255b(), AbstractC2138m.C2139a.m68351b(c, mVar));
    }

    /* renamed from: c */
    public static <T, K> AbstractC2040a<T, ?, Map<K, List<T>>> m68299c(AbstractC2138m<? super T, ? extends K> mVar) {
        return m68298c(mVar, m68324a());
    }

    /* renamed from: c */
    public static <T, K, A, D> AbstractC2040a<T, ?, Map<K, D>> m68298c(AbstractC2138m<? super T, ? extends K> mVar, AbstractC2040a<? super T, A, D> aVar) {
        return m68316a(mVar, m68295f(), aVar);
    }

    /* renamed from: a */
    public static <T, K, D, A, M extends Map<K, D>> AbstractC2040a<T, ?, M> m68316a(final AbstractC2138m<? super T, ? extends K> mVar, AbstractC2078am<M> amVar, final AbstractC2040a<? super T, A, D> aVar) {
        final AbstractC2138m<A, D> c = aVar.mo68254c();
        return new C2219a(amVar, new AbstractC2041a<Map<K, A>, T>() { // from class: com.a.a.b.30
            @Override // com.p042a.p043a.p044a.AbstractC2041a
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo68263a(Object obj, Object obj2) {
                m68275a((Map) obj, (Map) obj2);
            }

            /* renamed from: a */
            public void m68275a(Map<K, A> map, T t) {
                Object b = C2363i.m67993b(AbstractC2138m.this.mo61126a(t), "element cannot be mapped to a null key");
                Object obj = map.get(b);
                if (obj == null) {
                    obj = aVar.mo68260a().mo68267b();
                    map.put(b, obj);
                }
                aVar.mo68255b().mo68263a(obj, t);
            }
        }, c != null ? new AbstractC2138m<Map<K, A>, M>() { // from class: com.a.a.b.29
            /* JADX WARN: Incorrect return type in method signature: (Ljava/util/Map<TK;TA;>;)TM; */
            /* renamed from: a */
            public Map mo61126a(Map map) {
                for (Map.Entry entry : map.entrySet()) {
                    entry.setValue(AbstractC2138m.this.mo61126a(entry.getValue()));
                }
                return map;
            }
        } : null);
    }

    /* renamed from: f */
    private static <K, V> AbstractC2078am<Map<K, V>> m68295f() {
        return new AbstractC2078am<Map<K, V>>() { // from class: com.a.a.b.31
            /* renamed from: a */
            public Map<K, V> mo68267b() {
                return new HashMap();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static <A, R> AbstractC2138m<A, R> m68296e() {
        return new AbstractC2138m<A, R>() { // from class: com.a.a.b.32
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.p042a.p043a.p044a.AbstractC2138m
            /* renamed from: a */
            public R mo61126a(A a) {
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.a.a.b$b */
    /* loaded from: classes2.dex */
    public static final class C2220b<A> {

        /* renamed from: a */
        A f4141a;

        C2220b(A a) {
            this.f4141a = a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.a.a.b$a */
    /* loaded from: classes2.dex */
    public static final class C2219a<T, A, R> implements AbstractC2040a<T, A, R> {

        /* renamed from: a */
        private final AbstractC2078am<A> f4138a;

        /* renamed from: b */
        private final AbstractC2041a<A, T> f4139b;

        /* renamed from: c */
        private final AbstractC2138m<A, R> f4140c;

        public C2219a(AbstractC2078am<A> amVar, AbstractC2041a<A, T> aVar) {
            this(amVar, aVar, null);
        }

        public C2219a(AbstractC2078am<A> amVar, AbstractC2041a<A, T> aVar, AbstractC2138m<A, R> mVar) {
            this.f4138a = amVar;
            this.f4139b = aVar;
            this.f4140c = mVar;
        }

        @Override // com.p042a.p043a.AbstractC2040a
        /* renamed from: a */
        public AbstractC2078am<A> mo68260a() {
            return this.f4138a;
        }

        @Override // com.p042a.p043a.AbstractC2040a
        /* renamed from: b */
        public AbstractC2041a<A, T> mo68255b() {
            return this.f4139b;
        }

        @Override // com.p042a.p043a.AbstractC2040a
        /* renamed from: c */
        public AbstractC2138m<A, R> mo68254c() {
            return this.f4140c;
        }
    }
}
