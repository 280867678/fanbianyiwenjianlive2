package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.p274g.FileDownloadLog;

/* renamed from: com.liulishuo.filedownloader.event.c */
/* loaded from: classes2.dex */
public abstract class IDownloadEvent {

    /* renamed from: b */
    public Runnable f27408b = null;

    /* renamed from: c */
    protected final String f27409c;

    public IDownloadEvent(String str) {
        this.f27409c = str;
    }

    public IDownloadEvent(String str, boolean z) {
        this.f27409c = str;
        if (z) {
            FileDownloadLog.m13736d(this, "do not handle ORDER any more, %s", str);
        }
    }

    /* renamed from: b */
    public final String m13787b() {
        return this.f27409c;
    }
}
