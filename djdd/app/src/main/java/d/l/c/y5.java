package d.l.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import d.l.a.a.a.c;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class y5 {

    /* renamed from: a  reason: collision with root package name */
    private static m f11048a = new m(true);

    /* renamed from: b  reason: collision with root package name */
    private static volatile int f11049b = -1;

    /* renamed from: c  reason: collision with root package name */
    private static long f11050c = System.currentTimeMillis();

    /* renamed from: d  reason: collision with root package name */
    private static final Object f11051d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private static List<a> f11052e = Collections.synchronizedList(new ArrayList());

    /* renamed from: f  reason: collision with root package name */
    private static String f11053f = "";

    /* renamed from: g  reason: collision with root package name */
    private static com.xiaomi.push.providers.a f11054g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f11055a;

        /* renamed from: b  reason: collision with root package name */
        public long f11056b;

        /* renamed from: c  reason: collision with root package name */
        public int f11057c;

        /* renamed from: d  reason: collision with root package name */
        public int f11058d;

        /* renamed from: e  reason: collision with root package name */
        public String f11059e;

        /* renamed from: f  reason: collision with root package name */
        public long f11060f;

        public a(String str, long j2, int i2, int i3, String str2, long j3) {
            this.f11055a = "";
            this.f11056b = 0L;
            this.f11057c = -1;
            this.f11058d = -1;
            this.f11059e = "";
            this.f11060f = 0L;
            this.f11055a = str;
            this.f11056b = j2;
            this.f11057c = i2;
            this.f11058d = i3;
            this.f11059e = str2;
            this.f11060f = j3;
        }

        public boolean a(a aVar) {
            return TextUtils.equals(aVar.f11055a, this.f11055a) && TextUtils.equals(aVar.f11059e, this.f11059e) && aVar.f11057c == this.f11057c && aVar.f11058d == this.f11058d && Math.abs(aVar.f11056b - this.f11056b) <= 5000;
        }
    }

    public static int a(Context context) {
        if (f11049b == -1) {
            f11049b = b(context);
        }
        return f11049b;
    }

    public static int a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    private static long a(int i2, long j2, boolean z, long j3, boolean z2) {
        if (z && z2) {
            long j4 = f11050c;
            f11050c = j3;
            if (j3 - j4 > 30000 && j2 > 1024) {
                return j2 * 2;
            }
        }
        return (j2 * (i2 == 0 ? 13 : 11)) / 10;
    }

    /* renamed from: a  reason: collision with other method in class */
    private static com.xiaomi.push.providers.a m5991a(Context context) {
        com.xiaomi.push.providers.a aVar = f11054g;
        if (aVar != null) {
            return aVar;
        }
        f11054g = new com.xiaomi.push.providers.a(context);
        return f11054g;
    }

    /* renamed from: a  reason: collision with other method in class */
    private static synchronized String m5992a(Context context) {
        synchronized (y5.class) {
            if (TextUtils.isEmpty(f11053f)) {
                return "";
            }
            return f11053f;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m5993a(Context context) {
        f11049b = b(context);
    }

    private static void a(Context context, String str, long j2, boolean z, long j3) {
        int a2;
        boolean isEmpty;
        if (context != null && !TextUtils.isEmpty(str) && "com.xiaomi.xmsf".equals(context.getPackageName()) && !"com.xiaomi.xmsf".equals(str) && -1 != (a2 = a(context))) {
            synchronized (f11051d) {
                isEmpty = f11052e.isEmpty();
                a(new a(str, j3, a2, z ? 1 : 0, a2 == 0 ? m5992a(context) : "", j2));
            }
            if (isEmpty) {
                f11048a.a(new z5(context), 5000L);
            }
        }
    }

    public static void a(Context context, String str, long j2, boolean z, boolean z2, long j3) {
        a(context, str, a(a(context), j2, z, j3, z2), z, j3);
    }

    private static void a(a aVar) {
        for (a aVar2 : f11052e) {
            if (aVar2.a(aVar)) {
                aVar2.f11060f += aVar.f11060f;
                return;
            }
        }
        f11052e.add(aVar);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static synchronized void m5994a(String str) {
        synchronized (y5.class) {
            if (!z8.d() && !TextUtils.isEmpty(str)) {
                f11053f = str;
            }
        }
    }

    private static int b(Context context) {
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
    public static void b(Context context, List<a> list) {
        try {
            synchronized (com.xiaomi.push.providers.a.a) {
                SQLiteDatabase writableDatabase = m5991a(context).getWritableDatabase();
                writableDatabase.beginTransaction();
                for (a aVar : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("package_name", aVar.f11055a);
                    contentValues.put("message_ts", Long.valueOf(aVar.f11056b));
                    contentValues.put("network_type", Integer.valueOf(aVar.f11057c));
                    contentValues.put("bytes", Long.valueOf(aVar.f11060f));
                    contentValues.put("rcv", Integer.valueOf(aVar.f11058d));
                    contentValues.put("imsi", aVar.f11059e);
                    writableDatabase.insert("traffic", null, contentValues);
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            }
        } catch (SQLiteException e2) {
            c.a(e2);
        }
    }
}
