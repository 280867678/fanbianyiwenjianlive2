package p465j.p466a.p467a;

import android.database.SQLException;

/* renamed from: j.a.a.d */
/* loaded from: classes2.dex */
public class C7591d extends SQLException {
    public C7591d(String str) {
        super(str);
    }

    public C7591d(String str, Throwable th) {
        super(str);
        mo26154a(th);
    }

    /* renamed from: a */
    protected void mo26154a(Throwable th) {
        try {
            initCause(th);
        } catch (Throwable th2) {
            C7592e.m32327b("Could not set initial cause", th2);
            C7592e.m32327b("Initial cause is:", th);
        }
    }
}
