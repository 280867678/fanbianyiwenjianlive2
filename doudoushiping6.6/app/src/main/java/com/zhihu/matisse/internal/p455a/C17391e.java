package com.zhihu.matisse.internal.p455a;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.net.Uri;
import android.support.p014f.C0460a;
import android.util.DisplayMetrics;
import android.util.Log;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.C17400b;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.p454c.AbstractC17386a;
import io.fabric.sdk.android.services.common.IdManager;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;

/* renamed from: com.zhihu.matisse.internal.a.e */
/* loaded from: classes5.dex */
public final class C17391e {

    /* renamed from: a */
    private static final String f55223a = "e";

    /* renamed from: b */
    private static final int f55224b = 1600;

    /* renamed from: c */
    private static final String f55225c = "content";

    private C17391e() {
        throw new AssertionError("oops! the utility class is about to be instantiated...");
    }

    /* renamed from: a */
    public static int m18482a(ContentResolver contentResolver, Uri uri) {
        Point b = m18479b(contentResolver, uri);
        return b.x * b.y;
    }

    /* renamed from: a */
    public static Point m18480a(Uri uri, Activity activity) {
        DisplayMetrics displayMetrics;
        ContentResolver contentResolver = activity.getContentResolver();
        Point b = m18479b(contentResolver, uri);
        int i = b.x;
        int i2 = b.y;
        if (m18476d(contentResolver, uri)) {
            i = b.y;
            i2 = b.x;
        }
        if (i2 == 0) {
            return new Point(1600, 1600);
        }
        activity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        float f = i;
        float f2 = displayMetrics.widthPixels / f;
        float f3 = i2;
        float f4 = displayMetrics.heightPixels / f3;
        if (f2 > f4) {
            return new Point((int) (f * f2), (int) (f3 * f4));
        }
        return new Point((int) (f * f2), (int) (f3 * f4));
    }

    /* renamed from: b */
    public static Point m18479b(ContentResolver contentResolver, Uri uri) {
        Throwable th;
        BitmapFactory.Options options;
        InputStream openInputStream;
        InputStream inputStream = null;
        try {
            try {
                options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                openInputStream = contentResolver.openInputStream(uri);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused) {
        }
        try {
            BitmapFactory.decodeStream(openInputStream, null, options);
            Point point = new Point(options.outWidth, options.outHeight);
            if (openInputStream != null) {
                try {
                    openInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return point;
        } catch (FileNotFoundException unused2) {
            inputStream = openInputStream;
            Point point2 = new Point(0, 0);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            return point2;
        } catch (Throwable th3) {
            th = th3;
            inputStream = openInputStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static String m18477c(ContentResolver contentResolver, Uri uri) {
        Throwable th;
        Cursor cursor;
        if (uri == null) {
            return null;
        }
        if (!"content".equals(uri.getScheme())) {
            return uri.getPath();
        }
        try {
            cursor = contentResolver.query(uri, new String[]{"_data"}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(cursor.getColumnIndex("_data"));
                        if (cursor != null) {
                            cursor.close();
                        }
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    /* renamed from: a */
    public static C17400b m18481a(Context context, Item item) {
        if (!m18478b(context, item)) {
            return new C17400b(context.getString(C17369R.string.error_file_type));
        }
        if (C17402c.m18420a().f55262j == null) {
            return null;
        }
        for (AbstractC17386a aVar : C17402c.m18420a().f55262j) {
            C17400b a = aVar.m18504a(context, item);
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: b */
    private static boolean m18478b(Context context, Item item) {
        if (context == null) {
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        for (MimeType mimeType : C17402c.m18420a().f55253a) {
            if (mimeType.checkType(contentResolver, item.m18429a())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private static boolean m18476d(ContentResolver contentResolver, Uri uri) {
        try {
            int attributeInt = C17388b.m18498a(m18477c(contentResolver, uri)).getAttributeInt(C0460a.f1921f, -1);
            return attributeInt == 6 || attributeInt == 8;
        } catch (IOException unused) {
            String str = f55223a;
            Log.e(str, "could not read exif info of the image: " + uri);
            return false;
        }
    }

    /* renamed from: a */
    public static float m18483a(long j) {
        return Float.valueOf(new DecimalFormat(IdManager.f55882c).format((((float) j) / 1024.0f) / 1024.0f)).floatValue();
    }
}
