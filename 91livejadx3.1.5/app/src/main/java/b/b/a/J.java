package b.b.a;

import b.b.a.a.a;
import b.b.a.a.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class J implements f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f50a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n f51b;
    public final /* synthetic */ a c;

    public J(r rVar, n nVar, a aVar) {
        this.f50a = rVar;
        this.f51b = nVar;
        this.c = aVar;
    }

    @Override // b.b.a.a.f
    public void a() {
        this.f50a.a(this.f51b);
        if (this.f51b.m() == 0 && this.c != null) {
            this.f50a.a((f) null);
            this.c.a(null);
        }
    }
}
