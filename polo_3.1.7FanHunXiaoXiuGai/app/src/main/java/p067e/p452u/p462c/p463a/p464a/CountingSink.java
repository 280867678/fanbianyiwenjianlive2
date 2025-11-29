package p067e.p452u.p462c.p463a.p464a;

import com.tencent.qcloud.core.common.QCloudProgressListener;
import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* renamed from: e.u.c.a.a.a */
/* loaded from: classes2.dex */
public class CountingSink extends ForwardingSink {

    /* renamed from: c */
    public long f20398c;

    /* renamed from: e */
    public QCloudProgressListener f20400e;

    /* renamed from: b */
    public long f20397b = 0;

    /* renamed from: d */
    public long f20399d = 0;

    public CountingSink(Sink sink, long j, QCloudProgressListener qCloudProgressListener) {
        super(sink);
        this.f20398c = 0L;
        this.f20398c = j;
        this.f20400e = qCloudProgressListener;
    }

    /* renamed from: a */
    public void m945a(long j) {
        this.f20397b += j;
        m944b();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m944b() {
        /*
            r7 = this;
            com.tencent.qcloud.core.common.QCloudProgressListener r0 = r7.f20400e
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            long r0 = r7.f20397b
            long r2 = r7.f20399d
            long r2 = r0 - r2
            r4 = 51200(0xc800, double:2.5296E-319)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0023
            r4 = 10
            long r2 = r2 * r4
            long r4 = r7.f20398c
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0023
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            r0 = 0
            goto L_0x0024
        L_0x0023:
            r0 = 1
        L_0x0024:
            if (r0 == 0) goto L_0x0031
            long r0 = r7.f20397b
            r7.f20399d = r0
            com.tencent.qcloud.core.common.QCloudProgressListener r2 = r7.f20400e
            long r3 = r7.f20398c
            r2.onProgress(r0, r3)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p452u.p462c.p463a.p464a.CountingSink.m944b():void");
    }

    @Override // okio.ForwardingSink, okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        super.write(buffer, j);
        m945a(j);
    }

    /* renamed from: a */
    public long m946a() {
        return this.f20397b;
    }
}
