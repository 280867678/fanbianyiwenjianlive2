package com.p302ta.utdid2.device;

import android.content.Context;
import com.p302ta.utdid2.p303a.p304a.C5722e;
import com.p302ta.utdid2.p303a.p304a.C5726g;
import java.util.zip.Adler32;

/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes2.dex */
public class C5738b {

    /* renamed from: a */
    private static C5737a f30757a;

    /* renamed from: d */
    static final Object f30758d = new Object();

    /* renamed from: a */
    static long m4880a(C5737a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format("%s%s%s%s%s", aVar.m4882f(), aVar.getDeviceId(), Long.valueOf(aVar.m4890a()), aVar.getImsi(), aVar.m4884e());
        if (C5726g.m4941a(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    /* renamed from: a */
    private static C5737a m4881a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f30758d) {
            String value = C5739c.m4878a(context).getValue();
            if (C5726g.m4941a(value)) {
                return null;
            }
            if (value.endsWith("\n")) {
                value = value.substring(0, value.length() - 1);
            }
            C5737a aVar = new C5737a();
            long currentTimeMillis = System.currentTimeMillis();
            String a = C5722e.m4950a(context);
            String c = C5722e.m4946c(context);
            aVar.m4885d(a);
            aVar.m4887b(a);
            aVar.m4888b(currentTimeMillis);
            aVar.m4886c(c);
            aVar.m4883e(value);
            aVar.m4889a(m4880a(aVar));
            return aVar;
        }
    }

    /* renamed from: b */
    public static synchronized C5737a m4879b(Context context) {
        synchronized (C5738b.class) {
            if (f30757a != null) {
                return f30757a;
            } else if (context == null) {
                return null;
            } else {
                C5737a a = m4881a(context);
                f30757a = a;
                return a;
            }
        }
    }
}
