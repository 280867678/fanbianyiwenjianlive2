package com.google.android.exoplayer2.upstream.cache;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.upstream.cache.q */
/* loaded from: classes4.dex */
public final class C6776q extends C6761e {

    /* renamed from: g */
    private static final String f22330g = ".v3.exo";

    /* renamed from: h */
    private static final Pattern f22331h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: i */
    private static final Pattern f22332i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: j */
    private static final Pattern f22333j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    /* renamed from: a */
    public static File m47919a(File file, int i, long j, long j2) {
        return new File(file, i + "." + j + "." + j2 + f22330g);
    }

    /* renamed from: a */
    public static C6776q m47917a(String str, long j) {
        return new C6776q(str, j, -1L, C6011c.f17743b, null);
    }

    /* renamed from: b */
    public static C6776q m47914b(String str, long j) {
        return new C6776q(str, j, -1L, C6011c.f17743b, null);
    }

    /* renamed from: a */
    public static C6776q m47916a(String str, long j, long j2) {
        return new C6776q(str, j, j2, C6011c.f17743b, null);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static C6776q m47918a(File file, C6765h hVar) {
        String name = file.getName();
        if (!name.endsWith(f22330g)) {
            file = m47915b(file, hVar);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = f22333j.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file2.length();
        String a = hVar.m48008a(Integer.parseInt(matcher.group(1)));
        if (a == null) {
            return null;
        }
        return new C6776q(a, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file2);
    }

    @AbstractC0209ag
    /* renamed from: b */
    private static File m47915b(File file, C6765h hVar) {
        String str;
        String name = file.getName();
        Matcher matcher = f22332i.matcher(name);
        if (matcher.matches()) {
            str = C6812ad.m47724m(matcher.group(1));
            if (str == null) {
                return null;
            }
        } else {
            matcher = f22331h.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            str = matcher.group(1);
        }
        File a = m47919a(file.getParentFile(), hVar.m48000c(str), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (!file.renameTo(a)) {
            return null;
        }
        return a;
    }

    private C6776q(String str, long j, long j2, long j3, @AbstractC0209ag File file) {
        super(str, j, j2, j3, file);
    }

    /* renamed from: a */
    public C6776q m47920a(int i) {
        C6808a.m47822b(this.f22270d);
        long currentTimeMillis = System.currentTimeMillis();
        return new C6776q(this.f22267a, this.f22268b, this.f22269c, currentTimeMillis, m47919a(this.f22271e.getParentFile(), i, this.f22268b, currentTimeMillis));
    }
}
