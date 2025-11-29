package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import p063c.p120j.p184b.p185a.C2669g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.h */
/* loaded from: classes.dex */
public final class C2723h {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m17296a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        } else if (obj2 != null) {
        } else {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @CanIgnoreReturnValue
    /* renamed from: b */
    public static int m17295b(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m17294c(boolean z) {
        C2669g.m17388n(z, "no calls to next() since the last call to remove()");
    }
}
