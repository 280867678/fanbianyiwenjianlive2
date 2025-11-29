package com.yalantis.ucrop.util;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import com.yalantis.ucrop.task.BitmapLoadTask;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class BitmapLoadUtils {
    private static final String TAG = "BitmapLoadUtils";

    public static int calculateInSampleSize(@g0 BitmapFactory.Options options, int i2, int i3) {
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        int i6 = 1;
        if (i4 > i3 || i5 > i2) {
            while (true) {
                if (i4 / i6 <= i3 && i5 / i6 <= i2) {
                    break;
                }
                i6 *= 2;
            }
        }
        return i6;
    }

    public static int calculateMaxBitmapSize(@g0 Context context) {
        int i2;
        int i3;
        Display defaultDisplay = ((WindowManager) context.getSystemService(m5297("\ue339䙕耡ﾛ\ue321䙋").intern())).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 13) {
            defaultDisplay.getSize(point);
            i2 = point.x;
            i3 = point.y;
        } else {
            int width = defaultDisplay.getWidth();
            i3 = defaultDisplay.getHeight();
            i2 = width;
        }
        int sqrt = (int) Math.sqrt(Math.pow(i2, 2.0d) + Math.pow(i3, 2.0d));
        Canvas canvas = new Canvas();
        int min = Math.min(canvas.getMaximumBitmapWidth(), canvas.getMaximumBitmapHeight());
        if (min > 0) {
            sqrt = Math.min(sqrt, min);
        }
        int maxTextureSize = EglUtils.getMaxTextureSize();
        if (maxTextureSize > 0) {
            sqrt = Math.min(sqrt, maxTextureSize);
        }
        Log.d(m5297("\ue30c䙕耻ﾒ\ue32f䙌考ﾐ\ue32f䙘耚ﾋ\ue327䙐耼").intern(), m5297("\ue323䙝耷ﾽ\ue327䙈耢ﾞ\ue33e䙯耦ﾅ\ue32b䘆聯").intern() + sqrt);
        return sqrt;
    }

    public static void close(@h0 Closeable closeable) {
        if (closeable != null && (closeable instanceof Closeable)) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void decodeBitmapInBackground(@g0 Context context, @g0 Uri uri, @h0 Uri uri2, int i2, int i3, BitmapLoadCallback bitmapLoadCallback) {
        new BitmapLoadTask(context, uri, uri2, i2, i3, bitmapLoadCallback).execute(new Void[0]);
    }

    public static int exifToDegrees(int i2) {
        switch (i2) {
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

    public static int exifToTranslation(int i2) {
        return (i2 == 2 || i2 == 7 || i2 == 4 || i2 == 5) ? -1 : 1;
    }

    public static int getExifOrientation(@g0 Context context, @g0 Uri uri) {
        int i2 = 0;
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                return 0;
            }
            i2 = new ImageHeaderParser(openInputStream).getOrientation();
            close(openInputStream);
            return i2;
        } catch (IOException e2) {
            Log.e(m5297("\ue30c䙕耻ﾒ\ue32f䙌考ﾐ\ue32f䙘耚ﾋ\ue327䙐耼").intern(), m5297("\ue329䙙耻ﾺ\ue336䙕耩ﾰ\ue33c䙕耪ﾑ\ue33a䙝耻ﾖ\ue321䙒聵\uffdf").intern() + uri.toString(), e2);
            return i2;
        }
    }

    public static Bitmap transformBitmap(@g0 Bitmap bitmap, @g0 Matrix matrix) {
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            return !bitmap.sameAs(createBitmap) ? createBitmap : bitmap;
        } catch (OutOfMemoryError e2) {
            Log.e(m5297("\ue30c䙕耻ﾒ\ue32f䙌考ﾐ\ue32f䙘耚ﾋ\ue327䙐耼").intern(), m5297("\ue33a䙎耮ﾑ\ue33d䙚耠ﾍ\ue323䙾耦ﾋ\ue323䙝耿ￅ\ue36e").intern(), e2);
            return bitmap;
        }
    }

    /* renamed from: ٍٍٍٍَََُُُُُِّْْْٖٜٜٜٖٖٞٚٗٔ٘ٛٙٛٗٓٗٔٗٛٔٚٝ  reason: not valid java name and contains not printable characters */
    private static int m5296(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1129412881;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًًٌٍَََََُُُْْٖٟٕٖٝٗٞٞ٘ٗ٘ٝٞٔ٘ٛٞٔ٘ٝٛٛ  reason: not valid java name and contains not printable characters */
    private static String m5297(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58190));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17980));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32847));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
