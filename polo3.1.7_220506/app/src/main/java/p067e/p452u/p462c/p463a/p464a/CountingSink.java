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
    */
    public final void m944b() {
        boolean z;
        if (this.f20400e != null) {
            long j = this.f20397b;
            long j2 = j - this.f20399d;
            if (j2 <= 51200) {
                long j3 = this.f20398c;
                if (j2 * 10 <= j3 && j != j3) {
                    z = false;
                    if (!z) {
                        long j4 = this.f20397b;
                        this.f20399d = j4;
                        this.f20400e.onProgress(j4, this.f20398c);
                        return;
                    }
                    return;
                }
            }
            z = true;
            if (!z) {
            }
        }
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
