package com.umeng.weixin.p432a;

import com.umeng.commonsdk.proguard.C16075n;
import java.security.MessageDigest;

/* renamed from: com.umeng.weixin.a.k */
/* loaded from: classes5.dex */
public class C16530k {
    /* renamed from: a */
    public static final String m22470a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] digest = messageDigest.digest();
            char[] cArr2 = new char[digest.length * 2];
            int i = 0;
            for (byte b : digest) {
                int i2 = i + 1;
                cArr2[i] = cArr[(b >>> 4) & 15];
                i = i2 + 1;
                cArr2[i2] = cArr[b & C16075n.f50006m];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m22471a(String str, int i, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(i);
        stringBuffer.append(str2);
        stringBuffer.append("mMcShCsTr");
        return m22470a(stringBuffer.toString().substring(1, 9).getBytes()).getBytes();
    }
}
