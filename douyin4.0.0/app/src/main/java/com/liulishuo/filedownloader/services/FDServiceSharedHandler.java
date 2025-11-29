package com.liulishuo.filedownloader.services;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.liulishuo.filedownloader.FileDownloadServiceProxy;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p271d.IFileDownloadIPCCallback;
import com.liulishuo.filedownloader.p271d.IFileDownloadIPCService;
import java.lang.ref.WeakReference;

/* renamed from: com.liulishuo.filedownloader.services.e */
/* loaded from: classes2.dex */
public class FDServiceSharedHandler extends IFileDownloadIPCService.AbstractBinderC4806a implements IFileDownloadServiceHandler {

    /* renamed from: p */
    private final FileDownloadManager f27630p;

    /* renamed from: q */
    private final WeakReference<FileDownloadService> f27631q;

    /* compiled from: FDServiceSharedHandler.java */
    /* renamed from: com.liulishuo.filedownloader.services.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4850a {
        /* renamed from: a */
        void mo13407a();

        /* renamed from: a */
        void mo13406a(FDServiceSharedHandler eVar);
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: a */
    public IBinder mo13410a(Intent intent) {
        return null;
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13463a(IFileDownloadIPCCallback aVar) {
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: b */
    public void mo13457b(IFileDownloadIPCCallback aVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FDServiceSharedHandler(WeakReference<FileDownloadService> weakReference, FileDownloadManager gVar) {
        this.f27631q = weakReference;
        this.f27630p = gVar;
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public boolean mo13462a(String str, String str2) {
        return this.f27630p.m13445a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13461a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        this.f27630p.m13444a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public boolean mo13465a(int i) {
        return this.f27630p.m13442b(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13466a() {
        this.f27630p.m13449a();
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: b */
    public boolean mo13458b(int i) {
        return this.f27630p.m13437f(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: c */
    public long mo13455c(int i) {
        return this.f27630p.m13440c(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: d */
    public long mo13454d(int i) {
        return this.f27630p.m13439d(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: e */
    public byte mo13453e(int i) {
        return this.f27630p.m13438e(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: b */
    public boolean mo13459b() {
        return this.f27630p.m13443b();
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13464a(int i, Notification notification) {
        WeakReference<FileDownloadService> weakReference = this.f27631q;
        if (weakReference != null && weakReference.get() != null) {
            this.f27631q.get().startForeground(i, notification);
        }
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13460a(boolean z) {
        WeakReference<FileDownloadService> weakReference = this.f27631q;
        if (weakReference != null && weakReference.get() != null) {
            this.f27631q.get().stopForeground(z);
        }
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: f */
    public boolean mo13452f(int i) {
        return this.f27630p.m13436g(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: c */
    public void mo13456c() {
        this.f27630p.m13441c();
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: a */
    public void mo13409a(Intent intent, int i, int i2) {
        FileDownloadServiceProxy.m13500b().mo13406a(this);
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: d */
    public void mo13408d() {
        FileDownloadServiceProxy.m13500b().mo13407a();
    }
}
