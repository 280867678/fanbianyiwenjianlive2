package b.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: ArrayMap.java */
/* loaded from: classes.dex */
public class a<K, V> extends i<K, V> implements Map<K, V> {
    @Nullable
    h<K, V> A0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ArrayMap.java */
    /* renamed from: b.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0078a extends h<K, V> {
        C0078a() {
        }

        @Override // b.b.h
        protected Object a(int i, int i2) {
            return a.this.p0[(i << 1) + i2];
        }

        @Override // b.b.h
        protected int b(Object obj) {
            return a.this.b(obj);
        }

        @Override // b.b.h
        protected int c() {
            return a.this.q0;
        }

        @Override // b.b.h
        protected int a(Object obj) {
            return a.this.a(obj);
        }

        @Override // b.b.h
        protected Map<K, V> b() {
            return a.this;
        }

        @Override // b.b.h
        protected void a(K k, V v) {
            a.this.put(k, v);
        }

        @Override // b.b.h
        protected V a(int i, V v) {
            return a.this.a(i, (int) v);
        }

        @Override // b.b.h
        protected void a(int i) {
            a.this.c(i);
        }

        @Override // b.b.h
        protected void a() {
            a.this.clear();
        }
    }

    public a() {
    }

    private h<K, V> b() {
        if (this.A0 == null) {
            this.A0 = new C0078a();
        }
        return this.A0;
    }

    public boolean a(@NonNull Collection<?> collection) {
        return h.a((Map) this, collection);
    }

    public boolean c(@NonNull Collection<?> collection) {
        return h.c(this, collection);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return b().d();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return b().e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        a(this.q0 + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return b().f();
    }

    public a(int i) {
        super(i);
    }

    public a(i iVar) {
        super(iVar);
    }

    public boolean b(@NonNull Collection<?> collection) {
        return h.b(this, collection);
    }
}
