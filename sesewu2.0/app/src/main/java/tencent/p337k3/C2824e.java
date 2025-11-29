package tencent.p337k3;

import java.io.File;
import java.util.Comparator;

/* compiled from: Files.java */
/* renamed from: tencent.k3.e */
/* loaded from: classes.dex */
public final class C2824e implements Comparator<File> {
    public C2824e(C2823d dVar) {
    }

    @Override // java.util.Comparator
    public int compare(File file, File file2) {
        return Long.compare(file.lastModified(), file2.lastModified());
    }
}
