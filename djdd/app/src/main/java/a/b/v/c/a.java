package a.b.v.c;

import a.b.a.g0;
import a.b.a.h0;
import android.database.CursorWindow;
import android.os.Build;

/* compiled from: CursorWindowCompat.java */
/* loaded from: classes.dex */
public final class a {
    private a() {
    }

    @g0
    public static CursorWindow a(@h0 String str, long j2) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new CursorWindow(str, j2);
        }
        if (i2 >= 15) {
            return new CursorWindow(str);
        }
        return new CursorWindow(false);
    }
}
