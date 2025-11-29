package com.kwai.filedownloader.services;

import android.text.TextUtils;
import com.kwai.filedownloader.download.DownloadLaunchRunnable;
import com.kwai.filedownloader.y;
import java.util.List;

/* loaded from: classes6.dex */
public final class g implements y {

    /* renamed from: a */
    private final com.kwai.filedownloader.a.a f3958a;

    /* renamed from: b */
    private final h f3959b;

    public g() {
        com.kwai.filedownloader.download.b a2 = com.kwai.filedownloader.download.b.a();
        this.f3958a = a2.c();
        this.f3959b = new h(a2.d());
    }

    private boolean g(int i) {
        return a(this.f3958a.b(i));
    }

    @Override // com.kwai.filedownloader.y
    public final int a(String str, int i) {
        return this.f3959b.a(str, i);
    }

    public final void a() {
        List<Integer> b2 = this.f3959b.b();
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "pause all tasks %d", Integer.valueOf(b2.size()));
        }
        for (Integer num : b2) {
            a(num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0180 A[Catch: all -> 0x01cb, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0010, B:7:0x0022, B:10:0x0031, B:12:0x0041, B:14:0x004b, B:16:0x004f, B:17:0x0062, B:19:0x006f, B:21:0x0075, B:23:0x0079, B:28:0x008a, B:29:0x0093, B:31:0x009c, B:33:0x00a0, B:38:0x00b3, B:40:0x00bc, B:41:0x00c5, B:43:0x00d4, B:45:0x00d8, B:47:0x00e9, B:51:0x00f7, B:53:0x00fe, B:55:0x0105, B:57:0x010b, B:59:0x0112, B:61:0x0118, B:63:0x011e, B:65:0x0138, B:66:0x013c, B:68:0x0142, B:72:0x0180, B:73:0x0185, B:76:0x0151, B:78:0x015b, B:80:0x0161, B:81:0x0166, B:82:0x00c1, B:84:0x008f), top: B:3:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, com.kwai.filedownloader.c.b bVar, boolean z3) {
        com.kwai.filedownloader.c.c cVar;
        List<com.kwai.filedownloader.c.a> list;
        boolean z4 = false;
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "request start the task with url(%s) path(%s) isDirectory(%B)", str, str2, Boolean.valueOf(z));
        }
        int a2 = com.kwai.filedownloader.e.f.a(str, str2, z);
        com.kwai.filedownloader.c.c b2 = this.f3958a.b(a2);
        if (z || b2 != null) {
            cVar = b2;
            list = null;
        } else {
            int a3 = com.kwai.filedownloader.e.f.a(str, com.kwai.filedownloader.e.f.e(str2), true);
            com.kwai.filedownloader.c.c b3 = this.f3958a.b(a3);
            if (b3 == null || !str2.equals(b3.d())) {
                list = null;
            } else {
                if (com.kwai.filedownloader.e.d.f3885a) {
                    com.kwai.filedownloader.e.d.c(this, "task[%d] find model by dirCaseId[%d]", Integer.valueOf(a2), Integer.valueOf(a3));
                }
                list = this.f3958a.c(a3);
            }
            cVar = b3;
        }
        if (com.kwai.filedownloader.e.c.a(a2, cVar, (y) this, true)) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "has already started download %d", Integer.valueOf(a2));
            }
            return;
        }
        String d = cVar != null ? cVar.d() : com.kwai.filedownloader.e.f.a(str2, z, (String) null);
        if (com.kwai.filedownloader.e.c.a(a2, d, z2, true)) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "has already completed downloading %d", Integer.valueOf(a2));
            }
            return;
        }
        if (com.kwai.filedownloader.e.c.a(a2, cVar != null ? cVar.g() : 0L, cVar != null ? cVar.e() : com.kwai.filedownloader.e.f.b(d), d, this)) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "there is an another task with the same target-file-path %d %s", Integer.valueOf(a2), d);
                if (cVar != null) {
                    this.f3958a.e(a2);
                    this.f3958a.d(a2);
                }
            }
            return;
        }
        if (cVar == null || !(cVar.f() == -2 || cVar.f() == -1 || cVar.f() == 1 || cVar.f() == 6 || cVar.f() == 2)) {
            if (cVar == null) {
                cVar = new com.kwai.filedownloader.c.c();
            }
            cVar.a(str);
            cVar.a(str2, z);
            cVar.a(a2);
            cVar.a(0L);
            cVar.c(0L);
            cVar.a((byte) 1);
            cVar.b(1);
        } else if (cVar.a() == a2) {
            if (!TextUtils.equals(str, cVar.b())) {
                cVar.a(str);
            }
            if (z4) {
                this.f3958a.a(cVar);
            }
            this.f3959b.a(new DownloadLaunchRunnable.a().a(cVar).a(bVar).a(this).a(Integer.valueOf(i2)).b(Integer.valueOf(i)).a(Boolean.valueOf(z2)).b(Boolean.valueOf(z3)).c(Integer.valueOf(i3)).a());
        } else {
            this.f3958a.e(cVar.a());
            this.f3958a.d(cVar.a());
            cVar.a(a2);
            cVar.a(str2, z);
            if (list != null) {
                for (com.kwai.filedownloader.c.a aVar : list) {
                    aVar.a(a2);
                    this.f3958a.a(aVar);
                }
            }
        }
        z4 = true;
        if (z4) {
        }
        this.f3959b.a(new DownloadLaunchRunnable.a().a(cVar).a(bVar).a(this).a(Integer.valueOf(i2)).b(Integer.valueOf(i)).a(Boolean.valueOf(z2)).b(Boolean.valueOf(z3)).c(Integer.valueOf(i3)).a());
    }

    public final boolean a(int i) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "request pause the task %d", Integer.valueOf(i));
        }
        com.kwai.filedownloader.c.c b2 = this.f3958a.b(i);
        if (b2 == null) {
            return false;
        }
        b2.a((byte) -2);
        this.f3959b.b(i);
        return true;
    }

    @Override // com.kwai.filedownloader.y
    public final boolean a(com.kwai.filedownloader.c.c cVar) {
        if (cVar == null) {
            return false;
        }
        boolean c = this.f3959b.c(cVar.a());
        if (com.kwai.filedownloader.c.d.a(cVar.f())) {
            if (!c) {
                return false;
            }
        } else if (!c) {
            com.kwai.filedownloader.e.d.a(this, "%d status is[%s](not finish) & but not in the pool", Integer.valueOf(cVar.a()), Byte.valueOf(cVar.f()));
            return false;
        }
        return true;
    }

    public final boolean a(String str, String str2) {
        return g(com.kwai.filedownloader.e.f.a(str, str2));
    }

    public final long b(int i) {
        com.kwai.filedownloader.c.c b2 = this.f3958a.b(i);
        if (b2 == null) {
            return 0L;
        }
        int m = b2.m();
        if (m <= 1) {
            return b2.g();
        }
        List<com.kwai.filedownloader.c.a> c = this.f3958a.c(i);
        if (c != null && c.size() == m) {
            return com.kwai.filedownloader.c.a.a(c);
        }
        return 0L;
    }

    public final boolean b() {
        return this.f3959b.a() <= 0;
    }

    public final long c(int i) {
        com.kwai.filedownloader.c.c b2 = this.f3958a.b(i);
        if (b2 == null) {
            return 0L;
        }
        return b2.h();
    }

    public final void c() {
        this.f3958a.a();
    }

    public final byte d(int i) {
        com.kwai.filedownloader.c.c b2 = this.f3958a.b(i);
        if (b2 == null) {
            return (byte) 0;
        }
        return b2.f();
    }

    public final synchronized boolean e(int i) {
        return this.f3959b.a(i);
    }

    public final boolean f(int i) {
        if (i == 0) {
            com.kwai.filedownloader.e.d.d(this, "The task[%d] id is invalid, can't clear it.", Integer.valueOf(i));
            return false;
        } else if (g(i)) {
            com.kwai.filedownloader.e.d.d(this, "The task[%d] is downloading, can't clear it.", Integer.valueOf(i));
            return false;
        } else {
            this.f3958a.e(i);
            this.f3958a.d(i);
            return true;
        }
    }
}
