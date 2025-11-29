package com.p401ta.utdid2.device;

import android.content.Context;
import com.p401ta.utdid2.p402a.p403a.C3822d;
import com.p401ta.utdid2.p402a.p403a.C3826f;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.zip.Adler32;

/* renamed from: com.ta.utdid2.device.b */
/* loaded from: classes.dex */
public class C3838b {

    /* renamed from: a */
    private static C3837a f17949a;

    /* renamed from: d */
    static final Object f17950d = new Object();

    /* renamed from: a */
    static long m6343a(C3837a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format("%s%s%s%s%s", aVar.getUtdid(), aVar.getDeviceId(), Long.valueOf(aVar.m6349a()), aVar.getImsi(), aVar.getImei());
        if (C3826f.isEmpty(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    /* renamed from: a */
    private static C3837a m6344a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f17950d) {
            String value = C3839c.m6341a(context).getValue();
            if (C3826f.isEmpty(value)) {
                return null;
            }
            if (value.endsWith(IOUtils.LINE_SEPARATOR_UNIX)) {
                value = value.substring(0, value.length() - 1);
            }
            C3837a aVar = new C3837a();
            long currentTimeMillis = System.currentTimeMillis();
            String imei = C3822d.getImei(context);
            String imsi = C3822d.getImsi(context);
            aVar.m6346b(imei);
            aVar.setImei(imei);
            aVar.m6347b(currentTimeMillis);
            aVar.setImsi(imsi);
            aVar.m6345c(value);
            aVar.m6348a(m6343a(aVar));
            return aVar;
        }
    }

    /* renamed from: b */
    public static synchronized C3837a m6342b(Context context) {
        synchronized (C3838b.class) {
            if (f17949a != null) {
                return f17949a;
            } else if (context == null) {
                return null;
            } else {
                C3837a a = m6344a(context);
                f17949a = a;
                return a;
            }
        }
    }
}
