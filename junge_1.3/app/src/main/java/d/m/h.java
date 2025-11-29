package d.m;

import d.j.a.b;
import d.j.b.d;
import d.j.b.e;
import d.k.c;

/* loaded from: classes.dex */
public final class h extends e implements b<c, String> {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CharSequence f2947b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(CharSequence charSequence) {
        super(1);
        this.f2947b = charSequence;
    }

    @Override // d.j.a.b
    public String c(c cVar) {
        c cVar2 = cVar;
        d.d(cVar2, "it");
        return e.w(this.f2947b, cVar2);
    }
}
