package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.AutoValue_EventInternal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class EventInternal {

    /* loaded from: classes.dex */
    public static abstract class Builder {
        /* renamed from: a */
        public abstract Builder mo31074a(long j);

        /* renamed from: a */
        public abstract Builder mo31073a(EncodedPayload encodedPayload);

        /* renamed from: a */
        public abstract Builder mo31072a(Integer num);

        /* renamed from: a */
        public abstract Builder mo31071a(String str);

        /* renamed from: a */
        public final Builder m31068a(String str, String str2) {
            mo31066b().put(str, str2);
            return this;
        }

        /* renamed from: a */
        public abstract Builder mo31067a(Map<String, String> map);

        /* renamed from: a */
        public abstract EventInternal mo31075a();

        /* renamed from: b */
        public abstract Builder mo31065b(long j);

        /* renamed from: b */
        public abstract Map<String, String> mo31066b();

        /* renamed from: a */
        public final Builder m31069a(String str, long j) {
            mo31066b().put(str, String.valueOf(j));
            return this;
        }

        /* renamed from: a */
        public final Builder m31070a(String str, int i) {
            mo31066b().put(str, String.valueOf(i));
            return this;
        }
    }

    /* renamed from: a */
    public final String m31086a(String str) {
        String str2 = mo31085b().get(str);
        return str2 == null ? "" : str2;
    }

    /* renamed from: b */
    public final int m31084b(String str) {
        String str2 = mo31085b().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* renamed from: b */
    public abstract Map<String, String> mo31085b();

    /* renamed from: c */
    public final long m31082c(String str) {
        String str2 = mo31085b().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    @Nullable
    /* renamed from: c */
    public abstract Integer mo31083c();

    /* renamed from: d */
    public abstract EncodedPayload mo31081d();

    /* renamed from: e */
    public abstract long mo31080e();

    /* renamed from: f */
    public final Map<String, String> m31079f() {
        return Collections.unmodifiableMap(mo31085b());
    }

    /* renamed from: g */
    public abstract String mo31078g();

    /* renamed from: h */
    public abstract long mo31077h();

    /* renamed from: i */
    public Builder m31076i() {
        return new AutoValue_EventInternal.Builder().mo31071a(mo31078g()).mo31072a(mo31083c()).mo31073a(mo31081d()).mo31074a(mo31080e()).mo31065b(mo31077h()).mo31067a(new HashMap(mo31085b()));
    }

    /* renamed from: a */
    public static Builder m31087a() {
        return new AutoValue_EventInternal.Builder().mo31067a(new HashMap());
    }
}
