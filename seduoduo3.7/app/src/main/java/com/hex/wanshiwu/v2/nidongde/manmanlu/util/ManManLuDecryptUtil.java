package com.hex.wanshiwu.v2.nidongde.manmanlu.util;

import java.nio.charset.StandardCharsets;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuDecryptUtil */
/* loaded from: classes2.dex */
public class ManManLuDecryptUtil {
    /* renamed from: a */
    public static String m11976a(String str, String str2) {
        try {
            return ManManLu_h.m11965a(new IvParameterSpec(ManManLu_h.m11963c(str2).getBytes(StandardCharsets.UTF_8)), new SecretKeySpec(ManManLu_h.m11964b("6e561ccd4aade2fed458d4da61e76770").getBytes(StandardCharsets.UTF_8), "AES"), str);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m11977a(String str) {
        try {
            String a = ManManLu_h.m11965a(new IvParameterSpec(ManManLu_h.m11966a("TNzGV5P8ikpnNZOnK5Z3XA==")), new SecretKeySpec(ManManLu_h.m11966a("Kp0YhE24edXfJySdI4U/naedvDbWvXQKAlUp5zpVCh4="), "AES"), str);
            return a.substring(32, a.length() - 32);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
