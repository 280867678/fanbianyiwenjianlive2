package e.j0.j;

import e.j0.f.a;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class i extends a {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f f3252e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f3253f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ List f3254g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, boolean z, String str2, boolean z2, f fVar, int i, List list, boolean z3) {
        super(str2, z2);
        this.f3252e = fVar;
        this.f3253f = i;
        this.f3254g = list;
        this.h = z3;
    }

    @Override // e.j0.f.a
    public long a() {
        boolean b2 = this.f3252e.m.b(this.f3253f, this.f3254g, this.h);
        if (b2) {
            try {
                this.f3252e.A.E(this.f3253f, b.CANCEL);
            } catch (IOException unused) {
                return -1L;
            }
        }
        if (!b2 && !this.h) {
            return -1L;
        }
        synchronized (this.f3252e) {
            this.f3252e.C.remove(Integer.valueOf(this.f3253f));
        }
        return -1L;
    }
}
