package com.heytap.p283a.p287d;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* renamed from: com.heytap.a.d.b */
/* loaded from: classes.dex */
public abstract class AbstractC3146b {
    /* renamed from: a */
    public static String m9593a(String str, String str2) {
        Cipher instance = Cipher.getInstance("DES");
        instance.init(2, m9594a(str2));
        return new String(instance.doFinal(Base64.decode(str, 0)), Charset.defaultCharset()).trim();
    }

    /* renamed from: a */
    private static Key m9594a(String str) {
        return SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(Base64.decode(str, 0)));
    }
}
