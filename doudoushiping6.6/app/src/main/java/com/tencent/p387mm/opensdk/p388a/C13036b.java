package com.tencent.p387mm.opensdk.p388a;

import com.umeng.commonsdk.proguard.C16075n;
import java.security.MessageDigest;

/* renamed from: com.tencent.mm.opensdk.a.b */
/* loaded from: classes5.dex */
public final class C13036b {
    /* renamed from: e */
    public static final String m27392e(byte[] bArr) {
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
}
