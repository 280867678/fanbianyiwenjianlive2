package e.j0.k.i;

import android.util.Log;
import b.b.a.a.a;
import d.m.e;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* loaded from: classes.dex */
public final class d extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public static final d f3351a = new d();

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        int min;
        d.j.b.d.d(logRecord, "record");
        c cVar = c.f3350c;
        String loggerName = logRecord.getLoggerName();
        d.j.b.d.c(loggerName, "record.loggerName");
        int i = logRecord.getLevel().intValue() > Level.INFO.intValue() ? 5 : logRecord.getLevel().intValue() == Level.INFO.intValue() ? 4 : 3;
        String message = logRecord.getMessage();
        d.j.b.d.c(message, "record.message");
        Throwable thrown = logRecord.getThrown();
        d.j.b.d.d(loggerName, "loggerName");
        d.j.b.d.d(message, "message");
        String str = c.f3349b.get(loggerName);
        if (str == null) {
            str = a.T(loggerName, 23);
        }
        if (Log.isLoggable(str, i)) {
            if (thrown != null) {
                message = message + "\n" + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i2 = 0;
            while (i2 < length) {
                int i3 = e.i(message, '\n', i2, false, 4);
                if (i3 == -1) {
                    i3 = length;
                }
                while (true) {
                    min = Math.min(i3, i2 + 4000);
                    String substring = message.substring(i2, min);
                    d.j.b.d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i, str, substring);
                    if (min >= i3) {
                        break;
                    }
                    i2 = min;
                }
                i2 = min + 1;
            }
        }
    }
}
