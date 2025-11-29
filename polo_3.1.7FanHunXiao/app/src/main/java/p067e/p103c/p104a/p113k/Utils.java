package p067e.p103c.p104a.p113k;

import com.blmvl.blvl.bean.AppConfig;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.security.MessageDigest;
import java.util.Random;

/* renamed from: e.c.a.k.f0 */
/* loaded from: classes.dex */
public class Utils {
    /* renamed from: a */
    public static String m9502a(String str) {
        try {
            return m9501a(MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes("UTF-8")));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m9500b(String str) {
        String x_auth = AppConfig.getInstance().getConfig().getPlayer_cfg().getX_auth();
        String str2 = ((System.currentTimeMillis() / 1000) + 60) + "";
        String a = m9503a(8);
        String str3 = "md5|" + x_auth + "|" + str2 + "|" + a;
        return ("md5|" + str2 + "|" + a) + "|" + m9502a(str3 + "|" + str);
    }

    /* renamed from: a */
    public static String m9501a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArr[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (i2 < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i2));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m9503a(int i) {
        Random random = new Random();
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            String str2 = random.nextInt(2) % 2 == 0 ? "char" : "num";
            if ("char".equalsIgnoreCase(str2)) {
                int i3 = random.nextInt(2) % 2 == 0 ? 65 : 97;
                str = str + ((char) (random.nextInt(26) + i3));
            } else if ("num".equalsIgnoreCase(str2)) {
                str = str + String.valueOf(random.nextInt(10));
            }
        }
        return str;
    }
}
