package com.hex.wanshiwu.v2.nidongde.tom.util;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.util.TomDecrypt */
/* loaded from: classes2.dex */
public class TomDecrypt {
    /* renamed from: a */
    public static String m10815a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new String(TomBase64Util.m10816a(str)));
            return m10814a(jSONObject.getString("value"), "d8xX`n3X^\\-ma|(f~z}.YQe\"-7DmYQea".getBytes(), TomBase64Util.m10816a(jSONObject.getString("iv")));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m10814a(String str, byte[] bArr, byte[] bArr2) throws Exception {
        return m10813a(str, bArr, bArr2, 256);
    }

    /* renamed from: a */
    public static String m10813a(String str, byte[] bArr, byte[] bArr2, int i) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(m10811a(bArr, i), "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(m10812a(bArr2));
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(TomBase64Util.m10816a(str)));
    }

    /* renamed from: a */
    public static byte[] m10812a(byte[] bArr) {
        if (bArr.length == 16) {
            return bArr;
        }
        byte[] bArr2 = new byte[16];
        for (int i = 0; i < bArr2.length && i < bArr.length; i++) {
            bArr2[i] = bArr[i];
        }
        return bArr2;
    }

    /* renamed from: a */
    public static byte[] m10811a(byte[] bArr, int i) {
        int i2 = 16;
        if ((i != 128 || bArr.length == 16) && (i != 256 || bArr.length == 32)) {
            return bArr;
        }
        if (i != 128) {
            i2 = 32;
        }
        byte[] bArr2 = new byte[i2];
        for (int i3 = 0; i3 < bArr2.length && i3 < bArr.length; i3++) {
            bArr2[i3] = bArr[i3];
        }
        return bArr2;
    }
}
