package b.b.a;

import b.b.a.a.a;
import b.b.a.a.c;

/* loaded from: classes2.dex */
public abstract class q implements p {

    /* renamed from: a  reason: collision with root package name */
    public boolean f117a;

    /* renamed from: b  reason: collision with root package name */
    public a f118b;
    public c c;

    @Override // b.b.a.p
    public final void a(a aVar) {
        this.f118b = aVar;
    }

    @Override // b.b.a.p
    public void a(c cVar) {
        this.c = cVar;
    }

    public void b(Exception exc) {
        if (!this.f117a) {
            this.f117a = true;
            if (j() != null) {
                j().a(exc);
            }
        }
    }

    @Override // b.b.a.p
    public c g() {
        return this.c;
    }

    public final a j() {
        return this.f118b;
    }
}
