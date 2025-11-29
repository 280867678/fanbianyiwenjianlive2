package tencent.p558r7;

import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.ba */
/* loaded from: classes.dex */
public final class CallableC4787ba implements Callable {

    /* renamed from: a */
    public final /* synthetic */ C4991sa f18734a;

    /* renamed from: b */
    public final /* synthetic */ C4859ha f18735b;

    public CallableC4787ba(C4859ha haVar, C4991sa saVar) {
        this.f18735b = haVar;
        this.f18734a = saVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C4859ha haVar = this.f18735b;
        String str = this.f18734a.f19403a;
        Objects.requireNonNull(str, "null reference");
        C4860i L = haVar.m4218L(str);
        EnumC4848h hVar = EnumC4848h.ANALYTICS_STORAGE;
        if (L.m4186e(hVar) && C4860i.m4189b(this.f18734a.f19424v).m4186e(hVar)) {
            return this.f18735b.m4220J(this.f18734a).m4319N();
        }
        this.f18735b.mo4174d().f19586n.m3909a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
