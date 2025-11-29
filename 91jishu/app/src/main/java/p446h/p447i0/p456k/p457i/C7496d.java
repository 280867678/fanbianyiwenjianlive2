package p446h.p447i0.p456k.p457i;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.i0.k.i.d */
/* loaded from: classes2.dex */
public final class C7496d extends Handler {

    /* renamed from: a */
    public static final C7496d f30089a = new C7496d();

    private C7496d() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        int m895b;
        C7261l.m1863e(logRecord, "record");
        C7495c c7495c = C7495c.f30088c;
        String loggerName = logRecord.getLoggerName();
        C7261l.m1864d(loggerName, "record.loggerName");
        m895b = C7497e.m895b(logRecord);
        String message = logRecord.getMessage();
        C7261l.m1864d(message, "record.message");
        c7495c.m900a(loggerName, m895b, message, logRecord.getThrown());
    }
}
