package tencent.p454nr;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import tencent.p583s1.outline;
import tencent.p670uq.C5659d;

/* compiled from: Compressor.java */
/* renamed from: tencent.nr.b */
/* loaded from: classes.dex */
public class C3557b {

    /* renamed from: a */
    public Bitmap.CompressFormat f15019a = Bitmap.CompressFormat.JPEG;

    /* renamed from: b */
    public int f15020b = 80;

    /* renamed from: c */
    public String f15021c;

    public C3557b(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getCacheDir().getPath());
        this.f15021c = outline.m3653M(sb, File.separator, "images");
    }

    /* renamed from: a */
    public File m6703a(File file, String str) {
        Throwable th;
        Bitmap.CompressFormat compressFormat = this.f15019a;
        int i = this.f15020b;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15021c);
        String M = outline.m3653M(sb, File.separator, str);
        File parentFile = new File(M).getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(M);
            try {
                C5659d.m3003a(file, 612, 816).compress(compressFormat, i, fileOutputStream2);
                fileOutputStream2.flush();
                fileOutputStream2.close();
                return new File(M);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
