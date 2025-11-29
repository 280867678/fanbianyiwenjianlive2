package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes.dex */
public abstract class AbstractCache<K, V> implements Cache<K, V> {

    /* loaded from: classes.dex */
    public static final class SimpleStatsCounter implements StatsCounter {

        /* renamed from: a */
        public final LongAddable f24550a = LongAddables.m18785a();

        /* renamed from: b */
        public final LongAddable f24551b = LongAddables.m18785a();

        /* renamed from: c */
        public final LongAddable f24552c = LongAddables.m18785a();

        /* renamed from: d */
        public final LongAddable f24553d = LongAddables.m18785a();

        /* renamed from: e */
        public final LongAddable f24554e = LongAddables.m18785a();

        /* renamed from: f */
        public final LongAddable f24555f = LongAddables.m18785a();

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: a */
        public void mo18914a(int i) {
            this.f24550a.add(i);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: b */
        public void mo18912b(int i) {
            this.f24551b.add(i);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: a */
        public void mo18913a(long j) {
            this.f24553d.mo18784b();
            this.f24554e.add(j);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: b */
        public void mo18911b(long j) {
            this.f24552c.mo18784b();
            this.f24554e.add(j);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: a */
        public void mo18915a() {
            this.f24555f.mo18784b();
        }
    }

    /* loaded from: classes.dex */
    public interface StatsCounter {
        /* renamed from: a */
        void mo18915a();

        /* renamed from: a */
        void mo18914a(int i);

        /* renamed from: a */
        void mo18913a(long j);

        /* renamed from: b */
        void mo18912b(int i);

        /* renamed from: b */
        void mo18911b(long j);
    }
}
