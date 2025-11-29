package com.google.android.datatransport.runtime;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.AutoValue_TransportContext;

/* loaded from: classes.dex */
public abstract class TransportContext {

    /* loaded from: classes.dex */
    public static abstract class Builder {
        /* renamed from: a */
        public abstract Builder mo31042a(Priority priority);

        /* renamed from: a */
        public abstract Builder mo31041a(String str);

        /* renamed from: a */
        public abstract Builder mo31040a(@Nullable byte[] bArr);

        /* renamed from: a */
        public abstract TransportContext mo31043a();
    }

    /* renamed from: a */
    public static Builder m31048a() {
        return new AutoValue_TransportContext.Builder().mo31042a(Priority.DEFAULT);
    }

    /* renamed from: b */
    public abstract String mo31046b();

    @Nullable
    /* renamed from: c */
    public abstract byte[] mo31045c();

    /* renamed from: d */
    public abstract Priority mo31044d();

    public final String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = mo31046b();
        objArr[1] = mo31044d();
        objArr[2] = mo31045c() == null ? "" : Base64.encodeToString(mo31045c(), 2);
        return String.format("TransportContext(%s, %s, %s)", objArr);
    }

    /* renamed from: a */
    public TransportContext m31047a(Priority priority) {
        return m31048a().mo31041a(mo31046b()).mo31042a(priority).mo31040a(mo31045c()).mo31043a();
    }
}
