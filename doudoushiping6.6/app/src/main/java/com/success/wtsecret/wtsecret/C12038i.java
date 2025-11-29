package com.success.wtsecret.wtsecret;

import android.support.annotation.AbstractC0209ag;
import com.success.wtsecret.p334a.C11989a;
import com.success.wtsecret.p335b.C11990a;
import com.success.wtsecret.p336c.C12000a;
import com.success.wtsecret.p336c.C12002b;
import com.success.wtsecret.p337d.C12004a;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.success.wtsecret.wtsecret.i */
/* loaded from: classes3.dex */
public class C12038i {
    /* renamed from: a */
    public static String m31571a(String str, String str2) {
        try {
            return C12002b.m31834a(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m31569b(String str, String str2) {
        try {
            return C12002b.m31832b(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @AbstractC0209ag
    /* renamed from: c */
    public static String m31567c(String str, String str2) {
        try {
            return C12000a.m31838a(str, str2);
        } catch (UnsupportedEncodingException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            e.printStackTrace();
            return null;
        }
    }

    @AbstractC0209ag
    /* renamed from: d */
    public static String m31565d(String str, String str2) {
        try {
            return C12000a.m31836b(str, str2);
        } catch (UnsupportedEncodingException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m31572a(String str) {
        try {
            return new C12004a().m31823c(str);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m31570b(String str) {
        try {
            return new C12004a().m31824b(str);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static String m31568c(String str) {
        return C11990a.m31857a(str);
    }

    /* renamed from: d */
    public static String m31566d(String str) {
        return C11989a.m31862c(str);
    }
}
