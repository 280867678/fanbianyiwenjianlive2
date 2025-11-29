package f.b.c;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TBSdkLog.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f11459a = true;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f11460b = true;

    /* renamed from: c  reason: collision with root package name */
    private static a f11461c = a.DebugEnable;

    /* renamed from: d  reason: collision with root package name */
    private static Map<String, a> f11462d = new HashMap(5);

    /* renamed from: e  reason: collision with root package name */
    private static f.b.b.a f11463e;

    /* compiled from: TBSdkLog.java */
    /* loaded from: classes.dex */
    public enum a {
        VerboseEnable("V"),
        DebugEnable("D"),
        InfoEnable("I"),
        WarnEnable("W"),
        ErrorEnable("E"),
        NoneEnable("L");
        

        /* renamed from: a  reason: collision with root package name */
        private String f11465a;

        a(String str) {
            this.f11465a = str;
        }

        public final String a() {
            return this.f11465a;
        }
    }

    static {
        a[] values;
        for (a aVar : a.values()) {
            f11462d.put(aVar.a(), aVar);
        }
    }

    public static void a(f.b.b.a aVar) {
        f11463e = aVar;
        Log.d("mtopsdk.TBSdkLog", "[setLogAdapter] logAdapter=" + aVar);
    }

    public static void b(boolean z) {
        f11460b = z;
        Log.d("mtopsdk.TBSdkLog", "[setTLogEnabled] tLogEnabled=" + z);
    }

    public static void c(String str, String str2) {
        c(str, null, str2);
    }

    public static void d(String str, String str2, String str3) {
        if (!a(a.WarnEnable)) {
            return;
        }
        if (f11460b) {
            f.b.b.a aVar = f11463e;
            if (aVar != null) {
                aVar.a(8, str, a(str2, str3), null);
            }
        } else if (f11459a) {
            Log.w(str, a(str2, str3));
        }
    }

    public static void e(String str, String str2) {
        d(str, null, str2);
    }

    public static void c(String str, String str2, String str3) {
        if (!a(a.InfoEnable)) {
            return;
        }
        if (f11460b) {
            f.b.b.a aVar = f11463e;
            if (aVar != null) {
                aVar.a(4, str, a(str2, str3), null);
            }
        } else if (f11459a) {
            Log.i(str, a(str2, str3));
        }
    }

    public static void a(boolean z) {
        f11459a = z;
        Log.d("mtopsdk.TBSdkLog", "[setPrintLog] printLog=" + z);
    }

    public static void b(a aVar) {
        if (aVar != null) {
            f11461c = aVar;
            Log.d("mtopsdk.TBSdkLog", "[setLogEnable] logEnable=" + aVar);
        }
    }

    public static boolean a() {
        return f11459a;
    }

    public static void b(String str, String str2, String... strArr) {
        if (!a(a.InfoEnable)) {
            return;
        }
        if (f11460b) {
            f.b.b.a aVar = f11463e;
            if (aVar != null) {
                aVar.a(4, str, a(str2, strArr), null);
            }
        } else if (f11459a) {
            Log.i(str, a(str2, strArr));
        }
    }

    public static void a(String str, String str2) {
        a(str, (String) null, str2);
    }

    public static void a(String str, String str2, String str3) {
        if (!a(a.DebugEnable)) {
            return;
        }
        if (f11460b) {
            f.b.b.a aVar = f11463e;
            if (aVar != null) {
                aVar.a(2, str, a(str2, str3), null);
            }
        } else if (f11459a) {
            Log.d(str, a(str2, str3));
        }
    }

    public static void d(String str, String str2) {
        try {
            if (f11463e != null) {
                f11463e.a(str, str2);
            }
        } catch (Throwable unused) {
            Log.w("mtopsdk.TBSdkLog", "[logTraceId] call LogAdapter.traceLog error");
        }
    }

    public static void b(String str, String str2, Throwable th) {
        b(str, null, str2, th);
    }

    public static void b(String str, String str2, String str3, Throwable th) {
        if (!a(a.WarnEnable)) {
            return;
        }
        if (f11460b) {
            f.b.b.a aVar = f11463e;
            if (aVar != null) {
                aVar.a(8, str, a(str2, str3), th);
            }
        } else if (f11459a) {
            Log.w(str, a(str2, str3), th);
        }
    }

    public static void a(String str, String str2, String... strArr) {
        if (!a(a.DebugEnable)) {
            return;
        }
        if (f11460b) {
            f.b.b.a aVar = f11463e;
            if (aVar != null) {
                aVar.a(2, str, a(str2, strArr), null);
            }
        } else if (f11459a) {
            Log.d(str, a(str2, strArr));
        }
    }

    public static void b(String str, String str2) {
        b(str, (String) null, str2);
    }

    public static void a(String str, String str2, Throwable th) {
        a(str, null, str2, th);
    }

    public static void b(String str, String str2, String str3) {
        if (!a(a.ErrorEnable)) {
            return;
        }
        if (f11460b) {
            f.b.b.a aVar = f11463e;
            if (aVar != null) {
                aVar.a(16, str, a(str2, str3), null);
            }
        } else if (f11459a) {
            Log.e(str, a(str2, str3));
        }
    }

    public static void a(String str, String str2, String str3, Throwable th) {
        if (!a(a.ErrorEnable)) {
            return;
        }
        if (f11460b) {
            f.b.b.a aVar = f11463e;
            if (aVar != null) {
                aVar.a(16, str, a(str2, str3), th);
            }
        } else if (f11459a) {
            Log.e(str, a(str2, str3), th);
        }
    }

    private static String a(String str, String... strArr) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append("[seq:");
            sb.append(str);
            sb.append("]|");
        }
        if (strArr != null) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                sb.append(strArr[i2]);
                if (i2 < strArr.length - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    public static boolean a(a aVar) {
        f.b.b.a aVar2;
        a aVar3;
        if (!(!f11460b || (aVar2 = f11463e) == null || (aVar3 = f11462d.get(aVar2.a())) == null || f11461c.ordinal() == aVar3.ordinal())) {
            b(aVar3);
        }
        return aVar.ordinal() >= f11461c.ordinal();
    }
}
