package d.l.c;

import android.util.Base64;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.util.n;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.List;
import org.apache.http.NameValuePair;

/* loaded from: classes.dex */
class p1 {
    public static String a(String str) {
        if (str == null) {
            return "";
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(n.MD5);
            instance.update(m5872a(str));
            return String.format("%1$032X", new BigInteger(1, instance.digest()));
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static String a(List<NameValuePair> list, String str) {
        Collections.sort(list, new q1());
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (NameValuePair nameValuePair : list) {
            if (!z) {
                sb.append(LoginConstants.AND);
            }
            sb.append(nameValuePair.getName());
            sb.append(LoginConstants.EQUAL);
            sb.append(nameValuePair.getValue());
            z = false;
        }
        sb.append(LoginConstants.AND);
        sb.append(str);
        return a(new String(Base64.encode(m5872a(sb.toString()), 2)));
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m5871a(String str) {
    }

    /* renamed from: a  reason: collision with other method in class */
    private static byte[] m5872a(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }
}
