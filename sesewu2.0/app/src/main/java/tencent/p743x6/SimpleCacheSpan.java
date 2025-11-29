package tencent.p743x6;

import java.io.File;
import java.util.regex.Pattern;

/* renamed from: tencent.x6.s */
/* loaded from: classes.dex */
public final class SimpleCacheSpan extends CacheSpan {

    /* renamed from: g */
    public static final Pattern f25317g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: h */
    public static final Pattern f25318h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: i */
    public static final Pattern f25319i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public SimpleCacheSpan(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d1, code lost:
        if (r16.renameTo(r1) == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p743x6.SimpleCacheSpan m1277b(java.io.File r16, long r17, long r19, tencent.p743x6.CachedContentIndex r21) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p743x6.SimpleCacheSpan.m1277b(java.io.File, long, long, tencent.x6.l):tencent.x6.s");
    }

    /* renamed from: f */
    public static File m1276f(File file, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder(60);
        sb.append(i);
        sb.append(".");
        sb.append(j);
        sb.append(".");
        sb.append(j2);
        sb.append(".v3.exo");
        return new File(file, sb.toString());
    }
}
