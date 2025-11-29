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
import com.liulishuo.filedownloader.p250g.ExtraKeys;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.services.a */
/* loaded from: classes2.dex */
public abstract class BaseFileServiceUIGuard<CALLBACK extends Binder, INTERFACE extends IInterface> implements ServiceConnection, IFileDownloadServiceProxy {

    /* renamed from: c */
    private volatile INTERFACE f25430c;

    /* renamed from: d */
    private final Class<?> f25431d;

    /* renamed from: a */
    protected boolean f25428a = false;

    /* renamed from: e */
    private final HashMap<String, Object> f25432e = new HashMap<>();

    /* renamed from: f */
    private final List<Context> f25433f = new ArrayList();

    /* renamed from: g */
    private final ArrayList<Runnable> f25434g = new ArrayList<>();

    /* renamed from: b */
    private final CALLBACK f25429b = mo10999b();

    /* renamed from: a */
    protected abstract void mo11001a(INTERFACE r1, CALLBACK callback) throws RemoteException;

    /* renamed from: b */
    protected abstract CALLBACK mo10999b();

    /* renamed from: b */
    protected abstract INTERFACE mo10998b(IBinder iBinder);

    /* renamed from: b */
    protected abstract void mo10997b(INTERFACE r1, CALLBACK callback) throws RemoteException;

    /* renamed from: h */
    protected CALLBACK m11092h() {
        return this.f25429b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public INTERFACE m11091i() {
        return this.f25430c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseFileServiceUIGuard(Class<?> cls) {
        this.f25431d = cls;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f25430c = mo10998b(iBinder);
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "onServiceConnected %s %s", componentName, this.f25430c);
        }
        try {
            mo10997b(this.f25430c, this.f25429b);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        this.f25434g.clear();
        for (Runnable runnable : (List) this.f25434g.clone()) {
            runnable.run();
        }
        FileDownloadEventPool.m11369a().mo11382b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, this.f25431d));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "onServiceDisconnected %s %s", componentName, this.f25430c);
        }
        m11093b(true);
    }

    /* renamed from: b */
    private void m11093b(boolean z) {
        if (!z && this.f25430c != null) {
            try {
                mo11001a((BaseFileServiceUIGuard<CALLBACK, INTERFACE>) this.f25430c, (INTERFACE) this.f25429b);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "release connect resources %s", this.f25430c);
        }
        this.f25430c = null;
        FileDownloadEventPool.m11369a().mo11382b(new DownloadServiceConnectChangedEvent(z ? DownloadServiceConnectChangedEvent.ConnectStatus.lost : DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, this.f25431d));
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10915a(Context context) {
        mo10914a(context, (Runnable) null);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10914a(Context context, Runnable runnable) {
        if (!FileDownloadUtils.m11311a(context)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "bindStartByContext %s", context.getClass().getSimpleName());
            }
            Intent intent = new Intent(context, this.f25431d);
            if (runnable != null && !this.f25434g.contains(runnable)) {
                this.f25434g.add(runnable);
            }
            if (!this.f25433f.contains(context)) {
                this.f25433f.add(context);
            }
            this.f25428a = FileDownloadUtils.m11284e(context);
            intent.putExtra(ExtraKeys.f25233a, this.f25428a);
            context.bindService(intent, this, 1);
            if (this.f25428a) {
                if (FileDownloadLog.f25240a) {
                    FileDownloadLog.m11335c(this, "start foreground service", new Object[0]);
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
    public void mo10909b(Context context) {
        if (this.f25433f.contains(context)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "unbindByContext %s", context);
            }
            this.f25433f.remove(context);
            if (this.f25433f.isEmpty()) {
                m11093b(false);
            }
            Intent intent = new Intent(context, this.f25431d);
            context.unbindService(this);
            context.stopService(intent);
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: g */
    public boolean mo10900g() {
        return this.f25428a;
    }

    /* renamed from: a */
    protected Object m11094a(String str) {
        return this.f25432e.remove(str);
    }

    /* renamed from: a */
    protected String m11095a(Object obj) {
        if (obj == null) {
            return null;
        }
        String obj2 = obj.toString();
        this.f25432e.put(obj2, obj);
        return obj2;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo10904e() {
        return m11091i() != null;
    }
}
