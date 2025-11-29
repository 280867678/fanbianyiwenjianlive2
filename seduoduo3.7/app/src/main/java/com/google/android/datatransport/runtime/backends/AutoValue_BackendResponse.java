package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.BackendResponse;

/* loaded from: classes.dex */
public final class AutoValue_BackendResponse extends BackendResponse {

    /* renamed from: a */
    public final BackendResponse.Status f13511a;

    /* renamed from: b */
    public final long f13512b;

    public AutoValue_BackendResponse(BackendResponse.Status status, long j) {
        if (status != null) {
            this.f13511a = status;
            this.f13512b = j;
            return;
        }
        throw new NullPointerException("Null status");
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    /* renamed from: b */
    public long mo31017b() {
        return this.f13512b;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    /* renamed from: c */
    public BackendResponse.Status mo31016c() {
        return this.f13511a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendResponse)) {
            return false;
        }
        BackendResponse backendResponse = (BackendResponse) obj;
        return this.f13511a.equals(backendResponse.mo31016c()) && this.f13512b == backendResponse.mo31017b();
    }

    public int hashCode() {
        long j = this.f13512b;
        return ((this.f13511a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f13511a + ", nextRequestWaitMillis=" + this.f13512b + "}";
    }
}
