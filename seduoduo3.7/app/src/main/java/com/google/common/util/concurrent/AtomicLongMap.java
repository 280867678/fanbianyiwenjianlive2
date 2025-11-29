package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@GwtCompatible
/* loaded from: classes2.dex */
public final class AtomicLongMap<K> implements Serializable {

    /* renamed from: a */
    public final ConcurrentHashMap<K, AtomicLong> f26492a;

    /* renamed from: com.google.common.util.concurrent.AtomicLongMap$1 */
    /* loaded from: classes2.dex */
    public class C38981 implements Function<AtomicLong, Long> {
        /* renamed from: a */
        public Long apply(AtomicLong atomicLong) {
            return Long.valueOf(atomicLong.get());
        }
    }

    public String toString() {
        return this.f26492a.toString();
    }
}
