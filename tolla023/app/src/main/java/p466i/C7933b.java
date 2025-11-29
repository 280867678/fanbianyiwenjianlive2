package p466i;

import p426f.p429c0.C7448d;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.b */
/* loaded from: classes2.dex */
public final class C7933b {
    /* renamed from: a */
    public static final byte[] m732a(String str) {
        C7603l.m1980e(str, "$this$asUtf8ToByteArray");
        byte[] bytes = str.getBytes(C7448d.f29862a);
        C7603l.m1981d(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* renamed from: b */
    public static final String m731b(byte[] bArr) {
        C7603l.m1980e(bArr, "$this$toUtf8String");
        return new String(bArr, C7448d.f29862a);
    }
}
