package p067e.p475x.p476a.p477a;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: e.x.a.a.i */
/* loaded from: classes2.dex */
public class C6112i {

    /* renamed from: a */
    public static C6112i f20481a = null;

    /* renamed from: b */
    public static String f20482b = null;

    /* renamed from: c */
    public static boolean f20483c = false;

    /* renamed from: d */
    public static Context f20484d;

    static {
        System.loadLibrary("dict-parser");
    }

    public C6112i(Context context, String str) {
        f20484d = context.getApplicationContext();
        f20482b = str;
        if (!C6107e.f20470a.equals("oppo")) {
            m799a();
        }
    }

    /* renamed from: b */
    public static Context m797b() {
        return f20484d;
    }

    /* renamed from: c */
    public static boolean m796c() {
        return f20483c;
    }

    /* renamed from: a */
    public final void m799a() {
        C6108f.m819a(f20484d);
        C6108f.m820a();
        C6102a.m835b(f20484d);
    }

    /* renamed from: a */
    public static void m798a(Context context, String str) {
        if (f20481a == null || f20484d == null || TextUtils.isEmpty(str)) {
            f20481a = new C6112i(context, str);
        }
    }
}
