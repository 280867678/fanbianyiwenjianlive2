package com.liulishuo.filedownloader;

import android.app.Application;
import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.a;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.model.FileDownloadTaskAtom;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import com.liulishuo.filedownloader.services.c;
import java.io.File;
import java.util.List;

/* compiled from: FileDownloader.java */
/* loaded from: classes2.dex */
public class v {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f8018c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private static final Object f8019d = new Object();

    /* renamed from: a  reason: collision with root package name */
    private a0 f8020a;

    /* renamed from: b  reason: collision with root package name */
    private z f8021b;

    /* compiled from: FileDownloader.java */
    /* loaded from: classes2.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final v f8022a = new v();

        private a() {
        }
    }

    public static c.a a(Application application) {
        d.a(application.getApplicationContext());
        c.a aVar = new c.a();
        com.liulishuo.filedownloader.j0.c.i().a(aVar);
        return aVar;
    }

    public static void b(Context context) {
        d.a(context.getApplicationContext());
    }

    public static void f(int i) {
        if (i > 0) {
            m.k = i;
            return;
        }
        throw new IllegalArgumentException("sub package size must more than 0");
    }

    public static void g(int i) {
        m.j = i;
    }

    public static void k() {
        g(-1);
    }

    public static void l() {
        g(10);
    }

    public static v m() {
        return a.f8022a;
    }

    public static boolean n() {
        return m.b();
    }

    public long c(int i) {
        a.b b2 = k.d().b(i);
        if (b2 == null) {
            return FileDownloadServiceProxy.c().e(i);
        }
        return b2.T().H();
    }

    public int d(int i) {
        List<a.b> c2 = k.d().c(i);
        if (c2 == null || c2.isEmpty()) {
            e.e(this, "request pause but not exist %d", Integer.valueOf(i));
            return 0;
        }
        for (a.b bVar : c2) {
            bVar.T().pause();
        }
        return c2.size();
    }

    public boolean e(int i) {
        if (k.d().b()) {
            return FileDownloadServiceProxy.c().c(i);
        }
        e.e(this, "Can't change the max network thread count, because there are actively executing tasks in FileDownloader, please try again after all actively executing tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
        return false;
    }

    public void h() {
        u.b().a();
        for (a.b bVar : k.d().a()) {
            bVar.T().pause();
        }
        if (FileDownloadServiceProxy.c().isConnected()) {
            FileDownloadServiceProxy.c().e();
        } else {
            f0.d();
        }
    }

    public void i() {
        if (g()) {
            FileDownloadServiceProxy.c().a(d.a());
        }
    }

    public boolean j() {
        if (!g() || !k.d().b() || !FileDownloadServiceProxy.c().d()) {
            return false;
        }
        i();
        return true;
    }

    public void b() {
        h();
        FileDownloadServiceProxy.c().b();
    }

    public boolean g() {
        return FileDownloadServiceProxy.c().isConnected();
    }

    public j f() {
        return new j();
    }

    public byte b(int i) {
        return b(i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z c() {
        if (this.f8021b == null) {
            synchronized (f8019d) {
                if (this.f8021b == null) {
                    this.f8021b = new d0();
                    a((f) this.f8021b);
                }
            }
        }
        return this.f8021b;
    }

    public i e() {
        return new i();
    }

    public static void a(Context context) {
        if (context != null) {
            b(context);
            return;
        }
        throw new IllegalArgumentException("the provided context must not be null!");
    }

    public byte b(int i, String str) {
        byte b2;
        a.b b3 = k.d().b(i);
        if (b3 == null) {
            b2 = FileDownloadServiceProxy.c().a(i);
        } else {
            b2 = b3.T().U();
        }
        if (str == null || b2 != 0 || !h.d(d.a()) || !new File(str).exists()) {
            return b2;
        }
        return (byte) -3;
    }

    public static void a(Context context, c.a aVar) {
        if (e.f7971a) {
            e.a(v.class, "init Downloader with params: %s %s", context, aVar);
        }
        if (context != null) {
            d.a(context.getApplicationContext());
            com.liulishuo.filedownloader.j0.c.i().a(aVar);
            return;
        }
        throw new IllegalArgumentException("the provided context must not be null!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0 d() {
        if (this.f8020a == null) {
            synchronized (f8018c) {
                if (this.f8020a == null) {
                    this.f8020a = new g0();
                }
            }
        }
        return this.f8020a;
    }

    public void b(f fVar) {
        g.a().b(DownloadServiceConnectChangedEvent.e, fVar);
    }

    public com.liulishuo.filedownloader.a a(String str) {
        return new d(str);
    }

    public boolean a(l lVar, boolean z) {
        if (lVar == null) {
            e.e(this, "Tasks with the listener can't start, because the listener provided is null: [null, %B]", Boolean.valueOf(z));
            return false;
        } else if (z) {
            return d().b(lVar);
        } else {
            return d().a(lVar);
        }
    }

    public void a(l lVar) {
        u.b().a(lVar);
        for (a.b bVar : k.d().a(lVar)) {
            bVar.T().pause();
        }
    }

    public boolean a(int i, String str) {
        d(i);
        if (!FileDownloadServiceProxy.c().d(i)) {
            return false;
        }
        File file = new File(h.k(str));
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(str);
        if (!file2.exists()) {
            return true;
        }
        file2.delete();
        return true;
    }

    public long a(int i) {
        a.b b2 = k.d().b(i);
        if (b2 == null) {
            return FileDownloadServiceProxy.c().f(i);
        }
        return b2.T().x();
    }

    public byte a(String str, String str2) {
        return b(h.c(str, str2), str2);
    }

    public int a(String str, l lVar) {
        return a(str, h.h(str), lVar);
    }

    public int a(String str, String str2, l lVar) {
        return a(h.c(str, str2), lVar);
    }

    public int a(int i, l lVar) {
        a.b b2 = k.d().b(i);
        if (b2 == null) {
            return 0;
        }
        b2.T().b(lVar);
        return b2.T().a();
    }

    public void a() {
        if (!g()) {
            FileDownloadServiceProxy.c().b(d.a());
        }
    }

    public void a(Runnable runnable) {
        if (g()) {
            runnable.run();
        } else {
            FileDownloadServiceProxy.c().a(d.a(), runnable);
        }
    }

    public void a(f fVar) {
        g.a().a(DownloadServiceConnectChangedEvent.e, fVar);
    }

    public void a(int i, Notification notification) {
        FileDownloadServiceProxy.c().a(i, notification);
    }

    public void a(boolean z) {
        FileDownloadServiceProxy.c().a(z);
    }

    public boolean a(String str, String str2, long j) {
        e.e(this, "If you invoked this method, please remove it directly feel free, it doesn't need any longer", new Object[0]);
        return true;
    }

    public boolean a(List<FileDownloadTaskAtom> list) {
        e.e(this, "If you invoked this method, please remove it directly feel free, it doesn't need any longer", new Object[0]);
        return true;
    }
}
