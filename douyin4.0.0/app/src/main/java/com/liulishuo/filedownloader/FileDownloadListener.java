package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.p274g.FileDownloadLog;

/* renamed from: com.liulishuo.filedownloader.l */
/* loaded from: classes2.dex */
public abstract class FileDownloadListener {
    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6739a(BaseDownloadTask aVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo6738a(BaseDownloadTask aVar, int i, int i2);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6737a(BaseDownloadTask aVar, String str, boolean z, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo6736a(BaseDownloadTask aVar, Throwable th);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6735a(BaseDownloadTask aVar, Throwable th, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m13639a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo6734b(BaseDownloadTask aVar) throws Throwable {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract void mo6733b(BaseDownloadTask aVar, int i, int i2);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public abstract void mo6732c(BaseDownloadTask aVar);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public abstract void mo6731c(BaseDownloadTask aVar, int i, int i2);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public abstract void mo6730d(BaseDownloadTask aVar);

    public FileDownloadListener() {
    }

    public FileDownloadListener(int i) {
        FileDownloadLog.m13736d(this, "not handle priority any more", new Object[0]);
    }
}
