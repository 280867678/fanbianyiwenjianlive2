package e.t.a.h.f.k.l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.annotation.DrawableRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.util.Pair;
import android.support.v4.view.ViewCompat;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;

/* compiled from: BGABannerUtil.java */
/* loaded from: classes2.dex */
public class b {

    /* compiled from: BGABannerUtil.java */
    /* loaded from: classes2.dex */
    public static class a<S extends Throwable> extends Pair<Bitmap, S> {
        public a(@Nullable Bitmap bitmap, @Nullable S s) {
            super(bitmap, s);
        }
    }

    public static int a(Context context, float f2) {
        return (int) TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    public static int b(Context context, float f2) {
        return (int) TypedValue.applyDimension(2, f2, context.getResources().getDisplayMetrics());
    }

    public static ImageView a(Context context, @DrawableRes int i2, c cVar, ImageView.ScaleType scaleType) {
        ImageView imageView = new ImageView(context);
        imageView.setImageBitmap(a(context, i2, cVar.b(), cVar.a(), cVar.d(), cVar.c()));
        imageView.setClickable(true);
        imageView.setScaleType(scaleType);
        return imageView;
    }

    public static boolean b(Collection collection, Collection... collectionArr) {
        return !a(collection, collectionArr);
    }

    public static void a(List<? extends View> list) {
        if (list != null) {
            for (View view : list) {
                view.setVisibility(0);
                ViewCompat.setAlpha(view, 1.0f);
                ViewCompat.setPivotX(view, view.getMeasuredWidth() * 0.5f);
                ViewCompat.setPivotY(view, view.getMeasuredHeight() * 0.5f);
                ViewCompat.setTranslationX(view, 0.0f);
                ViewCompat.setTranslationY(view, 0.0f);
                ViewCompat.setScaleX(view, 1.0f);
                ViewCompat.setScaleY(view, 1.0f);
                ViewCompat.setRotationX(view, 0.0f);
                ViewCompat.setRotationY(view, 0.0f);
                ViewCompat.setRotation(view, 0.0f);
            }
        }
    }

    public static boolean a(int i2, Collection collection) {
        return b(collection, new Collection[0]) && i2 < collection.size();
    }

    public static boolean a(Collection collection, Collection... collectionArr) {
        if (collection == null || collection.isEmpty()) {
            return true;
        }
        for (Collection collection2 : collectionArr) {
            if (collection2 == null || collection2.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
        return null;
     */
    @android.support.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap a(@android.support.annotation.NonNull android.content.Context r2, int r3, int r4, int r5, float r6, float r7) {
        /*
        L_0x0000:
            e.t.a.h.f.k.l.b$a r0 = a(r2, r3, r4, r5)
            if (r0 == 0) goto L_0x000b
            F r1 = r0.first
            if (r1 == 0) goto L_0x000b
            goto L_0x0021
        L_0x000b:
            int r4 = r4 / 2
            int r5 = r5 / 2
            if (r0 == 0) goto L_0x0021
            S r1 = r0.second
            boolean r1 = r1 instanceof java.lang.OutOfMemoryError
            if (r1 == 0) goto L_0x0021
            float r1 = (float) r4
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 <= 0) goto L_0x0021
            float r1 = (float) r5
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 > 0) goto L_0x0000
        L_0x0021:
            if (r0 != 0) goto L_0x0025
            r2 = 0
            return r2
        L_0x0025:
            F r2 = r0.first
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.k.l.b.a(android.content.Context, int, int, int, float, float):android.graphics.Bitmap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [int] */
    /* JADX WARN: Type inference failed for: r10v1, types: [e.t.a.h.f.k.l.b$a<java.lang.Throwable>] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v3, types: [e.t.a.h.f.k.l.b$a<java.lang.Throwable>] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static a<Throwable> a(@NonNull Context context, int i2, int i3, int i4) {
        Throwable th;
        OutOfMemoryError e2;
        Exception e3;
        a<Throwable> aVar;
        InputStream inputStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap.Config config = Bitmap.Config.RGB_565;
        try {
            try {
                try {
                    try {
                        if (i3 == 0 && i4 == 0) {
                            options.inPreferredConfig = config;
                            inputStream = context.getResources().openRawResource(i2);
                            aVar = new a<>(BitmapFactory.decodeStream(inputStream, null, options), null);
                            inputStream.close();
                        } else {
                            options.inJustDecodeBounds = true;
                            options.inPreferredConfig = config;
                            InputStream openRawResource = context.getResources().openRawResource(i2);
                            try {
                                BitmapFactory.decodeStream(openRawResource, null, options);
                                openRawResource.reset();
                                openRawResource.close();
                                int i5 = options.outWidth;
                                int i6 = options.outHeight;
                                int a2 = a((int) i3, i4, i5, i6);
                                int a3 = a(i4, (int) i3, i6, i5);
                                options.inJustDecodeBounds = false;
                                options.inSampleSize = a(options, a2, a3);
                                options.inPreferredConfig = config;
                                inputStream = context.getResources().openRawResource(i2);
                                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                                inputStream.close();
                                if (decodeStream == null || (decodeStream.getWidth() <= a2 && decodeStream.getHeight() <= a3)) {
                                    aVar = new a<>(decodeStream, null);
                                } else {
                                    a<Throwable> aVar2 = new a<>(Bitmap.createScaledBitmap(decodeStream, a2, a3, true), null);
                                    decodeStream.recycle();
                                    aVar = aVar2;
                                }
                            } catch (Exception e4) {
                                e3 = e4;
                                context = openRawResource;
                                e3.printStackTrace();
                                a<Throwable> aVar3 = new a<>(null, e3);
                                if (context == 0) {
                                    return aVar3;
                                }
                                context.close();
                                i3 = aVar3;
                                return i3;
                            } catch (OutOfMemoryError e5) {
                                e2 = e5;
                                context = openRawResource;
                                e2.printStackTrace();
                                a<Throwable> aVar4 = new a<>(null, e2);
                                if (context == 0) {
                                    return aVar4;
                                }
                                context.close();
                                i3 = aVar4;
                                return i3;
                            } catch (Throwable th2) {
                                th = th2;
                                context = openRawResource;
                                if (context != 0) {
                                    try {
                                        context.close();
                                    } catch (IOException e6) {
                                        e6.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        return aVar;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e8) {
                    e8.printStackTrace();
                    return i3;
                }
            } catch (Exception e9) {
                e3 = e9;
            } catch (OutOfMemoryError e10) {
                e2 = e10;
            }
        } catch (Exception e11) {
            e3 = e11;
            context = 0;
        } catch (OutOfMemoryError e12) {
            e2 = e12;
            context = 0;
        } catch (Throwable th4) {
            th = th4;
            context = 0;
        }
    }

    public static int a(int i2, int i3, int i4, int i5) {
        if (i2 == 0 && i3 == 0) {
            return i4;
        }
        if (i2 == 0) {
            double d2 = i3;
            double d3 = i5;
            Double.isNaN(d2);
            Double.isNaN(d3);
            double d4 = i4;
            Double.isNaN(d4);
            return (int) (d4 * (d2 / d3));
        } else if (i3 == 0) {
            return i2;
        } else {
            double d5 = i5;
            double d6 = i4;
            Double.isNaN(d5);
            Double.isNaN(d6);
            double d7 = d5 / d6;
            double d8 = i2;
            Double.isNaN(d8);
            double d9 = i3;
            if (d8 * d7 <= d9) {
                return i2;
            }
            Double.isNaN(d9);
            return (int) (d9 / d7);
        }
    }

    public static int a(BitmapFactory.Options options, int i2, int i3) {
        int i4 = 1;
        if (!(i2 == 0 || i3 == 0)) {
            int i5 = options.outHeight;
            int i6 = options.outWidth;
            if (i5 > i3 || i6 > i2) {
                int i7 = i5 / 2;
                int i8 = i6 / 2;
                while (i7 / i4 >= i3 && i8 / i4 >= i2) {
                    i4 *= 2;
                }
            }
        }
        return i4;
    }
}
