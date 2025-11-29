package d.c.b.a.f;

import android.content.Intent;
import d.c.b.a.e.m;

/* compiled from: AuthFailureError.java */
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private Intent f7479c;

    public b() {
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f7479c != null ? "User needs to (re)enter credentials." : super.getMessage();
    }

    public b(m mVar) {
        super(mVar);
    }
}
