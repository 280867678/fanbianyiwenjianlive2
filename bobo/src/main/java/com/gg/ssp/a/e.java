package com.gg.ssp.a;

import com.gg.ssp.video.a.f;
import com.slzhibo.library.utils.ConstantUtils;
import java.security.MessageDigest;

/* compiled from: SspMd5Util */
public class e {
    private static final String[] a = {"0", "1", "2", "3", "4", "5", "6", "7", ConstantUtils.AD_TYPE_ML_BANNER, "9", "a", "b", "c", "d", com.gg.ssp.video.a.e.a, f.a};

    public static String a(String str) {
        try {
            String str2 = new String(str);
            try {
                return a(MessageDigest.getInstance("MD5").digest(str2.getBytes()));
            } catch (Exception unused) {
                return str2;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x000f */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: byte */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            if (b < 0) {
                b += 256;
            }
            int i = (b == true ? 1 : 0) / 16;
            stringBuffer.append(a[i] + a[b % 16]);
        }
        return stringBuffer.toString();
    }
}
