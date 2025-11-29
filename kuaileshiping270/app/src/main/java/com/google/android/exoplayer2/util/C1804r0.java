package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.util.r0 */
/* loaded from: classes3.dex */
public class C1804r0 {
    public static volatile C1804r0 OooO0O0;
    public Cipher OooO00o;

    public C1804r0() {
        try {
            this.OooO00o = Cipher.getInstance("AES/CFB/NoPadding");
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
            e.printStackTrace();
        }
    }

    public static C1804r0 OooO0Oo() {
        if (OooO0O0 == null) {
            synchronized (C1804r0.class) {
                if (OooO0O0 == null) {
                    OooO0O0 = new C1804r0();
                }
            }
        }
        return OooO0O0;
    }

    @SuppressLint({"DefaultLocale"})
    public static String OooO0o0() {
        return String.format("%010d", Long.valueOf(System.currentTimeMillis() / 1000));
    }

    public String OooO00o(String str, String str2) {
        byte[] OooO0o = C1449h0.OooO0o(str2);
        byte[] copyOfRange = Arrays.copyOfRange(OooO0o, 0, 16);
        byte[] copyOfRange2 = Arrays.copyOfRange(OooO0o, 16, OooO0o.length);
        try {
            this.OooO00o.init(2, new SecretKeySpec(C1449h0.OooO00o(32, 16, null, str.getBytes(StandardCharsets.UTF_8), 0)[0], "AES"), new IvParameterSpec(copyOfRange));
            return new String(this.OooO00o.doFinal(copyOfRange2), StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public byte[] OooO0O0(String str, byte[] bArr) {
        byte[] OooO0o = C1449h0.OooO0o(new String(bArr));
        byte[] copyOfRange = Arrays.copyOfRange(OooO0o, 0, 16);
        byte[] copyOfRange2 = Arrays.copyOfRange(OooO0o, 16, OooO0o.length);
        try {
            this.OooO00o.init(2, new SecretKeySpec(C1449h0.OooO00o(32, 16, null, str.getBytes(StandardCharsets.UTF_8), 0)[0], "AES"), new IvParameterSpec(copyOfRange));
            return this.OooO00o.doFinal(copyOfRange2);
        } catch (Exception e) {
            e.printStackTrace();
            return new byte[0];
        }
    }

    public String OooO0OO(String str, String str2) {
        try {
            this.OooO00o.init(1, new SecretKeySpec(C1449h0.OooO00o(32, 16, null, str2.getBytes(StandardCharsets.UTF_8), 0)[0], "AES"));
            return C1449h0.OooO0OO(C1449h0.OooO0Oo(this.OooO00o.getIV(), this.OooO00o.doFinal(str.getBytes(StandardCharsets.UTF_8))));
        } catch (Exception unused) {
            return "";
        }
    }
}
