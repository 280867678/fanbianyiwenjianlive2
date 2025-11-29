package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.internal.p217b.C3399g;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.a */
/* loaded from: classes.dex */
public class C3303a {

    /* renamed from: a */
    private static volatile int f21768a = -1;

    @KeepForSdk
    /* renamed from: a */
    public static byte[] m21103a(Context context, String str) throws PackageManager.NameNotFoundException {
        MessageDigest a;
        PackageInfo b = C3138c.m21757a(context).m21758b(str, 64);
        if (b.signatures == null || b.signatures.length != 1 || (a = m21102a("SHA1")) == null) {
            return null;
        }
        return a.digest(b.signatures[0].toByteArray());
    }

    /* renamed from: a */
    public static MessageDigest m21102a(String str) {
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
    /* renamed from: a */
    public static Context m21104a(Context context) {
        return C3399g.m20840a() ? C3399g.m20839a(context) : context;
    }
}
