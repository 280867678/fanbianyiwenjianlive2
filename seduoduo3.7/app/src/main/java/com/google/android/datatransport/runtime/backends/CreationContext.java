package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.datatransport.runtime.time.Clock;

/* loaded from: classes.dex */
public abstract class CreationContext {
    /* renamed from: a */
    public static CreationContext m31013a(Context context, Clock clock, Clock clock2, String str) {
        return new AutoValue_CreationContext(context, clock, clock2, str);
    }

    /* renamed from: a */
    public abstract Context mo31014a();

    @NonNull
    /* renamed from: b */
    public abstract String mo31012b();

    /* renamed from: c */
    public abstract Clock mo31011c();

    /* renamed from: d */
    public abstract Clock mo31010d();
}
