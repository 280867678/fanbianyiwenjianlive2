package com.eg.android.AlipayGphone.a17a0c4424e01.live;

import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.StringUtils;
import java.security.MessageDigest;
import kotlin.UByte;

public class AuthpackUtils {
    public static void testStr() {
        try {
            StringUtils.toByteArray(EncryptUtil.DESDecrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", StringUtils.uncompress(StringUtils.compress(EncryptUtil.DESEncrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", StringUtils.toHexString(A()))))));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int sha1_32(byte[] bArr) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(bArr);
            return ((digest[0] & UByte.MAX_VALUE) << 24) + ((digest[1] & UByte.MAX_VALUE) << 16) + ((digest[2] & UByte.MAX_VALUE) << 8) + ((digest[3] & UByte.MAX_VALUE) << 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static byte[] A() {
        return new byte[1154];
    }
}
