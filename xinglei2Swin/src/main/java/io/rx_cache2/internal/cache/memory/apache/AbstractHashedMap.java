package io.rx_cache2.internal.cache.memory.apache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import java.util.Set;

public class AbstractHashedMap<K, V> extends AbstractMap<K, V> implements IterableMap<K, V> {
    protected static final int DEFAULT_CAPACITY = 16;
    protected static final float DEFAULT_LOAD_FACTOR = 0.75f;
    protected static final int DEFAULT_THRESHOLD = 12;
    protected static final String GETKEY_INVALID = "getKey() can only be called after next() and before remove()";
    protected static final String GETVALUE_INVALID = "getValue() can only be called after next() and before remove()";
    protected static final int MAXIMUM_CAPACITY = 1073741824;
    protected static final String NO_NEXT_ENTRY = "No next() entry in the iteration";
    protected static final String NO_PREVIOUS_ENTRY = "No previous() entry in the iteration";
    protected static final Object NULL = new Object();
    protected static final String REMOVE_INVALID = "remove() can only be called once after next()";
    protected static final String SETVALUE_INVALID = "setValue() can only be called after next() and before remove()";
    transient HashEntry<K, V>[] data;
    transient EntrySet<K, V> entrySet;
    transient KeySet<K> keySet;
    transient float loadFactor;
    transient int modCount;
    transient int size;
    transient int threshold;
    transient Values<V> values;

    protected static class EntrySet<K, V> extends AbstractSet<Entry<K, V>> {
        private final AbstractHashedMap<K, V> parent;

        protected EntrySet(AbstractHashedMap<K, V> abstractHashedMap) {
            this.parent = abstractHashedMap;
        }

        public int size() {
            return this.parent.size();
        }

        public void clear() {
            this.parent.clear();
        }

        public boolean contains(Object obj) {
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            Entry entry2 = this.parent.getEntry(entry.getKey());
            if (entry2 == null || entry2.equals(entry) == null) {
                return false;
            }
            return true;
        }

        public boolean remove(Object obj) {
            if (!(obj instanceof Entry) || !contains(obj)) {
                return false;
            }
            this.parent.remove(((Entry) obj).getKey());
            return true;
        }

        public Iterator<Entry<K, V>> iterator() {
            return this.parent.createEntrySetIterator();
        }
    }

    protected static abstract class HashIterator<K, V> {
        private int expectedModCount;
        private int hashIndex;
        private HashEntry<K, V> last;
        private HashEntry<K, V> next;
        private final AbstractHashedMap<K, V> parent;

        protected HashIterator(AbstractHashedMap<K, V> abstractHashedMap) {
            this.parent = abstractHashedMap;
            HashEntry[] hashEntryArr = abstractHashedMap.data;
            int length = hashEntryArr.length;
            HashEntry hashEntry = null;
            while (length > 0 && hashEntry == null) {
                length--;
                hashEntry = hashEntryArr[length];
            }
            this.next = hashEntry;
            this.hashIndex = length;
            this.expectedModCount = abstractHashedMap.modCount;
        }

        public boolean hasNext() {
            return this.next != null;
        }

        protected HashEntry<K, V> nextEntry() {
            AbstractHashedMap abstractHashedMap = this.parent;
            if (abstractHashedMap.modCount == this.expectedModCount) {
                HashEntry<K, V> hashEntry = this.next;
                if (hashEntry != null) {
                    HashEntry[] hashEntryArr = abstractHashedMap.data;
                    int i = this.hashIndex;
                    HashEntry hashEntry2 = hashEntry.next;
                    while (hashEntry2 == null && i > 0) {
                        i--;
                        hashEntry2 = hashEntryArr[i];
                    }
                    this.next = hashEntry2;
                    this.hashIndex = i;
                    this.last = hashEntry;
                    return hashEntry;
                }
                throw new NoSuchElementException(AbstractHashedMap.NO_NEXT_ENTRY);
            }
            throw new ConcurrentModificationException();
        }

        protected HashEntry<K, V> currentEntry() {
            return this.last;
        }

        public void remove() {
            HashEntry hashEntry = this.last;
            if (hashEntry != null) {
                AbstractHashedMap abstractHashedMap = this.parent;
                if (abstractHashedMap.modCount == this.expectedModCount) {
                    abstractHashedMap.remove(hashEntry.getKey());
                    this.last = null;
                    this.expectedModCount = this.parent.modCount;
                    return;
                }
                throw new ConcurrentModificationException();
            }
            throw new IllegalStateException(AbstractHashedMap.REMOVE_INVALID);
        }

        public String toString() {
            if (this.last == null) {
                return "Iterator[]";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Iterator[");
            stringBuilder.append(this.last.getKey());
            stringBuilder.append("=");
            stringBuilder.append(this.last.getValue());
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
    }

    protected static class EntrySetIterator<K, V> extends HashIterator<K, V> implements Iterator<Entry<K, V>> {
        protected EntrySetIterator(AbstractHashedMap<K, V> abstractHashedMap) {
            super(abstractHashedMap);
        }

        public Entry<K, V> next() {
            return super.nextEntry();
        }
    }

    protected static class HashEntry<K, V> implements Entry<K, V>, KeyValue<K, V> {
        protected int hashCode;
        protected Object key;
        protected HashEntry<K, V> next;
        protected Object value;

        protected HashEntry(HashEntry<K, V> hashEntry, int i, Object obj, V v) {
            this.next = hashEntry;
            this.hashCode = i;
            this.key = obj;
            this.value = v;
        }

        public K getKey() {
            K k = this.key;
            return k == AbstractHashedMap.NULL ? null : k;
        }

        public V getValue() {
            return this.value;
        }

        public V setValue(V v) {
            V v2 = this.value;
            this.value = v;
            return v2;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean equals(java.lang.Object r5) {
            /*
            r4 = this;
            r0 = 1;
            if (r5 != r4) goto L_0x0004;
        L_0x0003:
            return r0;
        L_0x0004:
            r1 = r5 instanceof java.util.Map.Entry;
            r2 = 0;
            if (r1 != 0) goto L_0x000a;
        L_0x0009:
            return r2;
        L_0x000a:
            r5 = (java.util.Map.Entry) r5;
            r1 = r4.getKey();
            if (r1 != 0) goto L_0x0019;
        L_0x0012:
            r1 = r5.getKey();
            if (r1 != 0) goto L_0x0043;
        L_0x0018:
            goto L_0x0027;
        L_0x0019:
            r1 = r4.getKey();
            r3 = r5.getKey();
            r1 = r1.equals(r3);
            if (r1 == 0) goto L_0x0043;
        L_0x0027:
            r1 = r4.getValue();
            if (r1 != 0) goto L_0x0034;
        L_0x002d:
            r5 = r5.getValue();
            if (r5 != 0) goto L_0x0043;
        L_0x0033:
            goto L_0x0044;
        L_0x0034:
            r1 = r4.getValue();
            r5 = r5.getValue();
            r5 = r1.equals(r5);
            if (r5 == 0) goto L_0x0043;
        L_0x0042:
            goto L_0x0044;
        L_0x0043:
            r0 = 0;
        L_0x0044:
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap.HashEntry.equals(java.lang.Object):boolean");
        }

        public int hashCode() {
            int i = 0;
            int hashCode = getKey() == null ? 0 : getKey().hashCode();
            if (getValue() != null) {
                i = getValue().hashCode();
            }
            return hashCode ^ i;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getKey());
            stringBuilder.append('=');
            stringBuilder.append(getValue());
            return stringBuilder.toString();
        }
    }

    protected static class HashMapIterator<K, V> extends HashIterator<K, V> implements MapIterator<K, V> {
        protected HashMapIterator(AbstractHashedMap<K, V> abstractHashedMap) {
            super(abstractHashedMap);
        }

        public K next() {
            return super.nextEntry().getKey();
        }

        public K getKey() {
            HashEntry currentEntry = currentEntry();
            if (currentEntry != null) {
                return currentEntry.getKey();
            }
            throw new IllegalStateException(AbstractHashedMap.GETKEY_INVALID);
        }

        public V getValue() {
            HashEntry currentEntry = currentEntry();
            if (currentEntry != null) {
                return currentEntry.getValue();
            }
            throw new IllegalStateException(AbstractHashedMap.GETVALUE_INVALID);
        }

        public V setValue(V v) {
            HashEntry currentEntry = currentEntry();
            if (currentEntry != null) {
                return currentEntry.setValue(v);
            }
            throw new IllegalStateException(AbstractHashedMap.SETVALUE_INVALID);
        }
    }

    protected static class KeySet<K> extends AbstractSet<K> {
        private final AbstractHashedMap<K, ?> parent;

        protected KeySet(AbstractHashedMap<K, ?> abstractHashedMap) {
            this.parent = abstractHashedMap;
        }

        public int size() {
            return this.parent.size();
        }

        public void clear() {
            this.parent.clear();
        }

        public boolean contains(Object obj) {
            return this.parent.containsKey(obj);
        }

        public boolean remove(Object obj) {
            boolean containsKey = this.parent.containsKey(obj);
            this.parent.remove(obj);
            return containsKey;
        }

        public Iterator<K> iterator() {
            return this.parent.createKeySetIterator();
        }
    }

    protected static class KeySetIterator<K> extends HashIterator<K, Object> implements Iterator<K> {
        protected KeySetIterator(AbstractHashedMap<K, ?> abstractHashedMap) {
            super(abstractHashedMap);
        }

        public K next() {
            return super.nextEntry().getKey();
        }
    }

    protected static class Values<V> extends AbstractCollection<V> {
        private final AbstractHashedMap<?, V> parent;

        protected Values(AbstractHashedMap<?, V> abstractHashedMap) {
            this.parent = abstractHashedMap;
        }

        public int size() {
            return this.parent.size();
        }

        public void clear() {
            this.parent.clear();
        }

        public boolean contains(Object obj) {
            return this.parent.containsValue(obj);
        }

        public Iterator<V> iterator() {
            return this.parent.createValuesIterator();
        }
    }

    protected static class ValuesIterator<V> extends HashIterator<Object, V> implements Iterator<V> {
        protected ValuesIterator(AbstractHashedMap<?, V> abstractHashedMap) {
            super(abstractHashedMap);
        }

        public V next() {
            return super.nextEntry().getValue();
        }
    }

    protected int calculateNewCapacity(int i) {
        if (i > 1073741824) {
            return 1073741824;
        }
        int i2 = 1;
        while (i2 < i) {
            i2 <<= 1;
        }
        return i2 > 1073741824 ? 1073741824 : i2;
    }

    protected int calculateThreshold(int i, float f) {
        return (int) (((float) i) * f);
    }

    protected int hashIndex(int i, int i2) {
        return i & (i2 - 1);
    }

    protected void init() {
    }

    protected AbstractHashedMap() {
    }

    protected AbstractHashedMap(int i, float f, int i2) {
        this.loadFactor = f;
        this.data = new HashEntry[i];
        this.threshold = i2;
        init();
    }

    protected AbstractHashedMap(int i) {
        this(i, 0.75f);
    }

    protected AbstractHashedMap(int i, float f) {
        if (i < 0) {
            throw new IllegalArgumentException("Initial capacity must be a non negative number");
        } else if (f <= 0.0f || Float.isNaN(f)) {
            throw new IllegalArgumentException("Load factor must be greater than 0");
        } else {
            this.loadFactor = f;
            i = calculateNewCapacity(i);
            this.threshold = calculateThreshold(i, f);
            this.data = new HashEntry[i];
            init();
        }
    }

    protected AbstractHashedMap(Map<? extends K, ? extends V> map) {
        this(Math.max(map.size() * 2, 16), 0.75f);
        _putAll(map);
    }

    public V get(Object obj) {
        obj = convertKey(obj);
        int hash = hash(obj);
        HashEntry[] hashEntryArr = this.data;
        HashEntry hashEntry = hashEntryArr[hashIndex(hash, hashEntryArr.length)];
        while (hashEntry != null) {
            if (hashEntry.hashCode == hash && isEqualKey(obj, hashEntry.key)) {
                return hashEntry.getValue();
            }
            hashEntry = hashEntry.next;
        }
        return null;
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean containsKey(Object obj) {
        obj = convertKey(obj);
        int hash = hash(obj);
        HashEntry[] hashEntryArr = this.data;
        HashEntry hashEntry = hashEntryArr[hashIndex(hash, hashEntryArr.length)];
        while (hashEntry != null) {
            if (hashEntry.hashCode == hash && isEqualKey(obj, hashEntry.key)) {
                return true;
            }
            hashEntry = hashEntry.next;
        }
        return null;
    }

    public boolean containsValue(Object obj) {
        if (obj == null) {
            for (HashEntry hashEntry : this.data) {
                for (HashEntry hashEntry2 = obj[r3]; hashEntry2 != null; hashEntry2 = hashEntry2.next) {
                    if (hashEntry2.getValue() == null) {
                        return true;
                    }
                }
            }
        } else {
            for (HashEntry hashEntry3 : this.data) {
                for (HashEntry hashEntry32 = r2[r4]; hashEntry32 != null; hashEntry32 = hashEntry32.next) {
                    if (isEqualValue(obj, hashEntry32.getValue())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public V put(K k, V v) {
        Object convertKey = convertKey(k);
        int hash = hash(convertKey);
        int hashIndex = hashIndex(hash, this.data.length);
        HashEntry hashEntry = this.data[hashIndex];
        while (hashEntry != null) {
            if (hashEntry.hashCode == hash && isEqualKey(convertKey, hashEntry.key)) {
                k = hashEntry.getValue();
                updateEntry(hashEntry, v);
                return k;
            }
            hashEntry = hashEntry.next;
        }
        addMapping(hashIndex, hash, k, v);
        return null;
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        _putAll(map);
    }

    private void _putAll(Map<? extends K, ? extends V> map) {
        int size = map.size();
        if (size != 0) {
            ensureCapacity(calculateNewCapacity((int) ((((float) (this.size + size)) / this.loadFactor) + 1.0f)));
            map = map.entrySet().iterator();
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                put(entry.getKey(), entry.getValue());
            }
        }
    }

    public V remove(Object obj) {
        obj = convertKey(obj);
        int hash = hash(obj);
        int hashIndex = hashIndex(hash, this.data.length);
        HashEntry hashEntry = this.data[hashIndex];
        HashEntry hashEntry2 = null;
        while (hashEntry != null) {
            if (hashEntry.hashCode == hash && isEqualKey(obj, hashEntry.key)) {
                obj = hashEntry.getValue();
                removeMapping(hashEntry, hashIndex, hashEntry2);
                return obj;
            }
            hashEntry2 = hashEntry;
            hashEntry = hashEntry.next;
        }
        return null;
    }

    public void clear() {
        this.modCount++;
        HashEntry[] hashEntryArr = this.data;
        for (int length = hashEntryArr.length - 1; length >= 0; length--) {
            hashEntryArr[length] = null;
        }
        this.size = 0;
    }

    protected Object convertKey(Object obj) {
        return obj == null ? NULL : obj;
    }

    protected int hash(Object obj) {
        obj = obj.hashCode();
        obj += (obj << 9) ^ -1;
        obj ^= obj >>> 14;
        obj += obj << 4;
        return obj ^ (obj >>> 10);
    }

    protected boolean isEqualKey(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj.equals(obj2) == null) {
                return null;
            }
        }
        return true;
    }

    protected boolean isEqualValue(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj.equals(obj2) == null) {
                return null;
            }
        }
        return true;
    }

    protected HashEntry<K, V> getEntry(Object obj) {
        obj = convertKey(obj);
        int hash = hash(obj);
        HashEntry[] hashEntryArr = this.data;
        HashEntry<K, V> hashEntry = hashEntryArr[hashIndex(hash, hashEntryArr.length)];
        while (hashEntry != null) {
            if (hashEntry.hashCode == hash && isEqualKey(obj, hashEntry.key)) {
                return hashEntry;
            }
            hashEntry = hashEntry.next;
        }
        return null;
    }

    protected void updateEntry(HashEntry<K, V> hashEntry, V v) {
        hashEntry.setValue(v);
    }

    protected void reuseEntry(HashEntry<K, V> hashEntry, int i, int i2, K k, V v) {
        hashEntry.next = this.data[i];
        hashEntry.hashCode = i2;
        hashEntry.key = k;
        hashEntry.value = v;
    }

    protected void addMapping(int i, int i2, K k, V v) {
        this.modCount++;
        addEntry(createEntry(this.data[i], i2, k, v), i);
        this.size++;
        checkCapacity();
    }

    protected HashEntry<K, V> createEntry(HashEntry<K, V> hashEntry, int i, K k, V v) {
        return new HashEntry(hashEntry, i, convertKey(k), v);
    }

    protected void addEntry(HashEntry<K, V> hashEntry, int i) {
        this.data[i] = hashEntry;
    }

    protected void removeMapping(HashEntry<K, V> hashEntry, int i, HashEntry<K, V> hashEntry2) {
        this.modCount++;
        removeEntry(hashEntry, i, hashEntry2);
        this.size--;
        destroyEntry(hashEntry);
    }

    protected void removeEntry(HashEntry<K, V> hashEntry, int i, HashEntry<K, V> hashEntry2) {
        if (hashEntry2 == null) {
            this.data[i] = hashEntry.next;
        } else {
            hashEntry2.next = hashEntry.next;
        }
    }

    protected void destroyEntry(HashEntry<K, V> hashEntry) {
        hashEntry.next = null;
        hashEntry.key = null;
        hashEntry.value = null;
    }

    protected void checkCapacity() {
        if (this.size >= this.threshold) {
            int length = this.data.length * 2;
            if (length <= 1073741824) {
                ensureCapacity(length);
            }
        }
    }

    protected void ensureCapacity(int i) {
        HashEntry[] hashEntryArr = this.data;
        int length = hashEntryArr.length;
        if (i > length) {
            if (this.size == 0) {
                this.threshold = calculateThreshold(i, this.loadFactor);
                this.data = new HashEntry[i];
            } else {
                HashEntry[] hashEntryArr2 = new HashEntry[i];
                this.modCount++;
                for (length--; length >= 0; length--) {
                    HashEntry hashEntry = hashEntryArr[length];
                    if (hashEntry != null) {
                        hashEntryArr[length] = null;
                        while (true) {
                            HashEntry hashEntry2 = hashEntry.next;
                            int hashIndex = hashIndex(hashEntry.hashCode, i);
                            hashEntry.next = hashEntryArr2[hashIndex];
                            hashEntryArr2[hashIndex] = hashEntry;
                            if (hashEntry2 == null) {
                                break;
                            }
                            hashEntry = hashEntry2;
                        }
                    }
                }
                this.threshold = calculateThreshold(i, this.loadFactor);
                this.data = hashEntryArr2;
            }
        }
    }

    protected HashEntry<K, V> entryNext(HashEntry<K, V> hashEntry) {
        return hashEntry.next;
    }

    protected int entryHashCode(HashEntry<K, V> hashEntry) {
        return hashEntry.hashCode;
    }

    protected K entryKey(HashEntry<K, V> hashEntry) {
        return hashEntry.getKey();
    }

    protected V entryValue(HashEntry<K, V> hashEntry) {
        return hashEntry.getValue();
    }

    public MapIterator<K, V> mapIterator() {
        if (this.size == 0) {
            return EmptyMapIterator.emptyMapIterator();
        }
        return new HashMapIterator(this);
    }

    public Set<Entry<K, V>> entrySet() {
        if (this.entrySet == null) {
            this.entrySet = new EntrySet(this);
        }
        return this.entrySet;
    }

    protected Iterator<Entry<K, V>> createEntrySetIterator() {
        if (size() == 0) {
            return EmptyIterator.emptyIterator();
        }
        return new EntrySetIterator(this);
    }

    public Set<K> keySet() {
        if (this.keySet == null) {
            this.keySet = new KeySet(this);
        }
        return this.keySet;
    }

    protected Iterator<K> createKeySetIterator() {
        if (size() == 0) {
            return EmptyIterator.emptyIterator();
        }
        return new KeySetIterator(this);
    }

    public Collection<V> values() {
        if (this.values == null) {
            this.values = new Values(this);
        }
        return this.values;
    }

    protected Iterator<V> createValuesIterator() {
        if (size() == 0) {
            return EmptyIterator.emptyIterator();
        }
        return new ValuesIterator(this);
    }

    protected void doWriteObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeFloat(this.loadFactor);
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.writeInt(this.size);
        MapIterator mapIterator = mapIterator();
        while (mapIterator.hasNext()) {
            objectOutputStream.writeObject(mapIterator.next());
            objectOutputStream.writeObject(mapIterator.getValue());
        }
    }

    protected void doReadObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.loadFactor = objectInputStream.readFloat();
        int readInt = objectInputStream.readInt();
        int readInt2 = objectInputStream.readInt();
        init();
        this.threshold = calculateThreshold(readInt, this.loadFactor);
        this.data = new HashEntry[readInt];
        for (readInt = 0; readInt < readInt2; readInt++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    protected io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap<K, V> clone() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = super.clone();	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r0 = (io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap) r0;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r1 = r2.data;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r1 = r1.length;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r1 = new io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap.HashEntry[r1];	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r0.data = r1;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r1 = 0;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r0.entrySet = r1;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r0.keySet = r1;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r0.values = r1;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r1 = 0;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r0.modCount = r1;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r0.size = r1;	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r0.init();	 Catch:{ CloneNotSupportedException -> 0x0020 }
        r0.putAll(r2);	 Catch:{ CloneNotSupportedException -> 0x0020 }
        return r0;
    L_0x0020:
        r0 = new java.lang.InternalError;
        r0.<init>();
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap.clone():io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap<K, V>");
    }

    public boolean equals(java.lang.Object r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = 1;
        if (r6 != r5) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r6 instanceof java.util.Map;
        r2 = 0;
        if (r1 != 0) goto L_0x000a;
    L_0x0009:
        return r2;
    L_0x000a:
        r6 = (java.util.Map) r6;
        r1 = r6.size();
        r3 = r5.size();
        if (r1 == r3) goto L_0x0017;
    L_0x0016:
        return r2;
    L_0x0017:
        r1 = r5.mapIterator();
    L_0x001b:
        r3 = r1.hasNext();	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
        if (r3 == 0) goto L_0x0043;	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
    L_0x0021:
        r3 = r1.next();	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
        r4 = r1.getValue();	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
        if (r4 != 0) goto L_0x0038;	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
    L_0x002b:
        r4 = r6.get(r3);	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
        if (r4 != 0) goto L_0x0037;	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
    L_0x0031:
        r3 = r6.containsKey(r3);	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
        if (r3 != 0) goto L_0x001b;	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
    L_0x0037:
        return r2;	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
    L_0x0038:
        r3 = r6.get(r3);	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
        r3 = r4.equals(r3);	 Catch:{ ClassCastException -> 0x0044, ClassCastException -> 0x0044 }
        if (r3 != 0) goto L_0x001b;
    L_0x0042:
        return r2;
    L_0x0043:
        return r0;
    L_0x0044:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        Iterator createEntrySetIterator = createEntrySetIterator();
        int i = 0;
        while (createEntrySetIterator.hasNext()) {
            i += ((Entry) createEntrySetIterator.next()).hashCode();
        }
        return i;
    }

    public String toString() {
        if (size() == 0) {
            return "{}";
        }
        StringBuilder stringBuilder = new StringBuilder(size() * 32);
        stringBuilder.append('{');
        MapIterator mapIterator = mapIterator();
        boolean hasNext = mapIterator.hasNext();
        while (hasNext) {
            Object next = mapIterator.next();
            Object value = mapIterator.getValue();
            String str = "(this Map)";
            if (next == this) {
                next = str;
            }
            stringBuilder.append(next);
            stringBuilder.append('=');
            if (value == this) {
                value = str;
            }
            stringBuilder.append(value);
            hasNext = mapIterator.hasNext();
            if (hasNext) {
                stringBuilder.append(',');
                stringBuilder.append(' ');
            }
        }
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
