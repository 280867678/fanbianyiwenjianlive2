package e.t.a.h.f.k.w.e.d;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.Log;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import e.t.a.h.f.k.w.d.a;
import e.t.a.h.f.k.w.e.a.b;
import e.t.a.h.f.k.w.e.a.c;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

/* compiled from: PhotoMetadataUtils.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final String f13663a = "d";

    public static Point a(Uri uri, Activity activity) {
        DisplayMetrics displayMetrics;
        ContentResolver contentResolver = activity.getContentResolver();
        Point a2 = a(contentResolver, uri);
        int i2 = a2.x;
        int i3 = a2.y;
        if (c(contentResolver, uri)) {
            i2 = a2.y;
            i3 = a2.x;
        }
        if (i3 == 0) {
            return new Point(1600, 1600);
        }
        activity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        float f2 = i2;
        float f3 = displayMetrics.widthPixels / f2;
        float f4 = i3;
        float f5 = displayMetrics.heightPixels / f4;
        if (f3 > f5) {
            return new Point((int) (f2 * f3), (int) (f4 * f5));
        }
        return new Point((int) (f2 * f3), (int) (f4 * f5));
    }

    public static String b(ContentResolver contentResolver, Uri uri) {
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

    public static boolean c(ContentResolver contentResolver, Uri uri) {
        try {
            int attributeInt = a.a(b(contentResolver, uri)).getAttributeInt("Orientation", -1);
            return attributeInt == 6 || attributeInt == 8;
        } catch (IOException unused) {
            String str = f13663a;
            Log.e(str, "could not read exif info of the image: " + uri);
            return false;
        }
    }

    public static boolean b(Context context, Item item) {
        if (context == null) {
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        for (MimeType mimeType : c.g().f13638a) {
            if (mimeType.checkType(contentResolver, item.n())) {
                return true;
            }
        }
        return false;
    }

    public static Point a(ContentResolver contentResolver, Uri uri) {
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
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            return point;
        } catch (FileNotFoundException unused2) {
            inputStream = openInputStream;
            Point point2 = new Point(0, 0);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            return point2;
        } catch (Throwable th3) {
            th = th3;
            inputStream = openInputStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static b a(Context context, Item item) {
        if (!b(context, item)) {
            return new b(context.getString(R$string.fq_matisse_error_file_type));
        }
        if (c.g().j == null) {
            return null;
        }
        for (a aVar : c.g().j) {
            b a2 = aVar.a(context, item);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    public static float a(long j) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(Locale.US);
        decimalFormat.applyPattern("0.0");
        String format = decimalFormat.format((((float) j) / 1024.0f) / 1024.0f);
        String str = f13663a;
        Log.e(str, "getSizeInMB: " + format);
        return Float.valueOf(format.replaceAll(",", InstructionFileId.DOT)).floatValue();
    }
}
