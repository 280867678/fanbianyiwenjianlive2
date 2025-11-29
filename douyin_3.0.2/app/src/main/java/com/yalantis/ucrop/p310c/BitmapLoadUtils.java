package com.yalantis.ucrop.p310c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.net.Uri;
import android.util.Log;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.p308a.BitmapLoadCallback;
import com.yalantis.ucrop.p309b.BitmapLoadTask;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.yalantis.ucrop.c.a */
/* loaded from: classes2.dex */
public class BitmapLoadUtils {

    /* renamed from: a */
    private static final String f31387a = "BitmapLoadUtils";

    /* renamed from: a */
    public static int m4236a(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* renamed from: b */
    public static int m4229b(int i) {
        if (!(i == 2 || i == 7)) {
            switch (i) {
                case 4:
                case 5:
                    break;
                default:
                    return 1;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static void m4233a(@NonNull Context context, @NonNull Uri uri, @Nullable Uri uri2, int i, int i2, BitmapLoadCallback bVar) {
        new BitmapLoadTask(context, uri, uri2, i, i2, bVar).execute(new Void[0]);
    }

    /* renamed from: a */
    public static Bitmap m4232a(@NonNull Bitmap bitmap, @NonNull Matrix matrix) {
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            return !bitmap.sameAs(createBitmap) ? createBitmap : bitmap;
        } catch (OutOfMemoryError e) {
            Log.e(f31387a, "transformBitmap: ", e);
            return bitmap;
        }
    }

    /* renamed from: a */
    public static int m4231a(@NonNull BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            while (true) {
                if (i3 / i5 <= i2 && i4 / i5 <= i) {
                    break;
                }
                i5 *= 2;
            }
        }
        return i5;
    }

    /* renamed from: a */
    public static int m4234a(@NonNull Context context, @NonNull Uri uri) {
        int i = 0;
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                return 0;
            }
            i = new C5883f(openInputStream).m4213a();
            m4230a(openInputStream);
            return i;
        } catch (IOException e) {
            Log.e(f31387a, "getExifOrientation: " + uri.toString(), e);
            return i;
        }
    }

    /* renamed from: a */
    public static int m4235a(@NonNull Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getSize(point);
        }
        int sqrt = (int) Math.sqrt(Math.pow(point.x, 2.0d) + Math.pow(point.y, 2.0d));
        Canvas canvas = new Canvas();
        int min = Math.min(canvas.getMaximumBitmapWidth(), canvas.getMaximumBitmapHeight());
        if (min > 0) {
            sqrt = Math.min(sqrt, min);
        }
        int a = EglUtils.m4225a();
        if (a > 0) {
            sqrt = Math.min(sqrt, a);
        }
        Log.d(f31387a, "maxBitmapSize: " + sqrt);
        return sqrt;
    }

    /* renamed from: a */
    public static void m4230a(@Nullable Closeable closeable) {
        if (closeable != null && (closeable instanceof Closeable)) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
