package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import c.c.a.a.d.b.g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.p.c;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@KeepForSdk
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile int f6087a = -1;

    @KeepForSdk
    public static byte[] a(Context context, String str) throws PackageManager.NameNotFoundException {
        MessageDigest a2;
        PackageInfo b2 = c.a(context).b(str, 64);
        Signature[] signatureArr = b2.signatures;
        if (signatureArr == null || signatureArr.length != 1 || (a2 = a("SHA1")) == null) {
            return null;
        }
        return a2.digest(b2.signatures[0].toByteArray());
    }

    public static MessageDigest a(String str) {
        MessageDigest instance;
        for (int i = 0; i < 2; i++) {
            try {
                instance = MessageDigest.getInstance(str);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (instance != null) {
                return instance;
            }
        }
        return null;
    }

    @KeepForSdk
    @TargetApi(24)
    @Deprecated
    public static Context a(Context context) {
        return g.a() ? g.a(context) : context;
    }
}
