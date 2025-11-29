package com.tencent.beacon.p029b;

import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.StringUtil;
import com.tencent.beacon.p034c.DefaultStrategy;
import com.tencent.qmsp.sdk.p057u.C3633U;
import p067e.p119e.p120a.p121a.p123d.p124c.C4294k;

/* renamed from: com.tencent.beacon.b.a */
/* loaded from: classes2.dex */
public class BeaconIdJNI {

    /* renamed from: a */
    public static boolean f9892a = false;

    /* renamed from: a */
    public static synchronized String m12884a(int i) {
        String[] strArr;
        synchronized (BeaconIdJNI.class) {
            if (!DefaultStrategy.m12744a().m12734e()) {
                return "";
            }
            try {
                strArr = C3633U.m12000c(i);
            } catch (Throwable unused) {
                strArr = C3633U.m12000c(i);
            }
            if (strArr == null) {
                if (!f9892a) {
                    AttaReport.m13056b().m13060a("501", "[beaconId] jni execute error or load so fail!");
                    f9892a = true;
                }
                return "";
            }
            StringUtil.m12886a(strArr);
            for (int i2 = 0; i2 < strArr.length; i2++) {
                strArr[i2] = StringUtil.m12887a(strArr[i2]);
            }
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < strArr.length; i3++) {
                if (i3 >= 9) {
                    sb.append(C4294k.f13136d);
                    sb.append(i3 + 2);
                    sb.append(":");
                    sb.append(strArr[i3]);
                    sb.append(";");
                } else {
                    sb.append(C4294k.f13136d);
                    sb.append(i3 + 1);
                    sb.append(":");
                    sb.append(strArr[i3]);
                    sb.append(";");
                }
            }
            sb.append("k10:");
            sb.append(1);
            ELog.m12909a("[BeaconId] %s", sb);
            return sb.toString();
        }
    }
}
