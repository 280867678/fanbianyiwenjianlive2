package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p274g.DownloadServiceNotConnectedHelper;
import com.liulishuo.filedownloader.p274g.ExtraKeys;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import com.liulishuo.filedownloader.services.FDServiceSharedHandler;
import com.liulishuo.filedownloader.services.FileDownloadService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.liulishuo.filedownloader.t */
/* loaded from: classes2.dex */
public class FileDownloadServiceSharedTransmit implements FDServiceSharedHandler.AbstractC4850a, IFileDownloadServiceProxy {

    /* renamed from: a */
    private static final Class<?> f27654a = FileDownloadService.SharedMainProcessService.class;

    /* renamed from: b */
    private boolean f27655b = false;

    /* renamed from: c */
    private final ArrayList<Runnable> f27656c = new ArrayList<>();

    /* renamed from: d */
    private FDServiceSharedHandler f27657d;

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo13314a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13765a(str, str2, z);
        }
        this.f27657d.mo13461a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
        return true;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo13319a(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13768a(i);
        }
        return this.f27657d.mo13465a(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo13315a(String str, String str2) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13766a(str, str2);
        }
        return this.f27657d.mo13462a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public long mo13312b(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13761b(i);
        }
        return this.f27657d.mo13455c(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public long mo13309c(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13759c(i);
        }
        return this.f27657d.mo13454d(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public byte mo13307d(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13758d(i);
        }
        return this.f27657d.mo13453e(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public void mo13310c() {
        if (!mo13306e()) {
            DownloadServiceNotConnectedHelper.m13769a();
        } else {
            this.f27657d.mo13466a();
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public boolean mo13308d() {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13762b();
        }
        return this.f27657d.mo13459b();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo13306e() {
        return this.f27657d != null;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13317a(Context context) {
        mo13316a(context, (Runnable) null);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13316a(Context context, Runnable runnable) {
        if (runnable != null && !this.f27656c.contains(runnable)) {
            this.f27656c.add(runnable);
        }
        Intent intent = new Intent(context, f27654a);
        this.f27655b = FileDownloadUtils.m13686e(context);
        intent.putExtra(ExtraKeys.f27417a, this.f27655b);
        if (this.f27655b) {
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
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public void mo13311b(Context context) {
        context.stopService(new Intent(context, f27654a));
        this.f27657d = null;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13318a(int i, Notification notification) {
        if (!mo13306e()) {
            DownloadServiceNotConnectedHelper.m13767a(i, notification);
        } else {
            this.f27657d.mo13464a(i, notification);
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13313a(boolean z) {
        if (!mo13306e()) {
            DownloadServiceNotConnectedHelper.m13763a(z);
            return;
        }
        this.f27657d.mo13460a(z);
        this.f27655b = false;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo13305e(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13757e(i);
        }
        return this.f27657d.mo13458b(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public boolean mo13303f(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13756f(i);
        }
        return this.f27657d.mo13452f(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public void mo13304f() {
        if (!mo13306e()) {
            DownloadServiceNotConnectedHelper.m13760c();
        } else {
            this.f27657d.mo13456c();
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: g */
    public boolean mo13302g() {
        return this.f27655b;
    }

    @Override // com.liulishuo.filedownloader.services.FDServiceSharedHandler.AbstractC4850a
    /* renamed from: a */
    public void mo13406a(FDServiceSharedHandler eVar) {
        this.f27657d = eVar;
        this.f27656c.clear();
        for (Runnable runnable : (List) this.f27656c.clone()) {
            runnable.run();
        }
        FileDownloadEventPool.m13771a().mo13784b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, f27654a));
    }

    @Override // com.liulishuo.filedownloader.services.FDServiceSharedHandler.AbstractC4850a
    /* renamed from: a */
    public void mo13407a() {
        this.f27657d = null;
        FileDownloadEventPool.m13771a().mo13784b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, f27654a));
    }
}
