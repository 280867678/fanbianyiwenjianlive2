package android.support.p019v4.database;

import android.database.CursorWindow;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;

/* renamed from: android.support.v4.database.CursorWindowCompat */
/* loaded from: classes3.dex */
public final class CursorWindowCompat {
    private CursorWindowCompat() {
    }

    @AbstractC0208af
    public static CursorWindow create(@AbstractC0209ag String str, long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new CursorWindow(str, j);
        }
        if (Build.VERSION.SDK_INT >= 15) {
            return new CursorWindow(str);
        }
        return new CursorWindow(false);
    }
}
