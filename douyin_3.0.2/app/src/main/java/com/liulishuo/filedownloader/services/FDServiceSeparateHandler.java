package com.liulishuo.filedownloader.services;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p247d.IFileDownloadIPCCallback;
import com.liulishuo.filedownloader.p247d.IFileDownloadIPCService;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import java.lang.ref.WeakReference;

/* renamed from: com.liulishuo.filedownloader.services.d */
/* loaded from: classes2.dex */
public class FDServiceSeparateHandler extends IFileDownloadIPCService.AbstractBinderC4417a implements MessageSnapshotFlow.AbstractC4451b, IFileDownloadServiceHandler {

    /* renamed from: p */
    private final RemoteCallbackList<IFileDownloadIPCCallback> f25443p = new RemoteCallbackList<>();

    /* renamed from: q */
    private final FileDownloadManager f25444q;

    /* renamed from: r */
    private final WeakReference<FileDownloadService> f25445r;

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: a */
    public IBinder mo11008a(Intent intent) {
        return this;
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: a */
    public void mo11007a(Intent intent, int i, int i2) {
    }

    /* renamed from: b */
    private synchronized int m11065b(MessageSnapshot messageSnapshot) {
        int beginBroadcast;
        RemoteCallbackList<IFileDownloadIPCCallback> remoteCallbackList;
        beginBroadcast = this.f25443p.beginBroadcast();
        for (int i = 0; i < beginBroadcast; i++) {
            try {
                this.f25443p.getBroadcastItem(i).mo10995a(messageSnapshot);
            } catch (RemoteException e) {
                FileDownloadLog.m11337a(this, e, "callback error", new Object[0]);
                remoteCallbackList = this.f25443p;
            }
        }
        remoteCallbackList = this.f25443p;
        remoteCallbackList.finishBroadcast();
        return beginBroadcast;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FDServiceSeparateHandler(WeakReference<FileDownloadService> weakReference, FileDownloadManager gVar) {
        this.f25445r = weakReference;
        this.f25444q = gVar;
        MessageSnapshotFlow.m11209a().m11207a(this);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11061a(IFileDownloadIPCCallback aVar) throws RemoteException {
        this.f25443p.register(aVar);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: b */
    public void mo11055b(IFileDownloadIPCCallback aVar) throws RemoteException {
        this.f25443p.unregister(aVar);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public boolean mo11060a(String str, String str2) throws RemoteException {
        return this.f25444q.m11043a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11059a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException {
        this.f25444q.m11042a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public boolean mo11063a(int i) throws RemoteException {
        return this.f25444q.m11040b(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11064a() throws RemoteException {
        this.f25444q.m11047a();
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: b */
    public boolean mo11056b(int i) throws RemoteException {
        return this.f25444q.m11035f(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: c */
    public long mo11053c(int i) throws RemoteException {
        return this.f25444q.m11038c(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: d */
    public long mo11052d(int i) throws RemoteException {
        return this.f25444q.m11037d(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: e */
    public byte mo11051e(int i) throws RemoteException {
        return this.f25444q.m11036e(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: b */
    public boolean mo11057b() throws RemoteException {
        return this.f25444q.m11041b();
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11062a(int i, Notification notification) throws RemoteException {
        WeakReference<FileDownloadService> weakReference = this.f25445r;
        if (weakReference != null && weakReference.get() != null) {
            this.f25445r.get().startForeground(i, notification);
        }
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: a */
    public void mo11058a(boolean z) throws RemoteException {
        WeakReference<FileDownloadService> weakReference = this.f25445r;
        if (weakReference != null && weakReference.get() != null) {
            this.f25445r.get().stopForeground(z);
        }
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: f */
    public boolean mo11050f(int i) throws RemoteException {
        return this.f25444q.m11034g(i);
    }

    @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCService
    /* renamed from: c */
    public void mo11054c() throws RemoteException {
        this.f25444q.m11039c();
    }

    @Override // com.liulishuo.filedownloader.services.IFileDownloadServiceHandler
    /* renamed from: d */
    public void mo11006d() {
        MessageSnapshotFlow.m11209a().m11207a((MessageSnapshotFlow.AbstractC4451b) null);
    }

    @Override // com.liulishuo.filedownloader.message.MessageSnapshotFlow.AbstractC4451b
    /* renamed from: a */
    public void mo11066a(MessageSnapshot messageSnapshot) {
        m11065b(messageSnapshot);
    }
}
