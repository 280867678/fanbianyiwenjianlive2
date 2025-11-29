package com.zhihu.matisse.internal.p455a;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.p014f.C0460a;
import java.io.File;
import java.io.IOException;

/* renamed from: com.zhihu.matisse.internal.a.a */
/* loaded from: classes5.dex */
public class C17387a {
    private C17387a() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static int m18500a(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(C0460a.f1921f, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static Bitmap m18501a(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: a */
    public static Uri m18502a(Activity activity, String str) {
        int a = m18500a(str);
        if (a == 0) {
            return Uri.fromFile(new File(str));
        }
        return Uri.parse(MediaStore.Images.Media.insertImage(activity.getContentResolver(), m18501a(BitmapFactory.decodeFile(str), a), (String) null, (String) null));
    }

    /* renamed from: a */
    public static Bitmap m18499a(String str, int i) {
        return m18501a(BitmapFactory.decodeFile(str), i);
    }
}
