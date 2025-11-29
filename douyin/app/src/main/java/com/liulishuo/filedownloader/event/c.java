package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.n0.e;

/* compiled from: IDownloadEvent.java */
/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public Runnable f7840a = null;

    /* renamed from: b  reason: collision with root package name */
    protected final String f7841b;

    public c(String str) {
        this.f7841b = str;
    }

    public final String a() {
        return this.f7841b;
    }

    public c(String str, boolean z) {
        this.f7841b = str;
        if (z) {
            e.e(this, "do not handle ORDER any more, %s", str);
        }
    }
}
