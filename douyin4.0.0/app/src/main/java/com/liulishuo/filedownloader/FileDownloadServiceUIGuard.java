package com.liulishuo.filedownloader;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p271d.IFileDownloadIPCCallback;
import com.liulishuo.filedownloader.p271d.IFileDownloadIPCService;
import com.liulishuo.filedownloader.p274g.DownloadServiceNotConnectedHelper;
import com.liulishuo.filedownloader.services.BaseFileServiceUIGuard;
import com.liulishuo.filedownloader.services.FileDownloadService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.liulishuo.filedownloader.u */
/* loaded from: classes2.dex */
public class FileDownloadServiceUIGuard extends BaseFileServiceUIGuard<BinderC4853a, IFileDownloadIPCService> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public FileDownloadServiceUIGuard() {
        super(FileDownloadService.SeparateProcessService.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public BinderC4853a mo13401b() {
        return new BinderC4853a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public IFileDownloadIPCService mo13400b(IBinder iBinder) {
        return IFileDownloadIPCService.AbstractBinderC4806a.m13861a(iBinder);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo13399b(IFileDownloadIPCService bVar, BinderC4853a aVar) throws RemoteException {
        bVar.mo13463a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public void mo13403a(IFileDownloadIPCService bVar, BinderC4853a aVar) throws RemoteException {
        bVar.mo13457b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: FileDownloadServiceUIGuard.java */
    /* renamed from: com.liulishuo.filedownloader.u$a */
    /* loaded from: classes2.dex */
    public static class BinderC4853a extends IFileDownloadIPCCallback.AbstractBinderC4804a {
        protected BinderC4853a() {
        }

        @Override // com.liulishuo.filedownloader.p271d.IFileDownloadIPCCallback
        /* renamed from: a */
        public void mo13397a(MessageSnapshot messageSnapshot) throws RemoteException {
            MessageSnapshotFlow.m13611a().m13610a(messageSnapshot);
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo13314a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13765a(str, str2, z);
        }
        try {
            m13493i().mo13461a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo13319a(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13768a(i);
        }
        try {
            return m13493i().mo13465a(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo13315a(String str, String str2) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13766a(str, str2);
        }
        try {
            return m13493i().mo13462a(str, str2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public long mo13312b(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13761b(i);
        }
        try {
            return m13493i().mo13455c(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public long mo13309c(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13759c(i);
        }
        try {
            return m13493i().mo13454d(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public byte mo13307d(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13758d(i);
        }
        try {
            return m13493i().mo13453e(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return (byte) 0;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public void mo13310c() {
        if (!mo13306e()) {
            DownloadServiceNotConnectedHelper.m13769a();
            return;
        }
        try {
            m13493i().mo13466a();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public boolean mo13308d() {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13762b();
        }
        try {
            m13493i().mo13459b();
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return true;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13318a(int i, Notification notification) {
        if (!mo13306e()) {
            DownloadServiceNotConnectedHelper.m13767a(i, notification);
            return;
        }
        try {
            m13493i().mo13464a(i, notification);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo13313a(boolean z) {
        if (!mo13306e()) {
            DownloadServiceNotConnectedHelper.m13763a(z);
            return;
        }
        try {
            try {
                m13493i().mo13460a(z);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        } finally {
            this.f27612a = false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo13305e(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13757e(i);
        }
        try {
            return m13493i().mo13458b(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public boolean mo13303f(int i) {
        if (!mo13306e()) {
            return DownloadServiceNotConnectedHelper.m13756f(i);
        }
        try {
            return m13493i().mo13452f(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public void mo13304f() {
        if (!mo13306e()) {
            DownloadServiceNotConnectedHelper.m13760c();
            return;
        }
        try {
            m13493i().mo13456c();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
