package defpackage;

import android.util.Log;

/* renamed from: b8  reason: default package */
/* loaded from: classes.dex */
public class b8 {
    public static boolean a = true;

    public static void a(String str, Object... objArr) {
        Log.d("OpenInstall", String.format(str, objArr));
    }

    public static void b(String str, Object... objArr) {
        Log.w("OpenInstall", String.format(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e("OpenInstall", String.format(str, objArr));
    }
}
