package com.liulishuo.filedownloader.event;

/* loaded from: classes2.dex */
public class DownloadServiceConnectChangedEvent extends c {
    public static final String e = "event.service.connect.changed";

    /* renamed from: c  reason: collision with root package name */
    private final ConnectStatus f7835c;

    /* renamed from: d  reason: collision with root package name */
    private final Class<?> f7836d;

    /* loaded from: classes2.dex */
    public enum ConnectStatus {
        connected,
        disconnected,
        lost
    }

    public DownloadServiceConnectChangedEvent(ConnectStatus connectStatus, Class<?> cls) {
        super(e);
        this.f7835c = connectStatus;
        this.f7836d = cls;
    }

    public boolean a(Class<?> cls) {
        Class<?> cls2 = this.f7836d;
        return cls2 != null && cls2.getName().equals(cls.getName());
    }

    public ConnectStatus b() {
        return this.f7835c;
    }
}
