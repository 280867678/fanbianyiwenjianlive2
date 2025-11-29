package p448h.p449i0.p458k.p459i;

import java.util.logging.Level;
import java.util.logging.LogRecord;

/* renamed from: h.i0.k.i.e */
/* loaded from: classes2.dex */
public final class C7470e {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final int m31746b(LogRecord logRecord) {
        if (logRecord.getLevel().intValue() > Level.INFO.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == Level.INFO.intValue() ? 4 : 3;
    }
}
