package p067e.p170j.p171a.p172a.p217v0.p218b0;

import android.support.annotation.Nullable;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.v0.b0.q */
/* loaded from: classes.dex */
public final class SimpleCacheSpan extends CacheSpan {

    /* renamed from: h */
    public static final Pattern f16277h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: i */
    public static final Pattern f16278i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: j */
    public static final Pattern f16279j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public SimpleCacheSpan(String str, long j, long j2, long j3, @Nullable File file) {
        super(str, j, j2, j3, file);
    }

    /* renamed from: a */
    public static File m6477a(File file, int i, long j, long j2) {
        return new File(file, i + InstructionFileId.DOT + j + InstructionFileId.DOT + j2 + ".v3.exo");
    }

    /* renamed from: b */
    public static SimpleCacheSpan m6472b(String str, long j) {
        return new SimpleCacheSpan(str, j, -1L, -9223372036854775807L, null);
    }

    /* renamed from: a */
    public static SimpleCacheSpan m6475a(String str, long j) {
        return new SimpleCacheSpan(str, j, -1L, -9223372036854775807L, null);
    }

    @Nullable
    /* renamed from: b */
    public static File m6473b(File file, CachedContentIndex jVar) {
        String str;
        String name = file.getName();
        Matcher matcher = f16278i.matcher(name);
        if (matcher.matches()) {
            str = C4643i0.m6217l(matcher.group(1));
            if (str == null) {
                return null;
            }
        } else {
            matcher = f16277h.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            str = matcher.group(1);
        }
        File a = m6477a(file.getParentFile(), jVar.m6544b(str), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (!file.renameTo(a)) {
            return null;
        }
        return a;
    }

    /* renamed from: a */
    public static SimpleCacheSpan m6474a(String str, long j, long j2) {
        return new SimpleCacheSpan(str, j, j2, -9223372036854775807L, null);
    }

    @Nullable
    /* renamed from: a */
    public static SimpleCacheSpan m6476a(File file, CachedContentIndex jVar) {
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = m6473b(file, jVar);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        Matcher matcher = f16279j.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file.length();
        String a = jVar.m6550a(Integer.parseInt(matcher.group(1)));
        if (a == null) {
            return null;
        }
        return new SimpleCacheSpan(a, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file);
    }

    /* renamed from: a */
    public SimpleCacheSpan m6478a(int i) {
        Assertions.m6341b(this.f16241e);
        long currentTimeMillis = System.currentTimeMillis();
        return new SimpleCacheSpan(this.f16238b, this.f16239c, this.f16240d, currentTimeMillis, m6477a(this.f16242f.getParentFile(), i, this.f16239c, currentTimeMillis));
    }
}
