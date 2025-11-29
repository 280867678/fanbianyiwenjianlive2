package org.apache.commons.logging.impl;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class WeakHashtable extends Hashtable {

    /* renamed from: a */
    public final ReferenceQueue f42546a = new ReferenceQueue();

    /* renamed from: b */
    public int f42547b = 0;

    /* loaded from: classes3.dex */
    private static final class Entry implements Map.Entry {

        /* renamed from: a */
        public final Object f42549a;

        /* renamed from: b */
        public final Object f42550b;

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (getKey() == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!getKey().equals(entry.getKey())) {
                return false;
            }
            if (getValue() == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!getValue().equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f42549a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f42550b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int i = 0;
            int hashCode = getKey() == null ? 0 : getKey().hashCode();
            if (getValue() != null) {
                i = getValue().hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("Entry.setValue is not supported.");
        }

        public Entry(Object obj, Object obj2) {
            this.f42549a = obj;
            this.f42550b = obj2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class Referenced {

        /* renamed from: a */
        public final WeakReference f42551a;

        /* renamed from: b */
        public final int f42552b;

        public boolean equals(Object obj) {
            if (!(obj instanceof Referenced)) {
                return false;
            }
            Referenced referenced = (Referenced) obj;
            Object a = m2120a();
            Object a2 = referenced.m2120a();
            if (a != null) {
                return a.equals(a2);
            }
            return (a2 == null) && hashCode() == referenced.hashCode();
        }

        public int hashCode() {
            return this.f42552b;
        }

        /* renamed from: a */
        public final Object m2120a() {
            return this.f42551a.get();
        }

        public Referenced(Object obj) {
            this.f42551a = new WeakReference(obj);
            this.f42552b = obj.hashCode();
        }

        public Referenced(Object obj, ReferenceQueue referenceQueue) {
            this.f42551a = new WeakKey(obj, referenceQueue, this);
            this.f42552b = obj.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class WeakKey extends WeakReference {

        /* renamed from: a */
        public final Referenced f42553a;

        public WeakKey(Object obj, ReferenceQueue referenceQueue, Referenced referenced) {
            super(obj, referenceQueue);
            this.f42553a = referenced;
        }

        /* renamed from: a */
        public final Referenced m2118a() {
            return this.f42553a;
        }
    }

    /* renamed from: c */
    public final void m2122c() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f42546a) {
            while (true) {
                WeakKey weakKey = (WeakKey) this.f42546a.poll();
                if (weakKey == null) {
                    break;
                }
                arrayList.add(weakKey.m2118a());
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            super.remove(arrayList.get(i));
        }
    }

    @Override // java.util.Hashtable, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(new Referenced(obj));
    }

    /* renamed from: d */
    public final void m2121d() {
        synchronized (this.f42546a) {
            WeakKey weakKey = (WeakKey) this.f42546a.poll();
            if (weakKey != null) {
                super.remove(weakKey.m2118a());
            }
        }
    }

    @Override // java.util.Hashtable, java.util.Dictionary
    public Enumeration elements() {
        m2122c();
        return super.elements();
    }

    @Override // java.util.Hashtable, java.util.Map
    public Set entrySet() {
        m2122c();
        Set<Map.Entry> entrySet = super.entrySet();
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : entrySet) {
            Object a = ((Referenced) entry.getKey()).m2120a();
            Object value = entry.getValue();
            if (a != null) {
                hashSet.add(new Entry(a, value));
            }
        }
        return hashSet;
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public Object get(Object obj) {
        return super.get(new Referenced(obj));
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public boolean isEmpty() {
        m2122c();
        return super.isEmpty();
    }

    @Override // java.util.Hashtable, java.util.Map
    public Set keySet() {
        m2122c();
        Set<Referenced> keySet = super.keySet();
        HashSet hashSet = new HashSet();
        for (Referenced referenced : keySet) {
            Object a = referenced.m2120a();
            if (a != null) {
                hashSet.add(a);
            }
        }
        return hashSet;
    }

    @Override // java.util.Hashtable, java.util.Dictionary
    public Enumeration keys() {
        m2122c();
        final Enumeration keys = super.keys();
        return new Enumeration() { // from class: org.apache.commons.logging.impl.WeakHashtable.1
            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return keys.hasMoreElements();
            }

            @Override // java.util.Enumeration
            public Object nextElement() {
                return ((Referenced) keys.nextElement()).m2120a();
            }
        };
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public synchronized Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("Null keys are not allowed");
        } else if (obj2 != null) {
            int i = this.f42547b;
            this.f42547b = i + 1;
            if (i > 100) {
                m2122c();
                this.f42547b = 0;
            } else if (this.f42547b % 10 == 0) {
                m2121d();
            }
        } else {
            throw new NullPointerException("Null values are not allowed");
        }
        return super.put(new Referenced(obj, this.f42546a), obj2);
    }

    @Override // java.util.Hashtable, java.util.Map
    public void putAll(Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // java.util.Hashtable
    public void rehash() {
        m2122c();
        super.rehash();
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public synchronized Object remove(Object obj) {
        int i = this.f42547b;
        this.f42547b = i + 1;
        if (i > 100) {
            m2122c();
            this.f42547b = 0;
        } else if (this.f42547b % 10 == 0) {
            m2121d();
        }
        return super.remove(new Referenced(obj));
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public int size() {
        m2122c();
        return super.size();
    }

    @Override // java.util.Hashtable
    public String toString() {
        m2122c();
        return super.toString();
    }

    @Override // java.util.Hashtable, java.util.Map
    public Collection values() {
        m2122c();
        return super.values();
    }
}
