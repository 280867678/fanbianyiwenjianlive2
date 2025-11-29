package g.k0.g;

import h.c;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* compiled from: FileOperator.java */
/* loaded from: classes.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    private final FileChannel f11947a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(FileChannel fileChannel) {
        this.f11947a = fileChannel;
    }

    public void a(long j2, c cVar, long j3) throws IOException {
        if (j3 >= 0) {
            while (j3 > 0) {
                long transferTo = this.f11947a.transferTo(j2, j3, cVar);
                j2 += transferTo;
                j3 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public void b(long j2, c cVar, long j3) throws IOException {
        if (j3 < 0 || j3 > cVar.A()) {
            throw new IndexOutOfBoundsException();
        }
        long j4 = j2;
        long j5 = j3;
        while (j5 > 0) {
            long transferFrom = this.f11947a.transferFrom(cVar, j4, j5);
            j4 += transferFrom;
            j5 -= transferFrom;
        }
    }
}
