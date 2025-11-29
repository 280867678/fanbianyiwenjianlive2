package com.liulishuo.filedownloader.p246c;

import com.liulishuo.filedownloader.p244a.FileDownloadConnection;
import com.liulishuo.filedownloader.p250g.FileDownloadProperties;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.net.ProtocolException;

/* renamed from: com.liulishuo.filedownloader.c.b */
/* loaded from: classes2.dex */
public class ConnectionProfile {

    /* renamed from: a */
    static final int f25032a = -1;

    /* renamed from: b */
    final long f25033b;

    /* renamed from: c */
    final long f25034c;

    /* renamed from: d */
    final long f25035d;

    /* renamed from: e */
    final long f25036e;

    /* renamed from: f */
    private final boolean f25037f;

    /* renamed from: g */
    private final boolean f25038g;

    private ConnectionProfile() {
        this.f25033b = 0L;
        this.f25034c = 0L;
        this.f25035d = 0L;
        this.f25036e = 0L;
        this.f25037f = false;
        this.f25038g = true;
    }

    private ConnectionProfile(long j, long j2, long j3, long j4) {
        this(j, j2, j3, j4, false);
    }

    private ConnectionProfile(long j, long j2, long j3, long j4, boolean z) {
        if (!(j == 0 && j3 == 0) && z) {
            throw new IllegalArgumentException();
        }
        this.f25033b = j;
        this.f25034c = j2;
        this.f25035d = j3;
        this.f25036e = j4;
        this.f25037f = z;
        this.f25038g = false;
    }

    /* renamed from: a */
    public void m11653a(FileDownloadConnection bVar) throws ProtocolException {
        if (!this.f25037f) {
            if (this.f25038g && FileDownloadProperties.m11332a().f25259h) {
                bVar.mo6381b("HEAD");
            }
            bVar.mo6383a(HttpHeaders.HEAD_KEY_RANGE, this.f25035d == -1 ? FileDownloadUtils.m11304a("bytes=%d-", Long.valueOf(this.f25034c)) : FileDownloadUtils.m11304a("bytes=%d-%d", Long.valueOf(this.f25034c), Long.valueOf(this.f25035d)));
        }
    }

    public String toString() {
        return FileDownloadUtils.m11304a("range[%d, %d) current offset[%d]", Long.valueOf(this.f25033b), Long.valueOf(this.f25035d), Long.valueOf(this.f25034c));
    }

    /* compiled from: ConnectionProfile.java */
    /* renamed from: com.liulishuo.filedownloader.c.b$a */
    /* loaded from: classes2.dex */
    public static class C4402a {
        /* renamed from: a */
        public static ConnectionProfile m11652a() {
            return new ConnectionProfile();
        }

        /* renamed from: b */
        public static ConnectionProfile m11648b() {
            return new ConnectionProfile(0L, 0L, 0L, 0L, true);
        }

        /* renamed from: a */
        public static ConnectionProfile m11651a(long j) {
            return new ConnectionProfile(0L, 0L, -1L, j);
        }

        /* renamed from: a */
        public static ConnectionProfile m11650a(long j, long j2, long j3) {
            return new ConnectionProfile(j, j2, -1L, j3);
        }

        /* renamed from: a */
        public static ConnectionProfile m11649a(long j, long j2, long j3, long j4) {
            return new ConnectionProfile(j, j2, j3, j4);
        }
    }
}
