package com.liulishuo.filedownloader.event;

/* renamed from: com.liulishuo.filedownloader.event.b */
/* loaded from: classes2.dex */
public class DownloadEventSampleListener extends IDownloadListener {

    /* renamed from: a */
    private final AbstractC4810a f27407a;

    /* compiled from: DownloadEventSampleListener.java */
    /* renamed from: com.liulishuo.filedownloader.event.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4810a {
        /* renamed from: a */
        boolean m13788a(IDownloadEvent cVar);
    }

    public DownloadEventSampleListener(AbstractC4810a aVar) {
        this.f27407a = aVar;
    }

    @Override // com.liulishuo.filedownloader.event.IDownloadListener
    /* renamed from: a */
    public boolean mo13779a(IDownloadEvent cVar) {
        AbstractC4810a aVar = this.f27407a;
        return aVar != null && aVar.m13788a(cVar);
    }
}
