package androidx.tracing;

import android.os.Trace;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public final class TraceApi18Impl {
    /* renamed from: a */
    public static void m36653a(@NonNull String str) {
        Trace.beginSection(str);
    }

    /* renamed from: a */
    public static void m36654a() {
        Trace.endSection();
    }
}
