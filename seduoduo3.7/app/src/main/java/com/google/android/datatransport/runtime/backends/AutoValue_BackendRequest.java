package com.google.android.datatransport.runtime.backends;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AutoValue_BackendRequest extends BackendRequest {

    /* renamed from: a */
    public final Iterable<EventInternal> f13507a;

    /* renamed from: b */
    public final byte[] f13508b;

    @Override // com.google.android.datatransport.runtime.backends.BackendRequest
    /* renamed from: b */
    public Iterable<EventInternal> mo31024b() {
        return this.f13507a;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRequest
    @Nullable
    /* renamed from: c */
    public byte[] mo31023c() {
        return this.f13508b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendRequest)) {
            return false;
        }
        BackendRequest backendRequest = (BackendRequest) obj;
        if (this.f13507a.equals(backendRequest.mo31024b())) {
            if (Arrays.equals(this.f13508b, backendRequest instanceof AutoValue_BackendRequest ? ((AutoValue_BackendRequest) backendRequest).f13508b : backendRequest.mo31023c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f13507a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f13508b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f13507a + ", extras=" + Arrays.toString(this.f13508b) + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Builder extends BackendRequest.Builder {

        /* renamed from: a */
        public Iterable<EventInternal> f13509a;

        /* renamed from: b */
        public byte[] f13510b;

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.Builder
        /* renamed from: a */
        public BackendRequest.Builder mo31021a(Iterable<EventInternal> iterable) {
            if (iterable != null) {
                this.f13509a = iterable;
                return this;
            }
            throw new NullPointerException("Null events");
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.Builder
        /* renamed from: a */
        public BackendRequest.Builder mo31020a(@Nullable byte[] bArr) {
            this.f13510b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.backends.BackendRequest.Builder
        /* renamed from: a */
        public BackendRequest mo31022a() {
            String str = "";
            if (this.f13509a == null) {
                str = str + " events";
            }
            if (str.isEmpty()) {
                return new AutoValue_BackendRequest(this.f13509a, this.f13510b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_BackendRequest(Iterable<EventInternal> iterable, @Nullable byte[] bArr) {
        this.f13507a = iterable;
        this.f13508b = bArr;
    }
}
