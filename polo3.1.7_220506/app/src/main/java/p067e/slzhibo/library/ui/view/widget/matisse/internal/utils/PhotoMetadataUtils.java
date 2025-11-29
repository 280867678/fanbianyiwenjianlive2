package p067e.slzhibo.library.ui.view.widget.matisse.internal.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.Log;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import p067e.slzhibo.library.ui.view.widget.matisse.filter.Filter;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;

/* renamed from: e.t.a.h.f.k.w.e.d.d */
/* loaded from: classes2.dex */
public final class PhotoMetadataUtils {

    /* renamed from: a */
    public static final String f19744a = "d";

    /* renamed from: a */
    public static Point m1981a(Uri uri, Activity activity) {
        DisplayMetrics displayMetrics;
        ContentResolver contentResolver = activity.getContentResolver();
        Point a = m1983a(contentResolver, uri);
        int i = a.x;
        int i2 = a.y;
        if (m1978c(contentResolver, uri)) {
            i = a.y;
            i2 = a.x;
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
    public static String m1980b(ContentResolver contentResolver, Uri uri) {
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

    /* renamed from: c */
    public static boolean m1978c(ContentResolver contentResolver, Uri uri) {
        try {
            int attributeInt = ExifInterfaceCompat.m1996a(m1980b(contentResolver, uri)).getAttributeInt("Orientation", -1);
            return attributeInt == 6 || attributeInt == 8;
        } catch (IOException unused) {
            String str = f19744a;
            Log.e(str, "could not read exif info of the image: " + uri);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m1979b(Context context, Item item) {
        if (context == null) {
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        for (MimeType mimeType : SelectionSpec.m2024g().f19706a) {
            if (mimeType.checkType(contentResolver, item.m13796n())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static Point m1983a(ContentResolver contentResolver, Uri uri) {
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

    /* renamed from: a */
    public static IncapableCause m1982a(Context context, Item item) {
        if (!m1979b(context, item)) {
            return new IncapableCause(context.getString(R$string.fq_matisse_error_file_type));
        }
        if (SelectionSpec.m2024g().f19715j == null) {
            return null;
        }
        for (Filter aVar : SelectionSpec.m2024g().f19715j) {
            IncapableCause a = aVar.m2032a(context, item);
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static float m1984a(long j) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(Locale.US);
        decimalFormat.applyPattern("0.0");
        String format = decimalFormat.format((((float) j) / 1024.0f) / 1024.0f);
        String str = f19744a;
        Log.e(str, "getSizeInMB: " + format);
        return Float.valueOf(format.replaceAll(",", InstructionFileId.DOT)).floatValue();
    }
}
