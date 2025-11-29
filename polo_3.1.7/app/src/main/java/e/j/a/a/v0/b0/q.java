package e.j.a.a.v0.b0;

import android.support.annotation.Nullable;
import com.amazonaws.services.s3.model.InstructionFileId;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: SimpleCacheSpan.java */
/* loaded from: classes.dex */
public final class q extends g {

    /* renamed from: h  reason: collision with root package name */
    public static final Pattern f10733h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: i  reason: collision with root package name */
    public static final Pattern f10734i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    public static final Pattern j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public q(String str, long j2, long j3, long j4, @Nullable File file) {
        super(str, j2, j3, j4, file);
    }

    public static File a(File file, int i2, long j2, long j3) {
        return new File(file, i2 + InstructionFileId.DOT + j2 + InstructionFileId.DOT + j3 + ".v3.exo");
    }

    public static q b(String str, long j2) {
        return new q(str, j2, -1L, -9223372036854775807L, null);
    }

    public static q a(String str, long j2) {
        return new q(str, j2, -1L, -9223372036854775807L, null);
    }

    @Nullable
    public static File b(File file, j jVar) {
        String str;
        String name = file.getName();
        Matcher matcher = f10734i.matcher(name);
        if (matcher.matches()) {
            str = i0.l(matcher.group(1));
            if (str == null) {
                return null;
            }
        } else {
            matcher = f10733h.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            str = matcher.group(1);
        }
        File a2 = a(file.getParentFile(), jVar.b(str), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (!file.renameTo(a2)) {
            return null;
        }
        return a2;
    }

    public static q a(String str, long j2, long j3) {
        return new q(str, j2, j3, -9223372036854775807L, null);
    }

    @Nullable
    public static q a(File file, j jVar) {
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = b(file, jVar);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        Matcher matcher = j.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file.length();
        String a2 = jVar.a(Integer.parseInt(matcher.group(1)));
        if (a2 == null) {
            return null;
        }
        return new q(a2, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file);
    }

    public q a(int i2) {
        e.b(this.f10697e);
        long currentTimeMillis = System.currentTimeMillis();
        return new q(this.f10694b, this.f10695c, this.f10696d, currentTimeMillis, a(this.f10698f.getParentFile(), i2, this.f10695c, currentTimeMillis));
    }
}
