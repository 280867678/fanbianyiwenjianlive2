package f.c.g;

import f.b.c.e;

/* compiled from: Mtop.java */
/* loaded from: classes.dex */
final class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ g f11590a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(g gVar) {
        this.f11590a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f11590a.f11589a.f11580e.executeExtraTask(this.f11590a.f11589a.f11579d);
        } catch (Throwable th) {
            e.a("mtopsdk.Mtop", this.f11590a.f11589a.f11578c + " [init] executeExtraTask error.", th);
        }
    }
}
