package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.internal.p197b.C3036g;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.a */
/* loaded from: classes.dex */
public class C2940a {

    /* renamed from: a */
    private static volatile int f19742a = -1;

    @KeepForSdk
    /* renamed from: a */
    public static byte[] m18518a(Context context, String str) throws PackageManager.NameNotFoundException {
        MessageDigest a;
        PackageInfo b = C2775c.m19172a(context).m19173b(str, 64);
        if (b.signatures == null || b.signatures.length != 1 || (a = m18517a("SHA1")) == null) {
            return null;
        }
        return a.digest(b.signatures[0].toByteArray());
    }

    /* renamed from: a */
    public static MessageDigest m18517a(String str) {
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
    public static Context m18519a(Context context) {
        return C3036g.m18255a() ? C3036g.m18254a(context) : context;
    }
}
