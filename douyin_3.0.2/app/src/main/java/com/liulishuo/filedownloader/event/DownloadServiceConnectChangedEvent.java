package com.liulishuo.filedownloader.event;

/* loaded from: classes2.dex */
public class DownloadServiceConnectChangedEvent extends IDownloadEvent {

    /* renamed from: a */
    public static final String f25215a = "event.service.connect.changed";

    /* renamed from: d */
    private final ConnectStatus f25216d;

    /* renamed from: e */
    private final Class<?> f25217e;

    /* loaded from: classes2.dex */
    public enum ConnectStatus {
        connected,
        disconnected,
        lost
    }

    public DownloadServiceConnectChangedEvent(ConnectStatus connectStatus, Class<?> cls) {
        super(f25215a);
        this.f25216d = connectStatus;
        this.f25217e = cls;
    }

    /* renamed from: a */
    public ConnectStatus m11389a() {
        return this.f25216d;
    }

    /* renamed from: a */
    public boolean m11388a(Class<?> cls) {
        Class<?> cls2 = this.f25217e;
        return cls2 != null && cls2.getName().equals(cls.getName());
    }
}
