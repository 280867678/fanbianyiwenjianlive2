package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.ae */
/* loaded from: classes2.dex */
public class LostServiceConnectedHandler extends FileDownloadConnectListener implements ILostServiceConnectedHandler {

    /* renamed from: a */
    private final ArrayList<BaseDownloadTask.AbstractC4378b> f24961a = new ArrayList<>();

    @Override // com.liulishuo.filedownloader.FileDownloadConnectListener
    /* renamed from: a */
    public void mo11378a() {
        IQueuesHandler m = FileDownloader.m10981a().m10942m();
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "The downloader service is connected.", new Object[0]);
        }
        synchronized (this.f24961a) {
            this.f24961a.clear();
            ArrayList arrayList = new ArrayList(m.mo11721b());
            for (BaseDownloadTask.AbstractC4378b bVar : (List) this.f24961a.clone()) {
                int S = bVar.mo11522S();
                if (m.mo11727a(S)) {
                    bVar.mo11525P().mo11494c().mo11462a();
                    if (!arrayList.contains(Integer.valueOf(S))) {
                        arrayList.add(Integer.valueOf(S));
                    }
                } else {
                    bVar.mo11516Y();
                }
            }
            m.mo11722a(arrayList);
        }
    }

    @Override // com.liulishuo.filedownloader.FileDownloadConnectListener
    /* renamed from: b */
    public void mo11376b() {
        if (m11375c() == DownloadServiceConnectChangedEvent.ConnectStatus.lost) {
            IQueuesHandler m = FileDownloader.m10981a().m10942m();
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "lost the connection to the file download service, and current active task size is %d", Integer.valueOf(FileDownloadList.m11253a().m11243c()));
            }
            if (FileDownloadList.m11253a().m11243c() > 0) {
                synchronized (this.f24961a) {
                    FileDownloadList.m11253a().m11247a(this.f24961a);
                    Iterator<BaseDownloadTask.AbstractC4378b> it = this.f24961a.iterator();
                    while (it.hasNext()) {
                        it.next().mo11518W();
                    }
                    m.mo11728a();
                }
                try {
                    FileDownloader.m10981a().m10949g();
                } catch (IllegalStateException unused) {
                    FileDownloadLog.m11334d(this, "restart service failed, you may need to restart downloading manually when the app comes back to foreground", new Object[0]);
                }
            }
        } else if (FileDownloadList.m11253a().m11243c() > 0) {
            FileDownloadLog.m11334d(this, "file download service has be unbound but the size of active tasks are not empty %d ", Integer.valueOf(FileDownloadList.m11253a().m11243c()));
        }
    }

    @Override // com.liulishuo.filedownloader.ILostServiceConnectedHandler
    /* renamed from: a */
    public boolean mo11738a(BaseDownloadTask.AbstractC4378b bVar) {
        return !this.f24961a.isEmpty() && this.f24961a.contains(bVar);
    }

    @Override // com.liulishuo.filedownloader.ILostServiceConnectedHandler
    /* renamed from: b */
    public void mo11737b(BaseDownloadTask.AbstractC4378b bVar) {
        if (!this.f24961a.isEmpty()) {
            synchronized (this.f24961a) {
                this.f24961a.remove(bVar);
            }
        }
    }

    @Override // com.liulishuo.filedownloader.ILostServiceConnectedHandler
    /* renamed from: c */
    public boolean mo11736c(BaseDownloadTask.AbstractC4378b bVar) {
        if (!FileDownloader.m10981a().m10945j()) {
            synchronized (this.f24961a) {
                if (!FileDownloader.m10981a().m10945j()) {
                    if (FileDownloadLog.f25240a) {
                        FileDownloadLog.m11335c(this, "Waiting for connecting with the downloader service... %d", Integer.valueOf(bVar.mo11525P().mo11478k()));
                    }
                    FileDownloadServiceProxy.m11099a().mo10915a(FileDownloadHelper.m11350a());
                    if (!this.f24961a.contains(bVar)) {
                        bVar.mo11518W();
                        this.f24961a.add(bVar);
                    }
                    return true;
                }
            }
        }
        mo11737b(bVar);
        return false;
    }
}
