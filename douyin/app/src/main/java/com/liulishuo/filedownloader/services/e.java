package com.liulishuo.filedownloader.services;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.liulishuo.filedownloader.FileDownloadServiceProxy;
import com.liulishuo.filedownloader.k0.b;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import java.lang.ref.WeakReference;

/* compiled from: FDServiceSharedHandler.java */
/* loaded from: classes2.dex */
public class e extends b.a implements j {
    private final g s;
    private final WeakReference<FileDownloadService> t;

    /* compiled from: FDServiceSharedHandler.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void a(e eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(WeakReference<FileDownloadService> weakReference, g gVar) {
        this.t = weakReference;
        this.s = gVar;
    }

    @Override // com.liulishuo.filedownloader.services.j
    public IBinder a(Intent intent) {
        return null;
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void a(com.liulishuo.filedownloader.k0.a aVar) {
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean a(String str, String str2) {
        return this.s.a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void b(com.liulishuo.filedownloader.k0.a aVar) {
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean b(int i) {
        return this.s.f(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean c(int i) {
        return this.s.g(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean d() {
        return this.s.b();
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void e() {
        this.s.c();
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public long f(int i) {
        return this.s.b(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        this.s.a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void b() {
        this.s.a();
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean d(int i) {
        return this.s.a(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public long e(int i) {
        return this.s.d(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public byte a(int i) {
        return this.s.c(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void a(int i, Notification notification) {
        WeakReference<FileDownloadService> weakReference = this.t;
        if (weakReference != null && weakReference.get() != null) {
            this.t.get().startForeground(i, notification);
        }
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void a(boolean z) {
        WeakReference<FileDownloadService> weakReference = this.t;
        if (weakReference != null && weakReference.get() != null) {
            this.t.get().stopForeground(z);
        }
    }

    @Override // com.liulishuo.filedownloader.services.j
    public void a(Intent intent, int i, int i2) {
        FileDownloadServiceProxy.a().a(this);
    }

    @Override // com.liulishuo.filedownloader.services.j
    public void a() {
        FileDownloadServiceProxy.a().a();
    }
}
