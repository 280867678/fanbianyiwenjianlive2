package p067e.slzhibo.library.ui.view.widget.p366l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.annotation.DrawableRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.util.Pair;
import android.support.p001v4.view.ViewCompat;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;

/* renamed from: e.t.a.h.f.k.l.b */
/* loaded from: classes2.dex */
public class BGABannerUtil {

    /* compiled from: BGABannerUtil.java */
    /* renamed from: e.t.a.h.f.k.l.b$a */
    /* loaded from: classes2.dex */
    public static class C5817a<S extends Throwable> extends Pair<Bitmap, S> {
        public C5817a(@Nullable Bitmap bitmap, @Nullable S s) {
            super(bitmap, s);
        }
    }

    /* renamed from: a */
    public static int m2705a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public static int m2698b(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    public static ImageView m2702a(Context context, @DrawableRes int i, BGALocalImageSize cVar, ImageView.ScaleType scaleType) {
        ImageView imageView = new ImageView(context);
        imageView.setImageBitmap(m2703a(context, i, cVar.m2695b(), cVar.m2696a(), cVar.m2693d(), cVar.m2694c()));
        imageView.setClickable(true);
        imageView.setScaleType(scaleType);
        return imageView;
    }

    /* renamed from: b */
    public static boolean m2697b(Collection collection, Collection... collectionArr) {
        return !m2700a(collection, collectionArr);
    }

    /* renamed from: a */
    public static void m2699a(List<? extends View> list) {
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

    /* renamed from: a */
    public static boolean m2706a(int i, Collection collection) {
        return m2697b(collection, new Collection[0]) && i < collection.size();
    }

    /* renamed from: a */
    public static boolean m2700a(Collection collection, Collection... collectionArr) {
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m2703a(@android.support.annotation.NonNull android.content.Context r2, int r3, int r4, int r5, float r6, float r7) {
        /*
        L_0x0000:
            e.t.a.h.f.k.l.b$a r0 = m2704a(r2, r3, r4, r5)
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
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p316h.p328f.p352k.p366l.BGABannerUtil.m2703a(android.content.Context, int, int, int, float, float):android.graphics.Bitmap");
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
    /* renamed from: a */
    public static C5817a<Throwable> m2704a(@NonNull Context context, int i, int i2, int i3) {
        Throwable th;
        OutOfMemoryError e;
        Exception e2;
        C5817a<Throwable> aVar;
        InputStream inputStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap.Config config = Bitmap.Config.RGB_565;
        try {
            try {
                try {
                    try {
                        if (i2 == 0 && i3 == 0) {
                            options.inPreferredConfig = config;
                            inputStream = context.getResources().openRawResource(i);
                            aVar = new C5817a<>(BitmapFactory.decodeStream(inputStream, null, options), null);
                            inputStream.close();
                        } else {
                            options.inJustDecodeBounds = true;
                            options.inPreferredConfig = config;
                            InputStream openRawResource = context.getResources().openRawResource(i);
                            try {
                                BitmapFactory.decodeStream(openRawResource, null, options);
                                openRawResource.reset();
                                openRawResource.close();
                                int i4 = options.outWidth;
                                int i5 = options.outHeight;
                                int a = m2707a((int) i2, i3, i4, i5);
                                int a2 = m2707a(i3, (int) i2, i5, i4);
                                options.inJustDecodeBounds = false;
                                options.inSampleSize = m2701a(options, a, a2);
                                options.inPreferredConfig = config;
                                inputStream = context.getResources().openRawResource(i);
                                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                                inputStream.close();
                                if (decodeStream == null || (decodeStream.getWidth() <= a && decodeStream.getHeight() <= a2)) {
                                    aVar = new C5817a<>(decodeStream, null);
                                } else {
                                    C5817a<Throwable> aVar2 = new C5817a<>(Bitmap.createScaledBitmap(decodeStream, a, a2, true), null);
                                    decodeStream.recycle();
                                    aVar = aVar2;
                                }
                            } catch (Exception e3) {
                                e2 = e3;
                                context = openRawResource;
                                e2.printStackTrace();
                                C5817a<Throwable> aVar3 = new C5817a<>(null, e2);
                                if (context == 0) {
                                    return aVar3;
                                }
                                context.close();
                                i2 = aVar3;
                                return i2;
                            } catch (OutOfMemoryError e4) {
                                e = e4;
                                context = openRawResource;
                                e.printStackTrace();
                                C5817a<Throwable> aVar4 = new C5817a<>(null, e);
                                if (context == 0) {
                                    return aVar4;
                                }
                                context.close();
                                i2 = aVar4;
                                return i2;
                            } catch (Throwable th2) {
                                th = th2;
                                context = openRawResource;
                                if (context != 0) {
                                    try {
                                        context.close();
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        return aVar;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e7) {
                    e7.printStackTrace();
                    return i2;
                }
            } catch (Exception e8) {
                e2 = e8;
            } catch (OutOfMemoryError e9) {
                e = e9;
            }
        } catch (Exception e10) {
            e2 = e10;
            context = 0;
        } catch (OutOfMemoryError e11) {
            e = e11;
            context = 0;
        } catch (Throwable th4) {
            th = th4;
            context = 0;
        }
    }

    /* renamed from: a */
    public static int m2707a(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            double d = i2;
            double d2 = i4;
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = i3;
            Double.isNaN(d3);
            return (int) (d3 * (d / d2));
        } else if (i2 == 0) {
            return i;
        } else {
            double d4 = i4;
            double d5 = i3;
            Double.isNaN(d4);
            Double.isNaN(d5);
            double d6 = d4 / d5;
            double d7 = i;
            Double.isNaN(d7);
            double d8 = i2;
            if (d7 * d6 <= d8) {
                return i;
            }
            Double.isNaN(d8);
            return (int) (d8 / d6);
        }
    }

    /* renamed from: a */
    public static int m2701a(BitmapFactory.Options options, int i, int i2) {
        int i3 = 1;
        if (!(i == 0 || i2 == 0)) {
            int i4 = options.outHeight;
            int i5 = options.outWidth;
            if (i4 > i2 || i5 > i) {
                int i6 = i4 / 2;
                int i7 = i5 / 2;
                while (i6 / i3 >= i2 && i7 / i3 >= i) {
                    i3 *= 2;
                }
            }
        }
        return i3;
    }
}
