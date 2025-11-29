package com.p331ta.utdid2.device;

import android.content.Context;
import com.p331ta.utdid2.p332a.p333a.C6794e;
import com.p331ta.utdid2.p332a.p333a.C6798g;
import java.util.zip.Adler32;

/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes2.dex */
public class C6810b {

    /* renamed from: a */
    private static C6809a f34390a;

    /* renamed from: d */
    static final Object f34391d = new Object();

    /* renamed from: a */
    static long m4796a(C6809a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format("%s%s%s%s%s", aVar.m4798f(), aVar.getDeviceId(), Long.valueOf(aVar.m4806a()), aVar.getImsi(), aVar.m4800e());
        if (C6798g.m4857a(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    /* renamed from: a */
    private static C6809a m4797a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f34391d) {
            String value = C6811c.m4794a(context).getValue();
            if (C6798g.m4857a(value)) {
                return null;
            }
            if (value.endsWith("\n")) {
                value = value.substring(0, value.length() - 1);
            }
            C6809a aVar = new C6809a();
            long currentTimeMillis = System.currentTimeMillis();
            String a = C6794e.m4866a(context);
            String c = C6794e.m4862c(context);
            aVar.m4801d(a);
            aVar.m4803b(a);
            aVar.m4804b(currentTimeMillis);
            aVar.m4802c(c);
            aVar.m4799e(value);
            aVar.m4805a(m4796a(aVar));
            return aVar;
        }
    }

    /* renamed from: b */
    public static synchronized C6809a m4795b(Context context) {
        synchronized (C6810b.class) {
            if (f34390a != null) {
                return f34390a;
            } else if (context == null) {
                return null;
            } else {
                C6809a a = m4797a(context);
                f34390a = a;
                return a;
            }
        }
    }
}
