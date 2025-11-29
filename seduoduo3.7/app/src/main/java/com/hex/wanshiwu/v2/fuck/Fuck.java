package com.hex.wanshiwu.v2.fuck;

import android.app.AWKManager;
import android.util.Base64;
import com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeInfoDialog;
import com.hex.wanshiwu.module.register.p343vo.RegisterVo;
import com.hex.wanshiwu.v2.p353na.NativeInvoker;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.fuck.Fuck */
/* loaded from: classes2.dex */
public class Fuck {

    /* renamed from: a */
    public static final PublicKey f29200a = m14509a();

    /* renamed from: a */
    public static String m14508a(InputStream inputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr, 0, 1024);
                if (-1 == read) {
                    return NativeInvoker.m14376a(byteArrayOutputStream.toByteArray());
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static PublicKey m14509a() {
        try {
            byte[] decode = Base64.decode(RegisterVo.m14781a() + "/mXm64C87tGNJabBoBLZ5C7zOuZxGky8aCNO0+loqsNtahLslSM9D2lQu+sH2BClVZmbAhf6Wmf6jzyiI8Vu7+fBkMgQgGcxUQZF4" + AwesomeInfoDialog.f11164i.m33227a() + AWKManager.startActivity("Z8zSL9Ltd1rI"), 2);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
            SecretKeySpec secretKeySpec = new SecretKeySpec(new byte[]{1, 2, 17, 18, 51, 3, 5, 7, 16, 19, 21, 22, 23, 25, 32, 119}, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(cipher.doFinal(decode), 2)));
        } catch (Exception unused) {
            return null;
        }
    }
}
