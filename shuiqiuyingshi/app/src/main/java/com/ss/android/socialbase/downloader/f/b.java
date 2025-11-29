package com.ss.android.socialbase.downloader.f;

/* compiled from: BufferQueue.java */
/* loaded from: classes6.dex */
class b implements c, d, e {

    /* renamed from: a  reason: collision with root package name */
    private final int f4665a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4666b;
    private final Object c = new Object();
    private final Object d = new Object();
    private a e;
    private a f;
    private a g;
    private a h;
    private a i;
    private volatile boolean j;
    private int k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(int i, int i2) {
        i = i < 64 ? 64 : i;
        i2 = i2 < 8192 ? 8192 : i2;
        this.f4665a = i;
        this.f4666b = i2;
    }

    @Override // com.ss.android.socialbase.downloader.f.d
    public a a() throws p, InterruptedException {
        a aVar;
        a aVar2 = this.i;
        if (aVar2 != null) {
            this.i = aVar2.d;
            aVar2.d = null;
            return aVar2;
        }
        synchronized (this.d) {
            aVar = this.g;
            while (aVar == null) {
                if (this.j) {
                    throw new p("read");
                }
                this.d.wait();
                aVar = this.g;
            }
            this.i = aVar.d;
            this.h = null;
            this.g = null;
            aVar.d = null;
        }
        return aVar;
    }

    @Override // com.ss.android.socialbase.downloader.f.c
    public void a(a aVar) {
        synchronized (this.c) {
            a aVar2 = this.f;
            if (aVar2 == null) {
                this.f = aVar;
                this.e = aVar;
            } else {
                aVar2.d = aVar;
                this.f = aVar;
            }
            this.c.notify();
        }
    }

    @Override // com.ss.android.socialbase.downloader.f.c
    public a b() throws p, InterruptedException {
        synchronized (this.c) {
            if (this.j) {
                throw new p("obtain");
            }
            a aVar = this.e;
            if (aVar == null) {
                int i = this.k;
                if (i < this.f4665a) {
                    this.k = i + 1;
                    return new a(this.f4666b);
                }
                do {
                    this.c.wait();
                    if (this.j) {
                        throw new p("obtain");
                    }
                    aVar = this.e;
                } while (aVar == null);
            }
            this.e = aVar.d;
            if (aVar == this.f) {
                this.f = null;
            }
            aVar.d = null;
            return aVar;
        }
    }

    @Override // com.ss.android.socialbase.downloader.f.e
    public void b(a aVar) {
        synchronized (this.d) {
            a aVar2 = this.h;
            if (aVar2 == null) {
                this.h = aVar;
                this.g = aVar;
                this.d.notify();
            } else {
                aVar2.d = aVar;
                this.h = aVar;
            }
        }
    }

    public void c() {
        this.j = true;
        synchronized (this.c) {
            this.c.notifyAll();
        }
        synchronized (this.d) {
            this.d.notifyAll();
        }
    }
}
