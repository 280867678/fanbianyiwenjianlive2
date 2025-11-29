package retrofit2.adapter.rxjava2;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18590z;
import io.reactivex.BackpressureStrategy;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import retrofit2.AbstractC21751c;
import retrofit2.AbstractC21753d;

/* renamed from: retrofit2.adapter.rxjava2.f */
/* loaded from: classes3.dex */
final class C21717f<R> implements AbstractC21753d<R, Object> {

    /* renamed from: a */
    private final Type f67416a;
    @Nullable

    /* renamed from: b */
    private final AbstractC17743ah f67417b;

    /* renamed from: c */
    private final boolean f67418c;

    /* renamed from: d */
    private final boolean f67419d;

    /* renamed from: e */
    private final boolean f67420e;

    /* renamed from: f */
    private final boolean f67421f;

    /* renamed from: g */
    private final boolean f67422g;

    /* renamed from: h */
    private final boolean f67423h;

    /* renamed from: i */
    private final boolean f67424i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21717f(Type type, @Nullable AbstractC17743ah ahVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f67416a = type;
        this.f67417b = ahVar;
        this.f67418c = z;
        this.f67419d = z2;
        this.f67420e = z3;
        this.f67421f = z4;
        this.f67422g = z5;
        this.f67423h = z6;
        this.f67424i = z7;
    }

    @Override // retrofit2.AbstractC21753d
    /* renamed from: a */
    public Type mo368a() {
        return this.f67416a;
    }

    @Override // retrofit2.AbstractC21753d
    /* renamed from: a */
    public Object mo367a(AbstractC21751c<R> cVar) {
        AbstractC18590z zVar;
        AbstractC18590z zVar2;
        if (this.f67418c) {
            zVar = new C21710b(cVar);
        } else {
            zVar = new C21712c(cVar);
        }
        if (this.f67419d) {
            zVar2 = new C21715e(zVar);
        } else {
            zVar2 = this.f67420e ? new C21708a(zVar) : zVar;
        }
        AbstractC17743ah ahVar = this.f67417b;
        if (ahVar != null) {
            zVar2 = zVar2.m15250c(ahVar);
        }
        if (this.f67421f) {
            return zVar2.m15463a(BackpressureStrategy.LATEST);
        }
        if (this.f67422g) {
            return zVar2.m15511J();
        }
        if (this.f67423h) {
            return zVar2.m15513I();
        }
        return this.f67424i ? zVar2.m15069w() : zVar2;
    }
}
