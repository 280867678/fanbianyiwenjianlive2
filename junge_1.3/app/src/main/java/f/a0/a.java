package f.a0;

import d.j.b.d;
import f.e;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f3426a;

    static {
        d.d("0123456789abcdef", "$this$asUtf8ToByteArray");
        byte[] bytes = "0123456789abcdef".getBytes(d.m.a.f2928a);
        d.c(bytes, "(this as java.lang.String).getBytes(charset)");
        f3426a = bytes;
    }

    public static final String a(e eVar, long j) {
        String str;
        d.d(eVar, "$this$readUtf8Line");
        long j2 = 1;
        if (j > 0) {
            long j3 = j - 1;
            if (eVar.z(j3) == ((byte) 13)) {
                str = eVar.G(j3);
                j2 = 2;
                eVar.j(j2);
                return str;
            }
        }
        str = eVar.G(j);
        eVar.j(j2);
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        if (r19 == false) goto L_0x005e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int b(f.e r17, f.p r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 175
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a0.a.b(f.e, f.p, boolean):int");
    }
}
