package p462j.p463a.p464a;

import android.database.SQLException;

/* renamed from: j.a.a.d */
/* loaded from: classes2.dex */
public class C7618d extends SQLException {
    public C7618d(String str) {
        super(str);
    }

    public C7618d(String str, Throwable th) {
        super(str);
        m443a(th);
    }

    /* renamed from: a */
    protected void m443a(Throwable th) {
        try {
            initCause(th);
        } catch (Throwable th2) {
            C7619e.m441b("Could not set initial cause", th2);
            C7619e.m441b("Initial cause is:", th);
        }
    }
}
