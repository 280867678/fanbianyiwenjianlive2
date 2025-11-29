package p063c.p120j.p121a.p122a.p143j2;

import android.media.MediaCodec;
import p063c.p120j.p121a.p122a.p126e2.C1789e;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.j2.r */
/* loaded from: classes.dex */
public class C2114r extends C1789e {

    /* renamed from: a */
    public final C2115s f9128a;

    /* renamed from: b */
    public final String f9129b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2114r(Throwable th, C2115s c2115s) {
        super(r1.length() != 0 ? "Decoder failed: ".concat(r1) : new String("Decoder failed: "), th);
        String str = null;
        String valueOf = String.valueOf(c2115s == null ? null : c2115s.f9130a);
        this.f9128a = c2115s;
        this.f9129b = C2500p0.f10500a >= 21 ? m19826a(th) : str;
    }

    /* renamed from: a */
    private static String m19826a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
