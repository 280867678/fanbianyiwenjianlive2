package e.a.u.a.f;

import e.a.k.a;
import e.a.k.b;

/* compiled from: LegacyS3ProgressListener.java */
/* loaded from: classes.dex */
public class f implements b {

    /* renamed from: a  reason: collision with root package name */
    public final i f7812a;

    public f(i iVar) {
        this.f7812a = iVar;
    }

    public i a() {
        return this.f7812a;
    }

    public final h b(a aVar) {
        return new h(aVar.b(), aVar.a());
    }

    @Override // e.a.k.b
    public void a(a aVar) {
        i iVar = this.f7812a;
        if (iVar != null) {
            iVar.a(b(aVar));
        }
    }
}
