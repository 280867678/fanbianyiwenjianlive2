package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.p250g.FileDownloadLog;

/* renamed from: com.liulishuo.filedownloader.l */
/* loaded from: classes2.dex */
public abstract class FileDownloadListener {
    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6564a(BaseDownloadTask aVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo6563a(BaseDownloadTask aVar, int i, int i2);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6562a(BaseDownloadTask aVar, String str, boolean z, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo6561a(BaseDownloadTask aVar, Throwable th);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6560a(BaseDownloadTask aVar, Throwable th, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m11237a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo6559b(BaseDownloadTask aVar) throws Throwable {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract void mo6558b(BaseDownloadTask aVar, int i, int i2);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public abstract void mo6557c(BaseDownloadTask aVar);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public abstract void mo6556c(BaseDownloadTask aVar, int i, int i2);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public abstract void mo6555d(BaseDownloadTask aVar);

    public FileDownloadListener() {
    }

    public FileDownloadListener(int i) {
        FileDownloadLog.m11334d(this, "not handle priority any more", new Object[0]);
    }
}
