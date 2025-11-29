package com.liulishuo.filedownloader.event;

/* compiled from: DownloadEventSampleListener.java */
/* loaded from: classes2.dex */
public class b extends e {

    /* renamed from: a  reason: collision with root package name */
    private final a f7839a;

    /* compiled from: DownloadEventSampleListener.java */
    /* loaded from: classes2.dex */
    public interface a {
        boolean a(c cVar);
    }

    public b(a aVar) {
        this.f7839a = aVar;
    }

    @Override // com.liulishuo.filedownloader.event.e
    public boolean a(c cVar) {
        a aVar = this.f7839a;
        return aVar != null && aVar.a(cVar);
    }
}
