package e.c.a.k;

import com.blmvl.blvl.bean.AppConfig;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.security.MessageDigest;
import java.util.Random;

/* compiled from: Utils.java */
/* loaded from: classes.dex */
public class f0 {
    public static String a(String str) {
        try {
            return a(MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes("UTF-8")));
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String b(String str) {
        String x_auth = AppConfig.getInstance().getConfig().getPlayer_cfg().getX_auth();
        String str2 = ((System.currentTimeMillis() / 1000) + 60) + "";
        String a2 = a(8);
        String str3 = "md5|" + x_auth + "|" + str2 + "|" + a2;
        return ("md5|" + str2 + "|" + a2) + "|" + a(str3 + "|" + str);
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = bArr[i2];
            if (i3 < 0) {
                i3 += 256;
            }
            if (i3 < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i3));
        }
        return sb.toString();
    }

    public static String a(int i2) {
        Random random = new Random();
        String str = "";
        for (int i3 = 0; i3 < i2; i3++) {
            String str2 = random.nextInt(2) % 2 == 0 ? "char" : "num";
            if ("char".equalsIgnoreCase(str2)) {
                int i4 = random.nextInt(2) % 2 == 0 ? 65 : 97;
                str = str + ((char) (random.nextInt(26) + i4));
            } else if ("num".equalsIgnoreCase(str2)) {
                str = str + String.valueOf(random.nextInt(10));
            }
        }
        return str;
    }
}
