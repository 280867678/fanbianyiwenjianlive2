package com.p339ta.utdid2.device;

import android.content.Context;
import com.p339ta.utdid2.p340a.p341a.C12083e;
import com.p339ta.utdid2.p340a.p341a.C12087g;
import java.util.zip.Adler32;

/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes5.dex */
public class C12099b {

    /* renamed from: a */
    private static C12098a f41050a;

    /* renamed from: d */
    static final Object f41051d = new Object();

    /* renamed from: a */
    static long m31392a(C12098a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format("%s%s%s%s%s", aVar.m31394f(), aVar.getDeviceId(), Long.valueOf(aVar.m31402a()), aVar.getImsi(), aVar.m31396e());
        if (C12087g.m31453a(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    /* renamed from: a */
    private static C12098a m31393a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f41051d) {
            String value = C12100c.m31390a(context).getValue();
            if (C12087g.m31453a(value)) {
                return null;
            }
            if (value.endsWith("\n")) {
                value = value.substring(0, value.length() - 1);
            }
            C12098a aVar = new C12098a();
            long currentTimeMillis = System.currentTimeMillis();
            String a = C12083e.m31462a(context);
            String c = C12083e.m31458c(context);
            aVar.m31397d(a);
            aVar.m31399b(a);
            aVar.m31400b(currentTimeMillis);
            aVar.m31398c(c);
            aVar.m31395e(value);
            aVar.m31401a(m31392a(aVar));
            return aVar;
        }
    }

    /* renamed from: b */
    public static synchronized C12098a m31391b(Context context) {
        synchronized (C12099b.class) {
            if (f41050a != null) {
                return f41050a;
            } else if (context == null) {
                return null;
            } else {
                C12098a a = m31393a(context);
                f41050a = a;
                return a;
            }
        }
    }
}
