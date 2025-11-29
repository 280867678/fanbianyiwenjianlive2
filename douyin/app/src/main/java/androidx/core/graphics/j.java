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
import androidx.core.content.res.f;
import androidx.core.provider.FontsContractCompat;
import b.b.g;

/* compiled from: TypefaceCompat.java */
@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private static final p f918a;

    /* renamed from: b  reason: collision with root package name */
    private static final g<String, Typeface> f919b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f918a = new o();
        } else if (i >= 28) {
            f918a = new n();
        } else if (i >= 26) {
            f918a = new m();
        } else if (i >= 24 && l.a()) {
            f918a = new l();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f918a = new k();
        } else {
            f918a = new p();
        }
        f919b = new g<>(16);
    }

    private j() {
    }

    private static String a(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface b(@NonNull Resources resources, int i, int i2) {
        return f919b.b((g<String, Typeface>) a(resources, i, i2));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface a(@NonNull Context context, @NonNull FontResourcesParserCompat.a aVar, @NonNull Resources resources, int i, int i2, @Nullable f.a aVar2, @Nullable Handler handler, boolean z) {
        Typeface typeface;
        if (aVar instanceof FontResourcesParserCompat.d) {
            FontResourcesParserCompat.d dVar = (FontResourcesParserCompat.d) aVar;
            boolean z2 = false;
            if (!z ? aVar2 == null : dVar.a() == 0) {
                z2 = true;
            }
            typeface = FontsContractCompat.a(context, dVar.b(), aVar2, handler, z2, z ? dVar.c() : -1, i2);
        } else {
            typeface = f918a.a(context, (FontResourcesParserCompat.b) aVar, resources, i2);
            if (aVar2 != null) {
                if (typeface != null) {
                    aVar2.a(typeface, handler);
                } else {
                    aVar2.a(-3, handler);
                }
            }
        }
        if (typeface != null) {
            f919b.a(a(resources, i, i2), typeface);
        }
        return typeface;
    }

    @Nullable
    private static Typeface b(Context context, Typeface typeface, int i) {
        FontResourcesParserCompat.b a2 = f918a.a(typeface);
        if (a2 == null) {
            return null;
        }
        return f918a.a(context, a2, context.getResources(), i);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface a(@NonNull Context context, @NonNull Resources resources, int i, String str, int i2) {
        Typeface a2 = f918a.a(context, resources, i, str, i2);
        if (a2 != null) {
            f919b.a(a(resources, i, i2), a2);
        }
        return a2;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.h[] hVarArr, int i) {
        return f918a.a(context, cancellationSignal, hVarArr, i);
    }

    @NonNull
    public static Typeface a(@NonNull Context context, @Nullable Typeface typeface, int i) {
        Typeface b2;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (b2 = b(context, typeface, i)) == null) ? Typeface.create(typeface, i) : b2;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }
}
