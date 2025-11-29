package com.liulishuo.filedownloader.p272e;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadList;
import com.liulishuo.filedownloader.FileDownloadListener;

/* renamed from: com.liulishuo.filedownloader.e.c */
/* loaded from: classes2.dex */
public abstract class FileDownloadNotificationListener extends FileDownloadListener {

    /* renamed from: a */
    private final FileDownloadNotificationHelper f27398a;

    /* renamed from: a */
    protected boolean m13799a(BaseDownloadTask aVar, BaseNotificationItem aVar2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: b */
    public void mo6734b(BaseDownloadTask aVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: d */
    public void mo6730d(BaseDownloadTask aVar) {
    }

    /* renamed from: h */
    protected abstract BaseNotificationItem m13793h(BaseDownloadTask aVar);

    /* renamed from: i */
    protected boolean m13792i(BaseDownloadTask aVar) {
        return false;
    }

    public FileDownloadNotificationListener(FileDownloadNotificationHelper bVar) {
        if (bVar != null) {
            this.f27398a = bVar;
            return;
        }
        throw new IllegalArgumentException("helper must not be null!");
    }

    /* renamed from: b */
    public FileDownloadNotificationHelper m13798b() {
        return this.f27398a;
    }

    /* renamed from: a */
    public void m13800a(int i) {
        BaseDownloadTask.AbstractC4767b b;
        if (i != 0 && (b = FileDownloadList.m13655a().m13647b(i)) != null) {
            m13796e(b.mo13927P());
        }
    }

    /* renamed from: e */
    public void m13796e(BaseDownloadTask aVar) {
        BaseNotificationItem h;
        if (!m13792i(aVar) && (h = m13793h(aVar)) != null) {
            this.f27398a.m13804a((FileDownloadNotificationHelper) h);
        }
    }

    /* renamed from: f */
    public void m13795f(BaseDownloadTask aVar) {
        if (!m13792i(aVar)) {
            this.f27398a.m13806a(aVar.mo13880k(), aVar.mo13941B());
            BaseNotificationItem c = this.f27398a.m13802c(aVar.mo13880k());
            if (!m13799a(aVar, c) && c != null) {
                c.m13832a();
            }
        }
    }

    /* renamed from: g */
    public void m13794g(BaseDownloadTask aVar) {
        if (!m13792i(aVar)) {
            this.f27398a.m13806a(aVar.mo13880k(), aVar.mo13941B());
        }
    }

    /* renamed from: d */
    public void m13797d(BaseDownloadTask aVar, int i, int i2) {
        if (!m13792i(aVar)) {
            this.f27398a.m13805a(aVar.mo13880k(), aVar.mo13869v(), aVar.mo13866y());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6738a(BaseDownloadTask aVar, int i, int i2) {
        m13796e(aVar);
        m13794g(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6739a(BaseDownloadTask aVar) {
        super.mo6739a(aVar);
        m13794g(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: b */
    public void mo6733b(BaseDownloadTask aVar, int i, int i2) {
        m13797d(aVar, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6735a(BaseDownloadTask aVar, Throwable th, int i, int i2) {
        super.mo6735a(aVar, th, i, i2);
        m13794g(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: c */
    public void mo6732c(BaseDownloadTask aVar) {
        m13795f(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: c */
    public void mo6731c(BaseDownloadTask aVar, int i, int i2) {
        m13795f(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6736a(BaseDownloadTask aVar, Throwable th) {
        m13795f(aVar);
    }
}
