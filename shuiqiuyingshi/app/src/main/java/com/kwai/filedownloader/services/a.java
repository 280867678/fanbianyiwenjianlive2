package com.kwai.filedownloader.services;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.kwai.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.kwai.filedownloader.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class a<CALLBACK extends Binder, INTERFACE extends IInterface> implements ServiceConnection, u {

    /* renamed from: b  reason: collision with root package name */
    private volatile INTERFACE f3950b;
    private final Class<?> c;
    private final HashMap<String, Object> d = new HashMap<>();
    private final List<Context> e = new ArrayList();
    private final ArrayList<Runnable> f = new ArrayList<>();

    /* renamed from: a  reason: collision with root package name */
    private final CALLBACK f3949a = a();

    /* JADX INFO: Access modifiers changed from: protected */
    public a(Class<?> cls) {
        this.c = cls;
    }

    private void a(Context context, Runnable runnable) {
        if (!com.kwai.filedownloader.e.f.a(context)) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "bindStartByContext %s", context.getClass().getSimpleName());
            }
            Intent intent = new Intent(context, this.c);
            if (!this.e.contains(context)) {
                this.e.add(context);
            }
            context.bindService(intent, this, 1);
            context.startService(intent);
            return;
        }
        throw new IllegalStateException("Fatal-Exception: You can't bind the FileDownloadService in :filedownloader process.\n It's the invalid operation and is likely to cause unexpected problems.\n Maybe you want to use non-separate process mode for FileDownloader, More detail about non-separate mode, please move to wiki manually: https://github.com/lingochamp/FileDownloader/wiki/filedownloader.properties");
    }

    private void a(boolean z) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "release connect resources %s", this.f3950b);
        }
        this.f3950b = null;
        com.kwai.filedownloader.f.a().b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.lost, this.c));
    }

    protected abstract CALLBACK a();

    protected abstract INTERFACE a(IBinder iBinder);

    @Override // com.kwai.filedownloader.u
    public final void a(Context context) {
        a(context, (Runnable) null);
    }

    protected abstract void a(INTERFACE r1, CALLBACK callback);

    /* JADX INFO: Access modifiers changed from: protected */
    public final INTERFACE b() {
        return this.f3950b;
    }

    @Override // com.kwai.filedownloader.u
    public final boolean c() {
        return b() != null;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f3950b = a(iBinder);
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "onServiceConnected %s %s", componentName, this.f3950b);
        }
        try {
            a((a<CALLBACK, INTERFACE>) this.f3950b, (INTERFACE) this.f3949a);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        this.f.clear();
        for (Runnable runnable : (List) this.f.clone()) {
            runnable.run();
        }
        com.kwai.filedownloader.f.a().b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, this.c));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "onServiceDisconnected %s %s", componentName, this.f3950b);
        }
        a(true);
    }
}
