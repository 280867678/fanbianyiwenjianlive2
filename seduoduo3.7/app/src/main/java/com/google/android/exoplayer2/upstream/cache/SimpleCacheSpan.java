package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class SimpleCacheSpan extends CacheSpan {

    /* renamed from: g */
    public static final Pattern f19417g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: h */
    public static final Pattern f19418h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: i */
    public static final Pattern f19419i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public SimpleCacheSpan(String str, long j, long j2, long j3, @Nullable File file) {
        super(str, j, j2, j3, file);
    }

    /* renamed from: a */
    public static File m25732a(File file, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder(60);
        sb.append(i);
        sb.append(".");
        sb.append(j);
        sb.append(".");
        sb.append(j2);
        sb.append(".v3.exo");
        return new File(file, sb.toString());
    }

    /* renamed from: a */
    public static SimpleCacheSpan m25727a(String str, long j) {
        return new SimpleCacheSpan(str, j, -1L, -9223372036854775807L, null);
    }

    /* renamed from: a */
    public static SimpleCacheSpan m25726a(String str, long j, long j2) {
        return new SimpleCacheSpan(str, j, j2, -9223372036854775807L, null);
    }

    @Nullable
    /* renamed from: a */
    public static SimpleCacheSpan m25729a(File file, long j, CachedContentIndex cachedContentIndex) {
        return m25730a(file, j, -9223372036854775807L, cachedContentIndex);
    }

    @Nullable
    /* renamed from: a */
    public static SimpleCacheSpan m25730a(File file, long j, long j2, CachedContentIndex cachedContentIndex) {
        File file2;
        long j3;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            File a = m25728a(file, cachedContentIndex);
            if (a == null) {
                return null;
            }
            file2 = a;
            name = a.getName();
        } else {
            file2 = file;
        }
        Matcher matcher = f19419i.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        Assertions.m25717a(group);
        String a2 = cachedContentIndex.m25834a(Integer.parseInt(group));
        if (a2 == null) {
            return null;
        }
        long length = j == -1 ? file2.length() : j;
        if (length == 0) {
            return null;
        }
        String group2 = matcher.group(2);
        Assertions.m25717a(group2);
        long parseLong = Long.parseLong(group2);
        if (j2 == -9223372036854775807L) {
            String group3 = matcher.group(3);
            Assertions.m25717a(group3);
            j3 = Long.parseLong(group3);
        } else {
            j3 = j2;
        }
        return new SimpleCacheSpan(a2, parseLong, length, j3, file2);
    }

    @Nullable
    /* renamed from: a */
    public static File m25728a(File file, CachedContentIndex cachedContentIndex) {
        String str;
        String name = file.getName();
        Matcher matcher = f19418h.matcher(name);
        if (matcher.matches()) {
            String group = matcher.group(1);
            Assertions.m25717a(group);
            str = Util.m25262k(group);
        } else {
            matcher = f19417g.matcher(name);
            if (matcher.matches()) {
                String group2 = matcher.group(1);
                Assertions.m25717a(group2);
                str = group2;
            } else {
                str = null;
            }
        }
        if (str == null) {
            return null;
        }
        File parentFile = file.getParentFile();
        Assertions.m25712b(parentFile);
        int b = cachedContentIndex.m25824b(str);
        String group3 = matcher.group(2);
        Assertions.m25717a(group3);
        long parseLong = Long.parseLong(group3);
        String group4 = matcher.group(3);
        Assertions.m25717a(group4);
        File a = m25732a(parentFile, b, parseLong, Long.parseLong(group4));
        if (!file.renameTo(a)) {
            return null;
        }
        return a;
    }

    /* renamed from: a */
    public SimpleCacheSpan m25731a(File file, long j) {
        Assertions.m25710b(this.f19353d);
        return new SimpleCacheSpan(this.f19350a, this.f19351b, this.f19352c, j, file);
    }
}
