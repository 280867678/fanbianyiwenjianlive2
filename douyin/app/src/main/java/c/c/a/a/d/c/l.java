package c.c.a.a.d.c;

/* loaded from: classes.dex */
final class l extends h {

    /* renamed from: b  reason: collision with root package name */
    private final k f2723b = new k();

    @Override // c.c.a.a.d.c.h
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        } else if (th2 != null) {
            this.f2723b.a(th, true).add(th2);
        } else {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
    }
}
