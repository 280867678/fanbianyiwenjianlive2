package com.bilibili.boxing.utils;

import android.media.ExifInterface;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;

/* compiled from: BoxingExifHelper.java */
/* loaded from: classes.dex */
public class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.C, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException unused) {
            return 0;
        }
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            try {
                ExifInterface exifInterface = new ExifInterface(str);
                if (Build.VERSION.SDK_INT >= 24) {
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.Z, "");
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.J, "0");
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.m0, "");
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.j0, "0");
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.n0, "");
                }
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.W, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.X, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.C, "0");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.U, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.z1, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.B1, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.z1, "");
            } catch (IOException unused) {
            }
        }
    }
}
