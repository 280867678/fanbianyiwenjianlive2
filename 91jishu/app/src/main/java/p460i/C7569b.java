package p460i;

import p421f.p424c0.C7106d;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.b */
/* loaded from: classes2.dex */
public final class C7569b {
    /* renamed from: a */
    public static final byte[] m687a(String str) {
        C7261l.m1863e(str, "$this$asUtf8ToByteArray");
        byte[] bytes = str.getBytes(C7106d.f29104a);
        C7261l.m1864d(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* renamed from: b */
    public static final String m686b(byte[] bArr) {
        C7261l.m1863e(bArr, "$this$toUtf8String");
        return new String(bArr, C7106d.f29104a);
    }
}
