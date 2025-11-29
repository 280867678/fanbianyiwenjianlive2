package com.tencent.qmsp.sdk.p042c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.tencent.qmsp.sdk.p040a.C3481c;
import com.tencent.qmsp.sdk.p040a.C3484f;
import com.tencent.qmsp.sdk.p045f.C3569g;
import com.tencent.qmsp.sdk.p045f.C3574l;
import com.tencent.qmsp.sdk.p057u.C3633U;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.c.g */
/* loaded from: classes2.dex */
public class C3524g {

    /* renamed from: a */
    public static SharedPreferences f10503a;

    /* renamed from: b */
    public static final int f10504b;

    /* renamed from: com.tencent.qmsp.sdk.c.g$a */
    /* loaded from: classes2.dex */
    public static class RunnableC3525a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            C3524g.m12269b();
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.c.g$b */
    /* loaded from: classes2.dex */
    public static class RunnableC3526b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            C3524g.m12269b();
        }
    }

    static {
        int i = 23;
        if (Build.VERSION.SDK_INT < 23) {
            i = 9;
        }
        f10504b = i;
    }

    /* renamed from: a */
    public static void m12272a() {
        String str;
        try {
            String[] strArr = new String[f10504b];
            C3517f.m12295a(10L, 0L, 0L, 0L, null, null, null, strArr);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (int i = 0; i < strArr.length; i++) {
                strArr[i] = C3574l.m12110a(strArr[i]);
                sb.append(strArr[i]);
                sb.append(",");
                if (i == 0) {
                    sb2.append(String.format("k%d:", Integer.valueOf(i + 1)));
                    str = strArr[i];
                } else {
                    sb2.append(String.format(";k%d:", Integer.valueOf(i + 1)));
                    str = strArr[i];
                }
                sb2.append(str);
            }
            sb2.append(String.format(";k%d:", Integer.valueOf(strArr.length + 1)));
            sb2.append(C3633U.BEACON_ID_VERSION);
            sb.append(sb2.toString());
            sb.append(",");
            sb.append(C3481c.m12387a(sb2.toString()));
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Java -- cbid: ");
            sb3.append(sb.toString());
            sb3.append(" bidMd5: ");
            sb3.append(C3481c.m12387a(sb2.toString()));
            C3569g.m12121b("cbid", 0, sb3.toString());
            C3484f.m12376a(sb.toString(), 5);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m12271a(long j) {
        C3517f.m12275i().m12285c().postDelayed(new RunnableC3526b(), j);
    }

    /* renamed from: a */
    public static void m12270a(Context context) {
        try {
            f10503a = context.getSharedPreferences("qmsp_cbid_time", 0);
            m12269b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m12269b() {
        boolean taskStatus;
        try {
            taskStatus = AbstractC6080a.getTaskStatus();
            if (!taskStatus) {
                C3569g.m12123a("cbid", 1, "Cbid Task Finish！");
            } else if (f10503a != null) {
                long j = 28800000;
                if (!C3517f.m12275i().m12298a(1002).booleanValue()) {
                    m12271a(28800000L);
                    return;
                }
                long j2 = 0;
                long j3 = f10503a.getLong("cbid_last_time", 0L);
                long currentTimeMillis = System.currentTimeMillis();
                long j4 = currentTimeMillis - j3;
                if (j4 >= 0) {
                    j2 = j4;
                }
                if (j2 > 28800000) {
                    m12272a();
                    SharedPreferences.Editor edit = f10503a.edit();
                    edit.putLong("cbid_last_time", currentTimeMillis);
                    edit.commit();
                } else {
                    j = 28800000 - j2;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("cbid rpt after: ");
                sb.append(j);
                C3569g.m12123a("cbid", 1, sb.toString());
                C3517f.m12275i().m12285c().postDelayed(new RunnableC3525a(), j);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
