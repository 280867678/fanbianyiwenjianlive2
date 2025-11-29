package com.slzhibo.library.ui.view.widget.matisse.internal.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.Log;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.ui.view.widget.matisse.filter.Filter;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public final class PhotoMetadataUtils {
    private static final int MAX_WIDTH = 1600;
    private static final String SCHEME_CONTENT = "content";
    private static final String TAG = "PhotoMetadataUtils";

    private PhotoMetadataUtils() {
        throw new AssertionError("oops! the utility class is about to be instantiated...");
    }

    public static int getPixelsCount(ContentResolver contentResolver, Uri uri) {
        contentResolver = getBitmapBound(contentResolver, uri);
        return contentResolver.x * contentResolver.y;
    }

    public static Point getBitmapSize(Uri uri, Activity activity) {
        ContentResolver contentResolver = activity.getContentResolver();
        Point bitmapBound = getBitmapBound(contentResolver, uri);
        int i = bitmapBound.x;
        int i2 = bitmapBound.y;
        if (shouldRotate(contentResolver, uri) != null) {
            i = bitmapBound.y;
            i2 = bitmapBound.x;
        }
        if (i2 == 0) {
            return new Point(1600, 1600);
        }
        uri = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(uri);
        float f = (float) i;
        activity = ((float) uri.widthPixels) / f;
        float f2 = (float) i2;
        uri = ((float) uri.heightPixels) / f2;
        if (activity > uri) {
            return new Point((int) (f * activity), (int) (f2 * uri));
        }
        return new Point((int) (f * activity), (int) (f2 * uri));
    }

    public static android.graphics.Point getBitmapBound(android.content.ContentResolver r3, android.net.Uri r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = new android.graphics.BitmapFactory$Options;	 Catch:{ FileNotFoundException -> 0x002b }
        r1.<init>();	 Catch:{ FileNotFoundException -> 0x002b }
        r2 = 1;	 Catch:{ FileNotFoundException -> 0x002b }
        r1.inJustDecodeBounds = r2;	 Catch:{ FileNotFoundException -> 0x002b }
        r3 = r3.openInputStream(r4);	 Catch:{ FileNotFoundException -> 0x002b }
        android.graphics.BitmapFactory.decodeStream(r3, r0, r1);	 Catch:{ FileNotFoundException -> 0x0027, all -> 0x0024 }
        r4 = r1.outWidth;	 Catch:{ FileNotFoundException -> 0x0027, all -> 0x0024 }
        r0 = r1.outHeight;	 Catch:{ FileNotFoundException -> 0x0027, all -> 0x0024 }
        r1 = new android.graphics.Point;	 Catch:{ FileNotFoundException -> 0x0027, all -> 0x0024 }
        r1.<init>(r4, r0);	 Catch:{ FileNotFoundException -> 0x0027, all -> 0x0024 }
        if (r3 == 0) goto L_0x0023;
    L_0x001b:
        r3.close();	 Catch:{ IOException -> 0x001f }
        goto L_0x0023;
    L_0x001f:
        r3 = move-exception;
        r3.printStackTrace();
    L_0x0023:
        return r1;
    L_0x0024:
        r4 = move-exception;
        r0 = r3;
        goto L_0x003c;
    L_0x0027:
        r0 = r3;
        goto L_0x002b;
    L_0x0029:
        r4 = move-exception;
        goto L_0x003c;
    L_0x002b:
        r3 = new android.graphics.Point;	 Catch:{ all -> 0x0029 }
        r4 = 0;	 Catch:{ all -> 0x0029 }
        r3.<init>(r4, r4);	 Catch:{ all -> 0x0029 }
        if (r0 == 0) goto L_0x003b;
    L_0x0033:
        r0.close();	 Catch:{ IOException -> 0x0037 }
        goto L_0x003b;
    L_0x0037:
        r4 = move-exception;
        r4.printStackTrace();
    L_0x003b:
        return r3;
    L_0x003c:
        if (r0 == 0) goto L_0x0046;
    L_0x003e:
        r0.close();	 Catch:{ IOException -> 0x0042 }
        goto L_0x0046;
    L_0x0042:
        r3 = move-exception;
        r3.printStackTrace();
    L_0x0046:
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils.getBitmapBound(android.content.ContentResolver, android.net.Uri):android.graphics.Point");
    }

    public static String getPath(ContentResolver contentResolver, Uri uri) {
        String str = "_data";
        if (uri == null) {
            return null;
        }
        if (!"content".equals(uri.getScheme())) {
            return uri.getPath();
        }
        try {
            contentResolver = contentResolver.query(uri, new String[]{str}, null, null, null);
            if (contentResolver != null) {
                try {
                    if (contentResolver.moveToFirst() != null) {
                        uri = contentResolver.getString(contentResolver.getColumnIndex(str));
                        if (contentResolver != null) {
                            contentResolver.close();
                        }
                        return uri;
                    }
                } catch (Throwable th) {
                    uri = th;
                    if (contentResolver != null) {
                        contentResolver.close();
                    }
                    throw uri;
                }
            }
            if (contentResolver != null) {
                contentResolver.close();
            }
            return null;
        } catch (Throwable th2) {
            uri = th2;
            contentResolver = null;
            if (contentResolver != null) {
                contentResolver.close();
            }
            throw uri;
        }
    }

    public static IncapableCause isAcceptable(Context context, Item item) {
        if (!isSelectableType(context, item)) {
            return new IncapableCause(context.getString(R.string.fq_matisse_error_file_type));
        }
        if (SelectionSpec.getInstance().filters != null) {
            for (Filter filter : SelectionSpec.getInstance().filters) {
                IncapableCause filter2 = filter.filter(context, item);
                if (filter2 != null) {
                    return filter2;
                }
            }
        }
        return null;
    }

    private static boolean isSelectableType(Context context, Item item) {
        if (context == null) {
            return false;
        }
        context = context.getContentResolver();
        for (MimeType checkType : SelectionSpec.getInstance().mimeTypeSet) {
            if (checkType.checkType(context, item.getContentUri())) {
                return true;
            }
        }
        return false;
    }

    private static boolean shouldRotate(android.content.ContentResolver r3, android.net.Uri r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r3 = getPath(r3, r4);	 Catch:{ IOException -> 0x0019 }
        r3 = com.slzhibo.library.ui.view.widget.matisse.internal.utils.ExifInterfaceCompat.newInstance(r3);	 Catch:{ IOException -> 0x0019 }
        r4 = -1;
        r1 = "Orientation";
        r3 = r3.getAttributeInt(r1, r4);
        r4 = 6;
        if (r3 == r4) goto L_0x0017;
    L_0x0013:
        r4 = 8;
        if (r3 != r4) goto L_0x0018;
    L_0x0017:
        r0 = 1;
    L_0x0018:
        return r0;
    L_0x0019:
        r3 = TAG;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "could not read exif info of the image: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        android.util.Log.e(r3, r4);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils.shouldRotate(android.content.ContentResolver, android.net.Uri):boolean");
    }

    public static float getSizeInMB(long j) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(Locale.US);
        decimalFormat.applyPattern("0.0");
        j = decimalFormat.format((double) ((((float) j) / 1149239296) / 1149239296));
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getSizeInMB: ");
        stringBuilder.append(j);
        Log.e(str, stringBuilder.toString());
        return Float.valueOf(j.replaceAll(",", ".")).floatValue();
    }
}
