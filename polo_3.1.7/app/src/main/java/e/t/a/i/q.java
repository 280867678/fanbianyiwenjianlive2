package e.t.a.i;

import android.text.TextUtils;
import com.flurry.android.Constants;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.security.MessageDigest;

/* compiled from: MD5Utils.java */
/* loaded from: classes2.dex */
public class q {
    public static String a(byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
            instance.update(bArr);
            return b0.a(instance.digest());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if ((bArr[i2] & Constants.UNKNOWN) < 16) {
                sb.append("0");
            }
            sb.append(Long.toString(bArr[i2] & Constants.UNKNOWN, 16));
        }
        return sb.toString();
    }

    public static byte[] c(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
            instance.reset();
            instance.update(str.getBytes("UTF-8"));
            return instance.digest();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String a(String str) {
        return a(str.getBytes());
    }

    public static String b(String str) {
        try {
            return TextUtils.isEmpty(b(c(str))) ? str : new String(b(c(str)).getBytes("UTF-8"), "UTF-8");
        } catch (Exception e2) {
            e2.printStackTrace();
            return str;
        }
    }
}
