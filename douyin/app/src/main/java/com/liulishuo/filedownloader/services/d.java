package com.liulishuo.filedownloader.services;

import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.liulishuo.filedownloader.k0.a;
import com.liulishuo.filedownloader.k0.b;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.c;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.n0.e;
import java.lang.ref.WeakReference;

/* compiled from: FDServiceSeparateHandler.java */
/* loaded from: classes2.dex */
public class d extends b.a implements c.b, j {
    private final RemoteCallbackList<a> s = new RemoteCallbackList<>();
    private final g t;
    private final WeakReference<FileDownloadService> u;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(WeakReference<FileDownloadService> weakReference, g gVar) {
        this.u = weakReference;
        this.t = gVar;
        c.a().a(this);
    }

    private synchronized int b(MessageSnapshot messageSnapshot) {
        int beginBroadcast;
        RemoteCallbackList<a> remoteCallbackList;
        beginBroadcast = this.s.beginBroadcast();
        for (int i = 0; i < beginBroadcast; i++) {
            try {
                this.s.getBroadcastItem(i).a(messageSnapshot);
            } catch (RemoteException e) {
                e.a(this, e, "callback error", new Object[0]);
                remoteCallbackList = this.s;
            }
        }
        remoteCallbackList = this.s;
        remoteCallbackList.finishBroadcast();
        return beginBroadcast;
    }

    @Override // com.liulishuo.filedownloader.services.j
    public IBinder a(Intent intent) {
        return this;
    }

    @Override // com.liulishuo.filedownloader.services.j
    public void a(Intent intent, int i, int i2) {
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void a(a aVar) throws RemoteException {
        this.s.register(aVar);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean c(int i) throws RemoteException {
        return this.t.g(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean d() throws RemoteException {
        return this.t.b();
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void e() throws RemoteException {
        this.t.c();
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public long f(int i) throws RemoteException {
        return this.t.b(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean a(String str, String str2) throws RemoteException {
        return this.t.a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean d(int i) throws RemoteException {
        return this.t.a(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public long e(int i) throws RemoteException {
        return this.t.d(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) throws RemoteException {
        this.t.a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public byte a(int i) throws RemoteException {
        return this.t.c(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void a(int i, Notification notification) throws RemoteException {
        WeakReference<FileDownloadService> weakReference = this.u;
        if (weakReference != null && weakReference.get() != null) {
            this.u.get().startForeground(i, notification);
        }
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void b(a aVar) throws RemoteException {
        this.s.unregister(aVar);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void a(boolean z) throws RemoteException {
        WeakReference<FileDownloadService> weakReference = this.u;
        if (weakReference != null && weakReference.get() != null) {
            this.u.get().stopForeground(z);
        }
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public boolean b(int i) throws RemoteException {
        return this.t.f(i);
    }

    @Override // com.liulishuo.filedownloader.k0.b
    public void b() throws RemoteException {
        this.t.a();
    }

    @Override // com.liulishuo.filedownloader.services.j
    public void a() {
        c.a().a((c.b) null);
    }

    @Override // com.liulishuo.filedownloader.message.c.b
    public void a(MessageSnapshot messageSnapshot) {
        b(messageSnapshot);
    }
}
