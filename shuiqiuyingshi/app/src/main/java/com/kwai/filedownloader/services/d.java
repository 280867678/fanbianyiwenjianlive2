package com.kwai.filedownloader.services;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.kwai.filedownloader.b.b;
import com.kwai.filedownloader.message.MessageSnapshot;
import com.kwai.filedownloader.message.e;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class d extends b.a implements e.b, i {

    /* renamed from: a  reason: collision with root package name */
    private final RemoteCallbackList<com.kwai.filedownloader.b.a> f3954a = new RemoteCallbackList<>();

    /* renamed from: b  reason: collision with root package name */
    private final g f3955b;
    private final WeakReference<FileDownloadServiceProxy> c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(WeakReference<FileDownloadServiceProxy> weakReference, g gVar) {
        this.c = weakReference;
        this.f3955b = gVar;
        com.kwai.filedownloader.message.e.a().a(this);
    }

    private synchronized int b(MessageSnapshot messageSnapshot) {
        int beginBroadcast;
        RemoteCallbackList<com.kwai.filedownloader.b.a> remoteCallbackList;
        beginBroadcast = this.f3954a.beginBroadcast();
        for (int i = 0; i < beginBroadcast; i++) {
            try {
                this.f3954a.getBroadcastItem(i).a(messageSnapshot);
            } catch (RemoteException e) {
                com.kwai.filedownloader.e.d.a(this, e, "callback error", new Object[0]);
                remoteCallbackList = this.f3954a;
            }
        }
        remoteCallbackList = this.f3954a;
        remoteCallbackList.finishBroadcast();
        return beginBroadcast;
    }

    @Override // com.kwai.filedownloader.b.b
    public final void a() {
        this.f3955b.a();
    }

    @Override // com.kwai.filedownloader.b.b
    public final void a(int i, Notification notification) {
        WeakReference<FileDownloadServiceProxy> weakReference = this.c;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.c.get().context.startForeground(i, notification);
    }

    @Override // com.kwai.filedownloader.b.b
    public final void a(com.kwai.filedownloader.b.a aVar) {
        this.f3954a.register(aVar);
    }

    @Override // com.kwai.filedownloader.message.e.b
    public final void a(MessageSnapshot messageSnapshot) {
        b(messageSnapshot);
    }

    @Override // com.kwai.filedownloader.b.b
    public final void a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, com.kwai.filedownloader.c.b bVar, boolean z3) {
        this.f3955b.a(str, str2, z, i, i2, i3, z2, bVar, z3);
    }

    @Override // com.kwai.filedownloader.b.b
    public final void a(boolean z) {
        WeakReference<FileDownloadServiceProxy> weakReference = this.c;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.c.get().context.stopForeground(z);
    }

    @Override // com.kwai.filedownloader.b.b
    public final boolean a(int i) {
        return this.f3955b.a(i);
    }

    @Override // com.kwai.filedownloader.b.b
    public final boolean a(String str, String str2) {
        return this.f3955b.a(str, str2);
    }

    @Override // com.kwai.filedownloader.b.b
    public final void b(com.kwai.filedownloader.b.a aVar) {
        this.f3954a.unregister(aVar);
    }

    @Override // com.kwai.filedownloader.b.b
    public final boolean b() {
        return this.f3955b.b();
    }

    @Override // com.kwai.filedownloader.b.b
    public final boolean b(int i) {
        return this.f3955b.e(i);
    }

    @Override // com.kwai.filedownloader.b.b
    public final long c(int i) {
        return this.f3955b.b(i);
    }

    @Override // com.kwai.filedownloader.b.b
    public final void c() {
        this.f3955b.c();
    }

    @Override // com.kwai.filedownloader.b.b
    public final long d(int i) {
        return this.f3955b.c(i);
    }

    @Override // com.kwai.filedownloader.b.b
    public final byte e(int i) {
        return this.f3955b.d(i);
    }

    @Override // com.kwai.filedownloader.services.i
    public final void e() {
    }

    @Override // com.kwai.filedownloader.services.i
    public final IBinder f() {
        return this;
    }

    @Override // com.kwai.filedownloader.b.b
    public final boolean f(int i) {
        return this.f3955b.f(i);
    }

    @Override // com.kwai.filedownloader.services.i
    public final void g() {
        com.kwai.filedownloader.message.e.a().a((e.b) null);
    }
}
