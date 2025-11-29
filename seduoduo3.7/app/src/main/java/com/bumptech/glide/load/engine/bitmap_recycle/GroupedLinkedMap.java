package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.Poolable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class GroupedLinkedMap<K extends Poolable, V> {

    /* renamed from: a */
    public final LinkedEntry<K, V> f11690a = new LinkedEntry<>();

    /* renamed from: b */
    public final Map<K, LinkedEntry<K, V>> f11691b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LinkedEntry<K, V> {

        /* renamed from: a */
        public final K f11692a;

        /* renamed from: b */
        public List<V> f11693b;

        /* renamed from: c */
        public LinkedEntry<K, V> f11694c;

        /* renamed from: d */
        public LinkedEntry<K, V> f11695d;

        public LinkedEntry() {
            this(null);
        }

        @Nullable
        /* renamed from: a */
        public V m32803a() {
            int b = m32801b();
            if (b > 0) {
                return this.f11693b.remove(b - 1);
            }
            return null;
        }

        /* renamed from: b */
        public int m32801b() {
            List<V> list = this.f11693b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public LinkedEntry(K k) {
            this.f11695d = this;
            this.f11694c = this;
            this.f11692a = k;
        }

        /* renamed from: a */
        public void m32802a(V v) {
            if (this.f11693b == null) {
                this.f11693b = new ArrayList();
            }
            this.f11693b.add(v);
        }
    }

    /* renamed from: c */
    public static <K, V> void m32805c(LinkedEntry<K, V> linkedEntry) {
        LinkedEntry<K, V> linkedEntry2 = linkedEntry.f11695d;
        linkedEntry2.f11694c = linkedEntry.f11694c;
        linkedEntry.f11694c.f11695d = linkedEntry2;
    }

    /* renamed from: d */
    public static <K, V> void m32804d(LinkedEntry<K, V> linkedEntry) {
        linkedEntry.f11694c.f11695d = linkedEntry;
        linkedEntry.f11695d.f11694c = linkedEntry;
    }

    /* renamed from: a */
    public void m32807a(K k, V v) {
        LinkedEntry<K, V> linkedEntry = this.f11691b.get(k);
        if (linkedEntry == null) {
            linkedEntry = new LinkedEntry<>(k);
            m32806b(linkedEntry);
            this.f11691b.put(k, linkedEntry);
        } else {
            k.mo32749a();
        }
        linkedEntry.m32802a(v);
    }

    /* renamed from: b */
    public final void m32806b(LinkedEntry<K, V> linkedEntry) {
        m32805c(linkedEntry);
        LinkedEntry<K, V> linkedEntry2 = this.f11690a;
        linkedEntry.f11695d = linkedEntry2.f11695d;
        linkedEntry.f11694c = linkedEntry2;
        m32804d(linkedEntry);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (LinkedEntry linkedEntry = this.f11690a.f11694c; !linkedEntry.equals(this.f11690a); linkedEntry = linkedEntry.f11694c) {
            z = true;
            sb.append('{');
            sb.append(linkedEntry.f11692a);
            sb.append(':');
            sb.append(linkedEntry.m32801b());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    @Nullable
    /* renamed from: a */
    public V m32808a(K k) {
        LinkedEntry<K, V> linkedEntry = this.f11691b.get(k);
        if (linkedEntry == null) {
            linkedEntry = new LinkedEntry<>(k);
            this.f11691b.put(k, linkedEntry);
        } else {
            k.mo32749a();
        }
        m32809a(linkedEntry);
        return linkedEntry.m32803a();
    }

    @Nullable
    /* renamed from: a */
    public V m32810a() {
        for (LinkedEntry linkedEntry = this.f11690a.f11695d; !linkedEntry.equals(this.f11690a); linkedEntry = linkedEntry.f11695d) {
            V v = (V) linkedEntry.m32803a();
            if (v != null) {
                return v;
            }
            m32805c(linkedEntry);
            this.f11691b.remove(linkedEntry.f11692a);
            ((Poolable) linkedEntry.f11692a).mo32749a();
        }
        return null;
    }

    /* renamed from: a */
    public final void m32809a(LinkedEntry<K, V> linkedEntry) {
        m32805c(linkedEntry);
        LinkedEntry<K, V> linkedEntry2 = this.f11690a;
        linkedEntry.f11695d = linkedEntry2;
        linkedEntry.f11694c = linkedEntry2.f11694c;
        m32804d(linkedEntry);
    }
}
