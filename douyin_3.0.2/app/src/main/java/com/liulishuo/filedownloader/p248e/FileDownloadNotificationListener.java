package com.liulishuo.filedownloader.p248e;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadList;
import com.liulishuo.filedownloader.FileDownloadListener;

/* renamed from: com.liulishuo.filedownloader.e.c */
/* loaded from: classes2.dex */
public abstract class FileDownloadNotificationListener extends FileDownloadListener {

    /* renamed from: a */
    private final FileDownloadNotificationHelper f25214a;

    /* renamed from: a */
    protected boolean m11397a(BaseDownloadTask aVar, BaseNotificationItem aVar2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: b */
    public void mo6559b(BaseDownloadTask aVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: d */
    public void mo6555d(BaseDownloadTask aVar) {
    }

    /* renamed from: h */
    protected abstract BaseNotificationItem m11391h(BaseDownloadTask aVar);

    /* renamed from: i */
    protected boolean m11390i(BaseDownloadTask aVar) {
        return false;
    }

    public FileDownloadNotificationListener(FileDownloadNotificationHelper bVar) {
        if (bVar != null) {
            this.f25214a = bVar;
            return;
        }
        throw new IllegalArgumentException("helper must not be null!");
    }

    /* renamed from: b */
    public FileDownloadNotificationHelper m11396b() {
        return this.f25214a;
    }

    /* renamed from: a */
    public void m11398a(int i) {
        BaseDownloadTask.AbstractC4378b b;
        if (i != 0 && (b = FileDownloadList.m11253a().m11245b(i)) != null) {
            m11394e(b.mo11525P());
        }
    }

    /* renamed from: e */
    public void m11394e(BaseDownloadTask aVar) {
        BaseNotificationItem h;
        if (!m11390i(aVar) && (h = m11391h(aVar)) != null) {
            this.f25214a.m11402a((FileDownloadNotificationHelper) h);
        }
    }

    /* renamed from: f */
    public void m11393f(BaseDownloadTask aVar) {
        if (!m11390i(aVar)) {
            this.f25214a.m11404a(aVar.mo11478k(), aVar.mo11539B());
            BaseNotificationItem c = this.f25214a.m11400c(aVar.mo11478k());
            if (!m11397a(aVar, c) && c != null) {
                c.m11430a();
            }
        }
    }

    /* renamed from: g */
    public void m11392g(BaseDownloadTask aVar) {
        if (!m11390i(aVar)) {
            this.f25214a.m11404a(aVar.mo11478k(), aVar.mo11539B());
        }
    }

    /* renamed from: d */
    public void m11395d(BaseDownloadTask aVar, int i, int i2) {
        if (!m11390i(aVar)) {
            this.f25214a.m11403a(aVar.mo11478k(), aVar.mo11467v(), aVar.mo11464y());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6563a(BaseDownloadTask aVar, int i, int i2) {
        m11394e(aVar);
        m11392g(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6564a(BaseDownloadTask aVar) {
        super.mo6564a(aVar);
        m11392g(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: b */
    public void mo6558b(BaseDownloadTask aVar, int i, int i2) {
        m11395d(aVar, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6560a(BaseDownloadTask aVar, Throwable th, int i, int i2) {
        super.mo6560a(aVar, th, i, i2);
        m11392g(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: c */
    public void mo6557c(BaseDownloadTask aVar) {
        m11393f(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: c */
    public void mo6556c(BaseDownloadTask aVar, int i, int i2) {
        m11393f(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.FileDownloadListener
    /* renamed from: a */
    public void mo6561a(BaseDownloadTask aVar, Throwable th) {
        m11393f(aVar);
    }
}
