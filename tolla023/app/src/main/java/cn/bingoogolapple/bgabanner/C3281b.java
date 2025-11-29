package cn.bingoogolapple.bgabanner;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;
import p006b.p028g.p037k.C1085d;
import p006b.p028g.p038l.C1158w;

/* renamed from: cn.bingoogolapple.bgabanner.b */
/* loaded from: classes.dex */
public class C3281b {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.bingoogolapple.bgabanner.b$a */
    /* loaded from: classes.dex */
    public static class C3282a<S extends Throwable> extends C1085d<Bitmap, S> {
        C3282a(Bitmap bitmap, S s) {
            super(bitmap, s);
        }
    }

    /* renamed from: a */
    public static int m15683a(BitmapFactory.Options options, int i, int i2) {
        int i3 = 1;
        if (i != 0 && i2 != 0) {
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

    /* renamed from: b */
    public static int m15682b(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: c */
    public static C3282a<Throwable> m15681c(Context context, int i, int i2, int i3) {
        C3282a<Throwable> c3282a;
        InputStream openRawResource;
        C3282a<Throwable> c3282a2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap.Config config = Bitmap.Config.RGB_565;
        InputStream inputStream = null;
        try {
            try {
                try {
                    if (i2 == 0 && i3 == 0) {
                        options.inPreferredConfig = config;
                        openRawResource = context.getResources().openRawResource(i);
                        c3282a2 = new C3282a<>(BitmapFactory.decodeStream(openRawResource, null, options), null);
                        openRawResource.close();
                    } else {
                        options.inJustDecodeBounds = true;
                        options.inPreferredConfig = config;
                        InputStream openRawResource2 = context.getResources().openRawResource(i);
                        try {
                            BitmapFactory.decodeStream(openRawResource2, null, options);
                            openRawResource2.reset();
                            openRawResource2.close();
                            int i4 = options.outWidth;
                            int i5 = options.outHeight;
                            int m15679e = m15679e(i2, i3, i4, i5);
                            int m15679e2 = m15679e(i3, i2, i5, i4);
                            options.inJustDecodeBounds = false;
                            options.inSampleSize = m15683a(options, m15679e, m15679e2);
                            options.inPreferredConfig = config;
                            openRawResource = context.getResources().openRawResource(i);
                            Bitmap decodeStream = BitmapFactory.decodeStream(openRawResource, null, options);
                            openRawResource.close();
                            if (decodeStream == null || (decodeStream.getWidth() <= m15679e && decodeStream.getHeight() <= m15679e2)) {
                                c3282a2 = new C3282a<>(decodeStream, null);
                            } else {
                                C3282a<Throwable> c3282a3 = new C3282a<>(Bitmap.createScaledBitmap(decodeStream, m15679e, m15679e2, true), null);
                                decodeStream.recycle();
                                c3282a2 = c3282a3;
                            }
                        } catch (Exception e) {
                            e = e;
                            context = openRawResource2;
                            e.printStackTrace();
                            c3282a = new C3282a<>(null, e);
                            if (context != 0) {
                                try {
                                    context.close();
                                } catch (IOException e2) {
                                    e = e2;
                                    e.printStackTrace();
                                    return c3282a;
                                }
                            }
                            return c3282a;
                        } catch (OutOfMemoryError e3) {
                            e = e3;
                            context = openRawResource2;
                            e.printStackTrace();
                            c3282a = new C3282a<>(null, e);
                            if (context != 0) {
                                try {
                                    context.close();
                                } catch (IOException e4) {
                                    e = e4;
                                    e.printStackTrace();
                                    return c3282a;
                                }
                            }
                            return c3282a;
                        } catch (Throwable th) {
                            th = th;
                            inputStream = openRawResource2;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    try {
                        openRawResource.close();
                        return c3282a2;
                    } catch (IOException e6) {
                        e6.printStackTrace();
                        return c3282a2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = context;
                }
            } catch (Exception e7) {
                e = e7;
            } catch (OutOfMemoryError e8) {
                e = e8;
            }
        } catch (Exception e9) {
            e = e9;
            context = 0;
        } catch (OutOfMemoryError e10) {
            e = e10;
            context = 0;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: d */
    public static ImageView m15680d(Context context, int i, C3283c c3283c, ImageView.ScaleType scaleType) {
        ImageView imageView = new ImageView(context);
        imageView.setImageBitmap(m15678f(context, i, c3283c.m15671b(), c3283c.m15672a(), c3283c.m15669d(), c3283c.m15670c()));
        imageView.setClickable(true);
        imageView.setScaleType(scaleType);
        return imageView;
    }

    /* renamed from: e */
    public static int m15679e(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            return (int) (i3 * (i2 / i4));
        } else if (i2 == 0) {
            return i;
        } else {
            double d = i4 / i3;
            double d2 = i2;
            return ((double) i) * d > d2 ? (int) (d2 / d) : i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
        return null;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m15678f(Context context, int i, int i2, int i3, float f, float f2) {
        C3282a<Throwable> m15681c;
        do {
            m15681c = m15681c(context, i, i2, i3);
            if (m15681c != null && m15681c.f5625a != 0) {
                break;
            }
            i2 /= 2;
            i3 /= 2;
            if (m15681c == null || !(m15681c.f5626b instanceof OutOfMemoryError) || i2 <= f) {
                break;
            }
        } while (i3 > f2);
        return (Bitmap) m15681c.f5625a;
    }

    /* renamed from: g */
    public static boolean m15677g(Collection collection, Collection... collectionArr) {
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

    /* renamed from: h */
    public static boolean m15676h(Collection collection, Collection... collectionArr) {
        return !m15677g(collection, collectionArr);
    }

    /* renamed from: i */
    public static boolean m15675i(int i, Collection collection) {
        return m15676h(collection, new Collection[0]) && i < collection.size();
    }

    /* renamed from: j */
    public static void m15674j(List<? extends View> list) {
        if (list == null) {
            return;
        }
        for (View view : list) {
            view.setVisibility(0);
            C1158w.m22568q0(view, 1.0f);
            C1158w.m22639D0(view, view.getMeasuredWidth() * 0.5f);
            C1158w.m22637E0(view, view.getMeasuredHeight() * 0.5f);
            C1158w.m22619N0(view, 0.0f);
            C1158w.m22617O0(view, 0.0f);
            C1158w.m22627J0(view, 1.0f);
            C1158w.m22625K0(view, 1.0f);
            C1158w.m22631H0(view, 0.0f);
            C1158w.m22629I0(view, 0.0f);
            C1158w.m22633G0(view, 0.0f);
        }
    }

    /* renamed from: k */
    public static int m15673k(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }
}
