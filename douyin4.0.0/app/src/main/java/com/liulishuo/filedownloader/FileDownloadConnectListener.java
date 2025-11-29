package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.event.IDownloadEvent;
import com.liulishuo.filedownloader.event.IDownloadListener;

/* renamed from: com.liulishuo.filedownloader.f */
/* loaded from: classes2.dex */
public abstract class FileDownloadConnectListener extends IDownloadListener {

    /* renamed from: a */
    private DownloadServiceConnectChangedEvent.ConnectStatus f27410a;

    /* renamed from: a */
    public abstract void mo13780a();

    /* renamed from: b */
    public abstract void mo13778b();

    @Override // com.liulishuo.filedownloader.event.IDownloadListener
    /* renamed from: a */
    public boolean mo13779a(IDownloadEvent cVar) {
        if (!(cVar instanceof DownloadServiceConnectChangedEvent)) {
            return false;
        }
        this.f27410a = ((DownloadServiceConnectChangedEvent) cVar).m13791a();
        if (this.f27410a == DownloadServiceConnectChangedEvent.ConnectStatus.connected) {
            mo13780a();
            return false;
        }
        mo13778b();
        return false;
    }

    /* renamed from: c */
    public DownloadServiceConnectChangedEvent.ConnectStatus m13777c() {
        return this.f27410a;
    }
}
