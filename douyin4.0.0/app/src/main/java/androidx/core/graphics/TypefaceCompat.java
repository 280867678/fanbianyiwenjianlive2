package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.provider.FontsContractCompat;
import androidx.p013b.LruCache;

@SuppressLint({"NewApi"})
/* renamed from: androidx.core.graphics.j */
/* loaded from: classes.dex */
public class TypefaceCompat {

    /* renamed from: a */
    private static final TypefaceCompatBaseImpl f4823a;

    /* renamed from: b */
    private static final LruCache<String, Typeface> f4824b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f4823a = new TypefaceCompatApi29Impl();
        } else if (Build.VERSION.SDK_INT >= 28) {
            f4823a = new TypefaceCompatApi28Impl();
        } else if (Build.VERSION.SDK_INT >= 26) {
            f4823a = new TypefaceCompatApi26Impl();
        } else if (Build.VERSION.SDK_INT >= 24 && TypefaceCompatApi24Impl.m39399a()) {
            f4823a = new TypefaceCompatApi24Impl();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f4823a = new TypefaceCompatApi21Impl();
        } else {
            f4823a = new TypefaceCompatBaseImpl();
        }
        f4824b = new LruCache<>(16);
    }

    private TypefaceCompat() {
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m39407a(@NonNull Resources resources, int i, int i2) {
        return f4824b.m42241a((LruCache<String, Typeface>) m39405b(resources, i, i2));
    }

    /* renamed from: b */
    private static String m39405b(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m39408a(@NonNull Context context, @NonNull FontResourcesParserCompat.AbstractC0515a aVar, @NonNull Resources resources, int i, int i2, @Nullable ResourcesCompat.AbstractC0520a aVar2, @Nullable Handler handler, boolean z) {
        Typeface typeface;
        if (aVar instanceof FontResourcesParserCompat.C0518d) {
            FontResourcesParserCompat.C0518d dVar = (FontResourcesParserCompat.C0518d) aVar;
            boolean z2 = false;
            if (z) {
                if (dVar.m39643b() == 0) {
                    z2 = true;
                }
            } else if (aVar2 == null) {
                z2 = true;
            }
            typeface = FontsContractCompat.m39247a(context, dVar.m39644a(), aVar2, handler, z2, z ? dVar.m39642c() : -1, i2);
        } else {
            typeface = f4823a.mo39379a(context, (FontResourcesParserCompat.C0516b) aVar, resources, i2);
            if (aVar2 != null) {
                if (typeface != null) {
                    aVar2.m39597a(typeface, handler);
                } else {
                    aVar2.m39598a(-3, handler);
                }
            }
        }
        if (typeface != null) {
            f4824b.m42240a(m39405b(resources, i, i2), typeface);
        }
        return typeface;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m39411a(@NonNull Context context, @NonNull Resources resources, int i, String str, int i2) {
        Typeface a = f4823a.mo39381a(context, resources, i, str, i2);
        if (a != null) {
            f4824b.m42240a(m39405b(resources, i, i2), a);
        }
        return a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m39409a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.C0557c[] cVarArr, int i) {
        return f4823a.mo39380a(context, cancellationSignal, cVarArr, i);
    }

    @Nullable
    /* renamed from: b */
    private static Typeface m39406b(Context context, Typeface typeface, int i) {
        FontResourcesParserCompat.C0516b a = f4823a.m39377a(typeface);
        if (a == null) {
            return null;
        }
        return f4823a.mo39379a(context, a, context.getResources(), i);
    }

    @NonNull
    /* renamed from: a */
    public static Typeface m39410a(@NonNull Context context, @Nullable Typeface typeface, int i) {
        Typeface b;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (b = m39406b(context, typeface, i)) == null) ? Typeface.create(typeface, i) : b;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }
}
