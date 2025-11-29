package e.j0.j;

import e.j0.f.a;
import f.e;
import java.io.IOException;

/* loaded from: classes.dex */
public final class h extends a {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f f3249e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f3250f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f3251g;
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, boolean z, String str2, boolean z2, f fVar, int i, e eVar, int i2, boolean z3) {
        super(str2, z2);
        this.f3249e = fVar;
        this.f3250f = i;
        this.f3251g = eVar;
        this.h = i2;
        this.i = z3;
    }

    @Override // e.j0.f.a
    public long a() {
        try {
            boolean d2 = this.f3249e.m.d(this.f3250f, this.f3251g, this.h, this.i);
            if (d2) {
                this.f3249e.A.E(this.f3250f, b.CANCEL);
            }
            if (!d2 && !this.i) {
                return -1L;
            }
            synchronized (this.f3249e) {
                this.f3249e.C.remove(Integer.valueOf(this.f3250f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
