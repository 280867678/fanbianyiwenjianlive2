package com.p122ta.utdid2.device;

import android.content.Context;
import com.p122ta.utdid2.p123a.p124a.C8424e;
import com.p122ta.utdid2.p123a.p124a.C8428g;
import com.seven.movie.common.utils.IOUtils;
import java.util.zip.Adler32;

/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes12.dex */
public class C8440b {

    /* renamed from: a */
    private static C8439a f3313a;

    /* renamed from: d */
    static final Object f3314d = new Object();

    /* renamed from: a */
    static long m1222a(C8439a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format("%s%s%s%s%s", aVar.m1224f(), aVar.getDeviceId(), Long.valueOf(aVar.m1232a()), aVar.getImsi(), aVar.m1226e());
        if (C8428g.m1283a(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    /* renamed from: a */
    private static C8439a m1223a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f3314d) {
            String value = C8441c.m1220a(context).getValue();
            if (C8428g.m1283a(value)) {
                return null;
            }
            if (value.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                value = value.substring(0, value.length() - 1);
            }
            C8439a aVar = new C8439a();
            long currentTimeMillis = System.currentTimeMillis();
            String a = C8424e.m1292a(context);
            String c = C8424e.m1288c(context);
            aVar.m1227d(a);
            aVar.m1229b(a);
            aVar.m1230b(currentTimeMillis);
            aVar.m1228c(c);
            aVar.m1225e(value);
            aVar.m1231a(m1222a(aVar));
            return aVar;
        }
    }

    /* renamed from: b */
    public static synchronized C8439a m1221b(Context context) {
        synchronized (C8440b.class) {
            if (f3313a != null) {
                return f3313a;
            } else if (context == null) {
                return null;
            } else {
                C8439a a = m1223a(context);
                f3313a = a;
                return a;
            }
        }
    }
}
