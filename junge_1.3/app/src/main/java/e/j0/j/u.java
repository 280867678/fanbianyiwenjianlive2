package e.j0.j;

import d.j.b.d;
import java.io.IOException;

/* loaded from: classes.dex */
public final class u extends IOException {

    /* renamed from: b  reason: collision with root package name */
    public final b f3314b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(b bVar) {
        super("stream was reset: " + bVar);
        d.d(bVar, "errorCode");
        this.f3314b = bVar;
    }
}
