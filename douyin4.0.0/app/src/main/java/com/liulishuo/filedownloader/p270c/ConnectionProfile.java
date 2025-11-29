package com.liulishuo.filedownloader.p270c;

import com.liulishuo.filedownloader.p268a.FileDownloadConnection;
import com.liulishuo.filedownloader.p274g.FileDownloadProperties;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.net.ProtocolException;

/* renamed from: com.liulishuo.filedownloader.c.b */
/* loaded from: classes2.dex */
public class ConnectionProfile {

    /* renamed from: a */
    static final int f27216a = -1;

    /* renamed from: b */
    final long f27217b;

    /* renamed from: c */
    final long f27218c;

    /* renamed from: d */
    final long f27219d;

    /* renamed from: e */
    final long f27220e;

    /* renamed from: f */
    private final boolean f27221f;

    /* renamed from: g */
    private final boolean f27222g;

    private ConnectionProfile() {
        this.f27217b = 0L;
        this.f27218c = 0L;
        this.f27219d = 0L;
        this.f27220e = 0L;
        this.f27221f = false;
        this.f27222g = true;
    }

    private ConnectionProfile(long j, long j2, long j3, long j4) {
        this(j, j2, j3, j4, false);
    }

    private ConnectionProfile(long j, long j2, long j3, long j4, boolean z) {
        if (!(j == 0 && j3 == 0) && z) {
            throw new IllegalArgumentException();
        }
        this.f27217b = j;
        this.f27218c = j2;
        this.f27219d = j3;
        this.f27220e = j4;
        this.f27221f = z;
        this.f27222g = false;
    }

    /* renamed from: a */
    public void m14055a(FileDownloadConnection bVar) throws ProtocolException {
        if (!this.f27221f) {
            if (this.f27222g && FileDownloadProperties.m13734a().f27443h) {
                bVar.mo6418b("HEAD");
            }
            bVar.mo6420a(HttpHeaders.HEAD_KEY_RANGE, this.f27219d == -1 ? FileDownloadUtils.m13706a("bytes=%d-", Long.valueOf(this.f27218c)) : FileDownloadUtils.m13706a("bytes=%d-%d", Long.valueOf(this.f27218c), Long.valueOf(this.f27219d)));
        }
    }

    public String toString() {
        return FileDownloadUtils.m13706a("range[%d, %d) current offset[%d]", Long.valueOf(this.f27217b), Long.valueOf(this.f27219d), Long.valueOf(this.f27218c));
    }

    /* compiled from: ConnectionProfile.java */
    /* renamed from: com.liulishuo.filedownloader.c.b$a */
    /* loaded from: classes2.dex */
    public static class C4791a {
        /* renamed from: a */
        public static ConnectionProfile m14054a() {
            return new ConnectionProfile();
        }

        /* renamed from: b */
        public static ConnectionProfile m14050b() {
            return new ConnectionProfile(0L, 0L, 0L, 0L, true);
        }

        /* renamed from: a */
        public static ConnectionProfile m14053a(long j) {
            return new ConnectionProfile(0L, 0L, -1L, j);
        }

        /* renamed from: a */
        public static ConnectionProfile m14052a(long j, long j2, long j3) {
            return new ConnectionProfile(j, j2, -1L, j3);
        }

        /* renamed from: a */
        public static ConnectionProfile m14051a(long j, long j2, long j3, long j4) {
            return new ConnectionProfile(j, j2, j3, j4);
        }
    }
}
