package com.google.android.exoplayer2.upstream.p328n0;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.upstream.n0.u */
/* loaded from: classes.dex */
public final class C4648u extends C4634l {

    /* renamed from: g */
    private static final Pattern f17704g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: h */
    private static final Pattern f17705h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: i */
    private static final Pattern f17706i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private C4648u(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    /* renamed from: e */
    public static C4648u m11943e(File file, long j, long j2, C4637n c4637n) {
        File file2;
        String m12035k;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            File m11938j = m11938j(file, c4637n);
            if (m11938j == null) {
                return null;
            }
            file2 = m11938j;
            name = m11938j.getName();
        } else {
            file2 = file;
        }
        Matcher matcher = f17706i.matcher(name);
        if (matcher.matches() && (m12035k = c4637n.m12035k(Integer.parseInt((String) C2469f.m18567e(matcher.group(1))))) != null) {
            long length = j == -1 ? file2.length() : j;
            if (length == 0) {
                return null;
            }
            return new C4648u(m12035k, Long.parseLong((String) C2469f.m18567e(matcher.group(2))), length, j2 == -9223372036854775807L ? Long.parseLong((String) C2469f.m18567e(matcher.group(3))) : j2, file2);
        }
        return null;
    }

    /* renamed from: f */
    public static C4648u m11942f(File file, long j, C4637n c4637n) {
        return m11943e(file, j, -9223372036854775807L, c4637n);
    }

    /* renamed from: g */
    public static C4648u m11941g(String str, long j, long j2) {
        return new C4648u(str, j, j2, -9223372036854775807L, null);
    }

    /* renamed from: h */
    public static C4648u m11940h(String str, long j) {
        return new C4648u(str, j, -1L, -9223372036854775807L, null);
    }

    /* renamed from: i */
    public static File m11939i(File file, int i, long j, long j2) {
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
    private static File m11938j(File file, C4637n c4637n) {
        String str;
        String name = file.getName();
        Matcher matcher = f17705h.matcher(name);
        if (matcher.matches()) {
            str = C2500p0.m18413Y0((String) C2469f.m18567e(matcher.group(1)));
        } else {
            matcher = f17704g.matcher(name);
            str = matcher.matches() ? (String) C2469f.m18567e(matcher.group(1)) : null;
        }
        if (str == null) {
            return null;
        }
        File m11939i = m11939i((File) C2469f.m18564h(file.getParentFile()), c4637n.m12040f(str), Long.parseLong((String) C2469f.m18567e(matcher.group(2))), Long.parseLong((String) C2469f.m18567e(matcher.group(3))));
        if (file.renameTo(m11939i)) {
            return m11939i;
        }
        return null;
    }

    /* renamed from: d */
    public C4648u m11944d(File file, long j) {
        C2469f.m18566f(this.f17654d);
        return new C4648u(this.f17651a, this.f17652b, this.f17653c, j, file);
    }
}
