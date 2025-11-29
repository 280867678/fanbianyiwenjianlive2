package androidx.core.p030os;

import android.os.Build;
import android.os.Trace;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.os.n */
/* loaded from: classes.dex */
public final class TraceCompat {
    /* renamed from: a */
    public static void m35485a(@NonNull String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    /* renamed from: a */
    public static void m35486a() {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }

    private TraceCompat() {
    }
}
