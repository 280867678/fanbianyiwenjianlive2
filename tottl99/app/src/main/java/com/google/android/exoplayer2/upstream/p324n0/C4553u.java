package com.google.android.exoplayer2.upstream.p324n0;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.upstream.n0.u */
/* loaded from: classes.dex */
public final class C4553u extends C4539l {

    /* renamed from: g */
    private static final Pattern f17518g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: h */
    private static final Pattern f17519h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: i */
    private static final Pattern f17520i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private C4553u(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    /* renamed from: e */
    public static C4553u m19731e(File file, long j, long j2, C4542n c4542n) {
        File file2;
        String mo15826k;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            File m19736j = m19736j(file, c4542n);
            if (m19736j == null) {
                return null;
            }
            file2 = m19736j;
            name = m19736j.getName();
        } else {
            file2 = file;
        }
        Matcher matcher = f17520i.matcher(name);
        if (matcher.matches() && (mo15826k = c4542n.mo15826k(Integer.parseInt((String) C2427f.m11766e(matcher.group(1))))) != null) {
            long length = j == -1 ? file2.length() : j;
            if (length == 0) {
                return null;
            }
            return new C4553u(mo15826k, Long.parseLong((String) C2427f.m11766e(matcher.group(2))), length, j2 == -9223372036854775807L ? Long.parseLong((String) C2427f.m11766e(matcher.group(3))) : j2, file2);
        }
        return null;
    }

    /* renamed from: f */
    public static C4553u m19732f(File file, long j, C4542n c4542n) {
        return m19731e(file, j, -9223372036854775807L, c4542n);
    }

    /* renamed from: g */
    public static C4553u m19733g(String str, long j, long j2) {
        return new C4553u(str, j, j2, -9223372036854775807L, null);
    }

    /* renamed from: h */
    public static C4553u m19734h(String str, long j) {
        return new C4553u(str, j, -1L, -9223372036854775807L, null);
    }

    /* renamed from: i */
    public static File m19735i(File file, int i, long j, long j2) {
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
    private static File m19736j(File file, C4542n c4542n) {
        String str;
        String name = file.getName();
        Matcher matcher = f17519h.matcher(name);
        if (matcher.matches()) {
            str = C2458p0.m11943Y0((String) C2427f.m11766e(matcher.group(1)));
        } else {
            matcher = f17518g.matcher(name);
            str = matcher.matches() ? (String) C2427f.m11766e(matcher.group(1)) : null;
        }
        if (str == null) {
            return null;
        }
        File m19735i = m19735i((File) C2427f.m11769h(file.getParentFile()), c4542n.mo15822f(str), Long.parseLong((String) C2427f.m11766e(matcher.group(2))), Long.parseLong((String) C2427f.m11766e(matcher.group(3))));
        if (file.renameTo(m19735i)) {
            return m19735i;
        }
        return null;
    }

    /* renamed from: d */
    public C4553u mo15854d(File file, long j) {
        C2427f.m11767f(this.f17468d);
        return new C4553u(this.f17465a, this.f17466b, this.f17467c, j, file);
    }
}
