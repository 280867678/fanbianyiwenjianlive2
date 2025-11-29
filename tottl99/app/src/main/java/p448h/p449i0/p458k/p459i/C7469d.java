package p448h.p449i0.p458k.p459i;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.i0.k.i.d */
/* loaded from: classes2.dex */
public final class C7469d extends Handler {

    /* renamed from: a */
    public static final C7469d f27240a = new C7469d();

    private C7469d() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        int m31746b;
        C7234l.m30617e(logRecord, "record");
        C7468c c7468c = C7468c.f27239c;
        String loggerName = logRecord.getLoggerName();
        C7234l.m30616d(loggerName, "record.loggerName");
        m31746b = C7470e.m31746b(logRecord);
        String message = logRecord.getMessage();
        C7234l.m30616d(message, "record.message");
        c7468c.mo25778a(loggerName, m31746b, message, logRecord.getThrown());
    }
}
