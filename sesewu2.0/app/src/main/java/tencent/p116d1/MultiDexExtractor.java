package tencent.p116d1;

import java.io.File;
import java.io.FileFilter;

/* renamed from: tencent.d1.b */
/* loaded from: classes.dex */
public class MultiDexExtractor implements FileFilter {
    public MultiDexExtractor(C1466c cVar) {
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        return !file.getName().equals("MultiDex.lock");
    }
}
