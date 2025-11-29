package com.google.android.exoplayer2.util;

import android.util.Base64;

/* renamed from: com.google.android.exoplayer2.util.x3 */
/* loaded from: classes4.dex */
public final class C2024x3 {
    public static final C2024x3 OooO00o = new C2024x3();

    public final String OooO00o(String str) {
        C1907tw.OooO0o0(str, "s");
        byte[] decode = Base64.decode(C1519j1.OooO0Oo("ᏰᏠᏏᏛᎤᏒᏲᎦᏟᏜᏢᏂᏚᏐᏂ\u13fd\u13f8ᏐᎢᏖᎡ\u13f9ᎠᏱᏆᏆᏇᏀᎦᎡᏳᏬᏠᏅᏘᏍ\u13ffᏡᏠ\u13faᏤᏃᏦᎨ"), 0);
        byte[] bytes = "123456789456fdvc".getBytes(C1411fy.OooO00o);
        C1907tw.OooO0Oo(bytes, "(this as java.lang.String).getBytes(charset)");
        String OooO0OO = C1483i0.OooO0OO(decode, bytes, str);
        StringBuilder sb = new StringBuilder();
        byte[] bytes2 = "123456789456fdvc".getBytes(C1411fy.OooO00o);
        C1907tw.OooO0Oo(bytes2, "(this as java.lang.String).getBytes(charset)");
        sb.append(Base64.encodeToString(bytes2, 0));
        sb.append('.');
        sb.append(OooO0OO);
        return sb.toString();
    }
}
