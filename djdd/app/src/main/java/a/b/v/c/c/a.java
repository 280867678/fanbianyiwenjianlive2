package a.b.v.c.c;

import a.b.a.g0;
import android.database.sqlite.SQLiteCursor;
import android.os.Build;

/* compiled from: SQLiteCursorCompat.java */
/* loaded from: classes.dex */
public final class a {
    private a() {
    }

    public static void a(@g0 SQLiteCursor sQLiteCursor, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            sQLiteCursor.setFillWindowForwardOnly(z);
        }
    }
}
