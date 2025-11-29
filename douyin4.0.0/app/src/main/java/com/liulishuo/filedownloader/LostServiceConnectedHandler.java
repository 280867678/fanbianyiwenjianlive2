package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.ae */
/* loaded from: classes2.dex */
public class LostServiceConnectedHandler extends FileDownloadConnectListener implements ILostServiceConnectedHandler {

    /* renamed from: a */
    private final ArrayList<BaseDownloadTask.AbstractC4767b> f27145a = new ArrayList<>();

    @Override // com.liulishuo.filedownloader.FileDownloadConnectListener
    /* renamed from: a */
    public void mo13780a() {
        IQueuesHandler m = FileDownloader.m13383a().m13344m();
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "The downloader service is connected.", new Object[0]);
        }
        synchronized (this.f27145a) {
            this.f27145a.clear();
            ArrayList arrayList = new ArrayList(m.mo14123b());
            for (BaseDownloadTask.AbstractC4767b bVar : (List) this.f27145a.clone()) {
                int S = bVar.mo13924S();
                if (m.mo14129a(S)) {
                    bVar.mo13927P().mo13896c().mo13864a();
                    if (!arrayList.contains(Integer.valueOf(S))) {
                        arrayList.add(Integer.valueOf(S));
                    }
                } else {
                    bVar.mo13918Y();
                }
            }
            m.mo14124a(arrayList);
        }
    }

    @Override // com.liulishuo.filedownloader.FileDownloadConnectListener
    /* renamed from: b */
    public void mo13778b() {
        if (m13777c() == DownloadServiceConnectChangedEvent.ConnectStatus.lost) {
            IQueuesHandler m = FileDownloader.m13383a().m13344m();
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "lost the connection to the file download service, and current active task size is %d", Integer.valueOf(FileDownloadList.m13655a().m13645c()));
            }
            if (FileDownloadList.m13655a().m13645c() > 0) {
                synchronized (this.f27145a) {
                    FileDownloadList.m13655a().m13649a(this.f27145a);
                    Iterator<BaseDownloadTask.AbstractC4767b> it = this.f27145a.iterator();
                    while (it.hasNext()) {
                        it.next().mo13920W();
                    }
                    m.mo14130a();
                }
                try {
                    FileDownloader.m13383a().m13351g();
                } catch (IllegalStateException unused) {
                    FileDownloadLog.m13736d(this, "restart service failed, you may need to restart downloading manually when the app comes back to foreground", new Object[0]);
                }
            }
        } else if (FileDownloadList.m13655a().m13645c() > 0) {
            FileDownloadLog.m13736d(this, "file download service has be unbound but the size of active tasks are not empty %d ", Integer.valueOf(FileDownloadList.m13655a().m13645c()));
        }
    }

    @Override // com.liulishuo.filedownloader.ILostServiceConnectedHandler
    /* renamed from: a */
    public boolean mo14140a(BaseDownloadTask.AbstractC4767b bVar) {
        return !this.f27145a.isEmpty() && this.f27145a.contains(bVar);
    }

    @Override // com.liulishuo.filedownloader.ILostServiceConnectedHandler
    /* renamed from: b */
    public void mo14139b(BaseDownloadTask.AbstractC4767b bVar) {
        if (!this.f27145a.isEmpty()) {
            synchronized (this.f27145a) {
                this.f27145a.remove(bVar);
            }
        }
    }

    @Override // com.liulishuo.filedownloader.ILostServiceConnectedHandler
    /* renamed from: c */
    public boolean mo14138c(BaseDownloadTask.AbstractC4767b bVar) {
        if (!FileDownloader.m13383a().m13347j()) {
            synchronized (this.f27145a) {
                if (!FileDownloader.m13383a().m13347j()) {
                    if (FileDownloadLog.f27424a) {
                        FileDownloadLog.m13737c(this, "Waiting for connecting with the downloader service... %d", Integer.valueOf(bVar.mo13927P().mo13880k()));
                    }
                    FileDownloadServiceProxy.m13501a().mo13317a(FileDownloadHelper.m13752a());
                    if (!this.f27145a.contains(bVar)) {
                        bVar.mo13920W();
                        this.f27145a.add(bVar);
                    }
                    return true;
                }
            }
        }
        mo14139b(bVar);
        return false;
    }
}
