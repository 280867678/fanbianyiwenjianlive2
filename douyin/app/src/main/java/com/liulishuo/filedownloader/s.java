package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.n0.a;
import com.liulishuo.filedownloader.n0.b;
import com.liulishuo.filedownloader.n0.h;
import com.liulishuo.filedownloader.services.FileDownloadService;
import com.liulishuo.filedownloader.services.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FileDownloadServiceSharedTransmit.java */
/* loaded from: classes2.dex */
public class s implements y, e.a {
    private static final Class<?> r0 = FileDownloadService.SharedMainProcessService.class;
    private boolean o0 = false;
    private final ArrayList<Runnable> p0 = new ArrayList<>();
    private e q0;

    @Override // com.liulishuo.filedownloader.y
    public boolean a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        if (!isConnected()) {
            return a.a(str, str2, z);
        }
        this.q0.a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
        return true;
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean b(int i) {
        if (!isConnected()) {
            return a.e(i);
        }
        return this.q0.b(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean c(int i) {
        if (!isConnected()) {
            return a.f(i);
        }
        return this.q0.c(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean d() {
        if (!isConnected()) {
            return a.b();
        }
        return this.q0.d();
    }

    @Override // com.liulishuo.filedownloader.y
    public long e(int i) {
        if (!isConnected()) {
            return a.d(i);
        }
        return this.q0.e(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public long f(int i) {
        if (!isConnected()) {
            return a.b(i);
        }
        return this.q0.f(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean isConnected() {
        return this.q0 != null;
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean a(String str, String str2) {
        if (!isConnected()) {
            return a.a(str, str2);
        }
        return this.q0.a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.y
    public void b(Context context) {
        a(context, (Runnable) null);
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean d(int i) {
        if (!isConnected()) {
            return a.a(i);
        }
        return this.q0.d(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public void e() {
        if (!isConnected()) {
            a.c();
        } else {
            this.q0.e();
        }
    }

    @Override // com.liulishuo.filedownloader.y
    public boolean f() {
        return this.o0;
    }

    @Override // com.liulishuo.filedownloader.y
    public void b() {
        if (!isConnected()) {
            a.a();
        } else {
            this.q0.b();
        }
    }

    @Override // com.liulishuo.filedownloader.y
    public byte a(int i) {
        if (!isConnected()) {
            return a.c(i);
        }
        return this.q0.a(i);
    }

    @Override // com.liulishuo.filedownloader.y
    public void a(Context context, Runnable runnable) {
        if (runnable != null && !this.p0.contains(runnable)) {
            this.p0.add(runnable);
        }
        Intent intent = new Intent(context, r0);
        this.o0 = h.f(context);
        intent.putExtra(b.f7968a, this.o0);
        if (this.o0) {
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.a(this, "start foreground service", new Object[0]);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
                return;
            }
            return;
        }
        context.startService(intent);
    }

    @Override // com.liulishuo.filedownloader.y
    public void a(Context context) {
        context.stopService(new Intent(context, r0));
        this.q0 = null;
    }

    @Override // com.liulishuo.filedownloader.y
    public void a(int i, Notification notification) {
        if (!isConnected()) {
            a.a(i, notification);
        } else {
            this.q0.a(i, notification);
        }
    }

    @Override // com.liulishuo.filedownloader.y
    public void a(boolean z) {
        if (!isConnected()) {
            a.a(z);
            return;
        }
        this.q0.a(z);
        this.o0 = false;
    }

    @Override // com.liulishuo.filedownloader.services.e.a
    public void a(e eVar) {
        this.q0 = eVar;
        this.p0.clear();
        for (Runnable runnable : (List) this.p0.clone()) {
            runnable.run();
        }
        g.a().a(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, r0));
    }

    @Override // com.liulishuo.filedownloader.services.e.a
    public void a() {
        this.q0 = null;
        g.a().a(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, r0));
    }
}
