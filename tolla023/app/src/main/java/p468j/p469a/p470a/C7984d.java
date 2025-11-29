package p468j.p469a.p470a;

import android.database.SQLException;

/* renamed from: j.a.a.d */
/* loaded from: classes2.dex */
public class C7984d extends SQLException {
    public C7984d(String str) {
        super(str);
    }

    public C7984d(String str, Throwable th) {
        super(str);
        m475a(th);
    }

    /* renamed from: a */
    protected void m475a(Throwable th) {
        try {
            initCause(th);
        } catch (Throwable th2) {
            C7985e.m473b("Could not set initial cause", th2);
            C7985e.m473b("Initial cause is:", th);
        }
    }
}
