package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FontRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.p029h.Preconditions;

/* renamed from: androidx.core.content.res.f */
/* loaded from: classes.dex */
public final class ResourcesCompat {

    /* renamed from: a */
    private static final String f3354a = "ResourcesCompat";

    @Nullable
    /* renamed from: a */
    public static Drawable m35808a(@NonNull Resources resources, @DrawableRes int i, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 21) {
            return resources.getDrawable(i, theme);
        }
        return resources.getDrawable(i);
    }

    @Nullable
    /* renamed from: a */
    public static Drawable m35809a(@NonNull Resources resources, @DrawableRes int i, int i2, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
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
    public static int m35807b(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 23) {
            return resources.getColor(i, theme);
        }
        return resources.getColor(i);
    }

    @Nullable
    /* renamed from: c */
    public static ColorStateList m35806c(@NonNull Resources resources, @ColorRes int i, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 23) {
            return resources.getColorStateList(i, theme);
        }
        return resources.getColorStateList(i);
    }

    /* renamed from: a */
    public static float m35810a(@NonNull Resources resources, @DimenRes int i) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        if (typedValue.type == 4) {
            return typedValue.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i) + " type #0x" + Integer.toHexString(typedValue.type) + " is not valid");
    }

    @Nullable
    /* renamed from: a */
    public static Typeface m35815a(@NonNull Context context, @FontRes int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m35813a(context, i, new TypedValue(), 0, null, null, false);
    }

    /* compiled from: ResourcesCompat.java */
    /* renamed from: androidx.core.content.res.f$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0404a {
        /* renamed from: a */
        public abstract void mo14960a(int i);

        /* renamed from: a */
        public abstract void mo14959a(@NonNull Typeface typeface);

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public final void m35804a(final Typeface typeface, @Nullable Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new Runnable() { // from class: androidx.core.content.res.f.a.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC0404a.this.mo14959a(typeface);
                }
            });
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* renamed from: a */
        public final void m35805a(final int i, @Nullable Handler handler) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new Runnable() { // from class: androidx.core.content.res.f.a.2
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC0404a.this.mo14960a(i);
                }
            });
        }
    }

    /* renamed from: a */
    public static void m35812a(@NonNull Context context, @FontRes int i, @NonNull AbstractC0404a aVar, @Nullable Handler handler) throws Resources.NotFoundException {
        Preconditions.m35564a(aVar);
        if (context.isRestricted()) {
            aVar.m35805a(-4, handler);
        } else {
            m35813a(context, i, new TypedValue(), 0, aVar, handler, false);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m35814a(@NonNull Context context, @FontRes int i, TypedValue typedValue, int i2, @Nullable AbstractC0404a aVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m35813a(context, i, typedValue, i2, aVar, null, true);
    }

    /* renamed from: a */
    private static Typeface m35813a(@NonNull Context context, int i, TypedValue typedValue, int i2, @Nullable AbstractC0404a aVar, @Nullable Handler handler, boolean z) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface a = m35811a(context, resources, typedValue, i, i2, aVar, handler, z);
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
    private static android.graphics.Typeface m35811a(@androidx.annotation.NonNull android.content.Context r14, android.content.res.Resources r15, android.util.TypedValue r16, int r17, int r18, @androidx.annotation.Nullable androidx.core.content.res.ResourcesCompat.AbstractC0404a r19, @androidx.annotation.Nullable android.os.Handler r20, boolean r21) {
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
            r9.m35805a(r13, r10)
        L_0x0024:
            return r12
        L_0x0025:
            android.graphics.Typeface r1 = androidx.core.graphics.TypefaceCompat.m35632a(r15, r4, r5)
            if (r1 == 0) goto L_0x0031
            if (r9 == 0) goto L_0x0030
            r9.m35804a(r1, r10)
        L_0x0030:
            return r1
        L_0x0031:
            java.lang.String r1 = r11.toLowerCase()     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            java.lang.String r2 = ".xml"
            boolean r1 = r1.endsWith(r2)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            if (r1 == 0) goto L_0x0065
            android.content.res.XmlResourceParser r1 = r15.getXml(r4)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            androidx.core.content.res.FontResourcesParserCompat$a r2 = androidx.core.content.res.FontResourcesParserCompat.m35863a(r1, r15)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            if (r2 != 0) goto L_0x0054
            java.lang.String r0 = "ResourcesCompat"
            java.lang.String r1 = "Failed to find font-family tag"
            android.util.Log.e(r0, r1)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            if (r9 == 0) goto L_0x0053
            r9.m35805a(r13, r10)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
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
            android.graphics.Typeface r0 = androidx.core.graphics.TypefaceCompat.m35633a(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            return r0
        L_0x0065:
            r1 = r14
            android.graphics.Typeface r0 = androidx.core.graphics.TypefaceCompat.m35636a(r14, r15, r4, r11, r5)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            if (r9 == 0) goto L_0x0075
            if (r0 == 0) goto L_0x0072
            r9.m35804a(r0, r10)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
            goto L_0x0075
        L_0x0072:
            r9.m35805a(r13, r10)     // Catch: IOException -> 0x0076, XmlPullParserException -> 0x008e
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
            r9.m35805a(r13, r10)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ResourcesCompat.m35811a(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, androidx.core.content.res.f$a, android.os.Handler, boolean):android.graphics.Typeface");
    }

    private ResourcesCompat() {
    }
}
