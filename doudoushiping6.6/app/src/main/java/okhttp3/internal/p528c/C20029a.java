package okhttp3.internal.p528c;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.C20173c;

/* renamed from: okhttp3.internal.c.a */
/* loaded from: classes.dex */
final class C20029a {

    /* renamed from: a */
    private final FileChannel f61695a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20029a(FileChannel fileChannel) {
        this.f61695a = fileChannel;
    }

    /* renamed from: a */
    public void m8301a(long j, C20173c cVar, long j2) throws IOException {
        if (j2 < 0 || j2 > cVar.m7488a()) {
            throw new IndexOutOfBoundsException();
        }
        long j3 = j;
        long j4 = j2;
        while (j4 > 0) {
            long transferFrom = this.f61695a.transferFrom(cVar, j3, j4);
            j3 += transferFrom;
            j4 -= transferFrom;
        }
    }

    /* renamed from: b */
    public void m8300b(long j, C20173c cVar, long j2) throws IOException {
        if (j2 >= 0) {
            while (j2 > 0) {
                long transferTo = this.f61695a.transferTo(j, j2, cVar);
                j += transferTo;
                j2 -= transferTo;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
