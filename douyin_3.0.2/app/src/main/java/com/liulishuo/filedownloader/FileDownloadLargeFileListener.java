package com.liulishuo.filedownloader;

/* renamed from: com.liulishuo.filedownloader.h */
/* loaded from: classes2.dex */
public abstract class FileDownloadLargeFileListener extends FileDownloadListener {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6563a(BaseDownloadTask aVar, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void m11267a(BaseDownloadTask aVar, long j, long j2);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6562a(BaseDownloadTask aVar, String str, boolean z, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m11266a(BaseDownloadTask aVar, String str, boolean z, long j, long j2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6560a(BaseDownloadTask aVar, Throwable th, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m11265a(BaseDownloadTask aVar, Throwable th, int i, long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: b */
    public void mo6558b(BaseDownloadTask aVar, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract void m11264b(BaseDownloadTask aVar, long j, long j2);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: c */
    public void mo6556c(BaseDownloadTask aVar, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public abstract void m11263c(BaseDownloadTask aVar, long j, long j2);

    public FileDownloadLargeFileListener() {
    }

    public FileDownloadLargeFileListener(int i) {
        super(i);
    }
}
