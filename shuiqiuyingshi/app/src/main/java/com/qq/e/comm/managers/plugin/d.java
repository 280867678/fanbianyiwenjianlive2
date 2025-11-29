package com.qq.e.comm.managers.plugin;

import com.kuaishou.weapon.p0.C0171;

/* loaded from: classes6.dex */
class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f4102a = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "a", C0171.f414, "c", C0171.f424, "e", "f"};

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i : bArr) {
            if (i < 0) {
                i += 256;
            }
            StringBuilder sb = new StringBuilder();
            String[] strArr = f4102a;
            sb.append(strArr[i / 16]);
            sb.append(strArr[i % 16]);
            stringBuffer.append(sb.toString());
        }
        return stringBuffer.toString();
    }
}
