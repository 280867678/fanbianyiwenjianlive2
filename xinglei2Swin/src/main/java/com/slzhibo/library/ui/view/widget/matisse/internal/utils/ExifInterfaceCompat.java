package com.slzhibo.library.ui.view.widget.matisse.internal.utils;

import android.media.ExifInterface;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

final class ExifInterfaceCompat {
    private static final int EXIF_DEGREE_FALLBACK_VALUE = -1;
    private static final String TAG = "ExifInterfaceCompat";

    private ExifInterfaceCompat() {
    }

    public static ExifInterface newInstance(String str) throws IOException {
        if (str != null) {
            return new ExifInterface(str);
        }
        throw new NullPointerException("filename should not be null");
    }

    private static Date getExifDateTime(String str) {
        try {
            str = newInstance(str).getAttribute(androidx.exifinterface.media.ExifInterface.TAG_DATETIME);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                return simpleDateFormat.parse(str);
            } catch (String str2) {
                Log.d(TAG, "failed to parse date taken", str2);
                return null;
            }
        } catch (String str22) {
            Log.e(TAG, "cannot read exif", str22);
            return null;
        }
    }

    public static long getExifDateTimeInMillis(String str) {
        str = getExifDateTime(str);
        if (str == null) {
            return -1;
        }
        return str.getTime();
    }

    public static int getExifOrientation(String str) {
        try {
            str = newInstance(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, -1);
            if (str == -1) {
                return 0;
            }
            if (str == 3) {
                return 180;
            }
            if (str != 6) {
                return str != 8 ? 0 : 270;
            } else {
                return 90;
            }
        } catch (String str2) {
            Log.e(TAG, "cannot read exif", str2);
            return -1;
        }
    }
}
