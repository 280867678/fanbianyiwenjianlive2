package e.x.a.a;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static i f14218a = null;

    /* renamed from: b  reason: collision with root package name */
    public static String f14219b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f14220c = false;

    /* renamed from: d  reason: collision with root package name */
    public static Context f14221d;

    static {
        System.loadLibrary("dict-parser");
    }

    public i(Context context, String str) {
        f14221d = context.getApplicationContext();
        f14219b = str;
        if (!e.f14207a.equals("oppo")) {
            a();
        }
    }

    public static Context b() {
        return f14221d;
    }

    public static boolean c() {
        return f14220c;
    }

    public final void a() {
        f.a(f14221d);
        f.a();
        a.b(f14221d);
    }

    public static void a(Context context, String str) {
        if (f14218a == null || f14221d == null || TextUtils.isEmpty(str)) {
            f14218a = new i(context, str);
        }
    }
}
