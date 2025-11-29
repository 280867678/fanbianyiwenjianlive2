package p007c;

import java.util.Locale;

/* renamed from: c.c */
/* loaded from: classes.dex */
public class CancellationToken {

    /* renamed from: a */
    public final CancellationTokenSource f85a;

    public CancellationToken(CancellationTokenSource eVar) {
        this.f85a = eVar;
    }

    /* renamed from: a */
    public boolean m21536a() {
        return this.f85a.m21528d();
    }

    public String toString() {
        return String.format(Locale.US, "%s@%s[cancellationRequested=%s]", CancellationToken.class.getName(), Integer.toHexString(hashCode()), Boolean.toString(this.f85a.m21528d()));
    }
}
