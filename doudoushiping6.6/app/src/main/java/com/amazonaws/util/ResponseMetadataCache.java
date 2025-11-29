package com.amazonaws.util;

import com.amazonaws.ResponseMetadata;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ResponseMetadataCache {

    /* renamed from: a */
    private final InternalCache f9196a;

    public ResponseMetadataCache(int i) {
        this.f9196a = new InternalCache(i);
    }

    /* renamed from: a */
    public synchronized void m61912a(Object obj, ResponseMetadata responseMetadata) {
        if (obj != null) {
            this.f9196a.put(Integer.valueOf(System.identityHashCode(obj)), responseMetadata);
        }
    }

    /* renamed from: a */
    public ResponseMetadata m61913a(Object obj) {
        return this.f9196a.get(Integer.valueOf(System.identityHashCode(obj)));
    }

    /* loaded from: classes2.dex */
    private static final class InternalCache extends LinkedHashMap<Integer, ResponseMetadata> {
        private int maxSize;

        public InternalCache(int i) {
            super(i);
            this.maxSize = i;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Integer, ResponseMetadata> entry) {
            return size() > this.maxSize;
        }
    }
}
