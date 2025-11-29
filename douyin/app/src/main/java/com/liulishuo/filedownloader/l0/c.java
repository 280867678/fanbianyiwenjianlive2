package com.liulishuo.filedownloader.l0;

import com.liulishuo.filedownloader.a;
import com.liulishuo.filedownloader.k;
import com.liulishuo.filedownloader.l;

/* compiled from: FileDownloadNotificationListener.java */
/* loaded from: classes2.dex */
public abstract class c extends l {

    /* renamed from: a  reason: collision with root package name */
    private final b f7937a;

    public c(b bVar) {
        if (bVar != null) {
            this.f7937a = bVar;
            return;
        }
        throw new IllegalArgumentException("helper must not be null!");
    }

    public void a(int i) {
        a.b b2;
        if (i != 0 && (b2 = k.d().b(i)) != null) {
            e(b2.T());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.l
    public void a(a aVar) {
    }

    protected boolean a(a aVar, a aVar2) {
        return false;
    }

    public b b() {
        return this.f7937a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.l
    public void c(a aVar) {
        super.c(aVar);
        i(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.l
    public void d(a aVar) {
    }

    public void d(a aVar, int i, int i2) {
        if (!h(aVar)) {
            this.f7937a.a(aVar.a(), aVar.F(), aVar.k());
        }
    }

    public void e(a aVar) {
        a f;
        if (!h(aVar) && (f = f(aVar)) != null) {
            this.f7937a.a((b) f);
        }
    }

    protected abstract a f(a aVar);

    public void g(a aVar) {
        if (!h(aVar)) {
            this.f7937a.a(aVar.a(), aVar.U());
            a d2 = this.f7937a.d(aVar.a());
            if (!a(aVar, d2) && d2 != null) {
                d2.a();
            }
        }
    }

    protected boolean h(a aVar) {
        return false;
    }

    public void i(a aVar) {
        if (!h(aVar)) {
            this.f7937a.a(aVar.a(), aVar.U());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.l
    public void b(a aVar, int i, int i2) {
        e(aVar);
        i(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.l
    public void a(a aVar, Throwable th, int i, int i2) {
        super.a(aVar, th, i, i2);
        i(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.l
    public void c(a aVar, int i, int i2) {
        d(aVar, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.l
    public void b(a aVar) {
        g(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.l
    public void a(a aVar, int i, int i2) {
        g(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.liulishuo.filedownloader.l
    public void a(a aVar, Throwable th) {
        g(aVar);
    }
}
