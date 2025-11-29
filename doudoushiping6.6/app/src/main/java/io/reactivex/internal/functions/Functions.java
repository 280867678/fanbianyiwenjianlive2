package io.reactivex.internal.functions;

import io.reactivex.AbstractC17743ah;
import io.reactivex.C18589y;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17771e;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p468c.AbstractC17775i;
import io.reactivex.p468c.AbstractC17776j;
import io.reactivex.p468c.AbstractC17777k;
import io.reactivex.p468c.AbstractC17778l;
import io.reactivex.p468c.AbstractC17779m;
import io.reactivex.p468c.AbstractC17780n;
import io.reactivex.p468c.AbstractC17781o;
import io.reactivex.p468c.AbstractC17783q;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17813d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class Functions {

    /* renamed from: a */
    static final AbstractC17774h<Object, Object> f56464a = new C17867w();

    /* renamed from: b */
    public static final Runnable f56465b = new RunnableC17862r();

    /* renamed from: c */
    public static final AbstractC17767a f56466c = new C17859o();

    /* renamed from: d */
    static final AbstractC17773g<Object> f56467d = new C17860p();

    /* renamed from: e */
    public static final AbstractC17773g<Throwable> f56468e = new C17864t();

    /* renamed from: f */
    public static final AbstractC17773g<Throwable> f56469f = new C17840af();

    /* renamed from: g */
    public static final AbstractC17783q f56470g = new C17861q();

    /* renamed from: h */
    static final AbstractC17784r<Object> f56471h = new C17845ak();

    /* renamed from: i */
    static final AbstractC17784r<Object> f56472i = new C17865u();

    /* renamed from: j */
    static final Callable<Object> f56473j = new CallableC17839ae();

    /* renamed from: k */
    static final Comparator<Object> f56474k = new C17835aa();

    /* renamed from: l */
    public static final AbstractC17773g<AbstractC20361d> f56475l = new C17870z();

    private Functions() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T1, T2, R> AbstractC17774h<Object[], R> m16989a(AbstractC17769c<? super T1, ? super T2, ? extends R> cVar) {
        C17871a.m16931a(cVar, "f is null");
        return new C17846b(cVar);
    }

    /* renamed from: a */
    public static <T1, T2, T3, R> AbstractC17774h<Object[], R> m16983a(AbstractC17775i<T1, T2, T3, R> iVar) {
        C17871a.m16931a(iVar, "f is null");
        return new C17847c(iVar);
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, R> AbstractC17774h<Object[], R> m16982a(AbstractC17776j<T1, T2, T3, T4, R> jVar) {
        C17871a.m16931a(jVar, "f is null");
        return new C17848d(jVar);
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, R> AbstractC17774h<Object[], R> m16981a(AbstractC17777k<T1, T2, T3, T4, T5, R> kVar) {
        C17871a.m16931a(kVar, "f is null");
        return new C17849e(kVar);
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC17774h<Object[], R> m16980a(AbstractC17778l<T1, T2, T3, T4, T5, T6, R> lVar) {
        C17871a.m16931a(lVar, "f is null");
        return new C17850f(lVar);
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC17774h<Object[], R> m16979a(AbstractC17779m<T1, T2, T3, T4, T5, T6, T7, R> mVar) {
        C17871a.m16931a(mVar, "f is null");
        return new C17851g(mVar);
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC17774h<Object[], R> m16978a(AbstractC17780n<T1, T2, T3, T4, T5, T6, T7, T8, R> nVar) {
        C17871a.m16931a(nVar, "f is null");
        return new C17852h(nVar);
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC17774h<Object[], R> m16977a(AbstractC17781o<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> oVar) {
        C17871a.m16931a(oVar, "f is null");
        return new C17853i(oVar);
    }

    /* renamed from: a */
    public static <T> AbstractC17774h<T, T> m16992a() {
        return (AbstractC17774h<T, T>) f56464a;
    }

    /* renamed from: b */
    public static <T> AbstractC17773g<T> m16971b() {
        return (AbstractC17773g<T>) f56467d;
    }

    /* renamed from: c */
    public static <T> AbstractC17784r<T> m16966c() {
        return (AbstractC17784r<T>) f56471h;
    }

    /* renamed from: d */
    public static <T> AbstractC17784r<T> m16963d() {
        return (AbstractC17784r<T>) f56472i;
    }

    /* renamed from: e */
    public static <T> Callable<T> m16962e() {
        return (Callable<T>) f56473j;
    }

    /* renamed from: f */
    public static <T> Comparator<T> m16961f() {
        return (Comparator<T>) f56474k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$v */
    /* loaded from: classes3.dex */
    public static final class C17866v implements AbstractC17767a {

        /* renamed from: a */
        final Future<?> f56504a;

        C17866v(Future<?> future) {
            this.f56504a = future;
        }

        @Override // io.reactivex.p468c.AbstractC17767a
        public void run() throws Exception {
            this.f56504a.get();
        }
    }

    /* renamed from: a */
    public static AbstractC17767a m16973a(Future<?> future) {
        return new C17866v(future);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$x */
    /* loaded from: classes3.dex */
    public static final class CallableC17868x<T, U> implements AbstractC17774h<T, U>, Callable<U> {

        /* renamed from: a */
        final U f56505a;

        CallableC17868x(U u) {
            this.f56505a = u;
        }

        @Override // java.util.concurrent.Callable
        public U call() throws Exception {
            return this.f56505a;
        }

        @Override // io.reactivex.p468c.AbstractC17774h
        public U apply(T t) throws Exception {
            return this.f56505a;
        }
    }

    /* renamed from: a */
    public static <T> Callable<T> m16975a(T t) {
        return new CallableC17868x(t);
    }

    /* renamed from: b */
    public static <T, U> AbstractC17774h<T, U> m16967b(U u) {
        return new CallableC17868x(u);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$m */
    /* loaded from: classes3.dex */
    public static final class C17857m<T, U> implements AbstractC17774h<T, U> {

        /* renamed from: a */
        final Class<U> f56501a;

        C17857m(Class<U> cls) {
            this.f56501a = cls;
        }

        @Override // io.reactivex.p468c.AbstractC17774h
        public U apply(T t) throws Exception {
            return this.f56501a.cast(t);
        }
    }

    /* renamed from: a */
    public static <T, U> AbstractC17774h<T, U> m16976a(Class<U> cls) {
        return new C17857m(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$j */
    /* loaded from: classes3.dex */
    public static final class CallableC17854j<T> implements Callable<List<T>> {

        /* renamed from: a */
        final int f56498a;

        CallableC17854j(int i) {
            this.f56498a = i;
        }

        /* renamed from: a */
        public List<T> call() throws Exception {
            return new ArrayList(this.f56498a);
        }
    }

    /* renamed from: a */
    public static <T> Callable<List<T>> m16991a(int i) {
        return new CallableC17854j(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$s */
    /* loaded from: classes3.dex */
    public static final class C17863s<T> implements AbstractC17784r<T> {

        /* renamed from: a */
        final T f56503a;

        C17863s(T t) {
            this.f56503a = t;
        }

        @Override // io.reactivex.p468c.AbstractC17784r
        public boolean test(T t) throws Exception {
            return C17871a.m16932a(t, this.f56503a);
        }
    }

    /* renamed from: c */
    public static <T> AbstractC17784r<T> m16964c(T t) {
        return new C17863s(t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public Set<Object> call() throws Exception {
            return new HashSet();
        }
    }

    /* renamed from: g */
    public static <T> Callable<Set<T>> m16960g() {
        return HashSetCallable.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$ad */
    /* loaded from: classes3.dex */
    public static final class C17838ad<T> implements AbstractC17773g<T> {

        /* renamed from: a */
        final AbstractC17773g<? super C18589y<T>> f56481a;

        C17838ad(AbstractC17773g<? super C18589y<T>> gVar) {
            this.f56481a = gVar;
        }

        @Override // io.reactivex.p468c.AbstractC17773g
        public void accept(T t) throws Exception {
            this.f56481a.accept(C18589y.m15536a(t));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$ac */
    /* loaded from: classes3.dex */
    public static final class C17837ac<T> implements AbstractC17773g<Throwable> {

        /* renamed from: a */
        final AbstractC17773g<? super C18589y<T>> f56480a;

        C17837ac(AbstractC17773g<? super C18589y<T>> gVar) {
            this.f56480a = gVar;
        }

        /* renamed from: a */
        public void accept(Throwable th) throws Exception {
            this.f56480a.accept(C18589y.m15535a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$ab */
    /* loaded from: classes3.dex */
    public static final class C17836ab<T> implements AbstractC17767a {

        /* renamed from: a */
        final AbstractC17773g<? super C18589y<T>> f56479a;

        C17836ab(AbstractC17773g<? super C18589y<T>> gVar) {
            this.f56479a = gVar;
        }

        @Override // io.reactivex.p468c.AbstractC17767a
        public void run() throws Exception {
            this.f56479a.accept(C18589y.m15530f());
        }
    }

    /* renamed from: a */
    public static <T> AbstractC17773g<T> m16987a(AbstractC17773g<? super C18589y<T>> gVar) {
        return new C17838ad(gVar);
    }

    /* renamed from: b */
    public static <T> AbstractC17773g<Throwable> m16969b(AbstractC17773g<? super C18589y<T>> gVar) {
        return new C17837ac(gVar);
    }

    /* renamed from: c */
    public static <T> AbstractC17767a m16965c(AbstractC17773g<? super C18589y<T>> gVar) {
        return new C17836ab(gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$a */
    /* loaded from: classes3.dex */
    public static final class C17834a<T> implements AbstractC17773g<T> {

        /* renamed from: a */
        final AbstractC17767a f56478a;

        C17834a(AbstractC17767a aVar) {
            this.f56478a = aVar;
        }

        @Override // io.reactivex.p468c.AbstractC17773g
        public void accept(T t) throws Exception {
            this.f56478a.run();
        }
    }

    /* renamed from: a */
    public static <T> AbstractC17773g<T> m16990a(AbstractC17767a aVar) {
        return new C17834a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$n */
    /* loaded from: classes3.dex */
    public static final class C17858n<T, U> implements AbstractC17784r<T> {

        /* renamed from: a */
        final Class<U> f56502a;

        C17858n(Class<U> cls) {
            this.f56502a = cls;
        }

        @Override // io.reactivex.p468c.AbstractC17784r
        public boolean test(T t) throws Exception {
            return this.f56502a.isInstance(t);
        }
    }

    /* renamed from: b */
    public static <T, U> AbstractC17784r<T> m16968b(Class<U> cls) {
        return new C17858n(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$k */
    /* loaded from: classes3.dex */
    public static final class C17855k<T> implements AbstractC17784r<T> {

        /* renamed from: a */
        final AbstractC17771e f56499a;

        C17855k(AbstractC17771e eVar) {
            this.f56499a = eVar;
        }

        @Override // io.reactivex.p468c.AbstractC17784r
        public boolean test(T t) throws Exception {
            return !this.f56499a.getAsBoolean();
        }
    }

    /* renamed from: a */
    public static <T> AbstractC17784r<T> m16988a(AbstractC17771e eVar) {
        return new C17855k(eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$ag */
    /* loaded from: classes3.dex */
    public static final class C17841ag<T> implements AbstractC17774h<T, C17813d<T>> {

        /* renamed from: a */
        final TimeUnit f56482a;

        /* renamed from: b */
        final AbstractC17743ah f56483b;

        C17841ag(TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f56482a = timeUnit;
            this.f56483b = ahVar;
        }

        /* renamed from: a */
        public C17813d<T> apply(T t) throws Exception {
            return new C17813d<>(t, this.f56483b.mo17008a(this.f56482a), this.f56482a);
        }
    }

    /* renamed from: a */
    public static <T> AbstractC17774h<T, C17813d<T>> m16972a(TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return new C17841ag(timeUnit, ahVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$ah */
    /* loaded from: classes3.dex */
    public static final class C17842ah<K, T> implements AbstractC17768b<Map<K, T>, T> {

        /* renamed from: a */
        private final AbstractC17774h<? super T, ? extends K> f56484a;

        C17842ah(AbstractC17774h<? super T, ? extends K> hVar) {
            this.f56484a = hVar;
        }

        /* renamed from: a */
        public void accept(Map<K, T> map, T t) throws Exception {
            map.put(this.f56484a.apply(t), t);
        }
    }

    /* renamed from: a */
    public static <T, K> AbstractC17768b<Map<K, T>, T> m16986a(AbstractC17774h<? super T, ? extends K> hVar) {
        return new C17842ah(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$ai */
    /* loaded from: classes3.dex */
    public static final class C17843ai<K, V, T> implements AbstractC17768b<Map<K, V>, T> {

        /* renamed from: a */
        private final AbstractC17774h<? super T, ? extends V> f56485a;

        /* renamed from: b */
        private final AbstractC17774h<? super T, ? extends K> f56486b;

        C17843ai(AbstractC17774h<? super T, ? extends V> hVar, AbstractC17774h<? super T, ? extends K> hVar2) {
            this.f56485a = hVar;
            this.f56486b = hVar2;
        }

        /* renamed from: a */
        public void accept(Map<K, V> map, T t) throws Exception {
            map.put(this.f56486b.apply(t), this.f56485a.apply(t));
        }
    }

    /* renamed from: a */
    public static <T, K, V> AbstractC17768b<Map<K, V>, T> m16985a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2) {
        return new C17843ai(hVar2, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$aj */
    /* loaded from: classes3.dex */
    public static final class C17844aj<K, V, T> implements AbstractC17768b<Map<K, Collection<V>>, T> {

        /* renamed from: a */
        private final AbstractC17774h<? super K, ? extends Collection<? super V>> f56487a;

        /* renamed from: b */
        private final AbstractC17774h<? super T, ? extends V> f56488b;

        /* renamed from: c */
        private final AbstractC17774h<? super T, ? extends K> f56489c;

        C17844aj(AbstractC17774h<? super K, ? extends Collection<? super V>> hVar, AbstractC17774h<? super T, ? extends V> hVar2, AbstractC17774h<? super T, ? extends K> hVar3) {
            this.f56487a = hVar;
            this.f56488b = hVar2;
            this.f56489c = hVar3;
        }

        /* renamed from: a */
        public void accept(Map<K, Collection<V>> map, T t) throws Exception {
            K apply = this.f56489c.apply(t);
            Collection<? super V> collection = map.get(apply);
            if (collection == null) {
                collection = this.f56487a.apply(apply);
                map.put(apply, collection);
            }
            collection.add(this.f56488b.apply(t));
        }
    }

    /* renamed from: a */
    public static <T, K, V> AbstractC17768b<Map<K, Collection<V>>, T> m16984a(AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, AbstractC17774h<? super K, ? extends Collection<? super V>> hVar3) {
        return new C17844aj(hVar3, hVar2, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* renamed from: h */
    public static <T> Comparator<T> m16959h() {
        return NaturalComparator.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$y */
    /* loaded from: classes3.dex */
    public static final class C17869y<T> implements AbstractC17774h<List<T>, List<T>> {

        /* renamed from: a */
        final Comparator<? super T> f56506a;

        C17869y(Comparator<? super T> comparator) {
            this.f56506a = comparator;
        }

        /* renamed from: a */
        public List<T> apply(List<T> list) {
            Collections.sort(list, this.f56506a);
            return list;
        }
    }

    /* renamed from: a */
    public static <T> AbstractC17774h<List<T>, List<T>> m16974a(Comparator<? super T> comparator) {
        return new C17869y(comparator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$b */
    /* loaded from: classes3.dex */
    public static final class C17846b<T1, T2, R> implements AbstractC17774h<Object[], R> {

        /* renamed from: a */
        final AbstractC17769c<? super T1, ? super T2, ? extends R> f56490a;

        C17846b(AbstractC17769c<? super T1, ? super T2, ? extends R> cVar) {
            this.f56490a = cVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return this.f56490a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$c */
    /* loaded from: classes3.dex */
    public static final class C17847c<T1, T2, T3, R> implements AbstractC17774h<Object[], R> {

        /* renamed from: a */
        final AbstractC17775i<T1, T2, T3, R> f56491a;

        C17847c(AbstractC17775i<T1, T2, T3, R> iVar) {
            this.f56491a = iVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 3) {
                return (R) this.f56491a.m17149a(objArr[0], objArr[1], objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$d */
    /* loaded from: classes3.dex */
    public static final class C17848d<T1, T2, T3, T4, R> implements AbstractC17774h<Object[], R> {

        /* renamed from: a */
        final AbstractC17776j<T1, T2, T3, T4, R> f56492a;

        C17848d(AbstractC17776j<T1, T2, T3, T4, R> jVar) {
            this.f56492a = jVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 4) {
                return (R) this.f56492a.apply(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$e */
    /* loaded from: classes3.dex */
    public static final class C17849e<T1, T2, T3, T4, T5, R> implements AbstractC17774h<Object[], R> {

        /* renamed from: a */
        private final AbstractC17777k<T1, T2, T3, T4, T5, R> f56493a;

        C17849e(AbstractC17777k<T1, T2, T3, T4, T5, R> kVar) {
            this.f56493a = kVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 5) {
                return (R) this.f56493a.apply(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$f */
    /* loaded from: classes3.dex */
    public static final class C17850f<T1, T2, T3, T4, T5, T6, R> implements AbstractC17774h<Object[], R> {

        /* renamed from: a */
        final AbstractC17778l<T1, T2, T3, T4, T5, T6, R> f56494a;

        C17850f(AbstractC17778l<T1, T2, T3, T4, T5, T6, R> lVar) {
            this.f56494a = lVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 6) {
                return (R) this.f56494a.m17148a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            }
            throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$g */
    /* loaded from: classes3.dex */
    public static final class C17851g<T1, T2, T3, T4, T5, T6, T7, R> implements AbstractC17774h<Object[], R> {

        /* renamed from: a */
        final AbstractC17779m<T1, T2, T3, T4, T5, T6, T7, R> f56495a;

        C17851g(AbstractC17779m<T1, T2, T3, T4, T5, T6, T7, R> mVar) {
            this.f56495a = mVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 7) {
                return (R) this.f56495a.m17147a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            }
            throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$h */
    /* loaded from: classes3.dex */
    public static final class C17852h<T1, T2, T3, T4, T5, T6, T7, T8, R> implements AbstractC17774h<Object[], R> {

        /* renamed from: a */
        final AbstractC17780n<T1, T2, T3, T4, T5, T6, T7, T8, R> f56496a;

        C17852h(AbstractC17780n<T1, T2, T3, T4, T5, T6, T7, T8, R> nVar) {
            this.f56496a = nVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 8) {
                return (R) this.f56496a.m17146a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            }
            throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.functions.Functions$i */
    /* loaded from: classes3.dex */
    public static final class C17853i<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements AbstractC17774h<Object[], R> {

        /* renamed from: a */
        final AbstractC17781o<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f56497a;

        C17853i(AbstractC17781o<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> oVar) {
            this.f56497a = oVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 9) {
                return (R) this.f56497a.m17145a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
            }
            throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$w */
    /* loaded from: classes3.dex */
    static final class C17867w implements AbstractC17774h<Object, Object> {
        @Override // io.reactivex.p468c.AbstractC17774h
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }

        C17867w() {
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$r */
    /* loaded from: classes3.dex */
    static final class RunnableC17862r implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }

        RunnableC17862r() {
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$o */
    /* loaded from: classes3.dex */
    static final class C17859o implements AbstractC17767a {
        @Override // io.reactivex.p468c.AbstractC17767a
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }

        C17859o() {
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$p */
    /* loaded from: classes3.dex */
    static final class C17860p implements AbstractC17773g<Object> {
        @Override // io.reactivex.p468c.AbstractC17773g
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }

        C17860p() {
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$t */
    /* loaded from: classes3.dex */
    static final class C17864t implements AbstractC17773g<Throwable> {
        C17864t() {
        }

        /* renamed from: a */
        public void accept(Throwable th) {
            C17793a.m17090a(th);
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$af */
    /* loaded from: classes3.dex */
    static final class C17840af implements AbstractC17773g<Throwable> {
        C17840af() {
        }

        /* renamed from: a */
        public void accept(Throwable th) {
            C17793a.m17090a(new OnErrorNotImplementedException(th));
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$q */
    /* loaded from: classes3.dex */
    static final class C17861q implements AbstractC17783q {
        @Override // io.reactivex.p468c.AbstractC17783q
        /* renamed from: a */
        public void mo16942a(long j) {
        }

        C17861q() {
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$ak */
    /* loaded from: classes3.dex */
    static final class C17845ak implements AbstractC17784r<Object> {
        @Override // io.reactivex.p468c.AbstractC17784r
        public boolean test(Object obj) {
            return true;
        }

        C17845ak() {
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$u */
    /* loaded from: classes3.dex */
    static final class C17865u implements AbstractC17784r<Object> {
        @Override // io.reactivex.p468c.AbstractC17784r
        public boolean test(Object obj) {
            return false;
        }

        C17865u() {
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$ae */
    /* loaded from: classes3.dex */
    static final class CallableC17839ae implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }

        CallableC17839ae() {
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$aa */
    /* loaded from: classes3.dex */
    static final class C17835aa implements Comparator<Object> {
        C17835aa() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* renamed from: io.reactivex.internal.functions.Functions$z */
    /* loaded from: classes3.dex */
    static final class C17870z implements AbstractC17773g<AbstractC20361d> {
        C17870z() {
        }

        /* renamed from: a */
        public void accept(AbstractC20361d dVar) throws Exception {
            dVar.request(Long.MAX_VALUE);
        }
    }

    /* renamed from: b */
    public static <T> AbstractC17773g<T> m16970b(int i) {
        return new C17856l(i);
    }

    /* renamed from: io.reactivex.internal.functions.Functions$l */
    /* loaded from: classes3.dex */
    public static class C17856l implements AbstractC17773g<AbstractC20361d> {

        /* renamed from: a */
        final int f56500a;

        C17856l(int i) {
            this.f56500a = i;
        }

        /* renamed from: a */
        public void accept(AbstractC20361d dVar) throws Exception {
            dVar.request(this.f56500a);
        }
    }
}
