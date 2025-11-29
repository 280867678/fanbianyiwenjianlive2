package com.tencent.p409mm.opensdk.channel.p410a;

import com.tencent.p409mm.opensdk.utils.C4176b;

/* renamed from: com.tencent.mm.opensdk.channel.a.b */
/* loaded from: classes.dex */
public final class C4164b {
    /* renamed from: a */
    public static byte[] m5683a(String str, int i, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(i);
        stringBuffer.append(str2);
        stringBuffer.append("mMcShCsTr");
        return C4176b.m5663c(stringBuffer.toString().substring(1, 9).getBytes()).getBytes();
    }
}
