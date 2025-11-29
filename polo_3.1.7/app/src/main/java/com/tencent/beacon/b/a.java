package com.tencent.beacon.b;

import com.tencent.beacon.a.b.d;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.a.e.f;
import com.tencent.beacon.c.b;
import com.tencent.qmsp.sdk.u.U;
import e.e.a.a.d.c.k;

/* compiled from: BeaconIdJNI.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f5984a = false;

    public static synchronized String a(int i2) {
        String[] strArr;
        synchronized (a.class) {
            if (!b.a().e()) {
                return "";
            }
            try {
                strArr = U.c(i2);
            } catch (Throwable unused) {
                strArr = U.c(i2);
            }
            if (strArr == null) {
                if (!f5984a) {
                    d.b().a("501", "[beaconId] jni execute error or load so fail!");
                    f5984a = true;
                }
                return "";
            }
            f.a(strArr);
            for (int i3 = 0; i3 < strArr.length; i3++) {
                strArr[i3] = f.a(strArr[i3]);
            }
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < strArr.length; i4++) {
                if (i4 >= 9) {
                    sb.append(k.f8667d);
                    sb.append(i4 + 2);
                    sb.append(":");
                    sb.append(strArr[i4]);
                    sb.append(";");
                } else {
                    sb.append(k.f8667d);
                    sb.append(i4 + 1);
                    sb.append(":");
                    sb.append(strArr[i4]);
                    sb.append(";");
                }
            }
            sb.append("k10:");
            sb.append(1);
            c.a("[BeaconId] %s", sb);
            return sb.toString();
        }
    }
}
