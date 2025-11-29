package p387l;

import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* renamed from: l.ۦۜۖ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5477 extends DeflaterOutputStream {
    public C5477(OutputStream outputStream, int i) {
        super(outputStream, new Deflater(i, true));
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        this.def.end();
    }
}
