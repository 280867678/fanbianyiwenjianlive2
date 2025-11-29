package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import p063c.p118i.p119a.p120a.p124e2.C1765e;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.j2.r */
/* loaded from: classes.dex */
public class C2090r extends C1765e {

    /* renamed from: a */
    public final C2091s f9100a;

    /* renamed from: b */
    public final String f9101b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2090r(Throwable th, C2091s c2091s) {
        super(r1.length() != 0 ? "Decoder failed: ".concat(r1) : new String("Decoder failed: "), th);
        String str = null;
        String valueOf = String.valueOf(c2091s == null ? null : c2091s.f9102a);
        this.f9100a = c2091s;
        this.f9101b = C2476p0.f10472a >= 21 ? m18819a(th) : str;
    }

    /* renamed from: a */
    private static String m18819a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
