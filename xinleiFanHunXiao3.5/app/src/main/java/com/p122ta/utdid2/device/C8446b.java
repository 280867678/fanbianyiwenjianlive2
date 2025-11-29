package com.p122ta.utdid2.device;

import android.content.Context;
import com.p122ta.utdid2.p123a.p124a.C8430e;
import com.p122ta.utdid2.p123a.p124a.C8434g;
import com.seven.movie.common.utils.IOUtils;
import java.util.zip.Adler32;

/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes9.dex */
public class C8446b {

    /* renamed from: a */
    private static C8445a f3311a;

    /* renamed from: d */
    static final Object f3312d = new Object();

    /* renamed from: a */
    static long m1095a(C8445a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format("%s%s%s%s%s", aVar.m1097f(), aVar.getDeviceId(), Long.valueOf(aVar.m1105a()), aVar.getImsi(), aVar.m1099e());
        if (C8434g.m1156a(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    /* renamed from: a */
    private static C8445a m1096a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f3312d) {
            String value = C8447c.m1093a(context).getValue();
            if (C8434g.m1156a(value)) {
                return null;
            }
            if (value.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                value = value.substring(0, value.length() - 1);
            }
            C8445a aVar = new C8445a();
            long currentTimeMillis = System.currentTimeMillis();
            String a = C8430e.m1165a(context);
            String c = C8430e.m1161c(context);
            aVar.m1100d(a);
            aVar.m1102b(a);
            aVar.m1103b(currentTimeMillis);
            aVar.m1101c(c);
            aVar.m1098e(value);
            aVar.m1104a(m1095a(aVar));
            return aVar;
        }
    }

    /* renamed from: b */
    public static synchronized C8445a m1094b(Context context) {
        synchronized (C8446b.class) {
            if (f3311a != null) {
                return f3311a;
            } else if (context == null) {
                return null;
            } else {
                C8445a a = m1096a(context);
                f3311a = a;
                return a;
            }
        }
    }
}
