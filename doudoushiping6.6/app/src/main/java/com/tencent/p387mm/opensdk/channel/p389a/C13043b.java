package com.tencent.p387mm.opensdk.channel.p389a;

import com.tencent.p387mm.opensdk.p388a.C13036b;

/* renamed from: com.tencent.mm.opensdk.channel.a.b */
/* loaded from: classes5.dex */
public final class C13043b {
    /* renamed from: a */
    public static byte[] m27388a(String str, int i, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(i);
        stringBuffer.append(str2);
        stringBuffer.append("mMcShCsTr");
        return C13036b.m27392e(stringBuffer.toString().substring(1, 9).getBytes()).getBytes();
    }
}
