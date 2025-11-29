package com.google.android.exoplayer2.upstream.p323n0;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.upstream.n0.u */
/* loaded from: classes.dex */
public final class C4575u extends C4561l {

    /* renamed from: g */
    private static final Pattern f17531g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: h */
    private static final Pattern f17532h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: i */
    private static final Pattern f17533i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private C4575u(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    /* renamed from: e */
    public static C4575u m11033e(File file, long j, long j2, C4564n c4564n) {
        File file2;
        String m11125k;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            File m11028j = m11028j(file, c4564n);
            if (m11028j == null) {
                return null;
            }
            file2 = m11028j;
            name = m11028j.getName();
        } else {
            file2 = file;
        }
        Matcher matcher = f17533i.matcher(name);
        if (matcher.matches() && (m11125k = c4564n.m11125k(Integer.parseInt((String) C2445f.m17560e(matcher.group(1))))) != null) {
            long length = j == -1 ? file2.length() : j;
            if (length == 0) {
                return null;
            }
            return new C4575u(m11125k, Long.parseLong((String) C2445f.m17560e(matcher.group(2))), length, j2 == -9223372036854775807L ? Long.parseLong((String) C2445f.m17560e(matcher.group(3))) : j2, file2);
        }
        return null;
    }

    /* renamed from: f */
    public static C4575u m11032f(File file, long j, C4564n c4564n) {
        return m11033e(file, j, -9223372036854775807L, c4564n);
    }

    /* renamed from: g */
    public static C4575u m11031g(String str, long j, long j2) {
        return new C4575u(str, j, j2, -9223372036854775807L, null);
    }

    /* renamed from: h */
    public static C4575u m11030h(String str, long j) {
        return new C4575u(str, j, -1L, -9223372036854775807L, null);
    }

    /* renamed from: i */
    public static File m11029i(File file, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder(60);
        sb.append(i);
        sb.append(".");
        sb.append(j);
        sb.append(".");
        sb.append(j2);
        sb.append(".v3.exo");
        return new File(file, sb.toString());
    }

    /* renamed from: j */
    private static File m11028j(File file, C4564n c4564n) {
        String str;
        String name = file.getName();
        Matcher matcher = f17532h.matcher(name);
        if (matcher.matches()) {
            str = C2476p0.m17406Y0((String) C2445f.m17560e(matcher.group(1)));
        } else {
            matcher = f17531g.matcher(name);
            str = matcher.matches() ? (String) C2445f.m17560e(matcher.group(1)) : null;
        }
        if (str == null) {
            return null;
        }
        File m11029i = m11029i((File) C2445f.m17557h(file.getParentFile()), c4564n.m11130f(str), Long.parseLong((String) C2445f.m17560e(matcher.group(2))), Long.parseLong((String) C2445f.m17560e(matcher.group(3))));
        if (file.renameTo(m11029i)) {
            return m11029i;
        }
        return null;
    }

    /* renamed from: d */
    public C4575u m11034d(File file, long j) {
        C2445f.m17559f(this.f17481d);
        return new C4575u(this.f17478a, this.f17479b, this.f17480c, j, file);
    }
}
