package androidx.arch.core.internal;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: a */
    public Entry<K, V> f1458a;

    /* renamed from: b */
    public Entry<K, V> f1459b;

    /* renamed from: c */
    public WeakHashMap<SupportRemove<K, V>, Boolean> f1460c = new WeakHashMap<>();

    /* renamed from: d */
    public int f1461d = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AscendingIterator<K, V> extends ListIterator<K, V> {
        public AscendingIterator(Entry<K, V> entry, Entry<K, V> entry2) {
            super(entry, entry2);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* renamed from: b */
        public Entry<K, V> mo41551b(Entry<K, V> entry) {
            return entry.f1465d;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* renamed from: c */
        public Entry<K, V> mo41550c(Entry<K, V> entry) {
            return entry.f1464c;
        }
    }

    /* loaded from: classes.dex */
    private static class DescendingIterator<K, V> extends ListIterator<K, V> {
        public DescendingIterator(Entry<K, V> entry, Entry<K, V> entry2) {
            super(entry, entry2);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* renamed from: b */
        public Entry<K, V> mo41551b(Entry<K, V> entry) {
            return entry.f1464c;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* renamed from: c */
        public Entry<K, V> mo41550c(Entry<K, V> entry) {
            return entry.f1465d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Entry<K, V> implements Map.Entry<K, V> {
        @NonNull

        /* renamed from: a */
        public final K f1462a;
        @NonNull

        /* renamed from: b */
        public final V f1463b;

        /* renamed from: c */
        public Entry<K, V> f1464c;

        /* renamed from: d */
        public Entry<K, V> f1465d;

        public Entry(@NonNull K k, @NonNull V v) {
            this.f1462a = k;
            this.f1463b = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.f1462a.equals(entry.f1462a) && this.f1463b.equals(entry.f1463b);
        }

        @Override // java.util.Map.Entry
        @NonNull
        public K getKey() {
            return this.f1462a;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public V getValue() {
            return this.f1463b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f1462a.hashCode() ^ this.f1463b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f1462a + "=" + this.f1463b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class IteratorWithAdditions implements Iterator<Map.Entry<K, V>>, SupportRemove<K, V> {

        /* renamed from: a */
        public Entry<K, V> f1466a;

        /* renamed from: b */
        public boolean f1467b = true;

        public IteratorWithAdditions() {
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        /* renamed from: a */
        public void mo41549a(@NonNull Entry<K, V> entry) {
            Entry<K, V> entry2 = this.f1466a;
            if (entry == entry2) {
                this.f1466a = entry2.f1465d;
                this.f1467b = this.f1466a == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f1467b) {
                return SafeIterableMap.this.f1458a != null;
            }
            Entry<K, V> entry = this.f1466a;
            return (entry == null || entry.f1464c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (this.f1467b) {
                this.f1467b = false;
                this.f1466a = SafeIterableMap.this.f1458a;
            } else {
                Entry<K, V> entry = this.f1466a;
                this.f1466a = entry != null ? entry.f1464c : null;
            }
            return this.f1466a;
        }
    }

    /* loaded from: classes.dex */
    private static abstract class ListIterator<K, V> implements Iterator<Map.Entry<K, V>>, SupportRemove<K, V> {

        /* renamed from: a */
        public Entry<K, V> f1468a;

        /* renamed from: b */
        public Entry<K, V> f1469b;

        public ListIterator(Entry<K, V> entry, Entry<K, V> entry2) {
            this.f1468a = entry2;
            this.f1469b = entry;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        /* renamed from: a */
        public void mo41549a(@NonNull Entry<K, V> entry) {
            if (this.f1468a == entry && entry == this.f1469b) {
                this.f1469b = null;
                this.f1468a = null;
            }
            Entry<K, V> entry2 = this.f1468a;
            if (entry2 == entry) {
                this.f1468a = mo41551b(entry2);
            }
            if (this.f1469b == entry) {
                this.f1469b = m41552a();
            }
        }

        /* renamed from: b */
        public abstract Entry<K, V> mo41551b(Entry<K, V> entry);

        /* renamed from: c */
        public abstract Entry<K, V> mo41550c(Entry<K, V> entry);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1469b != null;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            Entry<K, V> entry = this.f1469b;
            this.f1469b = m41552a();
            return entry;
        }

        /* renamed from: a */
        public final Entry<K, V> m41552a() {
            Entry<K, V> entry = this.f1469b;
            Entry<K, V> entry2 = this.f1468a;
            if (entry == entry2 || entry2 == null) {
                return null;
            }
            return mo41550c(entry);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface SupportRemove<K, V> {
        /* renamed from: a */
        void mo41549a(@NonNull Entry<K, V> entry);
    }

    /* renamed from: a */
    public Entry<K, V> m41557a(@NonNull K k, @NonNull V v) {
        Entry<K, V> entry = new Entry<>(k, v);
        this.f1461d++;
        Entry<K, V> entry2 = this.f1459b;
        if (entry2 == null) {
            this.f1458a = entry;
            this.f1459b = this.f1458a;
            return entry;
        }
        entry2.f1464c = entry;
        entry.f1465d = entry2;
        this.f1459b = entry;
        return entry;
    }

    /* renamed from: b */
    public Entry<K, V> mo41556b(K k) {
        Entry<K, V> entry = this.f1458a;
        while (entry != null && !entry.f1462a.equals(k)) {
            entry = entry.f1464c;
        }
        return entry;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        DescendingIterator descendingIterator = new DescendingIterator(this.f1459b, this.f1458a);
        this.f1460c.put(descendingIterator, false);
        return descendingIterator;
    }

    /* renamed from: e */
    public SafeIterableMap<K, V>.IteratorWithAdditions m41554e() {
        SafeIterableMap<K, V>.IteratorWithAdditions iteratorWithAdditions = new IteratorWithAdditions();
        this.f1460c.put(iteratorWithAdditions, false);
        return iteratorWithAdditions;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SafeIterableMap)) {
            return false;
        }
        SafeIterableMap safeIterableMap = (SafeIterableMap) obj;
        if (size() != safeIterableMap.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = safeIterableMap.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return !it.hasNext() && !it2.hasNext();
    }

    /* renamed from: h */
    public Map.Entry<K, V> m41553h() {
        return this.f1459b;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().hashCode();
        }
        return i;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        AscendingIterator ascendingIterator = new AscendingIterator(this.f1458a, this.f1459b);
        this.f1460c.put(ascendingIterator, false);
        return ascendingIterator;
    }

    public V remove(@NonNull K k) {
        Entry<K, V> b = mo41556b(k);
        if (b == null) {
            return null;
        }
        this.f1461d--;
        if (!this.f1460c.isEmpty()) {
            for (SupportRemove<K, V> supportRemove : this.f1460c.keySet()) {
                supportRemove.mo41549a(b);
            }
        }
        Entry<K, V> entry = b.f1465d;
        if (entry != null) {
            entry.f1464c = b.f1464c;
        } else {
            this.f1458a = b.f1464c;
        }
        Entry<K, V> entry2 = b.f1464c;
        if (entry2 != null) {
            entry2.f1465d = b.f1465d;
        } else {
            this.f1459b = b.f1465d;
        }
        b.f1464c = null;
        b.f1465d = null;
        return b.f1463b;
    }

    public int size() {
        return this.f1461d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: b */
    public V mo41555b(@NonNull K k, @NonNull V v) {
        Entry<K, V> b = mo41556b(k);
        if (b != null) {
            return b.f1463b;
        }
        m41557a(k, v);
        return null;
    }

    /* renamed from: a */
    public Map.Entry<K, V> m41558a() {
        return this.f1458a;
    }
}
