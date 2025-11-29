package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Splitter;
import com.google.common.cache.LocalCache;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.TimeUnit;

@GwtIncompatible
/* loaded from: classes.dex */
public final class CacheBuilderSpec {

    /* renamed from: a */
    public static final Splitter f24581a = Splitter.m18990a(',').m18982b();

    /* renamed from: b */
    public static final Splitter f24582b = Splitter.m18990a('=').m18982b();

    /* renamed from: c */
    public static final ImmutableMap<String, ValueParser> f24583c = ImmutableMap.m18398b().mo18335a("initialCapacity", new InitialCapacityParser()).mo18335a("maximumSize", new MaximumSizeParser()).mo18335a("maximumWeight", new MaximumWeightParser()).mo18335a("concurrencyLevel", new ConcurrencyLevelParser()).mo18335a("weakKeys", new KeyStrengthParser(LocalCache.Strength.WEAK)).mo18335a("softValues", new ValueStrengthParser(LocalCache.Strength.SOFT)).mo18335a("weakValues", new ValueStrengthParser(LocalCache.Strength.WEAK)).mo18335a("recordStats", new RecordStatsParser()).mo18335a("expireAfterAccess", new AccessDurationParser()).mo18335a("expireAfterWrite", new WriteDurationParser()).mo18335a("refreshAfterWrite", new RefreshDurationParser()).mo18335a("refreshInterval", new RefreshDurationParser()).mo18338a();
    @VisibleForTesting

    /* renamed from: d */
    public Integer f24584d;
    @VisibleForTesting

    /* renamed from: e */
    public Long f24585e;
    @VisibleForTesting

    /* renamed from: f */
    public Long f24586f;
    @VisibleForTesting

    /* renamed from: g */
    public Integer f24587g;
    @VisibleForTesting

    /* renamed from: h */
    public LocalCache.Strength f24588h;
    @VisibleForTesting

    /* renamed from: i */
    public LocalCache.Strength f24589i;
    @VisibleForTesting

    /* renamed from: j */
    public Boolean f24590j;
    @VisibleForTesting

    /* renamed from: k */
    public long f24591k;
    @VisibleForTesting

    /* renamed from: l */
    public TimeUnit f24592l;
    @VisibleForTesting

    /* renamed from: m */
    public long f24593m;
    @VisibleForTesting

    /* renamed from: n */
    public TimeUnit f24594n;
    @VisibleForTesting

    /* renamed from: o */
    public long f24595o;
    @VisibleForTesting

    /* renamed from: p */
    public TimeUnit f24596p;

    /* renamed from: q */
    public final String f24597q;

    /* renamed from: com.google.common.cache.CacheBuilderSpec$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C34921 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24598a = new int[LocalCache.Strength.values().length];

        static {
            try {
                f24598a[LocalCache.Strength.WEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24598a[LocalCache.Strength.SOFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    static class AccessDurationParser extends DurationParser {
    }

    /* loaded from: classes.dex */
    static class ConcurrencyLevelParser extends IntegerParser {
    }

    /* loaded from: classes.dex */
    static abstract class DurationParser implements ValueParser {
    }

    /* loaded from: classes.dex */
    static class InitialCapacityParser extends IntegerParser {
    }

    /* loaded from: classes.dex */
    static abstract class IntegerParser implements ValueParser {
    }

    /* loaded from: classes.dex */
    static class KeyStrengthParser implements ValueParser {

        /* renamed from: a */
        public final LocalCache.Strength f24599a;

        public KeyStrengthParser(LocalCache.Strength strength) {
            this.f24599a = strength;
        }
    }

    /* loaded from: classes.dex */
    static abstract class LongParser implements ValueParser {
    }

    /* loaded from: classes.dex */
    static class MaximumSizeParser extends LongParser {
    }

    /* loaded from: classes.dex */
    static class MaximumWeightParser extends LongParser {
    }

    /* loaded from: classes.dex */
    static class RecordStatsParser implements ValueParser {
    }

    /* loaded from: classes.dex */
    static class RefreshDurationParser extends DurationParser {
    }

    /* loaded from: classes.dex */
    private interface ValueParser {
    }

    /* loaded from: classes.dex */
    static class ValueStrengthParser implements ValueParser {

        /* renamed from: a */
        public final LocalCache.Strength f24600a;

        public ValueStrengthParser(LocalCache.Strength strength) {
            this.f24600a = strength;
        }
    }

    /* loaded from: classes.dex */
    static class WriteDurationParser extends DurationParser {
    }

    /* renamed from: a */
    public String m18909a() {
        return this.f24597q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheBuilderSpec)) {
            return false;
        }
        CacheBuilderSpec cacheBuilderSpec = (CacheBuilderSpec) obj;
        return Objects.m19052a(this.f24584d, cacheBuilderSpec.f24584d) && Objects.m19052a(this.f24585e, cacheBuilderSpec.f24585e) && Objects.m19052a(this.f24586f, cacheBuilderSpec.f24586f) && Objects.m19052a(this.f24587g, cacheBuilderSpec.f24587g) && Objects.m19052a(this.f24588h, cacheBuilderSpec.f24588h) && Objects.m19052a(this.f24589i, cacheBuilderSpec.f24589i) && Objects.m19052a(this.f24590j, cacheBuilderSpec.f24590j) && Objects.m19052a(m18908a(this.f24591k, this.f24592l), m18908a(cacheBuilderSpec.f24591k, cacheBuilderSpec.f24592l)) && Objects.m19052a(m18908a(this.f24593m, this.f24594n), m18908a(cacheBuilderSpec.f24593m, cacheBuilderSpec.f24594n)) && Objects.m19052a(m18908a(this.f24595o, this.f24596p), m18908a(cacheBuilderSpec.f24595o, cacheBuilderSpec.f24596p));
    }

    public int hashCode() {
        return Objects.m19051a(this.f24584d, this.f24585e, this.f24586f, this.f24587g, this.f24588h, this.f24589i, this.f24590j, m18908a(this.f24591k, this.f24592l), m18908a(this.f24593m, this.f24594n), m18908a(this.f24595o, this.f24596p));
    }

    public String toString() {
        return MoreObjects.m19062a(this).m19054b(m18909a()).toString();
    }

    /* renamed from: a */
    public static Long m18908a(long j, TimeUnit timeUnit) {
        if (timeUnit == null) {
            return null;
        }
        return Long.valueOf(timeUnit.toNanos(j));
    }
}
