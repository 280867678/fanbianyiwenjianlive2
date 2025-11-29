package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import p063c.p118i.p119a.p120a.p124e2.C1747e;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.j2.r */
/* loaded from: classes.dex */
public class C2072r extends C1747e {

    /* renamed from: a */
    public final C2073s f9094a;

    /* renamed from: b */
    public final String f9095b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2072r(Throwable th, C2073s c2073s) {
        super(r1.length() != 0 ? "Decoder failed: ".concat(r1) : new String("Decoder failed: "), th);
        String str = null;
        String valueOf = String.valueOf(c2073s == null ? null : c2073s.f9096a);
        this.f9094a = c2073s;
        this.f9095b = C2458p0.f10466a >= 21 ? m9975a(th) : str;
    }

    /* renamed from: a */
    private static String m9975a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
