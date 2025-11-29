package com.kwai.filedownloader.download;

import android.os.Process;
import com.kwai.filedownloader.download.ConnectTask;
import com.kwai.filedownloader.download.e;
import com.kwai.filedownloader.exception.FileDownloadGiveUpRetryException;
import java.io.IOException;
import java.net.SocketException;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final int f3869a;

    /* renamed from: b  reason: collision with root package name */
    private final ConnectTask f3870b;
    private final f c;
    private final String d;
    private final boolean e;
    private e f;
    private volatile boolean g;
    private final int h;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final ConnectTask.a f3871a = new ConnectTask.a();

        /* renamed from: b  reason: collision with root package name */
        private f f3872b;
        private String c;
        private Boolean d;
        private Integer e;

        public final a a(int i) {
            this.f3871a.a(i);
            return this;
        }

        public final a a(com.kwai.filedownloader.c.b bVar) {
            this.f3871a.a(bVar);
            return this;
        }

        public final a a(com.kwai.filedownloader.download.a aVar) {
            this.f3871a.a(aVar);
            return this;
        }

        public final a a(f fVar) {
            this.f3872b = fVar;
            return this;
        }

        public final a a(Integer num) {
            this.e = num;
            return this;
        }

        public final a a(String str) {
            this.f3871a.a(str);
            return this;
        }

        public final a a(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }

        public final c a() {
            if (this.f3872b == null || this.c == null || this.d == null || this.e == null) {
                throw new IllegalArgumentException(com.kwai.filedownloader.e.f.a("%s %s %B", this.f3872b, this.c, this.d));
            }
            ConnectTask a2 = this.f3871a.a();
            return new c(a2.f3856a, this.e.intValue(), a2, this.f3872b, this.d.booleanValue(), this.c, (byte) 0);
        }

        public final a b(String str) {
            this.f3871a.b(str);
            return this;
        }

        public final a c(String str) {
            this.c = str;
            return this;
        }
    }

    private c(int i, int i2, ConnectTask connectTask, f fVar, boolean z, String str) {
        this.h = i;
        this.f3869a = i2;
        this.g = false;
        this.c = fVar;
        this.d = str;
        this.f3870b = connectTask;
        this.e = z;
    }

    /* synthetic */ c(int i, int i2, ConnectTask connectTask, f fVar, boolean z, String str, byte b2) {
        this(i, i2, connectTask, fVar, z, str);
    }

    public final void a() {
        this.g = true;
        e eVar = this.f;
        if (eVar != null) {
            eVar.a();
        }
    }

    public final void b() {
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Exception e;
        Process.setThreadPriority(10);
        long j = this.f3870b.e().f3865b;
        com.kwai.filedownloader.kwai.b bVar = null;
        boolean z2 = false;
        while (!this.g) {
            try {
                try {
                    bVar = this.f3870b.a();
                    int e2 = bVar.e();
                    if (com.kwai.filedownloader.e.d.f3885a) {
                        com.kwai.filedownloader.e.d.c(this, "the connection[%d] for %d, is connected %s with requestHttpCode[%d]", Integer.valueOf(this.f3869a), Integer.valueOf(this.h), this.f3870b.e(), Integer.valueOf(e2));
                    }
                    if (e2 != 206 && e2 != 200) {
                        throw new SocketException(com.kwai.filedownloader.e.f.a("Connection failed with request[%s] response[%s] http-state[%d] on task[%d-%d], which is changed after verify connection, so please try again.", this.f3870b.d(), bVar.c(), Integer.valueOf(e2), Integer.valueOf(this.h), Integer.valueOf(this.f3869a)));
                        break;
                    }
                } catch (FileDownloadGiveUpRetryException | IOException | IllegalAccessException | IllegalArgumentException e3) {
                    e = e3;
                    z = false;
                }
            } catch (FileDownloadGiveUpRetryException | IOException | IllegalAccessException | IllegalArgumentException e4) {
                z = z2;
                e = e4;
            }
            try {
                e.a aVar = new e.a();
                if (this.g) {
                    if (bVar == null) {
                        return;
                    }
                    bVar.f();
                    return;
                }
                e a2 = aVar.b(this.h).a(this.f3869a).a(this.c).a(this).a(this.e).a(bVar).a(this.f3870b.e()).a(this.d).a();
                this.f = a2;
                a2.b();
                if (this.g) {
                    this.f.a();
                }
                if (bVar == null) {
                    return;
                }
                return;
            } catch (FileDownloadGiveUpRetryException | IOException | IllegalAccessException | IllegalArgumentException e5) {
                e = e5;
                z = true;
                try {
                    if (!this.c.a(e)) {
                        this.c.b(e);
                        if (bVar == null) {
                            return;
                        }
                        bVar.f();
                        return;
                    }
                    if (!z) {
                        this.c.a(e, 0L);
                    } else {
                        e eVar = this.f;
                        if (eVar == null) {
                            com.kwai.filedownloader.e.d.d(this, "it is valid to retry and connection is valid but create fetch-data-task failed, so give up directly with %s", e);
                            this.c.b(e);
                            if (bVar == null) {
                                return;
                            }
                            bVar.f();
                            return;
                        }
                        this.c.a(e, eVar.f3877a - j);
                    }
                    if (bVar != null) {
                        bVar.f();
                    }
                    z2 = z;
                } finally {
                    if (bVar != null) {
                        bVar.f();
                    }
                }
            }
        }
        if (bVar != null) {
            bVar.f();
        }
    }
}
