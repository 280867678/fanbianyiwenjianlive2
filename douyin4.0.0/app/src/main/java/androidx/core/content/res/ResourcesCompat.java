package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.AnyRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FontRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.p032h.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.core.content.res.f */
/* loaded from: classes.dex */
public final class ResourcesCompat {
    @AnyRes

    /* renamed from: a */
    public static final int f4711a = 0;

    /* renamed from: b */
    private static final String f4712b = "ResourcesCompat";

    @Nullable
    /* renamed from: a */
    public static Drawable m39601a(@NonNull Resources resources, @DrawableRes int i, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 21) {
            return resources.getDrawable(i, theme);
        }
        return resources.getDrawable(i);
    }

    @Nullable
    /* renamed from: a */
    public static Drawable m39602a(@NonNull Resources resources, @DrawableRes int i, int i2, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 21) {
            return resources.getDrawableForDensity(i, i2, theme);
        }
        if (Build.VERSION.SDK_INT >= 15) {
            return resources.getDrawableForDensity(i, i2);
        }
        return resources.getDrawable(i);
    }

    @ColorInt
    /* renamed from: b */
    public static int m39600b(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 23) {
            return resources.getColor(i, theme);
        }
        return resources.getColor(i);
    }

    @Nullable
    /* renamed from: c */
    public static ColorStateList m39599c(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 23) {
            return resources.getColorStateList(i, theme);
        }
        return resources.getColorStateList(i);
    }

    /* renamed from: a */
    public static float m39603a(@NonNull Resources resources, @DimenRes int i) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        if (typedValue.type == 4) {
            return typedValue.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i) + " type #0x" + Integer.toHexString(typedValue.type) + " is not valid");
    }

    @Nullable
    /* renamed from: a */
    public static Typeface m39608a(@NonNull Context context, @FontRes int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m39606a(context, i, new TypedValue(), 0, null, null, false);
    }

    /* compiled from: ResourcesCompat.java */
    /* renamed from: androidx.core.content.res.f$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0520a {
        /* renamed from: a */
        public abstract void mo17545a(int i);

        /* renamed from: a */
        public abstract void mo17544a(@NonNull Typeface typeface);

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public final void m39597a(final Typeface typeface, @Nullable Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new Runnable() { // from class: androidx.core.content.res.f.a.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC0520a.this.mo17544a(typeface);
                }
            });
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public final void m39598a(final int i, @Nullable Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new Runnable() { // from class: androidx.core.content.res.f.a.2
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC0520a.this.mo17545a(i);
                }
            });
        }
    }

    /* renamed from: a */
    public static void m39605a(@NonNull Context context, @FontRes int i, @NonNull AbstractC0520a aVar, @Nullable Handler handler) throws Resources.NotFoundException {
        Preconditions.m39339a(aVar);
        if (context.isRestricted()) {
            aVar.m39598a(-4, handler);
        } else {
            m39606a(context, i, new TypedValue(), 0, aVar, handler, false);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m39607a(@NonNull Context context, @FontRes int i, TypedValue typedValue, int i2, @Nullable AbstractC0520a aVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m39606a(context, i, typedValue, i2, aVar, null, true);
    }

    /* renamed from: a */
    private static Typeface m39606a(@NonNull Context context, int i, TypedValue typedValue, int i2, @Nullable AbstractC0520a aVar, @Nullable Handler handler, boolean z) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface a = m39604a(context, resources, typedValue, i, i2, aVar, handler, z);
        if (a != null || aVar != null) {
            return a;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Typeface m39604a(@androidx.annotation.NonNull android.content.Context r14, android.content.res.Resources r15, android.util.TypedValue r16, int r17, int r18, @androidx.annotation.Nullable androidx.core.content.res.ResourcesCompat.AbstractC0520a r19, @androidx.annotation.Nullable android.os.Handler r20, boolean r21) {
        /*
            r0 = r15
            r1 = r16
            r4 = r17
            r5 = r18
            r9 = r19
            r10 = r20
            java.lang.CharSequence r2 = r1.string
            if (r2 == 0) goto L_0x00ab
            java.lang.CharSequence r1 = r1.string
            java.lang.String r11 = r1.toString()
            java.lang.String r1 = "res/"
            boolean r1 = r11.startsWith(r1)
            r12 = 0
            r13 = -3
            if (r1 != 0) goto L_0x0025
            if (r9 == 0) goto L_0x0024
            r9.m39598a(r13, r10)
        L_0x0024:
            return r12
        L_0x0025:
            android.graphics.Typeface r1 = androidx.core.graphics.TypefaceCompat.m39407a(r15, r4, r5)
            if (r1 == 0) goto L_0x0031
            if (r9 == 0) goto L_0x0030
            r9.m39597a(r1, r10)
        L_0x0030:
            return r1
        L_0x0031:
            java.lang.String r1 = r11.toLowerCase()     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            java.lang.String r2 = ".xml"
            boolean r1 = r1.endsWith(r2)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            if (r1 == 0) goto L_0x0065
            android.content.res.XmlResourceParser r1 = r15.getXml(r4)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            androidx.core.content.res.FontResourcesParserCompat$a r2 = androidx.core.content.res.FontResourcesParserCompat.m39656a(r1, r15)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            if (r2 != 0) goto L_0x0054
            java.lang.String r0 = "ResourcesCompat"
            java.lang.String r1 = "Failed to find font-family tag"
            android.util.Log.e(r0, r1)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            if (r9 == 0) goto L_0x0053
            r9.m39598a(r13, r10)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
        L_0x0053:
            return r12
        L_0x0054:
            r1 = r14
            r3 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            android.graphics.Typeface r0 = androidx.core.graphics.TypefaceCompat.m39408a(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            return r0
        L_0x0065:
            r1 = r14
            android.graphics.Typeface r0 = androidx.core.graphics.TypefaceCompat.m39411a(r14, r15, r4, r11, r5)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            if (r9 == 0) goto L_0x0075
            if (r0 == 0) goto L_0x0072
            r9.m39597a(r0, r10)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            goto L_0x0075
        L_0x0072:
            r9.m39598a(r13, r10)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
        L_0x0075:
            return r0
        L_0x0076:
            r0 = move-exception
            java.lang.String r1 = "ResourcesCompat"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Failed to read xml resource "
            r2.append(r3)
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r1, r2, r0)
            goto L_0x00a5
        L_0x008e:
            r0 = move-exception
            java.lang.String r1 = "ResourcesCompat"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Failed to parse xml resource "
            r2.append(r3)
            r2.append(r11)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r1, r2, r0)
        L_0x00a5:
            if (r9 == 0) goto L_0x00aa
            r9.m39598a(r13, r10)
        L_0x00aa:
            return r12
        L_0x00ab:
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Resource \""
            r3.append(r5)
            java.lang.String r0 = r15.getResourceName(r4)
            r3.append(r0)
            java.lang.String r0 = "\" ("
            r3.append(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r17)
            r3.append(r0)
            java.lang.String r0 = ") is not a Font: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ResourcesCompat.m39604a(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, androidx.core.content.res.f$a, android.os.Handler, boolean):android.graphics.Typeface");
    }

    private ResourcesCompat() {
    }

    /* compiled from: ResourcesCompat.java */
    /* renamed from: androidx.core.content.res.f$b */
    /* loaded from: classes.dex */
    public static final class C0523b {
        private C0523b() {
        }

        /* renamed from: a */
        public static void m39596a(@NonNull Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                C0525b.m39594a(theme);
            } else if (Build.VERSION.SDK_INT >= 23) {
                C0524a.m39595a(theme);
            }
        }

        /* compiled from: ResourcesCompat.java */
        @RequiresApi(29)
        /* renamed from: androidx.core.content.res.f$b$b */
        /* loaded from: classes.dex */
        static class C0525b {
            private C0525b() {
            }

            /* renamed from: a */
            static void m39594a(@NonNull Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* compiled from: ResourcesCompat.java */
        @RequiresApi(23)
        /* renamed from: androidx.core.content.res.f$b$a */
        /* loaded from: classes.dex */
        static class C0524a {

            /* renamed from: a */
            private static final Object f4717a = new Object();

            /* renamed from: b */
            private static Method f4718b;

            /* renamed from: c */
            private static boolean f4719c;

            private C0524a() {
            }

            /* renamed from: a */
            static void m39595a(@NonNull Resources.Theme theme) {
                synchronized (f4717a) {
                    if (!f4719c) {
                        try {
                            f4718b = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            f4718b.setAccessible(true);
                        } catch (NoSuchMethodException e) {
                            Log.i(ResourcesCompat.f4712b, "Failed to retrieve rebase() method", e);
                        }
                        f4719c = true;
                    }
                    if (f4718b != null) {
                        try {
                            f4718b.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e2) {
                            Log.i(ResourcesCompat.f4712b, "Failed to invoke rebase() method via reflection", e2);
                            f4718b = null;
                        }
                    }
                }
            }
        }
    }
}
