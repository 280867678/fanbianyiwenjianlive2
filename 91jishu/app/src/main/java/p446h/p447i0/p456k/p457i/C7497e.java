package p446h.p447i0.p456k.p457i;

import java.util.logging.Level;
import java.util.logging.LogRecord;

/* renamed from: h.i0.k.i.e */
/* loaded from: classes2.dex */
public final class C7497e {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final int m895b(LogRecord logRecord) {
        if (logRecord.getLevel().intValue() > Level.INFO.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == Level.INFO.intValue() ? 4 : 3;
    }
}
