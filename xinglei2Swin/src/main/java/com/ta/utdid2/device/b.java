package com.ta.utdid2.device;

import android.content.Context;
import com.seven.movie.common.utils.IOUtils;
import com.ta.utdid2.a.a.e;
import com.ta.utdid2.a.a.g;
import java.util.zip.Adler32;

public class b {
    private static a a;
    static final Object d = new Object();

    static long a(a aVar) {
        if (aVar != null) {
            String format = String.format("%s%s%s%s%s", new Object[]{aVar.f(), aVar.getDeviceId(), Long.valueOf(aVar.a()), aVar.getImsi(), aVar.e()});
            if (!g.a(format)) {
                Adler32 adler32 = new Adler32();
                adler32.reset();
                adler32.update(format.getBytes());
                return adler32.getValue();
            }
        }
        return 0;
    }

    private static a a(Context context) {
        if (context != null) {
            synchronized (d) {
                String value = c.a(context).getValue();
                if (!g.a(value)) {
                    if (value.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                        value = value.substring(0, value.length() - 1);
                    }
                    a aVar = new a();
                    long currentTimeMillis = System.currentTimeMillis();
                    String a = e.a(context);
                    context = e.c(context);
                    aVar.d(a);
                    aVar.b(a);
                    aVar.b(currentTimeMillis);
                    aVar.c(context);
                    aVar.e(value);
                    aVar.a(a(aVar));
                    return aVar;
                }
            }
        }
        return null;
    }

    public static synchronized a b(Context context) {
        synchronized (b.class) {
            if (a != null) {
                context = a;
                return context;
            } else if (context != null) {
                context = a(context);
                a = context;
                return context;
            } else {
                return null;
            }
        }
    }
}
