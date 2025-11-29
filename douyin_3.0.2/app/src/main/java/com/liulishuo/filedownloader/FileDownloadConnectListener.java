package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.event.IDownloadEvent;
import com.liulishuo.filedownloader.event.IDownloadListener;

/* renamed from: com.liulishuo.filedownloader.f */
/* loaded from: classes2.dex */
public abstract class FileDownloadConnectListener extends IDownloadListener {

    /* renamed from: a */
    private DownloadServiceConnectChangedEvent.ConnectStatus f25226a;

    /* renamed from: a */
    public abstract void mo11378a();

    /* renamed from: b */
    public abstract void mo11376b();

    @Override // com.liulishuo.filedownloader.event.IDownloadListener
    /* renamed from: a */
    public boolean mo11377a(IDownloadEvent cVar) {
        if (!(cVar instanceof DownloadServiceConnectChangedEvent)) {
            return false;
        }
        this.f25226a = ((DownloadServiceConnectChangedEvent) cVar).m11389a();
        if (this.f25226a == DownloadServiceConnectChangedEvent.ConnectStatus.connected) {
            mo11378a();
            return false;
        }
        mo11376b();
        return false;
    }

    /* renamed from: c */
    public DownloadServiceConnectChangedEvent.ConnectStatus m11375c() {
        return this.f25226a;
    }
}
