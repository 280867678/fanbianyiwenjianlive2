package com.liulishuo.filedownloader.j0;

import com.liulishuo.filedownloader.n0.f;
import com.liulishuo.filedownloader.n0.h;
import com.lzy.okgo.model.HttpHeaders;
import java.net.ProtocolException;

/* compiled from: ConnectionProfile.java */
/* loaded from: classes2.dex */
public class b {
    static final int g = -1;

    /* renamed from: a  reason: collision with root package name */
    final long f7896a;

    /* renamed from: b  reason: collision with root package name */
    final long f7897b;

    /* renamed from: c  reason: collision with root package name */
    final long f7898c;

    /* renamed from: d  reason: collision with root package name */
    final long f7899d;
    private final boolean e;
    private final boolean f;

    /* compiled from: ConnectionProfile.java */
    /* renamed from: com.liulishuo.filedownloader.j0.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0263b {
        public static b a() {
            return new b();
        }

        public static b b() {
            return new b(0L, 0L, 0L, 0L, true);
        }

        public static b a(long j) {
            return new b(0L, 0L, -1L, j);
        }

        public static b a(long j, long j2, long j3) {
            return new b(j, j2, -1L, j3);
        }

        public static b a(long j, long j2, long j3, long j4) {
            return new b(j, j2, j3, j4);
        }
    }

    public void a(com.liulishuo.filedownloader.h0.b bVar) throws ProtocolException {
        if (!this.e) {
            if (this.f && f.a().h) {
                bVar.b("HEAD");
            }
            bVar.a(HttpHeaders.HEAD_KEY_RANGE, this.f7898c == -1 ? h.a("bytes=%d-", Long.valueOf(this.f7897b)) : h.a("bytes=%d-%d", Long.valueOf(this.f7897b), Long.valueOf(this.f7898c)));
        }
    }

    public String toString() {
        return h.a("range[%d, %d) current offset[%d]", Long.valueOf(this.f7896a), Long.valueOf(this.f7898c), Long.valueOf(this.f7897b));
    }

    private b() {
        this.f7896a = 0L;
        this.f7897b = 0L;
        this.f7898c = 0L;
        this.f7899d = 0L;
        this.e = false;
        this.f = true;
    }

    private b(long j, long j2, long j3, long j4) {
        this(j, j2, j3, j4, false);
    }

    private b(long j, long j2, long j3, long j4, boolean z) {
        if (!(j == 0 && j3 == 0) && z) {
            throw new IllegalArgumentException();
        }
        this.f7896a = j;
        this.f7897b = j2;
        this.f7898c = j3;
        this.f7899d = j4;
        this.e = z;
        this.f = false;
    }
}
