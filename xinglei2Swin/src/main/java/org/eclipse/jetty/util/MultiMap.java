package org.eclipse.jetty.util;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class MultiMap<K> implements ConcurrentMap<K, Object>, Serializable {
    private static final long serialVersionUID = -6878723138353851005L;
    ConcurrentMap<K, Object> _cmap;
    Map<K, Object> _map;

    public MultiMap() {
        this._map = new HashMap();
    }

    public MultiMap(Map<K, Object> map) {
        if (map instanceof ConcurrentMap) {
            Map concurrentHashMap = new ConcurrentHashMap(map);
            this._cmap = concurrentHashMap;
            this._map = concurrentHashMap;
            return;
        }
        this._map = new HashMap(map);
    }

    public MultiMap(MultiMap<K> multiMap) {
        Map map = multiMap._cmap;
        if (map != null) {
            multiMap = new ConcurrentHashMap(map);
            this._cmap = multiMap;
            this._map = multiMap;
            return;
        }
        this._map = new HashMap(multiMap._map);
    }

    public MultiMap(int i) {
        this._map = new HashMap(i);
    }

    public MultiMap(boolean z) {
        if (z) {
            z = new ConcurrentHashMap();
            this._cmap = z;
            this._map = z;
            return;
        }
        this._map = new HashMap();
    }

    public List getValues(Object obj) {
        return LazyList.getList(this._map.get(obj), true);
    }

    public Object getValue(Object obj, int i) {
        obj = this._map.get(obj);
        if (i == 0 && LazyList.size(obj) == 0) {
            return null;
        }
        return LazyList.get(obj, i);
    }

    public String getString(Object obj) {
        obj = this._map.get(obj);
        int size = LazyList.size(obj);
        String str = null;
        if (size != 0) {
            int i = 0;
            if (size != 1) {
                StringBuilder stringBuilder = new StringBuilder(128);
                while (i < LazyList.size(obj)) {
                    Object obj2 = LazyList.get(obj, i);
                    if (obj2 != null) {
                        if (stringBuilder.length() > 0) {
                            stringBuilder.append(',');
                        }
                        stringBuilder.append(obj2.toString());
                    }
                    i++;
                }
                return stringBuilder.toString();
            }
            obj = LazyList.get(obj, 0);
            if (obj != null) {
                str = obj.toString();
            }
        }
        return str;
    }

    public Object get(Object obj) {
        obj = this._map.get(obj);
        int size = LazyList.size(obj);
        if (size == 0) {
            return null;
        }
        if (size != 1) {
            return LazyList.getList(obj, true);
        }
        return LazyList.get(obj, 0);
    }

    public Object put(K k, Object obj) {
        return this._map.put(k, LazyList.add(null, obj));
    }

    public Object putValues(K k, List<? extends Object> list) {
        return this._map.put(k, list);
    }

    public Object putValues(K k, String... strArr) {
        Object obj = null;
        for (Object add : strArr) {
            obj = LazyList.add(obj, add);
        }
        return this._map.put(k, obj);
    }

    public void add(K k, Object obj) {
        Object obj2 = this._map.get(k);
        obj = LazyList.add(obj2, obj);
        if (obj2 != obj) {
            this._map.put(k, obj);
        }
    }

    public void addValues(K k, List<? extends Object> list) {
        List<? extends Object> list2 = this._map.get(k);
        list = LazyList.addCollection(list2, list);
        if (list2 != list) {
            this._map.put(k, list);
        }
    }

    public void addValues(K k, String[] strArr) {
        Object obj = this._map.get(k);
        Object addCollection = LazyList.addCollection(obj, Arrays.asList(strArr));
        if (obj != addCollection) {
            this._map.put(k, addCollection);
        }
    }

    public boolean removeValue(K k, Object obj) {
        Object obj2 = this._map.get(k);
        K size = LazyList.size(obj2);
        if (size > null) {
            obj2 = LazyList.remove(obj2, obj);
            if (obj2 == null) {
                this._map.remove(k);
            } else {
                this._map.put(k, obj2);
            }
        }
        return LazyList.size(obj2) != size ? true : null;
    }

    public void putAll(Map<? extends K, ? extends Object> map) {
        if (map instanceof MultiMap) {
            map = map.entrySet().iterator();
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                this._map.put(entry.getKey(), LazyList.clone(entry.getValue()));
            }
            return;
        }
        this._map.putAll(map);
    }

    public Map<K, String[]> toStringArrayMap() {
        Map anonymousClass1 = new HashMap<K, String[]>((this._map.size() * 3) / 2) {
            public String toString() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append('{');
                for (Object next : keySet()) {
                    if (stringBuilder.length() > 1) {
                        stringBuilder.append(',');
                    }
                    stringBuilder.append(next);
                    stringBuilder.append('=');
                    stringBuilder.append(Arrays.asList((Object[]) get(next)));
                }
                stringBuilder.append('}');
                return stringBuilder.toString();
            }
        };
        for (Entry entry : this._map.entrySet()) {
            anonymousClass1.put(entry.getKey(), LazyList.toStringArray(entry.getValue()));
        }
        return anonymousClass1;
    }

    public String toString() {
        Object obj = this._cmap;
        if (obj == null) {
            obj = this._map;
        }
        return obj.toString();
    }

    public void clear() {
        this._map.clear();
    }

    public boolean containsKey(Object obj) {
        return this._map.containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return this._map.containsValue(obj);
    }

    public Set<Entry<K, Object>> entrySet() {
        return this._map.entrySet();
    }

    public boolean equals(Object obj) {
        return this._map.equals(obj);
    }

    public int hashCode() {
        return this._map.hashCode();
    }

    public boolean isEmpty() {
        return this._map.isEmpty();
    }

    public Set<K> keySet() {
        return this._map.keySet();
    }

    public Object remove(Object obj) {
        return this._map.remove(obj);
    }

    public int size() {
        return this._map.size();
    }

    public Collection<Object> values() {
        return this._map.values();
    }

    public Object putIfAbsent(K k, Object obj) {
        ConcurrentMap concurrentMap = this._cmap;
        if (concurrentMap != null) {
            return concurrentMap.putIfAbsent(k, obj);
        }
        throw new UnsupportedOperationException();
    }

    public boolean remove(Object obj, Object obj2) {
        ConcurrentMap concurrentMap = this._cmap;
        if (concurrentMap != null) {
            return concurrentMap.remove(obj, obj2);
        }
        throw new UnsupportedOperationException();
    }

    public boolean replace(K k, Object obj, Object obj2) {
        ConcurrentMap concurrentMap = this._cmap;
        if (concurrentMap != null) {
            return concurrentMap.replace(k, obj, obj2);
        }
        throw new UnsupportedOperationException();
    }

    public Object replace(K k, Object obj) {
        ConcurrentMap concurrentMap = this._cmap;
        if (concurrentMap != null) {
            return concurrentMap.replace(k, obj);
        }
        throw new UnsupportedOperationException();
    }
}
