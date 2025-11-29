package d.l.c;

import d.l.c.m;

/* loaded from: classes.dex */
class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ m.b f10673a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ m f10674b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(m mVar, m.b bVar) {
        this.f10674b = mVar;
        this.f10673a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f10674b.a(this.f10673a);
    }
}
