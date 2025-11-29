package com.liulishuo.filedownloader.services;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import com.liulishuo.filedownloader.FileDownloadServiceProxy;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p247d.IFileDownloadIPCCallback;
import com.liulishuo.filedownloader.p247d.IFileDownloadIPCService;
import java.lang.ref.WeakReference;

/* renamed from: com.liulishuo.filedownloader.services.e */
/* loaded from: classes2.dex */
public class FDServiceSharedHandler extends IFileDownloadIPCService.AbstractBinderC4417a implements IFileDownloadServiceHandler {

    /* renamed from: p */
    private final FileDownloadManager f25446p;

    /* renamed from: q */
    private final WeakReference<FileDownloadService> f25447q;

    /* compiled from: FDServiceSharedHandler.java */
    /* renamed from: com.liulishuo.filedownloader.services.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4461a {
        /* renamed from: a */
        void mo11005a();

        /* renamed from: a */
        void mo11004a(FDServiceSharedHandler eVar);
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: a */
    public IBinder mo11008a(Intent intent) {
        return null;
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11061a(IFileDownloadIPCCallback aVar) {
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: b */
    public void mo11055b(IFileDownloadIPCCallback aVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FDServiceSharedHandler(WeakReference<FileDownloadService> weakReference, FileDownloadManager gVar) {
        this.f25447q = weakReference;
        this.f25446p = gVar;
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public boolean mo11060a(String str, String str2) {
        return this.f25446p.m11043a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11059a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        this.f25446p.m11042a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public boolean mo11063a(int i) {
        return this.f25446p.m11040b(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11064a() {
        this.f25446p.m11047a();
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: b */
    public boolean mo11056b(int i) {
        return this.f25446p.m11035f(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: c */
    public long mo11053c(int i) {
        return this.f25446p.m11038c(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: d */
    public long mo11052d(int i) {
        return this.f25446p.m11037d(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: e */
    public byte mo11051e(int i) {
        return this.f25446p.m11036e(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: b */
    public boolean mo11057b() {
        return this.f25446p.m11041b();
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11062a(int i, Notification notification) {
        WeakReference<FileDownloadService> weakReference = this.f25447q;
        if (weakReference != null && weakReference.get() != null) {
            this.f25447q.get().startForeground(i, notification);
        }
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11058a(boolean z) {
        WeakReference<FileDownloadService> weakReference = this.f25447q;
        if (weakReference != null && weakReference.get() != null) {
            this.f25447q.get().stopForeground(z);
        }
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: f */
    public boolean mo11050f(int i) {
        return this.f25446p.m11034g(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: c */
    public void mo11054c() {
        this.f25446p.m11039c();
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: a */
    public void mo11007a(Intent intent, int i, int i2) {
        FileDownloadServiceProxy.m11098b().mo11004a(this);
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: d */
    public void mo11006d() {
        FileDownloadServiceProxy.m11098b().mo11005a();
    }
}
