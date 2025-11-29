package com.liulishuo.filedownloader;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteException;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.p247d.IFileDownloadIPCCallback;
import com.liulishuo.filedownloader.p247d.IFileDownloadIPCService;
import com.liulishuo.filedownloader.p250g.DownloadServiceNotConnectedHelper;
import com.liulishuo.filedownloader.services.BaseFileServiceUIGuard;
import com.liulishuo.filedownloader.services.FileDownloadService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.liulishuo.filedownloader.u */
/* loaded from: classes2.dex */
public class FileDownloadServiceUIGuard extends BaseFileServiceUIGuard<BinderC4464a, IFileDownloadIPCService> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public FileDownloadServiceUIGuard() {
        super(FileDownloadService.SeparateProcessService.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public BinderC4464a mo10999b() {
        return new BinderC4464a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public IFileDownloadIPCService mo10998b(IBinder iBinder) {
        return IFileDownloadIPCService.AbstractBinderC4417a.m11459a(iBinder);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo10997b(IFileDownloadIPCService bVar, BinderC4464a aVar) throws RemoteException {
        bVar.mo11061a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public void mo11001a(IFileDownloadIPCService bVar, BinderC4464a aVar) throws RemoteException {
        bVar.mo11055b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: FileDownloadServiceUIGuard.java */
    /* renamed from: com.liulishuo.filedownloader.u$a */
    /* loaded from: classes2.dex */
    public static class BinderC4464a extends IFileDownloadIPCCallback.AbstractBinderC4415a {
        protected BinderC4464a() {
        }

        @Override // com.liulishuo.filedownloader.p247d.IFileDownloadIPCCallback
        /* renamed from: a */
        public void mo10995a(MessageSnapshot messageSnapshot) throws RemoteException {
            MessageSnapshotFlow.m11209a().m11208a(messageSnapshot);
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo10912a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11363a(str, str2, z);
        }
        try {
            m11091i().mo11059a(str, str2, z, i, i2, i3, z2, fileDownloadHeader, z3);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo10917a(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11366a(i);
        }
        try {
            return m11091i().mo11063a(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public boolean mo10913a(String str, String str2) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11364a(str, str2);
        }
        try {
            return m11091i().mo11060a(str, str2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: b */
    public long mo10910b(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11359b(i);
        }
        try {
            return m11091i().mo11053c(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public long mo10907c(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11357c(i);
        }
        try {
            return m11091i().mo11052d(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public byte mo10905d(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11356d(i);
        }
        try {
            return m11091i().mo11051e(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return (byte) 0;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: c */
    public void mo10908c() {
        if (!mo10904e()) {
            DownloadServiceNotConnectedHelper.m11367a();
            return;
        }
        try {
            m11091i().mo11064a();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: d */
    public boolean mo10906d() {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11360b();
        }
        try {
            m11091i().mo11057b();
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return true;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10916a(int i, Notification notification) {
        if (!mo10904e()) {
            DownloadServiceNotConnectedHelper.m11365a(i, notification);
            return;
        }
        try {
            m11091i().mo11062a(i, notification);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: a */
    public void mo10911a(boolean z) {
        if (!mo10904e()) {
            DownloadServiceNotConnectedHelper.m11361a(z);
            return;
        }
        try {
            try {
                m11091i().mo11058a(z);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        } finally {
            this.f25428a = false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: e */
    public boolean mo10903e(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11355e(i);
        }
        try {
            return m11091i().mo11056b(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public boolean mo10901f(int i) {
        if (!mo10904e()) {
            return DownloadServiceNotConnectedHelper.m11354f(i);
        }
        try {
            return m11091i().mo11050f(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadServiceProxy
    /* renamed from: f */
    public void mo10902f() {
        if (!mo10904e()) {
            DownloadServiceNotConnectedHelper.m11358c();
            return;
        }
        try {
            m11091i().mo11054c();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
