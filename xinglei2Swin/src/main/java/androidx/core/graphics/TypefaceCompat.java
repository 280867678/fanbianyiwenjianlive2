package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.collection.LruCache;
import androidx.core.provider.FontsContractCompat.FontInfo;
import org.apache.commons.cli.HelpFormatter;

@SuppressLint({"NewApi"})
public class TypefaceCompat {
    private static final LruCache<String, Typeface> sTypefaceCache = new LruCache(16);
    private static final TypefaceCompatBaseImpl sTypefaceCompatImpl;

    static {
        int i = VERSION.SDK_INT;
        if (i >= 29) {
            sTypefaceCompatImpl = new TypefaceCompatApi29Impl();
        } else if (i >= 28) {
            sTypefaceCompatImpl = new TypefaceCompatApi28Impl();
        } else if (i >= 26) {
            sTypefaceCompatImpl = new TypefaceCompatApi26Impl();
        } else if (i >= 24 && TypefaceCompatApi24Impl.isUsable()) {
            sTypefaceCompatImpl = new TypefaceCompatApi24Impl();
        } else if (VERSION.SDK_INT >= 21) {
            sTypefaceCompatImpl = new TypefaceCompatApi21Impl();
        } else {
            sTypefaceCompatImpl = new TypefaceCompatBaseImpl();
        }
    }

    private TypefaceCompat() {
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface findFromCache(@NonNull Resources resources, int i, int i2) {
        return (Typeface) sTypefaceCache.get(createResourceUid(resources, i, i2));
    }

    private static String createResourceUid(Resources resources, int i, int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(resources.getResourcePackageName(i));
        resources = HelpFormatter.DEFAULT_OPT_PREFIX;
        stringBuilder.append(resources);
        stringBuilder.append(i);
        stringBuilder.append(resources);
        stringBuilder.append(i2);
        return stringBuilder.toString();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @androidx.annotation.Nullable
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static android.graphics.Typeface createFromResourcesFamilyXml(@androidx.annotation.NonNull android.content.Context r7, @androidx.annotation.NonNull androidx.core.content.res.FontResourcesParserCompat.FamilyResourceEntry r8, @androidx.annotation.NonNull android.content.res.Resources r9, int r10, int r11, @androidx.annotation.Nullable androidx.core.content.res.ResourcesCompat.FontCallback r12, @androidx.annotation.Nullable android.os.Handler r13, boolean r14) {
        /*
        r1 = r8 instanceof androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry;
        if (r1 == 0) goto L_0x002c;
    L_0x0004:
        r0 = r8;
        r0 = (androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry) r0;
        r1 = 1;
        r4 = 0;
        if (r14 == 0) goto L_0x0012;
    L_0x000b:
        r5 = r0.getFetchStrategy();
        if (r5 != 0) goto L_0x0015;
    L_0x0011:
        goto L_0x0014;
    L_0x0012:
        if (r12 != 0) goto L_0x0015;
    L_0x0014:
        r4 = 1;
    L_0x0015:
        if (r14 == 0) goto L_0x001d;
    L_0x0017:
        r1 = r0.getTimeout();
        r5 = r1;
        goto L_0x001f;
    L_0x001d:
        r1 = -1;
        r5 = -1;
    L_0x001f:
        r1 = r0.getRequest();
        r0 = r7;
        r2 = r12;
        r3 = r13;
        r6 = r11;
        r0 = androidx.core.provider.FontsContractCompat.getFontSync(r0, r1, r2, r3, r4, r5, r6);
        goto L_0x0041;
    L_0x002c:
        r1 = sTypefaceCompatImpl;
        r0 = r8;
        r0 = (androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry) r0;
        r0 = r1.createFromFontFamilyFilesResourceEntry(r7, r0, r9, r11);
        if (r12 == 0) goto L_0x0041;
    L_0x0037:
        if (r0 == 0) goto L_0x003d;
    L_0x0039:
        r12.callbackSuccessAsync(r0, r13);
        goto L_0x0041;
    L_0x003d:
        r1 = -3;
        r12.callbackFailAsync(r1, r13);
    L_0x0041:
        if (r0 == 0) goto L_0x004c;
    L_0x0043:
        r1 = sTypefaceCache;
        r2 = createResourceUid(r9, r10, r11);
        r1.put(r2, r0);
    L_0x004c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompat.createFromResourcesFamilyXml(android.content.Context, androidx.core.content.res.FontResourcesParserCompat$FamilyResourceEntry, android.content.res.Resources, int, int, androidx.core.content.res.ResourcesCompat$FontCallback, android.os.Handler, boolean):android.graphics.Typeface");
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface createFromResourcesFontFile(@NonNull Context context, @NonNull Resources resources, int i, String str, int i2) {
        context = sTypefaceCompatImpl.createFromResourcesFontFile(context, resources, i, str, i2);
        if (context != null) {
            sTypefaceCache.put(createResourceUid(resources, i, i2), context);
        }
        return context;
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface createFromFontInfo(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontInfo[] fontInfoArr, int i) {
        return sTypefaceCompatImpl.createFromFontInfo(context, cancellationSignal, fontInfoArr, i);
    }

    @Nullable
    private static Typeface getBestFontFromFamily(Context context, Typeface typeface, int i) {
        typeface = sTypefaceCompatImpl.getFontFamily(typeface);
        if (typeface == null) {
            return null;
        }
        return sTypefaceCompatImpl.createFromFontFamilyFilesResourceEntry(context, typeface, context.getResources(), i);
    }

    @NonNull
    public static Typeface create(@NonNull Context context, @Nullable Typeface typeface, int i) {
        if (context != null) {
            if (VERSION.SDK_INT < 21) {
                context = getBestFontFromFamily(context, typeface, i);
                if (context != null) {
                    return context;
                }
            }
            return Typeface.create(typeface, i);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }
}
