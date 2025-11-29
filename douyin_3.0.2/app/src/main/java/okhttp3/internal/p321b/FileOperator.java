package okhttp3.internal.p321b;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.C6525c;

/* renamed from: okhttp3.internal.b.a */
/* loaded from: classes2.dex */
final class FileOperator {

    /* renamed from: a */
    private final FileChannel f33207a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileOperator(FileChannel fileChannel) {
        this.f33207a = fileChannel;
    }

    /* renamed from: a */
    public void m1654a(long j, C6525c cVar, long j2) throws IOException {
        if (j2 < 0 || j2 > cVar.m777b()) {
            throw new IndexOutOfBoundsException();
        }
        long j3 = j;
        long j4 = j2;
        while (j4 > 0) {
            long transferFrom = this.f33207a.transferFrom(cVar, j3, j4);
            j3 += transferFrom;
            j4 -= transferFrom;
        }
    }

    /* renamed from: b */
    public void m1653b(long j, C6525c cVar, long j2) throws IOException {
        if (j2 >= 0) {
            while (j2 > 0) {
                long transferTo = this.f33207a.transferTo(j, j2, cVar);
                j += transferTo;
                j2 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
