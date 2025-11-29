package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.base.Ticker;
import com.google.common.cache.AbstractCache;
import com.google.common.cache.LocalCache;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class CacheBuilder<K, V> {

    /* renamed from: a */
    public static final Supplier<? extends AbstractCache.StatsCounter> f24556a = Suppliers.m18957a(new AbstractCache.StatsCounter() { // from class: com.google.common.cache.CacheBuilder.1
        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: a */
        public void mo18915a() {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: a */
        public void mo18914a(int i) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: a */
        public void mo18913a(long j) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: b */
        public void mo18912b(int i) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        /* renamed from: b */
        public void mo18911b(long j) {
        }
    });

    /* renamed from: b */
    public static final CacheStats f24557b = new CacheStats(0, 0, 0, 0, 0, 0);

    /* renamed from: c */
    public static final Supplier<AbstractCache.StatsCounter> f24558c = new Supplier<AbstractCache.StatsCounter>() { // from class: com.google.common.cache.CacheBuilder.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.Supplier
        public AbstractCache.StatsCounter get() {
            return new AbstractCache.SimpleStatsCounter();
        }
    };

    /* renamed from: d */
    public static final Ticker f24559d = new Ticker() { // from class: com.google.common.cache.CacheBuilder.3
        @Override // com.google.common.base.Ticker
        /* renamed from: a */
        public long mo18910a() {
            return 0L;
        }
    };

    /* renamed from: e */
    public static final Logger f24560e = Logger.getLogger(CacheBuilder.class.getName());

    /* renamed from: k */
    public Weigher<? super K, ? super V> f24566k;

    /* renamed from: l */
    public LocalCache.Strength f24567l;

    /* renamed from: m */
    public LocalCache.Strength f24568m;

    /* renamed from: q */
    public Equivalence<Object> f24572q;

    /* renamed from: r */
    public Equivalence<Object> f24573r;

    /* renamed from: s */
    public RemovalListener<? super K, ? super V> f24574s;

    /* renamed from: t */
    public Ticker f24575t;

    /* renamed from: f */
    public boolean f24561f = true;

    /* renamed from: g */
    public int f24562g = -1;

    /* renamed from: h */
    public int f24563h = -1;

    /* renamed from: i */
    public long f24564i = -1;

    /* renamed from: j */
    public long f24565j = -1;

    /* renamed from: n */
    public long f24569n = -1;

    /* renamed from: o */
    public long f24570o = -1;

    /* renamed from: p */
    public long f24571p = -1;

    /* renamed from: u */
    public Supplier<? extends AbstractCache.StatsCounter> f24576u = f24556a;

    /* loaded from: classes.dex */
    enum NullListener implements RemovalListener<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.RemovalListener
        /* renamed from: a */
        public void mo18765a(RemovalNotification<Object, Object> removalNotification) {
        }
    }

    /* loaded from: classes.dex */
    enum OneWeigher implements Weigher<Object, Object> {
        INSTANCE;

        @Override // com.google.common.cache.Weigher
        /* renamed from: a */
        public int mo18756a(Object obj, Object obj2) {
            return 1;
        }
    }

    /* renamed from: o */
    public static CacheBuilder<Object, Object> m18917o() {
        return new CacheBuilder<>();
    }

    /* renamed from: a */
    public CacheBuilder<K, V> m18932a(LocalCache.Strength strength) {
        Preconditions.m19016b(this.f24567l == null, "Key strength was already set to %s", this.f24567l);
        Preconditions.m19035a(strength);
        this.f24567l = strength;
        return this;
    }

    /* renamed from: b */
    public int m18930b() {
        int i = this.f24563h;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    /* renamed from: c */
    public long m18929c() {
        long j = this.f24570o;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    /* renamed from: d */
    public long m18928d() {
        long j = this.f24569n;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    /* renamed from: e */
    public int m18927e() {
        int i = this.f24562g;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    /* renamed from: f */
    public Equivalence<Object> m18926f() {
        return (Equivalence) MoreObjects.m19061a(this.f24572q, m18925g().mo18793c());
    }

    /* renamed from: g */
    public LocalCache.Strength m18925g() {
        return (LocalCache.Strength) MoreObjects.m19061a(this.f24567l, LocalCache.Strength.STRONG);
    }

    /* renamed from: h */
    public long m18924h() {
        if (this.f24569n == 0 || this.f24570o == 0) {
            return 0L;
        }
        return this.f24566k == null ? this.f24564i : this.f24565j;
    }

    /* renamed from: i */
    public long m18923i() {
        long j = this.f24571p;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    /* renamed from: j */
    public <K1 extends K, V1 extends V> RemovalListener<K1, V1> m18922j() {
        return (RemovalListener) MoreObjects.m19061a(this.f24574s, NullListener.INSTANCE);
    }

    /* renamed from: k */
    public Supplier<? extends AbstractCache.StatsCounter> m18921k() {
        return this.f24576u;
    }

    /* renamed from: l */
    public Equivalence<Object> m18920l() {
        return (Equivalence) MoreObjects.m19061a(this.f24573r, m18919m().mo18793c());
    }

    /* renamed from: m */
    public LocalCache.Strength m18919m() {
        return (LocalCache.Strength) MoreObjects.m19061a(this.f24568m, LocalCache.Strength.STRONG);
    }

    /* renamed from: n */
    public <K1 extends K, V1 extends V> Weigher<K1, V1> m18918n() {
        return (Weigher) MoreObjects.m19061a(this.f24566k, OneWeigher.INSTANCE);
    }

    @GwtIncompatible
    /* renamed from: p */
    public CacheBuilder<K, V> m18916p() {
        return m18932a(LocalCache.Strength.WEAK);
    }

    public String toString() {
        MoreObjects.ToStringHelper a = MoreObjects.m19062a(this);
        int i = this.f24562g;
        if (i != -1) {
            a.m19057a("initialCapacity", i);
        }
        int i2 = this.f24563h;
        if (i2 != -1) {
            a.m19057a("concurrencyLevel", i2);
        }
        long j = this.f24564i;
        if (j != -1) {
            a.m19056a("maximumSize", j);
        }
        long j2 = this.f24565j;
        if (j2 != -1) {
            a.m19056a("maximumWeight", j2);
        }
        if (this.f24569n != -1) {
            a.m19055a("expireAfterWrite", this.f24569n + "ns");
        }
        if (this.f24570o != -1) {
            a.m19055a("expireAfterAccess", this.f24570o + "ns");
        }
        LocalCache.Strength strength = this.f24567l;
        if (strength != null) {
            a.m19055a("keyStrength", Ascii.m19140a(strength.toString()));
        }
        LocalCache.Strength strength2 = this.f24568m;
        if (strength2 != null) {
            a.m19055a("valueStrength", Ascii.m19140a(strength2.toString()));
        }
        if (this.f24572q != null) {
            a.m19054b("keyEquivalence");
        }
        if (this.f24573r != null) {
            a.m19054b("valueEquivalence");
        }
        if (this.f24574s != null) {
            a.m19054b("removalListener");
        }
        return a.toString();
    }

    /* renamed from: a */
    public Ticker m18931a(boolean z) {
        Ticker ticker = this.f24575t;
        return ticker != null ? ticker : z ? Ticker.m18940b() : f24559d;
    }

    /* renamed from: a */
    public <K1 extends K, V1 extends V> LoadingCache<K1, V1> m18933a(CacheLoader<? super K1, V1> cacheLoader) {
        m18934a();
        return new LocalCache.LocalLoadingCache(this, cacheLoader);
    }

    /* renamed from: a */
    public final void m18934a() {
        boolean z = true;
        if (this.f24566k == null) {
            if (this.f24565j != -1) {
                z = false;
            }
            Preconditions.m19018b(z, "maximumWeight requires weigher");
        } else if (this.f24561f) {
            if (this.f24565j == -1) {
                z = false;
            }
            Preconditions.m19018b(z, "weigher requires maximumWeight");
        } else if (this.f24565j == -1) {
            f24560e.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }
}
