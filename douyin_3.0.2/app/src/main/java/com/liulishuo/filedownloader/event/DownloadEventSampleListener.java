package com.liulishuo.filedownloader.event;

/* renamed from: com.liulishuo.filedownloader.event.b */
/* loaded from: classes2.dex */
public class DownloadEventSampleListener extends IDownloadListener {

    /* renamed from: a */
    private final AbstractC4421a f25223a;

    /* compiled from: DownloadEventSampleListener.java */
    /* renamed from: com.liulishuo.filedownloader.event.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4421a {
        /* renamed from: a */
        boolean m11386a(IDownloadEvent cVar);
    }

    public DownloadEventSampleListener(AbstractC4421a aVar) {
        this.f25223a = aVar;
    }

    @Override // com.liulishuo.filedownloader.event.IDownloadListener
    /* renamed from: a */
    public boolean mo11377a(IDownloadEvent cVar) {
        AbstractC4421a aVar = this.f25223a;
        return aVar != null && aVar.m11386a(cVar);
    }
}
