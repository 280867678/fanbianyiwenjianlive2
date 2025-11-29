package b.b.a.d;

import b.b.a.a.a;
import b.b.a.b.i;
import b.b.a.n;

/* loaded from: classes2.dex */
public class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f112a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n f113b;

    public d(e eVar, i iVar, n nVar) {
        this.f112a = iVar;
        this.f113b = nVar;
    }

    @Override // b.b.a.a.a
    public void a(Exception exc) {
        if (exc != null) {
            this.f112a.a(exc);
            return;
        }
        try {
            this.f112a.a((i) this.f113b);
        } catch (Exception e) {
            this.f112a.a(e);
        }
    }
}
