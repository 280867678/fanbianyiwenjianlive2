package com.facebook.stetho.common.android;

import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import javax.annotation.Nullable;

public class ResourcesUtil {
    private static int getResourcePackageId(int i) {
        return (i >>> 24) & 255;
    }

    private ResourcesUtil() {
    }

    @javax.annotation.Nonnull
    public static java.lang.String getIdStringQuietly(java.lang.Object r1, @javax.annotation.Nullable android.content.res.Resources r2, int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = getIdString(r2, r3);	 Catch:{ NotFoundException -> 0x0005 }
        return r1;
    L_0x0005:
        r2 = getFallbackIdString(r3);
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r0 = "Unknown identifier encountered on ";
        r3.append(r0);
        r3.append(r1);
        r1 = ": ";
        r3.append(r1);
        r3.append(r2);
        r1 = r3.toString();
        com.facebook.stetho.common.LogUtil.w(r1);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.common.android.ResourcesUtil.getIdStringQuietly(java.lang.Object, android.content.res.Resources, int):java.lang.String");
    }

    public static String getIdString(@Nullable Resources resources, int i) throws NotFoundException {
        if (resources == null) {
            return getFallbackIdString(i);
        }
        String str;
        String str2 = "";
        if (getResourcePackageId(i) != 127) {
            str2 = resources.getResourcePackageName(i);
            str = ":";
        } else {
            str = str2;
        }
        String resourceTypeName = resources.getResourceTypeName(i);
        resources = resources.getResourceEntryName(i);
        i = new StringBuilder(((((str2.length() + 1) + str.length()) + resourceTypeName.length()) + 1) + resources.length());
        i.append("@");
        i.append(str2);
        i.append(str);
        i.append(resourceTypeName);
        i.append("/");
        i.append(resources);
        return i.toString();
    }

    private static String getFallbackIdString(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("#");
        stringBuilder.append(Integer.toHexString(i));
        return stringBuilder.toString();
    }
}
