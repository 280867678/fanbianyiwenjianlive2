package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.google.android.exoplayer2.C6240h;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.providers.C17094a;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.eclipse.jetty.http.C20551j;

/* renamed from: com.xiaomi.push.fx */
/* loaded from: classes3.dex */
public class C16974fx {

    /* renamed from: a */
    private static C17095q f53431a = new C17095q(true);

    /* renamed from: b */
    private static volatile int f53432b = -1;

    /* renamed from: c */
    private static long f53433c = System.currentTimeMillis();

    /* renamed from: d */
    private static final Object f53434d = new Object();

    /* renamed from: e */
    private static List<C16975a> f53435e = Collections.synchronizedList(new ArrayList());

    /* renamed from: f */
    private static String f53436f = "";

    /* renamed from: g */
    private static C17094a f53437g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.fx$a */
    /* loaded from: classes3.dex */
    public static class C16975a {

        /* renamed from: a */
        public String f53438a;

        /* renamed from: b */
        public long f53439b;

        /* renamed from: c */
        public int f53440c;

        /* renamed from: d */
        public int f53441d;

        /* renamed from: e */
        public String f53442e;

        /* renamed from: f */
        public long f53443f;

        public C16975a(String str, long j, int i, int i2, String str2, long j2) {
            this.f53438a = "";
            this.f53439b = 0L;
            this.f53440c = -1;
            this.f53441d = -1;
            this.f53442e = "";
            this.f53443f = 0L;
            this.f53438a = str;
            this.f53439b = j;
            this.f53440c = i;
            this.f53441d = i2;
            this.f53442e = str2;
            this.f53443f = j2;
        }

        /* renamed from: a */
        public boolean m20464a(C16975a aVar) {
            return TextUtils.equals(aVar.f53438a, this.f53438a) && TextUtils.equals(aVar.f53442e, this.f53442e) && aVar.f53440c == this.f53440c && aVar.f53441d == this.f53441d && Math.abs(aVar.f53439b - this.f53439b) <= C6240h.f19327a;
        }
    }

    /* renamed from: a */
    private static long m20478a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f53433c;
            f53433c = j2;
            if (j2 - j3 > 30000 && j > 1024) {
                return j * 2;
            }
        }
        return (j * (i == 0 ? 13 : 11)) / 10;
    }

    /* renamed from: a */
    public static void m20477a(Context context) {
        f53432b = m20467c(context);
    }

    /* renamed from: a */
    private static void m20476a(Context context, String str, long j, boolean z, long j2) {
        int b;
        boolean isEmpty;
        if (context != null && !TextUtils.isEmpty(str) && "com.xiaomi.xmsf".equals(context.getPackageName()) && !"com.xiaomi.xmsf".equals(str) && -1 != (b = m20470b(context))) {
            synchronized (f53434d) {
                isEmpty = f53435e.isEmpty();
                m20473a(new C16975a(str, j2, b, z ? 1 : 0, b == 0 ? m20466d(context) : "", j));
            }
            if (isEmpty) {
                f53431a.m19594a(new C16976fy(context), C6240h.f19327a);
            }
        }
    }

    /* renamed from: a */
    public static void m20475a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        m20476a(context, str, m20478a(m20470b(context), j, z, j2, z2), z, j2);
    }

    /* renamed from: a */
    private static void m20473a(C16975a aVar) {
        for (C16975a aVar2 : f53435e) {
            if (aVar2.m20464a(aVar)) {
                aVar2.f53443f += aVar.f53443f;
                return;
            }
        }
        f53435e.add(aVar);
    }

    /* renamed from: a */
    public static synchronized void m20472a(String str) {
        synchronized (C16974fx.class) {
            if (!C17063it.m19699g() && !TextUtils.isEmpty(str)) {
                f53436f = str;
            }
        }
    }

    /* renamed from: b */
    public static int m20470b(Context context) {
        if (f53432b == -1) {
            f53432b = m20467c(context);
        }
        return f53432b;
    }

    /* renamed from: b */
    public static int m20468b(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m20469b(Context context, List<C16975a> list) {
        try {
            synchronized (C17094a.f54449a) {
                SQLiteDatabase writableDatabase = m20465e(context).getWritableDatabase();
                writableDatabase.beginTransaction();
                for (C16975a aVar : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("package_name", aVar.f53438a);
                    contentValues.put("message_ts", Long.valueOf(aVar.f53439b));
                    contentValues.put("network_type", Integer.valueOf(aVar.f53440c));
                    contentValues.put(C20551j.f63434i, Long.valueOf(aVar.f53443f));
                    contentValues.put("rcv", Integer.valueOf(aVar.f53441d));
                    contentValues.put("imsi", aVar.f53442e);
                    writableDatabase.insert("traffic", null, contentValues);
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            }
        } catch (SQLiteException e) {
            AbstractC16662c.m22020a(e);
        }
    }

    /* renamed from: c */
    private static int m20467c(Context context) {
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

    /* renamed from: d */
    private static synchronized String m20466d(Context context) {
        synchronized (C16974fx.class) {
            if (TextUtils.isEmpty(f53436f)) {
                return "";
            }
            return f53436f;
        }
    }

    /* renamed from: e */
    private static C17094a m20465e(Context context) {
        C17094a aVar = f53437g;
        if (aVar != null) {
            return aVar;
        }
        f53437g = new C17094a(context);
        return f53437g;
    }
}
