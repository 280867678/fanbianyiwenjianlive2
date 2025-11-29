package com.google.android.datatransport.runtime.backends;

/* loaded from: classes.dex */
public abstract class BackendResponse {

    /* loaded from: classes.dex */
    public enum Status {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR
    }

    /* renamed from: a */
    public static BackendResponse m31019a() {
        return new AutoValue_BackendResponse(Status.FATAL_ERROR, -1L);
    }

    /* renamed from: d */
    public static BackendResponse m31015d() {
        return new AutoValue_BackendResponse(Status.TRANSIENT_ERROR, -1L);
    }

    /* renamed from: b */
    public abstract long mo31017b();

    /* renamed from: c */
    public abstract Status mo31016c();

    /* renamed from: a */
    public static BackendResponse m31018a(long j) {
        return new AutoValue_BackendResponse(Status.OK, j);
    }
}
