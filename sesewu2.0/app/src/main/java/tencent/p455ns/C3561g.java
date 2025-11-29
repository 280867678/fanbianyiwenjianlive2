package tencent.p455ns;

import java.io.Serializable;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: Result.kt */
/* renamed from: tencent.ns.g */
/* loaded from: classes.dex */
public final class C3561g implements Serializable {
    public final Throwable exception;

    public C3561g(Throwable th) {
        C5964j.m2153e(th, "exception");
        this.exception = th;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3561g) && C5964j.m2157a(this.exception, ((C3561g) obj).exception);
    }

    public int hashCode() {
        return this.exception.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Failure(");
        T.append(this.exception);
        T.append(')');
        return T.toString();
    }
}
