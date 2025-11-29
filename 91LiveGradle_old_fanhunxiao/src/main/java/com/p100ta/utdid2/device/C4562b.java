package com.p100ta.utdid2.device;

import android.content.Context;
import com.p100ta.utdid2.p101a.p102a.C4546e;
import com.p100ta.utdid2.p101a.p102a.C4550g;
import java.util.zip.Adler32;

/* renamed from: com.ta.utdid2.device.b */
public class C4562b {

    /* renamed from: a */
    private static C4561a f2062a;

    /* renamed from: d */
    static final Object f2063d = new Object();

    /* renamed from: a */
    static long m2274a(C4561a aVar) {
        if (aVar == null) {
            return 0;
        }
        String format = String.format("%s%s%s%s%s", aVar.mo50722f(), aVar.getDeviceId(), Long.valueOf(aVar.mo50714a()), aVar.getImsi(), aVar.mo50720e());
        if (C4550g.m2205a(format)) {
            return 0;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    /* renamed from: a */
    private static C4561a m2275a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f2063d) {
            String value = C4563c.m2277a(context).getValue();
            if (C4550g.m2205a(value)) {
                return null;
            }
            if (value.endsWith("\n")) {
                value = value.substring(0, value.length() - 1);
            }
            C4561a aVar = new C4561a();
            long currentTimeMillis = System.currentTimeMillis();
            String a = C4546e.m2196a(context);
            String c = C4546e.m2200c(context);
            aVar.mo50719d(a);
            aVar.mo50717b(a);
            aVar.mo50716b(currentTimeMillis);
            aVar.mo50718c(c);
            aVar.mo50721e(value);
            aVar.mo50715a(m2274a(aVar));
            return aVar;
        }
    }

    /* renamed from: b */
    public static synchronized C4561a m2276b(Context context) {
        synchronized (C4562b.class) {
            if (f2062a != null) {
                return f2062a;
            } else if (context == null) {
                return null;
            } else {
                C4561a a = m2275a(context);
                f2062a = a;
                return a;
            }
        }
    }
}
