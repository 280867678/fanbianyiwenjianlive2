package p035l;

import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.ۦۜۖ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3056 extends DeflaterOutputStream {
    public C3056(OutputStream outputStream, int i) {
        super(outputStream, new Deflater(i, true));
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        this.def.end();
    }
}
