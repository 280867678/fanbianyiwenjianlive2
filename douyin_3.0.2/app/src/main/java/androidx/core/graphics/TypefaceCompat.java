package androidx.core.graphics;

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

/* renamed from: androidx.core.graphics.g */
/* loaded from: classes.dex */
public class TypefaceCompat {

    /* renamed from: a */
    private static final TypefaceCompatBaseImpl f3449a;

    /* renamed from: b */
    private static final LruCache<String, Typeface> f3450b;

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            f3449a = new TypefaceCompatApi28Impl();
        } else if (Build.VERSION.SDK_INT >= 26) {
            f3449a = new TypefaceCompatApi26Impl();
        } else if (Build.VERSION.SDK_INT >= 24 && TypefaceCompatApi24Impl.m35624a()) {
            f3449a = new TypefaceCompatApi24Impl();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f3449a = new TypefaceCompatApi21Impl();
        } else {
            f3449a = new TypefaceCompatBaseImpl();
        }
        f3450b = new LruCache<>(16);
    }

    private TypefaceCompat() {
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m35632a(@NonNull Resources resources, int i, int i2) {
        return f3450b.m37319a((LruCache<String, Typeface>) m35630b(resources, i, i2));
    }

    /* renamed from: b */
    private static String m35630b(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m35633a(@NonNull Context context, @NonNull FontResourcesParserCompat.AbstractC0399a aVar, @NonNull Resources resources, int i, int i2, @Nullable ResourcesCompat.AbstractC0404a aVar2, @Nullable Handler handler, boolean z) {
        Typeface typeface;
        if (aVar instanceof FontResourcesParserCompat.C0402d) {
            FontResourcesParserCompat.C0402d dVar = (FontResourcesParserCompat.C0402d) aVar;
            boolean z2 = false;
            if (!z ? aVar2 == null : dVar.m35850b() == 0) {
                z2 = true;
            }
            typeface = FontsContractCompat.m35479a(context, dVar.m35851a(), aVar2, handler, z2, z ? dVar.m35849c() : -1, i2);
        } else {
            typeface = f3449a.mo35604a(context, (FontResourcesParserCompat.C0400b) aVar, resources, i2);
            if (aVar2 != null) {
                if (typeface != null) {
                    aVar2.m35804a(typeface, handler);
                } else {
                    aVar2.m35805a(-3, handler);
                }
            }
        }
        if (typeface != null) {
            f3450b.m37318a(m35630b(resources, i, i2), typeface);
        }
        return typeface;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m35636a(@NonNull Context context, @NonNull Resources resources, int i, String str, int i2) {
        Typeface a = f3449a.mo35606a(context, resources, i, str, i2);
        if (a != null) {
            f3450b.m37318a(m35630b(resources, i, i2), a);
        }
        return a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m35634a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.C0437c[] cVarArr, int i) {
        return f3449a.mo35605a(context, cancellationSignal, cVarArr, i);
    }

    @Nullable
    /* renamed from: b */
    private static Typeface m35631b(Context context, Typeface typeface, int i) {
        FontResourcesParserCompat.C0400b a = f3449a.m35602a(typeface);
        if (a == null) {
            return null;
        }
        return f3449a.mo35604a(context, a, context.getResources(), i);
    }

    @NonNull
    /* renamed from: a */
    public static Typeface m35635a(@NonNull Context context, @Nullable Typeface typeface, int i) {
        Typeface b;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (b = m35631b(context, typeface, i)) == null) ? Typeface.create(typeface, i) : b;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }
}
