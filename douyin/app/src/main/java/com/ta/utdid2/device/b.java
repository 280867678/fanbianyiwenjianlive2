package com.ta.utdid2.device;

import android.content.Context;
import com.ta.utdid2.a.a.e;
import com.ta.utdid2.a.a.g;
import java.util.zip.Adler32;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static a f9631a;

    /* renamed from: d  reason: collision with root package name */
    static final Object f9632d = new Object();

    static long a(a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format("%s%s%s%s%s", aVar.f(), aVar.getDeviceId(), Long.valueOf(aVar.a()), aVar.getImsi(), aVar.e());
        if (g.m14a(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    public static synchronized a b(Context context) {
        synchronized (b.class) {
            if (f9631a != null) {
                return f9631a;
            } else if (context == null) {
                return null;
            } else {
                a a2 = a(context);
                f9631a = a2;
                return a2;
            }
        }
    }

    private static a a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f9632d) {
            String value = c.a(context).getValue();
            if (g.m14a(value)) {
                return null;
            }
            if (value.endsWith("\n")) {
                value = value.substring(0, value.length() - 1);
            }
            a aVar = new a();
            long currentTimeMillis = System.currentTimeMillis();
            String a2 = e.a(context);
            String c2 = e.c(context);
            aVar.d(a2);
            aVar.b(a2);
            aVar.b(currentTimeMillis);
            aVar.c(c2);
            aVar.e(value);
            aVar.a(a(aVar));
            return aVar;
        }
    }
}
