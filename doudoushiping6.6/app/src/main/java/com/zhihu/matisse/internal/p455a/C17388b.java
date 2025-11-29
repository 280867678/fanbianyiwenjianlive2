package com.zhihu.matisse.internal.p455a;

import android.media.ExifInterface;
import android.support.p014f.C0460a;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: com.zhihu.matisse.internal.a.b */
/* loaded from: classes5.dex */
final class C17388b {

    /* renamed from: a */
    private static final String f55216a = "b";

    /* renamed from: b */
    private static final int f55217b = -1;

    private C17388b() {
    }

    /* renamed from: a */
    public static ExifInterface m18498a(String str) throws IOException {
        if (str != null) {
            return new ExifInterface(str);
        }
        throw new NullPointerException("filename should not be null");
    }

    /* renamed from: d */
    private static Date m18495d(String str) {
        try {
            String attribute = m18498a(str).getAttribute(C0460a.f2041x);
            if (TextUtils.isEmpty(attribute)) {
                return null;
            }
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                return simpleDateFormat.parse(attribute);
            } catch (ParseException e) {
                Log.d(f55216a, "failed to parse date taken", e);
                return null;
            }
        } catch (IOException e2) {
            Log.e(f55216a, "cannot read exif", e2);
            return null;
        }
    }

    /* renamed from: b */
    public static long m18497b(String str) {
        Date d = m18495d(str);
        if (d == null) {
            return -1L;
        }
        return d.getTime();
    }

    /* renamed from: c */
    public static int m18496c(String str) {
        try {
            int attributeInt = m18498a(str).getAttributeInt(C0460a.f1921f, -1);
            if (attributeInt == -1) {
                return 0;
            }
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            Log.e(f55216a, "cannot read exif", e);
            return -1;
        }
    }
}
