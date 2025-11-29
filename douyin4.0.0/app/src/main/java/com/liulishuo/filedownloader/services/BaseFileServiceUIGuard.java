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
import com.liulishuo.filedownloader.FileDownloadEventPool;
import com.liulishuo.filedownloader.IFileDownloadServiceProxy;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.p274g.ExtraKeys;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.services.a */
/* loaded from: classes2.dex */
public abstract class BaseFileServiceUIGuard<CALLBACK extends Binder, INTERFACE extends IInterface> implements ServiceConnection, IFileDownloadServiceProxy {

    /* renamed from: c */
    private volatile INTERFACE f27614c;

    /* renamed from: d */
    private final Class<?> f27615d;

    /* renamed from: a */
    protected boolean f27612a = false;

    /* renamed from: e */
    private final HashMap<String, Object> f27616e = new HashMap<>();

    /* renamed from: f */
    private final List<Context> f27617f = new ArrayList();

    /* renamed from: g */
    private final ArrayList<Runnable> f27618g = new ArrayList<>();

    /* renamed from: b */
    private final CALLBACK f27613b = mo13401b();

    /* renamed from: a */
    protected abstract void mo13403a(INTERFACE r1, CALLBACK callback) throws RemoteException;

    /* renamed from: b */
    protected abstract CALLBACK mo13401b();

    /* renamed from: b */
    protected abstract INTERFACE mo13400b(IBinder iBinder);

    /* renamed from: b */
    protected abstract void mo13399b(INTERFACE r1, CALLBACK callback) throws RemoteException;

    /* renamed from: h */
    protected CALLBACK m13494h() {
        return this.f27613b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public INTERFACE m13493i() {
        return this.f27614c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseFileServiceUIGuard(Class<?> cls) {
        this.f27615d = cls;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f27614c = mo13400b(iBinder);
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "onServiceConnected %s %s", componentName, this.f27614c);
        }
        try {
            mo13399b(this.f27614c, this.f27613b);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        this.f27618g.clear();
        for (Runnable runnable : (List) this.f27618g.clone()) {
            runnable.run();
        }
        FileDownloadEventPool.m13771a().mo13784b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, this.f27615d));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "onServiceDisconnected %s %s", componentName, this.f27614c);
        }
        m13495b(true);
    }

    /* renamed from: b */
    private void m13495b(boolean z) {
        if (!z && this.f27614c != null) {
            try {
                mo13403a((BaseFileServiceUIGuard<CALLBACK, INTERFACE>) this.f27614c, (INTERFACE) this.f27613b);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "release connect resources %s", this.f27614c);
        }
        this.f27614c = null;
        FileDownloadEventPool.m13771a().mo13784b(new DownloadServiceConnectChangedEvent(z ? DownloadServiceConnectChangedEvent.ConnectStatus.lost : DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, this.f27615d));
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13317a(Context context) {
        mo13316a(context, (Runnable) null);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13316a(Context context, Runnable runnable) {
        if (!FileDownloadUtils.m13713a(context)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "bindStartByContext %s", context.getClass().getSimpleName());
            }
            Intent intent = new Intent(context, this.f27615d);
            if (runnable != null && !this.f27618g.contains(runnable)) {
                this.f27618g.add(runnable);
            }
            if (!this.f27617f.contains(context)) {
                this.f27617f.add(context);
            }
            this.f27612a = FileDownloadUtils.m13686e(context);
            intent.putExtra(ExtraKeys.f27417a, this.f27612a);
            context.bindService(intent, this, 1);
            if (this.f27612a) {
                if (FileDownloadLog.f27424a) {
                    FileDownloadLog.m13737c(this, "start foreground service", new Object[0]);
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

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public void mo13311b(Context context) {
        if (this.f27617f.contains(context)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "unbindByContext %s", context);
            }
            this.f27617f.remove(context);
            if (this.f27617f.isEmpty()) {
                m13495b(false);
            }
            Intent intent = new Intent(context, this.f27615d);
            context.unbindService(this);
            context.stopService(intent);
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: g */
    public boolean mo13302g() {
        return this.f27612a;
    }

    /* renamed from: a */
    protected Object m13496a(String str) {
        return this.f27616e.remove(str);
    }

    /* renamed from: a */
    protected String m13497a(Object obj) {
        if (obj == null) {
            return null;
        }
        String obj2 = obj.toString();
        this.f27616e.put(obj2, obj);
        return obj2;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo13306e() {
        return m13493i() != null;
    }
}
