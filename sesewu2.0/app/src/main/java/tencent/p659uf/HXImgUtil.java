package tencent.p659uf;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import tencent.p127dc.C1539l;
import tencent.p583s1.outline;

/* renamed from: tencent.uf.b */
/* loaded from: classes.dex */
public class HXImgUtil {
    /* renamed from: a */
    public static byte[] m3047a(String str) {
        String str2 = "";
        if (!TextUtils.isEmpty("8gNx&BmI86^hjtsk")) {
            try {
                byte[] digest = MessageDigest.getInstance("MD5").digest("8gNx&BmI86^hjtsk".getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b : digest) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() == 1) {
                        hexString = "0" + hexString;
                    }
                    sb.append(hexString);
                }
                str2 = sb.toString();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
        String[] split = str.split(str2.toUpperCase());
        return Base64.decode(split[1] + split[0], 0);
    }

    /* renamed from: b */
    public static String m3046b(String str) {
        Uri parse = Uri.parse(str);
        String encodedPath = parse.getEncodedPath();
        int lastIndexOf = parse.getEncodedPath().lastIndexOf(".");
        String substring = encodedPath.substring(lastIndexOf + 1);
        String substring2 = encodedPath.substring(0, lastIndexOf);
        StringBuilder T = outline.m3646T("HX210625:");
        outline.m3602s0(T, C1539l.f7638c, "/", substring, substring2);
        T.append(".html");
        return T.toString();
    }
}
