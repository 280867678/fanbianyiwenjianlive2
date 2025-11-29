package com.jess.arms.integration.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.utils.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class IntelligentCache<V> implements Cache<String, V> {
    public static final String KEY_KEEP = "Keep=";
    private final Cache<String, V> mCache;
    private final Map<String, V> mMap = new HashMap();

    public IntelligentCache(int i) {
        this.mCache = new LruCache(i);
    }

    public synchronized int size() {
        return this.mMap.size() + this.mCache.size();
    }

    public synchronized int getMaxSize() {
        return this.mMap.size() + this.mCache.getMaxSize();
    }

    @Nullable
    public synchronized V get(String str) {
        if (str.startsWith(KEY_KEEP)) {
            return this.mMap.get(str);
        }
        return this.mCache.get(str);
    }

    @Nullable
    public synchronized V put(String str, V v) {
        if (str.startsWith(KEY_KEEP)) {
            return this.mMap.put(str, v);
        }
        return this.mCache.put(str, v);
    }

    @Nullable
    public synchronized V remove(String str) {
        if (str.startsWith(KEY_KEEP)) {
            return this.mMap.remove(str);
        }
        return this.mCache.remove(str);
    }

    public synchronized boolean containsKey(String str) {
        if (str.startsWith(KEY_KEEP)) {
            return this.mMap.containsKey(str);
        }
        return this.mCache.containsKey(str);
    }

    public synchronized Set<String> keySet() {
        Set<String> keySet;
        keySet = this.mCache.keySet();
        keySet.addAll(this.mMap.keySet());
        return keySet;
    }

    public void clear() {
        this.mCache.clear();
        this.mMap.clear();
    }

    @NonNull
    public static String getKeyOfKeep(@NonNull String str) {
        Preconditions.checkNotNull(str, "key == null");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(KEY_KEEP);
        stringBuilder.append(str);
        return stringBuilder.toString();
    }
}
