package com.kwad.sdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static HashMap<String, ArrayList<String>> f3745a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private static String f3746b;

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f3746b)) {
            return f3746b;
        }
        ArrayList<String> a2 = a(context, "SHA1");
        if (a2 != null && a2.size() != 0) {
            f3746b = a2.get(0);
        }
        return f3746b;
    }

    private static String a(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] digest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1);
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.e("AppSigningUtil", e.getMessage());
            return "error!";
        }
    }

    private static ArrayList<String> a(Context context, String str) {
        String packageName;
        Signature[] b2;
        if (context == null || (packageName = context.getPackageName()) == null) {
            return null;
        }
        if (f3745a.get(str) != null) {
            return f3745a.get(str);
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            for (Signature signature : b(context, packageName)) {
                String str2 = "error!";
                if (MessageDigestAlgorithms.MD5.equals(str)) {
                    str2 = a(signature, MessageDigestAlgorithms.MD5);
                } else if ("SHA1".equals(str)) {
                    str2 = a(signature, "SHA1");
                } else if ("SHA256".equals(str)) {
                    str2 = a(signature, "SHA256");
                }
                arrayList.add(str2);
            }
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.e("AppSigningUtil", "签名信息列表获取失败 " + e.getMessage());
        }
        f3745a.put(str, arrayList);
        return arrayList;
    }

    private static Signature[] b(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            if (packageInfo != null) {
                return packageInfo.signatures;
            }
            return null;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.e("AppSigningUtil", e.getMessage());
            return null;
        }
    }
}
