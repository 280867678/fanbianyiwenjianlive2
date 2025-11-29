package com.liulishuo.filedownloader.services;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p271d.IFileDownloadIPCCallback;
import com.liulishuo.filedownloader.p271d.IFileDownloadIPCService;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import java.lang.ref.WeakReference;

/* renamed from: com.liulishuo.filedownloader.services.d */
/* loaded from: classes2.dex */
public class FDServiceSeparateHandler extends IFileDownloadIPCService.AbstractBinderC4806a implements MessageSnapshotFlow.AbstractC4840b, IFileDownloadServiceHandler {

    /* renamed from: p */
    private final RemoteCallbackList<IFileDownloadIPCCallback> f27627p = new RemoteCallbackList<>();

    /* renamed from: q */
    private final FileDownloadManager f27628q;

    /* renamed from: r */
    private final WeakReference<FileDownloadService> f27629r;

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: a */
    public IBinder mo13410a(Intent intent) {
        return this;
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: a */
    public void mo13409a(Intent intent, int i, int i2) {
    }

    /* renamed from: b */
    private synchronized int m13467b(MessageSnapshot messageSnapshot) {
        int beginBroadcast;
        RemoteCallbackList<IFileDownloadIPCCallback> remoteCallbackList;
        beginBroadcast = this.f27627p.beginBroadcast();
        for (int i = 0; i < beginBroadcast; i++) {
            try {
                this.f27627p.getBroadcastItem(i).mo13397a(messageSnapshot);
            } catch (RemoteException e) {
                FileDownloadLog.m13739a(this, e, "callback error", new Object[0]);
                remoteCallbackList = this.f27627p;
            }
        }
        remoteCallbackList = this.f27627p;
        remoteCallbackList.finishBroadcast();
        return beginBroadcast;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FDServiceSeparateHandler(WeakReference<FileDownloadService> weakReference, FileDownloadManager gVar) {
        this.f27629r = weakReference;
        this.f27628q = gVar;
        MessageSnapshotFlow.m13611a().m13609a(this);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13463a(IFileDownloadIPCCallback aVar) throws RemoteException {
        this.f27627p.register(aVar);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: b */
    public void mo13457b(IFileDownloadIPCCallback aVar) throws RemoteException {
        this.f27627p.unregister(aVar);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public boolean mo13462a(String str, String str2) throws RemoteException {
        return this.f27628q.m13445a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13461a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException {
        this.f27628q.m13444a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public boolean mo13465a(int i) throws RemoteException {
        return this.f27628q.m13442b(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13466a() throws RemoteException {
        this.f27628q.m13449a();
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: b */
    public boolean mo13458b(int i) throws RemoteException {
        return this.f27628q.m13437f(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: c */
    public long mo13455c(int i) throws RemoteException {
        return this.f27628q.m13440c(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: d */
    public long mo13454d(int i) throws RemoteException {
        return this.f27628q.m13439d(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: e */
    public byte mo13453e(int i) throws RemoteException {
        return this.f27628q.m13438e(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: b */
    public boolean mo13459b() throws RemoteException {
        return this.f27628q.m13443b();
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13464a(int i, Notification notification) throws RemoteException {
        WeakReference<FileDownloadService> weakReference = this.f27629r;
        if (weakReference != null && weakReference.get() != null) {
            this.f27629r.get().startForeground(i, notification);
        }
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo13460a(boolean z) throws RemoteException {
        WeakReference<FileDownloadService> weakReference = this.f27629r;
        if (weakReference != null && weakReference.get() != null) {
            this.f27629r.get().stopForeground(z);
        }
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: f */
    public boolean mo13452f(int i) throws RemoteException {
        return this.f27628q.m13436g(i);
    }

    @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCService
    /* renamed from: c */
    public void mo13456c() throws RemoteException {
        this.f27628q.m13441c();
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: d */
    public void mo13408d() {
        MessageSnapshotFlow.m13611a().m13609a((MessageSnapshotFlow.AbstractC4840b) null);
    }

    @Override // com.liulishuo.filedownloader.message.MessageSnapshotFlow.AbstractC4840b
    /* renamed from: a */
    public void mo13468a(MessageSnapshot messageSnapshot) {
        m13467b(messageSnapshot);
    }
}
