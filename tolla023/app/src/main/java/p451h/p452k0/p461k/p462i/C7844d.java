package p451h.p452k0.p461k.p462i;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.k0.k.i.d */
/* loaded from: classes2.dex */
public final class C7844d extends Handler {

    /* renamed from: a */
    public static final C7844d f30852a = new C7844d();

    private C7844d() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        int m995b;
        C7603l.m1980e(logRecord, "record");
        C7843c c7843c = C7843c.f30851c;
        String loggerName = logRecord.getLoggerName();
        C7603l.m1981d(loggerName, "record.loggerName");
        m995b = C7845e.m995b(logRecord);
        String message = logRecord.getMessage();
        C7603l.m1981d(message, "record.message");
        c7843c.m1000a(loggerName, m995b, message, logRecord.getThrown());
    }
}
