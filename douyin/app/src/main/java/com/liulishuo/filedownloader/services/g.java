package com.liulishuo.filedownloader.services;

import android.text.TextUtils;
import com.liulishuo.filedownloader.c0;
import com.liulishuo.filedownloader.f0;
import com.liulishuo.filedownloader.i0.a;
import com.liulishuo.filedownloader.j0.c;
import com.liulishuo.filedownloader.j0.d;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.model.b;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import java.util.List;

/* compiled from: FileDownloadManager.java */
/* loaded from: classes2.dex */
class g implements c0 {

    /* renamed from: a  reason: collision with root package name */
    private final a f8000a;

    /* renamed from: b  reason: collision with root package name */
    private final h f8001b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g() {
        c i = c.i();
        this.f8000a = i.a();
        this.f8001b = new h(i.d());
    }

    public synchronized void a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        List<com.liulishuo.filedownloader.model.a> list;
        FileDownloadModel fileDownloadModel;
        String str3;
        String str4;
        boolean z4 = true;
        if (e.f7971a) {
            e.a(this, "request start the task with url(%s) path(%s) isDirectory(%B)", str, str2, Boolean.valueOf(z));
        }
        f0.c();
        int a2 = h.a(str, str2, z);
        FileDownloadModel e = this.f8000a.e(a2);
        if (z || e != null) {
            fileDownloadModel = e;
            list = null;
        } else {
            int a3 = h.a(str, h.j(str2), true);
            FileDownloadModel e2 = this.f8000a.e(a3);
            if (e2 == null || !str2.equals(e2.l())) {
                list = null;
            } else {
                if (e.f7971a) {
                    e.a(this, "task[%d] find model by dirCaseId[%d]", Integer.valueOf(a2), Integer.valueOf(a3));
                }
                list = this.f8000a.d(a3);
            }
            fileDownloadModel = e2;
        }
        if (d.a(a2, fileDownloadModel, (c0) this, true)) {
            if (e.f7971a) {
                e.a(this, "has already started download %d", Integer.valueOf(a2));
            }
            return;
        }
        if (fileDownloadModel != null) {
            str3 = fileDownloadModel.l();
        } else {
            str3 = h.a(str2, z, (String) null);
        }
        if (d.a(a2, str3, z2, true)) {
            if (e.f7971a) {
                e.a(this, "has already completed downloading %d", Integer.valueOf(a2));
            }
            return;
        }
        long j = 0;
        if (fileDownloadModel != null) {
            j = fileDownloadModel.j();
        }
        if (fileDownloadModel != null) {
            str4 = fileDownloadModel.m();
        } else {
            str4 = h.k(str3);
        }
        if (d.a(a2, j, str4, str3, this)) {
            if (e.f7971a) {
                e.a(this, "there is an another task with the same target-file-path %d %s", Integer.valueOf(a2), str3);
            }
            if (fileDownloadModel != null) {
                this.f8000a.remove(a2);
                this.f8000a.b(a2);
            }
            return;
        }
        if (fileDownloadModel == null || !(fileDownloadModel.k() == -2 || fileDownloadModel.k() == -1 || fileDownloadModel.k() == 1 || fileDownloadModel.k() == 6 || fileDownloadModel.k() == 2)) {
            if (fileDownloadModel == null) {
                fileDownloadModel = new FileDownloadModel();
            }
            fileDownloadModel.d(str);
            fileDownloadModel.a(str2, z);
            fileDownloadModel.b(a2);
            fileDownloadModel.b(0L);
            fileDownloadModel.c(0L);
            fileDownloadModel.a((byte) 1);
            fileDownloadModel.a(1);
        } else if (fileDownloadModel.h() != a2) {
            this.f8000a.remove(fileDownloadModel.h());
            this.f8000a.b(fileDownloadModel.h());
            fileDownloadModel.b(a2);
            fileDownloadModel.a(str2, z);
            if (list != null) {
                for (com.liulishuo.filedownloader.model.a aVar : list) {
                    aVar.a(a2);
                    this.f8000a.a(aVar);
                }
            }
        } else if (!TextUtils.equals(str, fileDownloadModel.o())) {
            fileDownloadModel.d(str);
        } else {
            z4 = false;
        }
        if (z4) {
            this.f8000a.b(fileDownloadModel);
        }
        this.f8001b.a(new d.b().a(fileDownloadModel).a(fileDownloadHeader).a(this).c(Integer.valueOf(i2)).a(Integer.valueOf(i)).a(Boolean.valueOf(z2)).b(Boolean.valueOf(z3)).b(Integer.valueOf(i3)).a());
    }

    public long b(int i) {
        FileDownloadModel e = this.f8000a.e(i);
        if (e == null) {
            return 0L;
        }
        int d2 = e.d();
        if (d2 <= 1) {
            return e.j();
        }
        List<com.liulishuo.filedownloader.model.a> d3 = this.f8000a.d(i);
        if (d3 == null || d3.size() != d2) {
            return 0L;
        }
        return com.liulishuo.filedownloader.model.a.a(d3);
    }

    public void c() {
        List<Integer> b2 = this.f8001b.b();
        if (e.f7971a) {
            e.a(this, "pause all tasks %d", Integer.valueOf(b2.size()));
        }
        for (Integer num : b2) {
            f(num.intValue());
        }
    }

    public long d(int i) {
        FileDownloadModel e = this.f8000a.e(i);
        if (e == null) {
            return 0L;
        }
        return e.n();
    }

    public boolean e(int i) {
        return a(this.f8000a.e(i));
    }

    public boolean f(int i) {
        if (e.f7971a) {
            e.a(this, "request pause the task %d", Integer.valueOf(i));
        }
        FileDownloadModel e = this.f8000a.e(i);
        if (e == null) {
            return false;
        }
        e.a((byte) -2);
        this.f8001b.a(i);
        return true;
    }

    public synchronized boolean g(int i) {
        return this.f8001b.c(i);
    }

    public byte c(int i) {
        FileDownloadModel e = this.f8000a.e(i);
        if (e == null) {
            return (byte) 0;
        }
        return e.k();
    }

    public boolean b() {
        return this.f8001b.a() <= 0;
    }

    public boolean a(String str, String str2) {
        return e(h.c(str, str2));
    }

    @Override // com.liulishuo.filedownloader.c0
    public boolean a(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            return false;
        }
        boolean b2 = this.f8001b.b(fileDownloadModel.h());
        if (b.b(fileDownloadModel.k())) {
            if (!b2) {
                return false;
            }
        } else if (!b2) {
            e.b(this, "%d status is[%s](not finish) & but not in the pool", Integer.valueOf(fileDownloadModel.h()), Byte.valueOf(fileDownloadModel.k()));
            return false;
        }
        return true;
    }

    @Override // com.liulishuo.filedownloader.c0
    public int a(String str, int i) {
        return this.f8001b.a(str, i);
    }

    public boolean a(int i) {
        if (i == 0) {
            e.e(this, "The task[%d] id is invalid, can't clear it.", Integer.valueOf(i));
            return false;
        } else if (e(i)) {
            e.e(this, "The task[%d] is downloading, can't clear it.", Integer.valueOf(i));
            return false;
        } else {
            this.f8000a.remove(i);
            this.f8000a.b(i);
            return true;
        }
    }

    public void a() {
        this.f8000a.clear();
    }
}
