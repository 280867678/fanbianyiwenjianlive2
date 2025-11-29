package p462i;

import p423f.p426c0.C7079d;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.b */
/* loaded from: classes2.dex */
public final class C7542b {
    /* renamed from: a */
    public static final byte[] m31991a(String str) {
        C7234l.m30617e(str, "$this$asUtf8ToByteArray");
        byte[] bytes = str.getBytes(C7079d.f26255a);
        C7234l.m30616d(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* renamed from: b */
    public static final String m31992b(byte[] bArr) {
        C7234l.m30617e(bArr, "$this$toUtf8String");
        return new String(bArr, C7079d.f26255a);
    }
}
