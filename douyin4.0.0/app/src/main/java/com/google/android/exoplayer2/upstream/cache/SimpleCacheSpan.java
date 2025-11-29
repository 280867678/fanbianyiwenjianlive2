package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.upstream.cache.p */
/* loaded from: classes.dex */
public final class SimpleCacheSpan extends CacheSpan {

    /* renamed from: g */
    private static final String f20216g = ".v3.exo";

    /* renamed from: h */
    private static final Pattern f20217h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: i */
    private static final Pattern f20218i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: j */
    private static final Pattern f20219j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    /* renamed from: a */
    public static File m23073a(File file, int i, long j, long j2) {
        return new File(file, i + "." + j + "." + j2 + f20216g);
    }

    /* renamed from: a */
    public static SimpleCacheSpan m23071a(String str, long j) {
        return new SimpleCacheSpan(str, j, -1L, C2423C.f15137b, null);
    }

    /* renamed from: b */
    public static SimpleCacheSpan m23068b(String str, long j) {
        return new SimpleCacheSpan(str, j, -1L, C2423C.f15137b, null);
    }

    /* renamed from: a */
    public static SimpleCacheSpan m23070a(String str, long j, long j2) {
        return new SimpleCacheSpan(str, j, j2, C2423C.f15137b, null);
    }

    @Nullable
    /* renamed from: a */
    public static SimpleCacheSpan m23072a(File file, CachedContentIndex gVar) {
        File file2;
        String name = file.getName();
        if (!name.endsWith(f20216g)) {
            File b = m23069b(file, gVar);
            if (b == null) {
                return null;
            }
            name = b.getName();
            file2 = b;
        } else {
            file2 = file;
        }
        Matcher matcher = f20219j.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file2.length();
        String a = gVar.m23162a(Integer.parseInt(matcher.group(1)));
        if (a == null) {
            return null;
        }
        return new SimpleCacheSpan(a, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file2);
    }

    @Nullable
    /* renamed from: b */
    private static File m23069b(File file, CachedContentIndex gVar) {
        String str;
        String name = file.getName();
        Matcher matcher = f20218i.matcher(name);
        if (matcher.matches()) {
            str = C2855ab.m22901m(matcher.group(1));
            if (str == null) {
                return null;
            }
        } else {
            matcher = f20217h.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            str = matcher.group(1);
        }
        File a = m23073a(file.getParentFile(), gVar.m23154c(str), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (!file.renameTo(a)) {
            return null;
        }
        return a;
    }

    private SimpleCacheSpan(String str, long j, long j2, long j3, @Nullable File file) {
        super(str, j, j2, j3, file);
    }

    /* renamed from: a */
    public SimpleCacheSpan m23074a(int i) {
        Assertions.m22985b(this.f20156d);
        long currentTimeMillis = System.currentTimeMillis();
        return new SimpleCacheSpan(this.f20153a, this.f20154b, this.f20155c, currentTimeMillis, m23073a(this.f20157e.getParentFile(), i, this.f20154b, currentTimeMillis));
    }
}
