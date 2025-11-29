package me.listenzz.navigation;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.StrictMode;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.util.Log;
import com.gg.ssp.video.a.x;
import com.microsoft.appcenter.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.List;

public class DrawableUtils {
    private static final String TAG = "Navigation";

    @Nullable
    public static Drawable fromUri(@NonNull Context context, @NonNull String str) {
        Exception e;
        BitmapDrawable bitmapDrawable;
        Drawable drawable = null;
        if (str.startsWith("http")) {
            try {
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitNetwork().build());
                bitmapDrawable = new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(new URL(str).openStream()));
                try {
                    StrictMode.setThreadPolicy(threadPolicy);
                    return bitmapDrawable;
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                bitmapDrawable = null;
                Log.e("Navigation", e.toString());
                return bitmapDrawable;
            }
        } else if (str.startsWith("file")) {
            return new BitmapDrawable(context.getResources(), BitmapFactory.decodeFile(Uri.parse(str).getPath()));
        } else {
            if (str.startsWith("font")) {
                String filepathFromFont = filepathFromFont(context, str);
                if (filepathFromFont != null) {
                    drawable = new BitmapDrawable(context.getResources(), BitmapFactory.decodeFile(Uri.parse(filepathFromFont).getPath()));
                }
            } else {
                int fromResourceDrawableId = fromResourceDrawableId(context, str);
                if (fromResourceDrawableId > 0) {
                    drawable = ContextCompat.getDrawable(context, fromResourceDrawableId);
                }
            }
            return drawable;
        }
    }

    public static int fromResourceDrawableId(@NonNull Context context, @Nullable String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
    }

    @Nullable
    public static String filepathFromFont(@NonNull Context context, @NonNull String str) {
        Uri parse = Uri.parse(str);
        String host = parse.getHost();
        List<String> pathSegments = parse.getPathSegments();
        if (host == null || pathSegments.size() < 2) {
            throw new IllegalArgumentException("font uri 格式不对。");
        }
        String str2 = pathSegments.get(0);
        Integer valueOf = Integer.valueOf(pathSegments.get(1));
        int i = -1;
        if (pathSegments.size() == 3) {
            i = Color.parseColor("#" + pathSegments.get(2));
        }
        return filepathFromFont(context, host, str2, valueOf, Integer.valueOf(i));
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0133 A[SYNTHETIC, Splitter:B:23:0x0133] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0149 A[SYNTHETIC, Splitter:B:34:0x0149] */
    @Nullable
    public static String filepathFromFont(@NonNull Context context, @NonNull String str, @NonNull String str2, @NonNull Integer num, @NonNull Integer num2) {
        FileOutputStream fileOutputStream;
        Throwable th;
        FileNotFoundException e;
        IOException e2;
        File cacheDir = context.getCacheDir();
        String str3 = cacheDir.getAbsolutePath() + "/";
        float f = context.getResources().getDisplayMetrics().density;
        StringBuilder sb = new StringBuilder();
        sb.append("@");
        int i = (int) f;
        sb.append(f == ((float) i) ? Integer.toString(i) : Float.toString(f));
        sb.append(x.a);
        String sb2 = sb.toString();
        int round = Math.round(((float) num.intValue()) * f);
        String str4 = str3 + Integer.toString((str + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + str2 + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + num2).hashCode(), 32) + "_" + Integer.toString(num.intValue()) + sb2 + ".png";
        String str5 = "file://" + str4;
        File file = new File(str4);
        if (file.exists()) {
            return str5;
        }
        Typeface typeface = FontManager.getInstance().getTypeface(str, 0, context.getAssets());
        Paint paint = new Paint();
        paint.setTypeface(typeface);
        paint.setColor(num2.intValue());
        paint.setTextSize((float) round);
        paint.setAntiAlias(true);
        Rect rect = new Rect();
        paint.getTextBounds(str2, 0, str2.length(), rect);
        Bitmap createBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawText(str2, (float) (-rect.left), (float) (-rect.top), paint);
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                createBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return str5;
            } catch (FileNotFoundException e3) {
                e = e3;
                Log.e("Navigation", "", e);
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                return null;
            } catch (IOException e4) {
                e2 = e4;
                try {
                    Log.e("Navigation", "", e2);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        } catch (FileNotFoundException e7) {
            e = e7;
            fileOutputStream = null;
            Log.e("Navigation", "", e);
            if (fileOutputStream != null) {
            }
            return null;
        } catch (IOException e8) {
            e2 = e8;
            fileOutputStream = null;
            Log.e("Navigation", "", e2);
            if (fileOutputStream != null) {
            }
            return null;
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
            if (fileOutputStream != null) {
            }
            throw th;
        }
    }
}
