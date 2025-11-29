package kotlin.collections;

import android.support.p014f.C0460a;
import com.alipay.sdk.util.C2794j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.one.cucumber.constants.C8899c;
import com.tomatolive.library.websocket.nvwebsocket.ConnectSocketParams;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b'\u0018\u0000 )*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0001)B\u0007\b\u0004¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0013\u001a\u00020\u00142\u0010\u0010\u0015\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0016H\u0000¢\u0006\u0002\b\u0017J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001d\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\u0018\u0010 \u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\rH\u0016J#\u0010#\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020\u0014H\u0016J\b\u0010&\u001a\u00020'H\u0016J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u001fH\u0002J\u001c\u0010&\u001a\u00020'2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016H\bR\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\bX\u0088\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006*"}, m10020e = {"Lkotlin/collections/AbstractMap;", "K", C0460a.f1906el, "", "()V", "_keys", "", "_values", "", "keys", "getKeys", "()Ljava/util/Set;", "size", "", "getSize", "()I", "values", "getValues", "()Ljava/util/Collection;", "containsEntry", "", ConnectSocketParams.MESSAGE_ENTER_TYPE, "", "containsEntry$kotlin_stdlib", "containsKey", TransferTable.f7663g, "(Ljava/lang/Object;)Z", "containsValue", "value", "equals", "other", "", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "hashCode", "implFindEntry", "(Ljava/lang/Object;)Ljava/util/Map$Entry;", "isEmpty", "toString", "", "o", "Companion", "kotlin-stdlib"})
/* renamed from: kotlin.collections.e */
/* loaded from: classes.dex */
public abstract class AbstractC19260e<K, V> implements Map<K, V>, AbstractC19550a {

    /* renamed from: a */
    public static final C19261a f59857a = new C19261a(null);

    /* renamed from: b */
    private volatile Set<? extends K> f59858b;

    /* renamed from: c */
    private volatile Collection<? extends V> f59859c;

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: d */
    public abstract Set m13557d();

    @Override // java.util.Map
    public V put(K k, V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    protected AbstractC19260e() {
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return m13557d();
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        return m13561b();
    }

    @Override // java.util.Map
    public final int size() {
        return m13565a();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return m13558c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return m13560b((AbstractC19260e<K, V>) obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set<Map.Entry<K, V>> entrySet = entrySet();
        if ((entrySet instanceof Collection) && entrySet.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = entrySet.iterator();
        while (it2.hasNext()) {
            if (C19563ae.m10758a(((Map.Entry) it2.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m13563a(@AbstractC21187e Map.Entry<?, ?> entry) {
        if (!(entry instanceof Map.Entry)) {
            return false;
        }
        Object key = entry.getKey();
        Object value = entry.getValue();
        AbstractC19260e<K, V> eVar = this;
        V v = eVar.get(key);
        if (!C19563ae.m10758a(value, v)) {
            return false;
        }
        return v != null || eVar.containsKey(key);
    }

    @Override // java.util.Map
    public boolean equals(@AbstractC21187e Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        Set<Map.Entry<K, V>> entrySet = map.entrySet();
        if ((entrySet instanceof Collection) && entrySet.isEmpty()) {
            return true;
        }
        Iterator<T> it2 = entrySet.iterator();
        while (it2.hasNext()) {
            if (!m13563a((Map.Entry) it2.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @AbstractC21187e
    public V get(Object obj) {
        Map.Entry<K, V> b = m13560b((AbstractC19260e<K, V>) obj);
        if (b != null) {
            return b.getValue();
        }
        return null;
    }

    @Override // java.util.Map
    public int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* renamed from: a */
    public int m13565a() {
        return entrySet().size();
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\tJ\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096\u0002R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\f"}, m10020e = {"kotlin/collections/AbstractMap$keys$1", "Lkotlin/collections/AbstractSet;", "size", "", "getSize", "()I", "contains", "", "element", "(Ljava/lang/Object;)Z", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.e$b */
    /* loaded from: classes.dex */
    public static final class C19262b extends AbstractC19270j<K> {
        C19262b() {
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC19260e.this.containsKey(obj);
        }

        @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0013\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0002\u001a\u00020\u0003H\u0096\u0002J\u000e\u0010\u0004\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m10020e = {"kotlin/collections/AbstractMap$keys$1$iterator$1", "", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
        /* renamed from: kotlin.collections.e$b$a */
        /* loaded from: classes.dex */
        public static final class C19263a implements Iterator<K>, AbstractC19550a {

            /* renamed from: a */
            final /* synthetic */ Iterator f59861a;

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            C19263a(Iterator it2) {
                this.f59861a = it2;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f59861a.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                return (K) ((Map.Entry) this.f59861a.next()).getKey();
            }
        }

        @Override // kotlin.collections.AbstractC19270j, kotlin.collections.AbstractC19202a, java.util.Collection, java.lang.Iterable
        @AbstractC21186d
        public Iterator<K> iterator() {
            return new C19263a(AbstractC19260e.this.entrySet().iterator());
        }

        @Override // kotlin.collections.AbstractC19202a
        /* renamed from: a */
        public int mo9908a() {
            return AbstractC19260e.this.size();
        }
    }

    @AbstractC21186d
    /* renamed from: b */
    public Set<K> m13561b() {
        if (this.f59858b == null) {
            this.f59858b = new C19262b();
        }
        Set set = (Set<? extends K>) this.f59858b;
        if (set == null) {
            C19563ae.m10770a();
        }
        return set;
    }

    @AbstractC21186d
    public String toString() {
        return C19309u.m13967a(entrySet(), ", ", "{", C2794j.f5766d, 0, null, new AbstractMap$toString$1(this), 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final String m13559b(Map.Entry<? extends K, ? extends V> entry) {
        return m13564a(entry.getKey()) + "=" + m13564a(entry.getValue());
    }

    /* renamed from: a */
    private final String m13564a(Object obj) {
        return obj == this ? "(this Map)" : String.valueOf(obj);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\tJ\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096\u0002R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\f"}, m10020e = {"kotlin/collections/AbstractMap$values$1", "Lkotlin/collections/AbstractCollection;", "size", "", "getSize", "()I", "contains", "", "element", "(Ljava/lang/Object;)Z", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.e$c */
    /* loaded from: classes.dex */
    public static final class C19264c extends AbstractC19202a<V> {
        C19264c() {
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC19260e.this.containsValue(obj);
        }

        @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0013\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0002\u001a\u00020\u0003H\u0096\u0002J\u000e\u0010\u0004\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m10020e = {"kotlin/collections/AbstractMap$values$1$iterator$1", "", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
        /* renamed from: kotlin.collections.e$c$a */
        /* loaded from: classes.dex */
        public static final class C19265a implements Iterator<V>, AbstractC19550a {

            /* renamed from: a */
            final /* synthetic */ Iterator f59863a;

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            C19265a(Iterator it2) {
                this.f59863a = it2;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f59863a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                return (V) ((Map.Entry) this.f59863a.next()).getValue();
            }
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection, java.lang.Iterable
        @AbstractC21186d
        public Iterator<V> iterator() {
            return new C19265a(AbstractC19260e.this.entrySet().iterator());
        }

        @Override // kotlin.collections.AbstractC19202a
        /* renamed from: a */
        public int mo9908a() {
            return AbstractC19260e.this.size();
        }
    }

    @AbstractC21186d
    /* renamed from: c */
    public Collection<V> m13558c() {
        if (this.f59859c == null) {
            this.f59859c = new C19264c();
        }
        Collection collection = (Collection<? extends V>) this.f59859c;
        if (collection == null) {
            C19563ae.m10770a();
        }
        return collection;
    }

    /* renamed from: b */
    private final Map.Entry<K, V> m13560b(K k) {
        Object obj;
        Iterator<T> it2 = entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (C19563ae.m10758a(((Map.Entry) obj).getKey(), k)) {
                break;
            }
        }
        return (Map.Entry) obj;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J'\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\b\bJ\u001d\u0010\t\u001a\u00020\n2\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0000¢\u0006\u0002\b\u000bJ\u001d\u0010\f\u001a\u00020\r2\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0000¢\u0006\u0002\b\u000e¨\u0006\u000f"}, m10020e = {"Lkotlin/collections/AbstractMap$Companion;", "", "()V", "entryEquals", "", C8899c.C8901b.f28960e, "", "other", "entryEquals$kotlin_stdlib", "entryHashCode", "", "entryHashCode$kotlin_stdlib", "entryToString", "", "entryToString$kotlin_stdlib", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.e$a */
    /* loaded from: classes.dex */
    public static final class C19261a {
        private C19261a() {
        }

        public /* synthetic */ C19261a(C19599u uVar) {
            this();
        }

        /* renamed from: a */
        public final int m13556a(@AbstractC21186d Map.Entry<?, ?> e) {
            C19563ae.m10736f(e, "e");
            Object key = e.getKey();
            int i = 0;
            int hashCode = key != null ? key.hashCode() : 0;
            Object value = e.getValue();
            if (value != null) {
                i = value.hashCode();
            }
            return hashCode ^ i;
        }

        @AbstractC21186d
        /* renamed from: b */
        public final String m13554b(@AbstractC21186d Map.Entry<?, ?> e) {
            C19563ae.m10736f(e, "e");
            StringBuilder sb = new StringBuilder();
            sb.append(e.getKey());
            sb.append('=');
            sb.append(e.getValue());
            return sb.toString();
        }

        /* renamed from: a */
        public final boolean m13555a(@AbstractC21186d Map.Entry<?, ?> e, @AbstractC21187e Object obj) {
            C19563ae.m10736f(e, "e");
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return C19563ae.m10758a(e.getKey(), entry.getKey()) && C19563ae.m10758a(e.getValue(), entry.getValue());
        }
    }
}
