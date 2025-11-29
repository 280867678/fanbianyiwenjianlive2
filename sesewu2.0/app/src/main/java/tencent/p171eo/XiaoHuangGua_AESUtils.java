package tencent.p171eo;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: tencent.eo.a */
/* loaded from: classes.dex */
public class XiaoHuangGua_AESUtils {
    /* renamed from: a */
    public static String m8871a(byte[] bArr) {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, new SecretKeySpec("525202f9149e061d".getBytes("ASCII"), "AES"), new IvParameterSpec("985204f4819ec31c".getBytes()));
        return new String(cipher.doFinal(bArr), "UTF-8");
    }
}
