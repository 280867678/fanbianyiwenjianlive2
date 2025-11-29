package com.liulishuo.filedownloader;

/* renamed from: com.liulishuo.filedownloader.h */
/* loaded from: classes2.dex */
public abstract class FileDownloadLargeFileListener extends FileDownloadListener {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6738a(BaseDownloadTask aVar, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void m13669a(BaseDownloadTask aVar, long j, long j2);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6737a(BaseDownloadTask aVar, String str, boolean z, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m13668a(BaseDownloadTask aVar, String str, boolean z, long j, long j2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6735a(BaseDownloadTask aVar, Throwable th, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m13667a(BaseDownloadTask aVar, Throwable th, int i, long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: b */
    public void mo6733b(BaseDownloadTask aVar, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract void m13666b(BaseDownloadTask aVar, long j, long j2);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: c */
    public void mo6731c(BaseDownloadTask aVar, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public abstract void m13665c(BaseDownloadTask aVar, long j, long j2);

    public FileDownloadLargeFileListener() {
    }

    public FileDownloadLargeFileListener(int i) {
        super(i);
    }
}
