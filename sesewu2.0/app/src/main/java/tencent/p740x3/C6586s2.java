package tencent.p740x3;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* renamed from: tencent.x3.s2 */
/* loaded from: classes.dex */
public final class C6586s2 implements FilenameFilter {

    /* renamed from: a */
    public final /* synthetic */ Pattern f24621a;

    public C6586s2(Pattern pattern) {
        this.f24621a = pattern;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return this.f24621a.matcher(str).matches();
    }
}
