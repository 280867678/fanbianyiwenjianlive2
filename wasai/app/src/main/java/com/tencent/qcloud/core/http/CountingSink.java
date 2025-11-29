package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.common.QCloudProgressListener;
import java.io.IOException;
import p462d.Buffer;
import p462d.ForwardingSink;
import p462d.Sink;

/* loaded from: classes.dex */
class CountingSink extends ForwardingSink {
    private long bytesTotal;
    private QCloudProgressListener progressListener;
    private long bytesWritten = 0;
    private long recentReportBytes = 0;

    public CountingSink(Sink rVar, long j, QCloudProgressListener qCloudProgressListener) {
        super(rVar);
        this.bytesTotal = 0L;
        this.bytesTotal = j;
        this.progressListener = qCloudProgressListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void reportProgress() {
        /*
            r7 = this;
            com.tencent.qcloud.core.common.QCloudProgressListener r0 = r7.progressListener
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            long r0 = r7.bytesWritten
            long r2 = r7.recentReportBytes
            long r2 = r0 - r2
            r4 = 51200(0xc800, double:2.5296E-319)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0023
            r4 = 10
            long r2 = r2 * r4
            long r4 = r7.bytesTotal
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
            long r0 = r7.bytesWritten
            r7.recentReportBytes = r0
            com.tencent.qcloud.core.common.QCloudProgressListener r2 = r7.progressListener
            long r3 = r7.bytesTotal
            r2.onProgress(r0, r3)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.core.http.CountingSink.reportProgress():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeBytesInternal(long j) {
        this.bytesWritten += j;
        reportProgress();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getTotalTransferred() {
        return this.bytesWritten;
    }

    @Override // p462d.ForwardingSink, p462d.Sink
    public void write(Buffer cVar, long j) throws IOException {
        super.write(cVar, j);
        writeBytesInternal(j);
    }
}
