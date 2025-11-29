package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.upstream.cache.p */
/* loaded from: classes.dex */
public final class SimpleCacheSpan extends CacheSpan {

    /* renamed from: g */
    private static final String f18190g = ".v3.exo";

    /* renamed from: h */
    private static final Pattern f18191h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: i */
    private static final Pattern f18192i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: j */
    private static final Pattern f18193j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    /* renamed from: a */
    public static File m20488a(File file, int i, long j, long j2) {
        return new File(file, i + "." + j + "." + j2 + f18190g);
    }

    /* renamed from: a */
    public static SimpleCacheSpan m20486a(String str, long j) {
        return new SimpleCacheSpan(str, j, -1L, C2061C.f13111b, null);
    }

    /* renamed from: b */
    public static SimpleCacheSpan m20483b(String str, long j) {
        return new SimpleCacheSpan(str, j, -1L, C2061C.f13111b, null);
    }

    /* renamed from: a */
    public static SimpleCacheSpan m20485a(String str, long j, long j2) {
        return new SimpleCacheSpan(str, j, j2, C2061C.f13111b, null);
    }

    @Nullable
    /* renamed from: a */
    public static SimpleCacheSpan m20487a(File file, CachedContentIndex gVar) {
        File file2;
        String name = file.getName();
        if (!name.endsWith(f18190g)) {
            File b = m20484b(file, gVar);
            if (b == null) {
                return null;
            }
            name = b.getName();
            file2 = b;
        } else {
            file2 = file;
        }
        Matcher matcher = f18193j.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file2.length();
        String a = gVar.m20577a(Integer.parseInt(matcher.group(1)));
        if (a == null) {
            return null;
        }
        return new SimpleCacheSpan(a, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file2);
    }

    @Nullable
    /* renamed from: b */
    private static File m20484b(File file, CachedContentIndex gVar) {
        String str;
        String name = file.getName();
        Matcher matcher = f18192i.matcher(name);
        if (matcher.matches()) {
            str = C2493ab.m20316m(matcher.group(1));
            if (str == null) {
                return null;
            }
        } else {
            matcher = f18191h.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            str = matcher.group(1);
        }
        File a = m20488a(file.getParentFile(), gVar.m20569c(str), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (!file.renameTo(a)) {
            return null;
        }
        return a;
    }

    private SimpleCacheSpan(String str, long j, long j2, long j3, @Nullable File file) {
        super(str, j, j2, j3, file);
    }

    /* renamed from: a */
    public SimpleCacheSpan m20489a(int i) {
        Assertions.m20400b(this.f18130d);
        long currentTimeMillis = System.currentTimeMillis();
        return new SimpleCacheSpan(this.f18127a, this.f18128b, this.f18129c, currentTimeMillis, m20488a(this.f18131e.getParentFile(), i, this.f18128b, currentTimeMillis));
    }
}
