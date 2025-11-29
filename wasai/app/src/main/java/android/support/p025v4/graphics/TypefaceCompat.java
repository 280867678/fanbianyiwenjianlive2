package android.support.p025v4.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.support.p025v4.content.p030a.FontResourcesParserCompat;
import android.support.p025v4.content.p030a.ResourcesCompat;
import android.support.p025v4.p031d.FontsContractCompat;
import android.support.p025v4.p033f.LruCache;

/* renamed from: android.support.v4.graphics.c */
/* loaded from: classes.dex */
public class TypefaceCompat {

    /* renamed from: a */
    private static final TypefaceCompatBaseImpl f2102a;

    /* renamed from: b */
    private static final LruCache<String, Typeface> f2103b;

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            f2102a = new TypefaceCompatApi28Impl();
        } else if (Build.VERSION.SDK_INT >= 26) {
            f2102a = new TypefaceCompatApi26Impl();
        } else if (Build.VERSION.SDK_INT >= 24 && TypefaceCompatApi24Impl.m24169a()) {
            f2102a = new TypefaceCompatApi24Impl();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f2102a = new TypefaceCompatApi21Impl();
        } else {
            f2102a = new TypefaceCompatBaseImpl();
        }
        f2103b = new LruCache<>(16);
    }

    /* renamed from: a */
    public static Typeface m24211a(Resources resources, int i, int i2) {
        return f2103b.m24295a((LruCache<String, Typeface>) m24210b(resources, i, i2));
    }

    /* renamed from: b */
    private static String m24210b(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    /* renamed from: a */
    public static Typeface m24212a(Context context, FontResourcesParserCompat.AbstractC0311a aVar, Resources resources, int i, int i2, ResourcesCompat.AbstractC0316a aVar2, Handler handler, boolean z) {
        Typeface typeface;
        if (aVar instanceof FontResourcesParserCompat.C0314d) {
            FontResourcesParserCompat.C0314d dVar = (FontResourcesParserCompat.C0314d) aVar;
            boolean z2 = false;
            if (!z ? aVar2 == null : dVar.m24432b() == 0) {
                z2 = true;
            }
            typeface = FontsContractCompat.m24373a(context, dVar.m24433a(), aVar2, handler, z2, z ? dVar.m24431c() : -1, i2);
        } else {
            typeface = f2102a.mo24149a(context, (FontResourcesParserCompat.C0312b) aVar, resources, i2);
            if (aVar2 != null) {
                if (typeface != null) {
                    aVar2.m24417a(typeface, handler);
                } else {
                    aVar2.m24418a(-3, handler);
                }
            }
        }
        if (typeface != null) {
            f2103b.m24294a(m24210b(resources, i, i2), typeface);
        }
        return typeface;
    }

    /* renamed from: a */
    public static Typeface m24214a(Context context, Resources resources, int i, String str, int i2) {
        Typeface a = f2102a.mo24151a(context, resources, i, str, i2);
        if (a != null) {
            f2103b.m24294a(m24210b(resources, i, i2), a);
        }
        return a;
    }

    /* renamed from: a */
    public static Typeface m24213a(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C0335b[] bVarArr, int i) {
        return f2102a.mo24150a(context, cancellationSignal, bVarArr, i);
    }
}
