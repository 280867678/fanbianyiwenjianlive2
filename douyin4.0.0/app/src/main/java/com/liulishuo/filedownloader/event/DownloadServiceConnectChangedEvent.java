package com.liulishuo.filedownloader.event;

/* loaded from: classes2.dex */
public class DownloadServiceConnectChangedEvent extends IDownloadEvent {

    /* renamed from: a */
    public static final String f27399a = "event.service.connect.changed";

    /* renamed from: d */
    private final ConnectStatus f27400d;

    /* renamed from: e */
    private final Class<?> f27401e;

    /* loaded from: classes2.dex */
    public enum ConnectStatus {
        connected,
        disconnected,
        lost
    }

    public DownloadServiceConnectChangedEvent(ConnectStatus connectStatus, Class<?> cls) {
        super(f27399a);
        this.f27400d = connectStatus;
        this.f27401e = cls;
    }

    /* renamed from: a */
    public ConnectStatus m13791a() {
        return this.f27400d;
    }

    /* renamed from: a */
    public boolean m13790a(Class<?> cls) {
        Class<?> cls2 = this.f27401e;
        return cls2 != null && cls2.getName().equals(cls.getName());
    }
}
