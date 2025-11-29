package tencent.p740x3;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* renamed from: tencent.x3.i2 */
/* loaded from: classes.dex */
public final class C6447i2 implements FilenameFilter {

    /* renamed from: a */
    public final /* synthetic */ Pattern f24313a;

    public C6447i2(Pattern pattern) {
        this.f24313a = pattern;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return this.f24313a.matcher(str).matches();
    }
}
