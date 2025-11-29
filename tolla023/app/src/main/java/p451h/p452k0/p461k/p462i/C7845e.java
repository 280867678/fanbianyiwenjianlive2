package p451h.p452k0.p461k.p462i;

import java.util.logging.Level;
import java.util.logging.LogRecord;

/* renamed from: h.k0.k.i.e */
/* loaded from: classes2.dex */
public final class C7845e {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final int m995b(LogRecord logRecord) {
        if (logRecord.getLevel().intValue() > Level.INFO.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == Level.INFO.intValue() ? 4 : 3;
    }
}
