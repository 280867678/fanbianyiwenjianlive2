package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.p250g.FileDownloadLog;

/* renamed from: com.liulishuo.filedownloader.event.c */
/* loaded from: classes2.dex */
public abstract class IDownloadEvent {

    /* renamed from: b */
    public Runnable f25224b = null;

    /* renamed from: c */
    protected final String f25225c;

    public IDownloadEvent(String str) {
        this.f25225c = str;
    }

    public IDownloadEvent(String str, boolean z) {
        this.f25225c = str;
        if (z) {
            FileDownloadLog.m11334d(this, "do not handle ORDER any more, %s", str);
        }
    }

    /* renamed from: b */
    public final String m11385b() {
        return this.f25225c;
    }
}
