package org.fourthline.cling.support.shared;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public abstract class AbstractMap<K, V> implements Map<K, V> {
    Set<K> keySet;
    Collection<V> valuesCollection;

    public static class SimpleEntry<K, V> implements Entry<K, V>, Serializable {
        private static final long serialVersionUID = -8499721149061103585L;
        private final K key;
        private V value;

        public SimpleEntry(K k, V v) {
            this.key = k;
            this.value = v;
        }

        public SimpleEntry(Entry<? extends K, ? extends V> entry) {
            this.key = entry.getKey();
            this.value = entry.getValue();
        }

        public K getKey() {
            return this.key;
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
            if (r4 != r5) goto L_0x0004;
        L_0x0003:
            return r0;
        L_0x0004:
            r1 = r5 instanceof java.util.Map.Entry;
            r2 = 0;
            if (r1 == 0) goto L_0x0038;
        L_0x0009:
            r5 = (java.util.Map.Entry) r5;
            r1 = r4.key;
            if (r1 != 0) goto L_0x0016;
        L_0x000f:
            r1 = r5.getKey();
            if (r1 != 0) goto L_0x0036;
        L_0x0015:
            goto L_0x0020;
        L_0x0016:
            r3 = r5.getKey();
            r1 = r1.equals(r3);
            if (r1 == 0) goto L_0x0036;
        L_0x0020:
            r1 = r4.value;
            if (r1 != 0) goto L_0x002b;
        L_0x0024:
            r5 = r5.getValue();
            if (r5 != 0) goto L_0x0036;
        L_0x002a:
            goto L_0x0037;
        L_0x002b:
            r5 = r5.getValue();
            r5 = r1.equals(r5);
            if (r5 == 0) goto L_0x0036;
        L_0x0035:
            goto L_0x0037;
        L_0x0036:
            r0 = 0;
        L_0x0037:
            return r0;
        L_0x0038:
            return r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.shared.AbstractMap.SimpleEntry.equals(java.lang.Object):boolean");
        }

        public int hashCode() {
            Object obj = this.key;
            int i = 0;
            int hashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.value;
            if (obj2 != null) {
                i = obj2.hashCode();
            }
            return hashCode ^ i;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.key);
            stringBuilder.append("=");
            stringBuilder.append(this.value);
            return stringBuilder.toString();
        }
    }

    public static class SimpleImmutableEntry<K, V> implements Entry<K, V>, Serializable {
        private static final long serialVersionUID = 7138329143949025153L;
        private final K key;
        private final V value;

        public SimpleImmutableEntry(K k, V v) {
            this.key = k;
            this.value = v;
        }

        public SimpleImmutableEntry(Entry<? extends K, ? extends V> entry) {
            this.key = entry.getKey();
            this.value = entry.getValue();
        }

        public K getKey() {
            return this.key;
        }

        public V getValue() {
            return this.value;
        }

        public V setValue(V v) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean equals(java.lang.Object r5) {
            /*
            r4 = this;
            r0 = 1;
            if (r4 != r5) goto L_0x0004;
        L_0x0003:
            return r0;
        L_0x0004:
            r1 = r5 instanceof java.util.Map.Entry;
            r2 = 0;
            if (r1 == 0) goto L_0x0038;
        L_0x0009:
            r5 = (java.util.Map.Entry) r5;
            r1 = r4.key;
            if (r1 != 0) goto L_0x0016;
        L_0x000f:
            r1 = r5.getKey();
            if (r1 != 0) goto L_0x0036;
        L_0x0015:
            goto L_0x0020;
        L_0x0016:
            r3 = r5.getKey();
            r1 = r1.equals(r3);
            if (r1 == 0) goto L_0x0036;
        L_0x0020:
            r1 = r4.value;
            if (r1 != 0) goto L_0x002b;
        L_0x0024:
            r5 = r5.getValue();
            if (r5 != 0) goto L_0x0036;
        L_0x002a:
            goto L_0x0037;
        L_0x002b:
            r5 = r5.getValue();
            r5 = r1.equals(r5);
            if (r5 == 0) goto L_0x0036;
        L_0x0035:
            goto L_0x0037;
        L_0x0036:
            r0 = 0;
        L_0x0037:
            return r0;
        L_0x0038:
            return r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.shared.AbstractMap.SimpleImmutableEntry.equals(java.lang.Object):boolean");
        }

        public int hashCode() {
            Object obj = this.key;
            int i = 0;
            int hashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.value;
            if (obj2 != null) {
                i = obj2.hashCode();
            }
            return hashCode ^ i;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.key);
            stringBuilder.append("=");
            stringBuilder.append(this.value);
            return stringBuilder.toString();
        }
    }

    public abstract Set<Entry<K, V>> entrySet();

    protected AbstractMap() {
    }

    public void clear() {
        entrySet().clear();
    }

    public boolean containsKey(Object obj) {
        Iterator it = entrySet().iterator();
        if (obj != null) {
            while (it.hasNext()) {
                if (obj.equals(((Entry) it.next()).getKey())) {
                    return true;
                }
            }
        }
        while (it.hasNext() != null) {
            if (((Entry) it.next()).getKey() == null) {
                return true;
            }
        }
        return null;
    }

    public boolean containsValue(Object obj) {
        Iterator it = entrySet().iterator();
        if (obj != null) {
            while (it.hasNext()) {
                if (obj.equals(((Entry) it.next()).getValue())) {
                    return true;
                }
            }
        }
        while (it.hasNext() != null) {
            if (((Entry) it.next()).getValue() == null) {
                return true;
            }
        }
        return null;
    }

    public boolean equals(java.lang.Object r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = 1;
        if (r6 != r7) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r7 instanceof java.util.Map;
        r2 = 0;
        if (r1 == 0) goto L_0x0049;
    L_0x0009:
        r7 = (java.util.Map) r7;
        r1 = r6.size();
        r3 = r7.size();
        if (r1 == r3) goto L_0x0016;
    L_0x0015:
        return r2;
    L_0x0016:
        r1 = r6.entrySet();	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
        r1 = r1.iterator();	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
    L_0x001e:
        r3 = r1.hasNext();	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
        if (r3 == 0) goto L_0x0048;	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
    L_0x0024:
        r3 = r1.next();	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
        r3 = (java.util.Map.Entry) r3;	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
        r4 = r3.getKey();	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
        r3 = r3.getValue();	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
        r5 = r7.get(r4);	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
        if (r3 != 0) goto L_0x0041;	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
    L_0x0038:
        if (r5 != 0) goto L_0x0040;	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
    L_0x003a:
        r3 = r7.containsKey(r4);	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
        if (r3 != 0) goto L_0x001e;	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
    L_0x0040:
        return r2;	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
    L_0x0041:
        r3 = r3.equals(r5);	 Catch:{ NullPointerException -> 0x0049, NullPointerException -> 0x0049 }
        if (r3 != 0) goto L_0x001e;
    L_0x0047:
        return r2;
    L_0x0048:
        return r0;
    L_0x0049:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.shared.AbstractMap.equals(java.lang.Object):boolean");
    }

    public V get(Object obj) {
        Iterator it = entrySet().iterator();
        if (obj != null) {
            while (it.hasNext()) {
                Entry entry = (Entry) it.next();
                if (obj.equals(entry.getKey())) {
                    return entry.getValue();
                }
            }
        }
        while (it.hasNext() != null) {
            Entry entry2 = (Entry) it.next();
            if (entry2.getKey() == null) {
                return entry2.getValue();
            }
        }
        return null;
    }

    public int hashCode() {
        int i = 0;
        for (Entry hashCode : entrySet()) {
            i += hashCode.hashCode();
        }
        return i;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public Set<K> keySet() {
        if (this.keySet == null) {
            this.keySet = new AbstractSet<K>() {
                public boolean contains(Object obj) {
                    return AbstractMap.this.containsKey(obj);
                }

                public int size() {
                    return AbstractMap.this.size();
                }

                public Iterator<K> iterator() {
                    return new Iterator<K>() {
                        Iterator<Entry<K, V>> setIterator = AbstractMap.this.entrySet().iterator();

                        public boolean hasNext() {
                            return this.setIterator.hasNext();
                        }

                        public K next() {
                            return ((Entry) this.setIterator.next()).getKey();
                        }

                        public void remove() {
                            this.setIterator.remove();
                        }
                    };
                }
            };
        }
        return this.keySet;
    }

    public V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            put(entry.getKey(), entry.getValue());
        }
    }

    public V remove(Object obj) {
        Iterator it = entrySet().iterator();
        if (obj != null) {
            while (it.hasNext()) {
                Entry entry = (Entry) it.next();
                if (obj.equals(entry.getKey())) {
                    it.remove();
                    return entry.getValue();
                }
            }
        }
        while (it.hasNext() != null) {
            Entry entry2 = (Entry) it.next();
            if (entry2.getKey() == null) {
                it.remove();
                return entry2.getValue();
            }
        }
        return null;
    }

    public int size() {
        return entrySet().size();
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder stringBuilder = new StringBuilder(size() * 28);
        stringBuilder.append('{');
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Entry entry = (Entry) it.next();
            AbstractMap key = entry.getKey();
            String str = "(this Map)";
            if (key != this) {
                stringBuilder.append(key);
            } else {
                stringBuilder.append(str);
            }
            stringBuilder.append('=');
            AbstractMap value = entry.getValue();
            if (value != this) {
                stringBuilder.append(value);
            } else {
                stringBuilder.append(str);
            }
            if (it.hasNext()) {
                stringBuilder.append(", ");
            }
        }
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public Collection<V> values() {
        if (this.valuesCollection == null) {
            this.valuesCollection = new AbstractCollection<V>() {
                public int size() {
                    return AbstractMap.this.size();
                }

                public boolean contains(Object obj) {
                    return AbstractMap.this.containsValue(obj);
                }

                public Iterator<V> iterator() {
                    return new Iterator<V>() {
                        Iterator<Entry<K, V>> setIterator = AbstractMap.this.entrySet().iterator();

                        public boolean hasNext() {
                            return this.setIterator.hasNext();
                        }

                        public V next() {
                            return ((Entry) this.setIterator.next()).getValue();
                        }

                        public void remove() {
                            this.setIterator.remove();
                        }
                    };
                }
            };
        }
        return this.valuesCollection;
    }

    protected Object clone() throws CloneNotSupportedException {
        AbstractMap abstractMap = (AbstractMap) super.clone();
        abstractMap.keySet = null;
        abstractMap.valuesCollection = null;
        return abstractMap;
    }
}
