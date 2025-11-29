package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SimpleCacheSpan.java */
/* loaded from: classes.dex */
public final class p extends d {
    private static final String u0 = ".v3.exo";
    private static final Pattern v0 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    private static final Pattern w0 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    private static final Pattern x0 = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private p(String str, long j, long j2, long j3, @Nullable File file) {
        super(str, j, j2, j3, file);
    }

    public static File a(File file, int i, long j, long j2) {
        return new File(file, i + "." + j + "." + j2 + u0);
    }

    public static p b(String str, long j) {
        return new p(str, j, -1L, C.f4435b, null);
    }

    public static p a(String str, long j) {
        return new p(str, j, -1L, C.f4435b, null);
    }

    @Nullable
    private static File b(File file, g gVar) {
        String str;
        String name = file.getName();
        Matcher matcher = w0.matcher(name);
        if (matcher.matches()) {
            str = b0.m(matcher.group(1));
            if (str == null) {
                return null;
            }
        } else {
            matcher = v0.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            str = matcher.group(1);
        }
        File a2 = a(file.getParentFile(), gVar.a(str), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (!file.renameTo(a2)) {
            return null;
        }
        return a2;
    }

    public static p a(String str, long j, long j2) {
        return new p(str, j, j2, C.f4435b, null);
    }

    @Nullable
    public static p a(File file, g gVar) {
        String name = file.getName();
        if (!name.endsWith(u0)) {
            file = b(file, gVar);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        Matcher matcher = x0.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file.length();
        String a2 = gVar.a(Integer.parseInt(matcher.group(1)));
        if (a2 == null) {
            return null;
        }
        return new p(a2, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file);
    }

    public p a(int i) {
        a.b(this.r0);
        long currentTimeMillis = System.currentTimeMillis();
        return new p(this.o0, this.p0, this.q0, currentTimeMillis, a(this.s0.getParentFile(), i, this.p0, currentTimeMillis));
    }
}
