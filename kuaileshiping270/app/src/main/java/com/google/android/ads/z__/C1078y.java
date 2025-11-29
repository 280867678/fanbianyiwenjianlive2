package com.google.android.ads.z__;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.google.android.ads.z__.y */
/* loaded from: classes8.dex */
public class C1078y {
    /* renamed from: a */
    public static String m978a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            if (packageInfo.signatures.length > 0) {
                return C1061h.m1006a(MessageDigest.getInstance("SHA-1").digest(packageInfo.signatures[0].toByteArray()));
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        } catch (UnsupportedOperationException e2) {
            return null;
        } catch (NoSuchAlgorithmException e3) {
            return null;
        }
    }
}
