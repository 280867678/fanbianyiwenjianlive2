package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.tencent.imsdk.BaseConstants;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.providers.C6618a;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.xiaomi.push.gq */
/* loaded from: classes2.dex */
public class C6523gq {

    /* renamed from: a */
    private static C6307al f24787a = new C6307al(true);

    /* renamed from: a */
    private static volatile int f24785a = -1;

    /* renamed from: a */
    private static long f24786a = System.currentTimeMillis();

    /* renamed from: a */
    private static final Object f24789a = new Object();

    /* renamed from: a */
    private static List<C6524a> f24791a = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    private static String f24790a = "";

    /* renamed from: a */
    private static C6618a f24788a = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.gq$a */
    /* loaded from: classes2.dex */
    public static class C6524a {

        /* renamed from: a */
        public int f24792a;

        /* renamed from: a */
        public long f24793a;

        /* renamed from: a */
        public String f24794a;

        /* renamed from: b */
        public int f24795b;

        /* renamed from: b */
        public long f24796b;

        /* renamed from: b */
        public String f24797b;

        public C6524a(String str, long j, int i, int i2, String str2, long j2) {
            this.f24794a = "";
            this.f24793a = 0L;
            this.f24792a = -1;
            this.f24795b = -1;
            this.f24797b = "";
            this.f24796b = 0L;
            this.f24794a = str;
            this.f24793a = j;
            this.f24792a = i;
            this.f24795b = i2;
            this.f24797b = str2;
            this.f24796b = j2;
        }

        /* renamed from: a */
        public boolean m1705a(C6524a aVar) {
            return TextUtils.equals(aVar.f24794a, this.f24794a) && TextUtils.equals(aVar.f24797b, this.f24797b) && aVar.f24792a == this.f24792a && aVar.f24795b == this.f24795b && Math.abs(aVar.f24793a - this.f24793a) <= 5000;
        }
    }

    /* renamed from: a */
    public static int m1717a(Context context) {
        if (f24785a == -1) {
            f24785a = m1707b(context);
        }
        return f24785a;
    }

    /* renamed from: a */
    public static int m1709a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    /* renamed from: a */
    private static long m1718a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f24786a;
            f24786a = j2;
            if (j2 - j3 > BaseConstants.DEFAULT_MSG_TIMEOUT && j > ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) {
                return j * 2;
            }
        }
        return (j * (i == 0 ? 13 : 11)) / 10;
    }

    /* renamed from: a */
    private static C6618a m1716a(Context context) {
        C6618a aVar = f24788a;
        if (aVar != null) {
            return aVar;
        }
        f24788a = new C6618a(context);
        return f24788a;
    }

    /* renamed from: a */
    private static synchronized String m1715a(Context context) {
        synchronized (C6523gq.class) {
            if (TextUtils.isEmpty(f24790a)) {
                return "";
            }
            return f24790a;
        }
    }

    /* renamed from: a */
    public static void m1714a(Context context) {
        f24785a = m1707b(context);
    }

    /* renamed from: a */
    private static void m1713a(Context context, String str, long j, boolean z, long j2) {
        int a;
        boolean isEmpty;
        if (context != null && !TextUtils.isEmpty(str) && "com.xiaomi.xmsf".equals(context.getPackageName()) && !"com.xiaomi.xmsf".equals(str) && -1 != (a = m1717a(context))) {
            synchronized (f24789a) {
                isEmpty = f24791a.isEmpty();
                m1710a(new C6524a(str, j2, a, z ? 1 : 0, a == 0 ? m1715a(context) : "", j));
            }
            if (isEmpty) {
                f24787a.m2669a(new C6525gr(context), 5000L);
            }
        }
    }

    /* renamed from: a */
    public static void m1712a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        m1713a(context, str, m1718a(m1717a(context), j, z, j2, z2), z, j2);
    }

    /* renamed from: a */
    private static void m1710a(C6524a aVar) {
        for (C6524a aVar2 : f24791a) {
            if (aVar2.m1705a(aVar)) {
                aVar2.f24796b += aVar.f24796b;
                return;
            }
        }
        f24791a.add(aVar);
    }

    /* renamed from: a */
    public static synchronized void m1708a(String str) {
        synchronized (C6523gq.class) {
            if (!C6613l.m925d() && !TextUtils.isEmpty(str)) {
                f24790a = str;
            }
        }
    }

    /* renamed from: b */
    private static int m1707b(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return -1;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return -1;
            }
            return activeNetworkInfo.getType();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m1706b(Context context, List<C6524a> list) {
        try {
            synchronized (C6618a.f25750a) {
                SQLiteDatabase writableDatabase = m1716a(context).getWritableDatabase();
                writableDatabase.beginTransaction();
                for (C6524a aVar : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("package_name", aVar.f24794a);
                    contentValues.put("message_ts", Long.valueOf(aVar.f24793a));
                    contentValues.put("network_type", Integer.valueOf(aVar.f24792a));
                    contentValues.put("bytes", Long.valueOf(aVar.f24796b));
                    contentValues.put("rcv", Integer.valueOf(aVar.f24795b));
                    contentValues.put("imsi", aVar.f24797b);
                    writableDatabase.insert("traffic", null, contentValues);
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            }
        } catch (SQLiteException e) {
            AbstractC6188c.m3170a(e);
        }
    }
}
