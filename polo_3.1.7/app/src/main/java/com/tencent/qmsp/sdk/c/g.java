package com.tencent.qmsp.sdk.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.tencent.qmsp.sdk.a.c;
import com.tencent.qmsp.sdk.a.f;
import com.tencent.qmsp.sdk.f.l;
import com.tencent.qmsp.sdk.u.U;

/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static SharedPreferences f6503a;

    /* renamed from: b  reason: collision with root package name */
    public static final int f6504b;

    /* loaded from: classes2.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            g.b();
        }
    }

    /* loaded from: classes2.dex */
    public static class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            g.b();
        }
    }

    static {
        int i2 = 23;
        if (Build.VERSION.SDK_INT < 23) {
            i2 = 9;
        }
        f6504b = i2;
    }

    public static void a() {
        String str;
        try {
            String[] strArr = new String[f6504b];
            f.a(10L, 0L, 0L, 0L, null, null, null, strArr);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                strArr[i2] = l.a(strArr[i2]);
                sb.append(strArr[i2]);
                sb.append(",");
                if (i2 == 0) {
                    sb2.append(String.format("k%d:", Integer.valueOf(i2 + 1)));
                    str = strArr[i2];
                } else {
                    sb2.append(String.format(";k%d:", Integer.valueOf(i2 + 1)));
                    str = strArr[i2];
                }
                sb2.append(str);
            }
            sb2.append(String.format(";k%d:", Integer.valueOf(strArr.length + 1)));
            sb2.append(U.BEACON_ID_VERSION);
            sb.append(sb2.toString());
            sb.append(",");
            sb.append(c.a(sb2.toString()));
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Java -- cbid: ");
            sb3.append(sb.toString());
            sb3.append(" bidMd5: ");
            sb3.append(c.a(sb2.toString()));
            com.tencent.qmsp.sdk.f.g.b("cbid", 0, sb3.toString());
            f.a(sb.toString(), 5);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void a(long j) {
        f.i().c().postDelayed(new b(), j);
    }

    public static void a(Context context) {
        try {
            f6503a = context.getSharedPreferences("qmsp_cbid_time", 0);
            b();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void b() {
        boolean taskStatus;
        try {
            taskStatus = e.u.d.a.a.a.getTaskStatus();
            if (!taskStatus) {
                com.tencent.qmsp.sdk.f.g.a("cbid", 1, "Cbid Task Finish！");
            } else if (f6503a != null) {
                long j = 28800000;
                if (!f.i().a(1002).booleanValue()) {
                    a(28800000L);
                    return;
                }
                long j2 = 0;
                long j3 = f6503a.getLong("cbid_last_time", 0L);
                long currentTimeMillis = System.currentTimeMillis();
                long j4 = currentTimeMillis - j3;
                if (j4 >= 0) {
                    j2 = j4;
                }
                if (j2 > 28800000) {
                    a();
                    SharedPreferences.Editor edit = f6503a.edit();
                    edit.putLong("cbid_last_time", currentTimeMillis);
                    edit.commit();
                } else {
                    j = 28800000 - j2;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("cbid rpt after: ");
                sb.append(j);
                com.tencent.qmsp.sdk.f.g.a("cbid", 1, sb.toString());
                f.i().c().postDelayed(new a(), j);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
