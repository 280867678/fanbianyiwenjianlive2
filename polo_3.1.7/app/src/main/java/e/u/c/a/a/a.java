package e.u.c.a.a;

import com.tencent.qcloud.core.common.QCloudProgressListener;
import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* compiled from: CountingSink.java */
/* loaded from: classes2.dex */
public class a extends ForwardingSink {

    /* renamed from: c  reason: collision with root package name */
    public long f14137c;

    /* renamed from: e  reason: collision with root package name */
    public QCloudProgressListener f14139e;

    /* renamed from: b  reason: collision with root package name */
    public long f14136b = 0;

    /* renamed from: d  reason: collision with root package name */
    public long f14138d = 0;

    public a(Sink sink, long j, QCloudProgressListener qCloudProgressListener) {
        super(sink);
        this.f14137c = 0L;
        this.f14137c = j;
        this.f14139e = qCloudProgressListener;
    }

    public void a(long j) {
        this.f14136b += j;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r7 = this;
            com.tencent.qcloud.core.common.QCloudProgressListener r0 = r7.f14139e
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            long r0 = r7.f14136b
            long r2 = r7.f14138d
            long r2 = r0 - r2
            r4 = 51200(0xc800, double:2.5296E-319)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0023
            r4 = 10
            long r2 = r2 * r4
            long r4 = r7.f14137c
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
            long r0 = r7.f14136b
            r7.f14138d = r0
            com.tencent.qcloud.core.common.QCloudProgressListener r2 = r7.f14139e
            long r3 = r7.f14137c
            r2.onProgress(r0, r3)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.u.c.a.a.a.b():void");
    }

    @Override // okio.ForwardingSink, okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        super.write(buffer, j);
        a(j);
    }

    public long a() {
        return this.f14136b;
    }
}
