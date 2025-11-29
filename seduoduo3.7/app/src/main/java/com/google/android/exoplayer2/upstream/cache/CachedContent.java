package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class CachedContent {

    /* renamed from: a */
    public final int f19366a;

    /* renamed from: b */
    public final String f19367b;

    /* renamed from: c */
    public final TreeSet<SimpleCacheSpan> f19368c;

    /* renamed from: d */
    public final ArrayList<Range> f19369d;

    /* renamed from: e */
    public DefaultContentMetadata f19370e;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Range {

        /* renamed from: a */
        public final long f19371a;

        /* renamed from: b */
        public final long f19372b;

        public Range(long j, long j2) {
            this.f19371a = j;
            this.f19372b = j2;
        }

        /* renamed from: a */
        public boolean m25837a(long j, long j2) {
            long j3 = this.f19372b;
            if (j3 == -1) {
                return j >= this.f19371a;
            }
            if (j2 == -1) {
                return false;
            }
            long j4 = this.f19371a;
            return j4 <= j && j + j2 <= j4 + j3;
        }

        /* renamed from: b */
        public boolean m25836b(long j, long j2) {
            long j3 = this.f19371a;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.f19372b;
            return j4 == -1 || j3 + j4 > j;
        }
    }

    public CachedContent(int i, String str) {
        this(i, str, DefaultContentMetadata.f19398a);
    }

    /* renamed from: a */
    public DefaultContentMetadata m25850a() {
        return this.f19370e;
    }

    /* renamed from: b */
    public TreeSet<SimpleCacheSpan> m25843b() {
        return this.f19368c;
    }

    /* renamed from: c */
    public boolean m25840c(long j, long j2) {
        for (int i = 0; i < this.f19369d.size(); i++) {
            if (this.f19369d.get(i).m25837a(j, j2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m25839d() {
        return this.f19369d.isEmpty();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CachedContent.class != obj.getClass()) {
            return false;
        }
        CachedContent cachedContent = (CachedContent) obj;
        return this.f19366a == cachedContent.f19366a && this.f19367b.equals(cachedContent.f19367b) && this.f19368c.equals(cachedContent.f19368c) && this.f19370e.equals(cachedContent.f19370e);
    }

    public int hashCode() {
        return (((this.f19366a * 31) + this.f19367b.hashCode()) * 31) + this.f19370e.hashCode();
    }

    public CachedContent(int i, String str, DefaultContentMetadata defaultContentMetadata) {
        this.f19366a = i;
        this.f19367b = str;
        this.f19370e = defaultContentMetadata;
        this.f19368c = new TreeSet<>();
        this.f19369d = new ArrayList<>();
    }

    /* renamed from: a */
    public boolean m25846a(ContentMetadataMutations contentMetadataMutations) {
        DefaultContentMetadata defaultContentMetadata = this.f19370e;
        this.f19370e = defaultContentMetadata.m25782a(contentMetadataMutations);
        return !this.f19370e.equals(defaultContentMetadata);
    }

    /* renamed from: b */
    public SimpleCacheSpan m25842b(long j, long j2) {
        SimpleCacheSpan a = SimpleCacheSpan.m25727a(this.f19367b, j);
        SimpleCacheSpan floor = this.f19368c.floor(a);
        if (floor != null && floor.f19351b + floor.f19352c > j) {
            return floor;
        }
        SimpleCacheSpan ceiling = this.f19368c.ceiling(a);
        if (ceiling != null) {
            long j3 = ceiling.f19351b - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return SimpleCacheSpan.m25726a(this.f19367b, j, j2);
    }

    /* renamed from: d */
    public boolean m25838d(long j, long j2) {
        for (int i = 0; i < this.f19369d.size(); i++) {
            if (this.f19369d.get(i).m25836b(j, j2)) {
                return false;
            }
        }
        this.f19369d.add(new Range(j, j2));
        return true;
    }

    /* renamed from: c */
    public boolean m25841c() {
        return this.f19368c.isEmpty();
    }

    /* renamed from: a */
    public void m25849a(long j) {
        for (int i = 0; i < this.f19369d.size(); i++) {
            if (this.f19369d.get(i).f19371a == j) {
                this.f19369d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public void m25845a(SimpleCacheSpan simpleCacheSpan) {
        this.f19368c.add(simpleCacheSpan);
    }

    /* renamed from: a */
    public long m25848a(long j, long j2) {
        boolean z = true;
        Assertions.m25714a(j >= 0);
        if (j2 < 0) {
            z = false;
        }
        Assertions.m25714a(z);
        SimpleCacheSpan b = m25842b(j, j2);
        long j3 = Long.MAX_VALUE;
        if (b.m25861a()) {
            if (!b.m25859c()) {
                j3 = b.f19352c;
            }
            return -Math.min(j3, j2);
        }
        long j4 = j + j2;
        if (j4 >= 0) {
            j3 = j4;
        }
        long j5 = b.f19351b + b.f19352c;
        if (j5 < j3) {
            for (SimpleCacheSpan simpleCacheSpan : this.f19368c.tailSet(b, false)) {
                long j6 = simpleCacheSpan.f19351b;
                if (j6 > j5) {
                    break;
                }
                j5 = Math.max(j5, j6 + simpleCacheSpan.f19352c);
                if (j5 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j5 - j, j2);
    }

    /* renamed from: a */
    public SimpleCacheSpan m25844a(SimpleCacheSpan simpleCacheSpan, long j, boolean z) {
        File file;
        Assertions.m25710b(this.f19368c.remove(simpleCacheSpan));
        File file2 = simpleCacheSpan.f19354e;
        Assertions.m25717a(file2);
        File file3 = file2;
        if (z) {
            File parentFile = file3.getParentFile();
            Assertions.m25717a(parentFile);
            file = SimpleCacheSpan.m25732a(parentFile, this.f19366a, simpleCacheSpan.f19351b, j);
            if (!file3.renameTo(file)) {
                String valueOf = String.valueOf(file3);
                String valueOf2 = String.valueOf(file);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21 + String.valueOf(valueOf2).length());
                sb.append("Failed to rename ");
                sb.append(valueOf);
                sb.append(" to ");
                sb.append(valueOf2);
                Log.m25592d("CachedContent", sb.toString());
            }
            SimpleCacheSpan a = simpleCacheSpan.m25731a(file, j);
            this.f19368c.add(a);
            return a;
        }
        file = file3;
        SimpleCacheSpan a2 = simpleCacheSpan.m25731a(file, j);
        this.f19368c.add(a2);
        return a2;
    }

    /* renamed from: a */
    public boolean m25847a(CacheSpan cacheSpan) {
        if (!this.f19368c.remove(cacheSpan)) {
            return false;
        }
        File file = cacheSpan.f19354e;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }
}
