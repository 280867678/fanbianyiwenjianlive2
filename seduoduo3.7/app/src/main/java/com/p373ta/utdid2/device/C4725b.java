package com.p373ta.utdid2.device;

import android.content.Context;
import com.p373ta.utdid2.p374a.p375a.C4709e;
import com.p373ta.utdid2.p374a.p375a.C4713g;
import java.util.zip.Adler32;

/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes2.dex */
public class C4725b {

    /* renamed from: a */
    public static C4724a f33134a;

    /* renamed from: d */
    public static final Object f33135d = new Object();

    /* renamed from: a */
    public static long m8240a(C4724a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format("%s%s%s%s%s", aVar.m8242f(), aVar.getDeviceId(), Long.valueOf(aVar.m8250a()), aVar.getImsi(), aVar.m8244e());
        if (C4713g.m8301a(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    /* renamed from: b */
    public static synchronized C4724a m8239b(Context context) {
        synchronized (C4725b.class) {
            if (f33134a != null) {
                return f33134a;
            } else if (context == null) {
                return null;
            } else {
                C4724a a = m8241a(context);
                f33134a = a;
                return a;
            }
        }
    }

    /* renamed from: a */
    public static C4724a m8241a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f33135d) {
            String value = C4726c.m8238a(context).getValue();
            if (C4713g.m8301a(value)) {
                return null;
            }
            if (value.endsWith("\n")) {
                value = value.substring(0, value.length() - 1);
            }
            C4724a aVar = new C4724a();
            long currentTimeMillis = System.currentTimeMillis();
            String a = C4709e.m8310a(context);
            String c = C4709e.m8306c(context);
            aVar.m8245d(a);
            aVar.m8247b(a);
            aVar.m8248b(currentTimeMillis);
            aVar.m8246c(c);
            aVar.m8243e(value);
            aVar.m8249a(m8240a(aVar));
            return aVar;
        }
    }
}
