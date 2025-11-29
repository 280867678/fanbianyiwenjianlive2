package com.kwad.sdk.core.videocache.kwai;

/* loaded from: classes6.dex */
public final class g extends e {

    /* renamed from: a  reason: collision with root package name */
    private final long f3500a;

    public g(long j) {
        if (j > 0) {
            this.f3500a = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // com.kwad.sdk.core.videocache.kwai.e
    protected final boolean a(long j) {
        return j <= this.f3500a;
    }
}
