package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.wrappers.Wrappers;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@KeepForSdk
/* loaded from: classes.dex */
public class AndroidUtilsLight {
    @KeepForSdk
    /* renamed from: a */
    public static byte[] m24767a(Context context, String str) throws PackageManager.NameNotFoundException {
        MessageDigest a;
        PackageInfo b = Wrappers.m24714a(context).m24715b(str, 64);
        Signature[] signatureArr = b.signatures;
        if (signatureArr == null || signatureArr.length != 1 || (a = m24766a("SHA1")) == null) {
            return null;
        }
        return a.digest(b.signatures[0].toByteArray());
    }

    /* renamed from: a */
    public static MessageDigest m24766a(String str) {
        MessageDigest messageDigest;
        for (int i = 0; i < 2; i++) {
            try {
                messageDigest = MessageDigest.getInstance(str);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }
}
