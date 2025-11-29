package com.bilibili.boxing.utils;

import android.media.ExifInterface;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;

/* renamed from: com.bilibili.boxing.utils.b */
/* loaded from: classes.dex */
public class BoxingExifHelper {
    /* renamed from: a */
    public static void m31729a(String str) {
        if (TextUtils.isEmpty(str)) {
            try {
                ExifInterface exifInterface = new ExifInterface(str);
                if (Build.VERSION.SDK_INT >= 24) {
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f5878C, "");
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f6309m, "0");
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f5891P, "");
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f5888M, "0");
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f5892Q, "");
                }
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f6322z, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f5876A, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f6167f, "0");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f6320x, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f5984bc, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f5986be, "");
                exifInterface.setAttribute(androidx.exifinterface.media.ExifInterface.f5984bc, "");
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m31728b(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.f6167f, 1);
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
