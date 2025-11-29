package razerdp.util.log;

import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.logging.Logger;
import master.flame.danmaku.danmaku.model.android.C19883d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PopupLog {

    /* renamed from: a */
    private static final boolean[] f67382a = {false};

    /* renamed from: b */
    private static final String f67383b = "BasePopup";

    /* renamed from: c */
    private static final int f67384c = 4000;

    /* renamed from: d */
    private static final boolean f67385d = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum LogMethod {
        i,
        d,
        w,
        e,
        v
    }

    /* renamed from: a */
    private static void m442a(LogMethod logMethod, String str, Object... objArr) {
        if (m448a()) {
            try {
                String e = m429e(objArr);
                if (e.length() <= C19883d.f60811g) {
                    m443a(logMethod, str, e);
                    return;
                }
                while (e.length() > 4000) {
                    e = e.replace(e.substring(0, 4000), "");
                    m443a(logMethod, str, e);
                }
                m443a(logMethod, str, e);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: razerdp.util.log.PopupLog$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C217011 {

        /* renamed from: a */
        static final /* synthetic */ int[] f67386a = new int[LogMethod.values().length];

        static {
            try {
                f67386a[LogMethod.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67386a[LogMethod.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67386a[LogMethod.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67386a[LogMethod.v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f67386a[LogMethod.w.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    private static void m443a(LogMethod logMethod, String str, String str2) {
        if (m448a()) {
            int i = C217011.f67386a[logMethod.ordinal()];
            if (i == 1) {
                Log.d(str, str2);
            } else if (i == 2) {
                Log.e(str, str2);
            } else if (i == 3) {
                Log.i(str, str2);
            } else if (i == 4) {
                Log.v(str, str2);
            } else if (i != 5) {
                Log.i(str, str2);
            } else {
                Log.w(str, str2);
            }
        }
    }

    /* renamed from: e */
    private static String m429e(Object... objArr) {
        return m437b(C21702a.m422a(objArr));
    }

    /* renamed from: b */
    private static String m437b(String str) {
        String str2;
        int i;
        StackTraceElement b = m438b();
        String str3 = "unknow";
        if (b != null) {
            str3 = b.getFileName();
            str2 = b.getMethodName();
            i = b.getLineNumber();
        } else {
            i = -1;
            str2 = str3;
        }
        StringBuilder sb = new StringBuilder();
        String a = m445a(str);
        sb.append("  (");
        sb.append(str3);
        sb.append(C16737c.f52579I);
        sb.append(i);
        sb.append(") #");
        sb.append(str2);
        sb.append("：");
        sb.append('\n');
        sb.append(a);
        return sb.toString();
    }

    /* renamed from: b */
    private static StackTraceElement m438b() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int a = m439a(stackTrace, PopupLog.class);
        if (a == -1 && (a = m439a(stackTrace, Logger.class)) == -1 && (a = m439a(stackTrace, Log.class)) == -1) {
            return null;
        }
        return stackTrace[a];
    }

    /* renamed from: a */
    private static int m439a(StackTraceElement[] stackTraceElementArr, Class cls) {
        int i = -1;
        for (int i2 = 0; i2 < stackTraceElementArr.length; i2++) {
            if (TextUtils.equals(stackTraceElementArr[i2].getClassName(), cls.getName())) {
                i = i2;
            } else if (i > -1) {
                break;
            }
        }
        if (i == -1) {
            return i;
        }
        int i3 = i + 1;
        return i3 >= stackTraceElementArr.length ? stackTraceElementArr.length - 1 : i3;
    }

    /* renamed from: a */
    public static String m447a(Class cls, int i) {
        return ".(" + cls.getSimpleName() + ".java:" + i + ")";
    }

    /* renamed from: a */
    public static String m445a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "json为空";
        }
        try {
            if (str.startsWith("{")) {
                str = "\n================JSON================\n" + new JSONObject(str).toString(2) + "\n================JSON================\n";
            } else if (str.startsWith("[")) {
                str = "\n================JSONARRAY================\n" + new JSONArray(str).toString(4) + "\n================JSONARRAY================\n";
            }
        } catch (JSONException unused) {
        }
        return str;
    }

    /* renamed from: a */
    public static void m441a(boolean z) {
        f67382a[0] = z;
    }

    /* renamed from: a */
    public static boolean m448a() {
        return f67382a[0];
    }

    /* renamed from: a */
    public static void m446a(Object obj) {
        m444a(f67383b, obj);
    }

    /* renamed from: a */
    public static void m444a(String str, Object... objArr) {
        m442a(LogMethod.i, str, objArr);
    }

    /* renamed from: a */
    public static void m440a(Object... objArr) {
        m436b(f67383b, objArr);
    }

    /* renamed from: b */
    public static void m436b(String str, Object... objArr) {
        m442a(LogMethod.d, str, objArr);
    }

    /* renamed from: b */
    public static void m435b(Object... objArr) {
        m434c(f67383b, objArr);
    }

    /* renamed from: c */
    public static void m434c(String str, Object... objArr) {
        m442a(LogMethod.e, str, objArr);
    }

    /* renamed from: c */
    public static void m433c(Object... objArr) {
        m432d(f67383b, objArr);
    }

    /* renamed from: d */
    public static void m432d(String str, Object... objArr) {
        m442a(LogMethod.v, str, objArr);
    }

    /* renamed from: d */
    public static void m431d(Object... objArr) {
        m430e(f67383b, objArr);
    }

    /* renamed from: e */
    public static void m430e(String str, Object... objArr) {
        m442a(LogMethod.w, str, objArr);
    }
}
