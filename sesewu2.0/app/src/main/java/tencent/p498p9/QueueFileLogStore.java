package tencent.p498p9;

import java.io.InputStream;
import tencent.p498p9.QueueFile;

/* renamed from: tencent.p9.f */
/* loaded from: classes.dex */
public class QueueFileLogStore implements QueueFile.AbstractC4305d {

    /* renamed from: a */
    public final /* synthetic */ byte[] f17172a;

    /* renamed from: b */
    public final /* synthetic */ int[] f17173b;

    public QueueFileLogStore(C4306g gVar, byte[] bArr, int[] iArr) {
        this.f17172a = bArr;
        this.f17173b = iArr;
    }

    @Override // tencent.p498p9.QueueFile.AbstractC4305d
    /* renamed from: a */
    public void mo4917a(InputStream inputStream, int i) {
        try {
            inputStream.read(this.f17172a, this.f17173b[0], i);
            int[] iArr = this.f17173b;
            iArr[0] = iArr[0] + i;
        } finally {
            inputStream.close();
        }
    }
}
