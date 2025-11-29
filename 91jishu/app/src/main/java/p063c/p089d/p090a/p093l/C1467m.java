package p063c.p089d.p090a.p093l;

import android.os.Build;
import android.os.Environment;
import com.basics.frame.base.ApplicationC3325b;

/* renamed from: c.d.a.l.m */
/* loaded from: classes.dex */
public class C1467m {
    /* renamed from: a */
    public static String m20650a() {
        return (Build.VERSION.SDK_INT < 29 ? Environment.getExternalStorageDirectory() : ApplicationC3325b.f13554a.getExternalFilesDir("file")).getAbsolutePath();
    }

    /* renamed from: b */
    public static String m20649b() {
        return Build.VERSION.SDK_INT < 29 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath() : ApplicationC3325b.f13554a.getExternalFilesDir("file").getAbsolutePath();
    }
}
