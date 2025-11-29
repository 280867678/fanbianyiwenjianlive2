package e.j0.j;

import e.j0.f.a;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class j extends a {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f f3255e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f3256f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ List f3257g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, boolean z, String str2, boolean z2, f fVar, int i, List list) {
        super(str2, z2);
        this.f3255e = fVar;
        this.f3256f = i;
        this.f3257g = list;
    }

    @Override // e.j0.f.a
    public long a() {
        if (!this.f3255e.m.a(this.f3256f, this.f3257g)) {
            return -1L;
        }
        try {
            this.f3255e.A.E(this.f3256f, b.CANCEL);
            synchronized (this.f3255e) {
                this.f3255e.C.remove(Integer.valueOf(this.f3256f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
