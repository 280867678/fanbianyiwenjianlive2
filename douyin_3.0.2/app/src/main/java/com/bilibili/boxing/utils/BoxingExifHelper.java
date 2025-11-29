package com.bilibili.boxing.utils;

import android.media.ExifInterface;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;

/* renamed from: com.bilibili.boxing.utils.b */
/* loaded from: classes.dex */
public class BoxingExifHelper {
    /* renamed from: a */
    public static void m27850a(String str) {
        if (TextUtils.isEmpty(str)) {
            try {
                ExifInterface exifInterface = new ExifInterface(str);
                if (Build.VERSION.SDK_INT >= 24) {
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4473C, "");
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4871m, "0");
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4486P, "");
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4483M, "0");
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4487Q, "");
                }
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4884z, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4471A, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4762f, "0");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4882x, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4522aY, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4577ba, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f4522aY, "");
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m27849b(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.f4762f, 1);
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
}
