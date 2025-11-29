package okhttp3.internal.p348b;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.C7593c;

/* renamed from: okhttp3.internal.b.a */
/* loaded from: classes2.dex */
final class FileOperator {

    /* renamed from: a */
    private final FileChannel f36725a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileOperator(FileChannel fileChannel) {
        this.f36725a = fileChannel;
    }

    /* renamed from: a */
    public void m1654a(long j, C7593c cVar, long j2) throws IOException {
        if (j2 < 0 || j2 > cVar.m777b()) {
            throw new IndexOutOfBoundsException();
        }
        long j3 = j;
        long j4 = j2;
        while (j4 > 0) {
            long transferFrom = this.f36725a.transferFrom(cVar, j3, j4);
            j3 += transferFrom;
            j4 -= transferFrom;
        }
    }

    /* renamed from: b */
    public void m1653b(long j, C7593c cVar, long j2) throws IOException {
        if (j2 >= 0) {
            while (j2 > 0) {
                long transferTo = this.f36725a.transferTo(j, j2, cVar);
                j += transferTo;
                j2 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
