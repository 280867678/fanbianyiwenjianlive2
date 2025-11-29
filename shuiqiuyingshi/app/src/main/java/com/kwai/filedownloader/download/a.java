package com.kwai.filedownloader.download;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    final long f3864a;

    /* renamed from: b  reason: collision with root package name */
    final long f3865b;
    final long c;
    final long d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(long j, long j2, long j3, long j4) {
        this.f3864a = j;
        this.f3865b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final String toString() {
        return com.kwai.filedownloader.e.f.a("range[%d, %d) current offset[%d]", Long.valueOf(this.f3864a), Long.valueOf(this.c), Long.valueOf(this.f3865b));
    }
}
