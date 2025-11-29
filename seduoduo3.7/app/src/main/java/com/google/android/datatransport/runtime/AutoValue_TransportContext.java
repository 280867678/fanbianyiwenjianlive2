package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.TransportContext;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AutoValue_TransportContext extends TransportContext {

    /* renamed from: a */
    public final String f13464a;

    /* renamed from: b */
    public final byte[] f13465b;

    /* renamed from: c */
    public final Priority f13466c;

    @Override // com.google.android.datatransport.runtime.TransportContext
    /* renamed from: b */
    public String mo31046b() {
        return this.f13464a;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    @Nullable
    /* renamed from: c */
    public byte[] mo31045c() {
        return this.f13465b;
    }

    @Override // com.google.android.datatransport.runtime.TransportContext
    /* renamed from: d */
    public Priority mo31044d() {
        return this.f13466c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TransportContext)) {
            return false;
        }
        TransportContext transportContext = (TransportContext) obj;
        if (this.f13464a.equals(transportContext.mo31046b())) {
            if (Arrays.equals(this.f13465b, transportContext instanceof AutoValue_TransportContext ? ((AutoValue_TransportContext) transportContext).f13465b : transportContext.mo31045c()) && this.f13466c.equals(transportContext.mo31044d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f13464a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f13465b)) * 1000003) ^ this.f13466c.hashCode();
    }

    /* loaded from: classes.dex */
    static final class Builder extends TransportContext.Builder {

        /* renamed from: a */
        public String f13467a;

        /* renamed from: b */
        public byte[] f13468b;

        /* renamed from: c */
        public Priority f13469c;

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        /* renamed from: a */
        public TransportContext.Builder mo31041a(String str) {
            if (str != null) {
                this.f13467a = str;
                return this;
            }
            throw new NullPointerException("Null backendName");
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        /* renamed from: a */
        public TransportContext.Builder mo31040a(@Nullable byte[] bArr) {
            this.f13468b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        /* renamed from: a */
        public TransportContext.Builder mo31042a(Priority priority) {
            if (priority != null) {
                this.f13469c = priority;
                return this;
            }
            throw new NullPointerException("Null priority");
        }

        @Override // com.google.android.datatransport.runtime.TransportContext.Builder
        /* renamed from: a */
        public TransportContext mo31043a() {
            String str = "";
            if (this.f13467a == null) {
                str = str + " backendName";
            }
            if (this.f13469c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new AutoValue_TransportContext(this.f13467a, this.f13468b, this.f13469c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_TransportContext(String str, @Nullable byte[] bArr, Priority priority) {
        this.f13464a = str;
        this.f13465b = bArr;
        this.f13466c = priority;
    }
}
