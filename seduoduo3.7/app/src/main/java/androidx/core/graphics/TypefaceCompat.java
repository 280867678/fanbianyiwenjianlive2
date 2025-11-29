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
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.provider.FontsContractCompat;

@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class TypefaceCompat {

    /* renamed from: a */
    public static final TypefaceCompatBaseImpl f3276a;

    /* renamed from: b */
    public static final LruCache<String, Typeface> f3277b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f3276a = new TypefaceCompatApi29Impl();
        } else if (i >= 28) {
            f3276a = new TypefaceCompatApi28Impl();
        } else if (i >= 26) {
            f3276a = new TypefaceCompatApi26Impl();
        } else if (i >= 24 && TypefaceCompatApi24Impl.m40012a()) {
            f3276a = new TypefaceCompatApi24Impl();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f3276a = new TypefaceCompatApi21Impl();
        } else {
            f3276a = new TypefaceCompatBaseImpl();
        }
        f3277b = new LruCache<>(16);
    }

    /* renamed from: a */
    public static String m40021a(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    @Nullable
    /* renamed from: b */
    public static Typeface m40018b(@NonNull Resources resources, int i, int i2) {
        return f3277b.m41452b(m40021a(resources, i, i2));
    }

    /* loaded from: classes.dex */
    public static class ResourcesCallbackAdapter extends FontsContractCompat.FontRequestCallback {
        @Nullable

        /* renamed from: a */
        public ResourcesCompat.FontCallback f3278a;

        public ResourcesCallbackAdapter(@Nullable ResourcesCompat.FontCallback fontCallback) {
            this.f3278a = fontCallback;
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        /* renamed from: a */
        public void mo39847a(@NonNull Typeface typeface) {
            ResourcesCompat.FontCallback fontCallback = this.f3278a;
            if (fontCallback != null) {
                fontCallback.mo20236a(typeface);
            }
        }

        @Override // androidx.core.provider.FontsContractCompat.FontRequestCallback
        /* renamed from: a */
        public void mo39848a(int i) {
            ResourcesCompat.FontCallback fontCallback = this.f3278a;
            if (fontCallback != null) {
                fontCallback.mo20237a(i);
            }
        }
    }

    /* renamed from: a */
    public static Typeface m40020a(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }

    @Nullable
    /* renamed from: b */
    public static Typeface m40019b(Context context, Typeface typeface, int i) {
        FontResourcesParserCompat.FontFamilyFilesResourceEntry a = f3276a.m39990a(typeface);
        if (a == null) {
            return null;
        }
        return f3276a.mo39992a(context, a, context.getResources(), i);
    }

    @Nullable
    /* renamed from: a */
    public static Typeface m40022a(@NonNull Context context, @NonNull FontResourcesParserCompat.FamilyResourceEntry familyResourceEntry, @NonNull Resources resources, int i, int i2, @Nullable ResourcesCompat.FontCallback fontCallback, @Nullable Handler handler, boolean z) {
        Typeface typeface;
        if (familyResourceEntry instanceof FontResourcesParserCompat.ProviderResourceEntry) {
            FontResourcesParserCompat.ProviderResourceEntry providerResourceEntry = (FontResourcesParserCompat.ProviderResourceEntry) familyResourceEntry;
            Typeface a = m40020a(providerResourceEntry.m40090c());
            if (a != null) {
                if (fontCallback != null) {
                    fontCallback.m40073a(a, handler);
                }
                return a;
            }
            typeface = FontsContractCompat.m39858a(context, providerResourceEntry.m40091b(), i2, !z ? fontCallback == null : providerResourceEntry.m40092a() == 0, z ? providerResourceEntry.m40089d() : -1, ResourcesCompat.FontCallback.m40072a(handler), new ResourcesCallbackAdapter(fontCallback));
        } else {
            typeface = f3276a.mo39992a(context, (FontResourcesParserCompat.FontFamilyFilesResourceEntry) familyResourceEntry, resources, i2);
            if (fontCallback != null) {
                if (typeface != null) {
                    fontCallback.m40073a(typeface, handler);
                } else {
                    fontCallback.m40074a(-3, handler);
                }
            }
        }
        if (typeface != null) {
            f3277b.m41454a(m40021a(resources, i, i2), typeface);
        }
        return typeface;
    }

    @Nullable
    /* renamed from: a */
    public static Typeface m40025a(@NonNull Context context, @NonNull Resources resources, int i, String str, int i2) {
        Typeface a = f3276a.mo39994a(context, resources, i, str, i2);
        if (a != null) {
            f3277b.m41454a(m40021a(resources, i, i2), a);
        }
        return a;
    }

    @Nullable
    /* renamed from: a */
    public static Typeface m40023a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        return f3276a.mo39993a(context, cancellationSignal, fontInfoArr, i);
    }

    @NonNull
    /* renamed from: a */
    public static Typeface m40024a(@NonNull Context context, @Nullable Typeface typeface, int i) {
        Typeface b;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (b = m40019b(context, typeface, i)) == null) ? Typeface.create(typeface, i) : b;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }
}
