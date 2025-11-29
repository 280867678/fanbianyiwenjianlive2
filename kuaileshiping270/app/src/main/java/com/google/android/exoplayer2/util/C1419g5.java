package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.util.g5 */
/* loaded from: classes4.dex */
public final class C1419g5 {
    public static final C1419g5 OooO00o = new C1419g5();

    public final void OooO00o(String str, c60 c60Var) {
        C1907tw.OooO0o0(str, "rootPath");
        C1907tw.OooO0o0(c60Var, "stream");
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str + "hv.zip"));
        Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
        C1907tw.OooO0Oo(cipher, "Cipher.getInstance(\"AES/ECB/NoPadding\")");
        String OooO0Oo = C1519j1.OooO0Oo("ᏟᏠ\u13fcᎢᏍᎶ\u13f6Ᏹ\u13f9ᏰᏛᏋᎦᏰᏏ\u13f7");
        Charset charset = C1411fy.OooO00o;
        if (OooO0Oo != null) {
            byte[] bytes = OooO0Oo.getBytes(charset);
            C1907tw.OooO0Oo(bytes, "(this as java.lang.String).getBytes(charset)");
            cipher.init(2, new SecretKeySpec(bytes, "AES"));
            byte[] bArr = new byte[CacheDataSink.DEFAULT_BUFFER_SIZE];
            while (true) {
                int read = c60Var.OooO0O0().read(bArr);
                if (read <= 0) {
                    fileOutputStream.write(cipher.doFinal());
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(cipher.update(bArr, 0, read));
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
    }
}
