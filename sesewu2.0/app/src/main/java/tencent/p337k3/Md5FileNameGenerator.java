package tencent.p337k3;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import tencent.p583s1.outline;

/* renamed from: tencent.k3.g */
/* loaded from: classes.dex */
public class Md5FileNameGenerator implements FileNameGenerator {
    @Override // tencent.p337k3.FileNameGenerator
    /* renamed from: a */
    public String mo7507a(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        String substring = (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1);
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            int length = digest.length;
            for (int i = 0; i < length; i++) {
                sb.append(String.format("%02x", Byte.valueOf(digest[i])));
            }
            String sb2 = sb.toString();
            return TextUtils.isEmpty(substring) ? sb2 : outline.m3661E(sb2, ".", substring);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
