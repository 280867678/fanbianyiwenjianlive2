package e;

import d.j.a.a;
import d.j.b.e;
import java.security.cert.Certificate;
import java.util.List;

/* loaded from: classes.dex */
public final class u extends e implements a<List<? extends Certificate>> {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f3397b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(List list) {
        super(0);
        this.f3397b = list;
    }

    @Override // d.j.a.a
    public List<? extends Certificate> b() {
        return this.f3397b;
    }
}
