package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p250g.DownloadServiceNotConnectedHelper;
import com.liulishuo.filedownloader.p250g.ExtraKeys;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import com.liulishuo.filedownloader.services.FDServiceSharedHandler;
import com.liulishuo.filedownloader.services.FileDownloadService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.liulishuo.filedownloader.t */
/* loaded from: classes2.dex */
public class FileDownloadServiceSharedTransmit implements FDServiceSharedHandler.AbstractC4461a, IFileDownloadServiceProxy {

    /* renamed from: a */
    private static final Class<?> f25470a = FileDownloadService.SharedMainProcessService.class;

    /* renamed from: b */
    private boolean f25471b = false;

    /* renamed from: c */
    private final ArrayList<Runnable> f25472c = new ArrayList<>();

    /* renamed from: d */
    private FDServiceSharedHandler f25473d;

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo10912a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11363a(str, str2, z);
        }
        this.f25473d.mo11059a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
        return true;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo10917a(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11366a(i);
        }
        return this.f25473d.mo11063a(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo10913a(String str, String str2) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11364a(str, str2);
        }
        return this.f25473d.mo11060a(str, str2);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public long mo10910b(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11359b(i);
        }
        return this.f25473d.mo11053c(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public long mo10907c(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11357c(i);
        }
        return this.f25473d.mo11052d(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public byte mo10905d(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11356d(i);
        }
        return this.f25473d.mo11051e(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public void mo10908c() {
        if (!mo10904e()) {
            DownloadServiceNotConnectedHelper.m11367a();
        } else {
            this.f25473d.mo11064a();
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public boolean mo10906d() {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11360b();
        }
        return this.f25473d.mo11057b();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo10904e() {
        return this.f25473d != null;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10915a(Context context) {
        mo10914a(context, (Runnable) null);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10914a(Context context, Runnable runnable) {
        if (runnable != null && !this.f25472c.contains(runnable)) {
            this.f25472c.add(runnable);
        }
        Intent intent = new Intent(context, f25470a);
        this.f25471b = FileDownloadUtils.m11284e(context);
        intent.putExtra(ExtraKeys.f25233a, this.f25471b);
        if (this.f25471b) {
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
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public void mo10909b(Context context) {
        context.stopService(new Intent(context, f25470a));
        this.f25473d = null;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10916a(int i, Notification notification) {
        if (!mo10904e()) {
            DownloadServiceNotConnectedHelper.m11365a(i, notification);
        } else {
            this.f25473d.mo11062a(i, notification);
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10911a(boolean z) {
        if (!mo10904e()) {
            DownloadServiceNotConnectedHelper.m11361a(z);
            return;
        }
        this.f25473d.mo11058a(z);
        this.f25471b = false;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo10903e(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11355e(i);
        }
        return this.f25473d.mo11056b(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public boolean mo10901f(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11354f(i);
        }
        return this.f25473d.mo11050f(i);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public void mo10902f() {
        if (!mo10904e()) {
            DownloadServiceNotConnectedHelper.m11358c();
        } else {
            this.f25473d.mo11054c();
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: g */
    public boolean mo10900g() {
        return this.f25471b;
    }

    @Override // com.liulishuo.filedownloader.services.FDServiceSharedHandler.AbstractC4461a
    /* renamed from: a */
    public void mo11004a(FDServiceSharedHandler eVar) {
        this.f25473d = eVar;
        this.f25472c.clear();
        for (Runnable runnable : (List) this.f25472c.clone()) {
            runnable.run();
        }
        FileDownloadEventPool.m11369a().mo11382b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, f25470a));
    }

    @Override // com.liulishuo.filedownloader.services.FDServiceSharedHandler.AbstractC4461a
    /* renamed from: a */
    public void mo11005a() {
        this.f25473d = null;
        FileDownloadEventPool.m11369a().mo11382b(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, f25470a));
    }
}
