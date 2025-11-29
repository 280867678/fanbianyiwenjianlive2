package androidx.core.b.c;

import android.database.sqlite.SQLiteCursor;
import android.os.Build;
import androidx.annotation.NonNull;

/* compiled from: SQLiteCursorCompat.java */
/* loaded from: classes.dex */
public final class a {
    private a() {
    }

    public static void a(@NonNull SQLiteCursor sQLiteCursor, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            sQLiteCursor.setFillWindowForwardOnly(z);
        }
    }
}
