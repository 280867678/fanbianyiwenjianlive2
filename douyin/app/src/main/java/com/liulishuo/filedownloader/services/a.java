package com.liulishuo.filedownloader.services;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.g;
import com.liulishuo.filedownloader.n0.b;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import com.liulishuo.filedownloader.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: BaseFileServiceUIGuard.java */
/* loaded from: classes2.dex */
public abstract class a<CALLBACK extends Binder, INTERFACE extends IInterface> implements y, ServiceConnection {
    private volatile INTERFACE p0;
    private final Class<?> q0;
    protected boolean r0 = false;
    private final HashMap<String, Object> s0 = new HashMap<>();
    private final List<Context> t0 = new ArrayList();
    private final ArrayList<Runnable> u0 = new ArrayList<>();
    private final CALLBACK o0 = a();

    /* JADX INFO: Access modifiers changed from: protected */
    public a(Class<?> cls) {
        this.q0 = cls;
    }

    private void b(boolean z) {
        if (!z && this.p0 != null) {
            try {
                b(this.p0, this.o0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        if (e.f7971a) {
            e.a(this, "release connect resources %s", this.p0);
        }
        this.p0 = null;
        g.a().a(new DownloadServiceConnectChangedEvent(z ? DownloadServiceConnectChangedEvent.ConnectStatus.lost : DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, this.q0));
    }

    protected abstract CALLBACK a();

    protected abstract INTERFACE a(IBinder iBinder);

    @Override // com.liulishuo.filedownloader.y
    public void a(Context context, Runnable runnable) {
        if (!h.c(context)) {
            if (e.f7971a) {
                e.a(this, "bindStartByContext %s", context.getClass().getSimpleName());
            }
            Intent intent = new Intent(context, this.q0);
            if (runnable != null && !this.u0.contains(runnable)) {
                this.u0.add(runnable);
            }
            if (!this.t0.contains(context)) {
                this.t0.add(context);
            }
            this.r0 = h.f(context);
            intent.putExtra(b.f7968a, this.r0);
            context.bindService(intent, this, 1);
            if (this.r0) {
                if (e.f7971a) {
                    e.a(this, "start foreground service", new Object[0]);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    context.startForegroundService(intent);
                    return;
                }
                return;
            }
            context.startService(intent);
            return;
        }
        throw new IllegalStateException("Fatal-Exception: You can't bind the FileDownloadService in :filedownloader process.\n It's the invalid operation and is likely to cause unexpected problems.\n Maybe you want to use non-separate process mode for FileDownloader, More detail about non-separate mode, please move to wiki manually: https://github.com/lingochamp/FileDownloader/wiki/filedownloader.properties");
    }

    protected abstract void a(INTERFACE r1, CALLBACK callback) throws RemoteException;

    protected abstract void b(INTERFACE r1, CALLBACK callback) throws RemoteException;

    protected CALLBACK c() {
        return this.o0;
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean f() {
        return this.r0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public INTERFACE g() {
        return this.p0;
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean isConnected() {
        return g() != null;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.p0 = a(iBinder);
        if (e.f7971a) {
            e.a(this, "onServiceConnected %s %s", componentName, this.p0);
        }
        try {
            a((a<CALLBACK, INTERFACE>) this.p0, (INTERFACE) this.o0);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        this.u0.clear();
        for (Runnable runnable : (List) this.u0.clone()) {
            runnable.run();
        }
        g.a().a(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, this.q0));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (e.f7971a) {
            e.a(this, "onServiceDisconnected %s %s", componentName, this.p0);
        }
        b(true);
    }

    @Override // com.liulishuo.filedownloader.y
    public void b(Context context) {
        a(context, (Runnable) null);
    }

    @Override // com.liulishuo.filedownloader.y
    public void a(Context context) {
        if (this.t0.contains(context)) {
            if (e.f7971a) {
                e.a(this, "unbindByContext %s", context);
            }
            this.t0.remove(context);
            if (this.t0.isEmpty()) {
                b(false);
            }
            Intent intent = new Intent(context, this.q0);
            context.unbindService(this);
            context.stopService(intent);
        }
    }

    protected Object a(String str) {
        return this.s0.remove(str);
    }

    protected String a(Object obj) {
        if (obj == null) {
            return null;
        }
        String obj2 = obj.toString();
        this.s0.put(obj2, obj);
        return obj2;
    }
}
