package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class TypefaceCompatBaseImpl {
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: a */
    public ConcurrentHashMap<Long, FontResourcesParserCompat.FontFamilyFilesResourceEntry> f3295a = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface StyleExtractor<T> {
        /* renamed from: a */
        boolean mo39980a(T t);

        /* renamed from: b */
        int mo39979b(T t);
    }

    /* renamed from: a */
    public static <T> T m39986a(T[] tArr, int i, StyleExtractor<T> styleExtractor) {
        int i2 = (i & 1) == 0 ? TbsListener.ErrorCode.INFO_CODE_BASE : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = (Math.abs(styleExtractor.mo39979b(t2) - i2) * 2) + (styleExtractor.mo39980a(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    /* renamed from: b */
    public static long m39985b(@Nullable Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    /* renamed from: a */
    public FontsContractCompat.FontInfo mo39987a(FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        return (FontsContractCompat.FontInfo) m39986a(fontInfoArr, i, new StyleExtractor<FontsContractCompat.FontInfo>() { // from class: androidx.core.graphics.TypefaceCompatBaseImpl.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo39979b(FontsContractCompat.FontInfo fontInfo) {
                return fontInfo.m39850d();
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public boolean mo39980a(FontsContractCompat.FontInfo fontInfo) {
                return fontInfo.m39849e();
            }
        });
    }

    /* renamed from: a */
    public Typeface mo39991a(Context context, InputStream inputStream) {
        File a = TypefaceCompatUtil.m39978a(context);
        if (a == null) {
            return null;
        }
        try {
            if (!TypefaceCompatUtil.m39971a(a, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(a.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            a.delete();
        }
    }

    @Nullable
    /* renamed from: a */
    public Typeface mo39993a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2 = null;
        if (fontInfoArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(mo39987a(fontInfoArr, i).m39851c());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Typeface a = mo39991a(context, inputStream);
            TypefaceCompatUtil.m39974a(inputStream);
            return a;
        } catch (IOException unused2) {
            TypefaceCompatUtil.m39974a(inputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream2 = inputStream;
            TypefaceCompatUtil.m39974a(inputStream2);
            throw th;
        }
    }

    /* renamed from: a */
    public final FontResourcesParserCompat.FontFileResourceEntry m39988a(FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, int i) {
        return (FontResourcesParserCompat.FontFileResourceEntry) m39986a(fontFamilyFilesResourceEntry.m40099a(), i, new StyleExtractor<FontResourcesParserCompat.FontFileResourceEntry>() { // from class: androidx.core.graphics.TypefaceCompatBaseImpl.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo39979b(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
                return fontFileResourceEntry.m40094e();
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public boolean mo39980a(FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry) {
                return fontFileResourceEntry.m40093f();
            }
        });
    }

    @Nullable
    /* renamed from: a */
    public Typeface mo39992a(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        FontResourcesParserCompat.FontFileResourceEntry a = m39988a(fontFamilyFilesResourceEntry, i);
        if (a == null) {
            return null;
        }
        Typeface a2 = TypefaceCompat.m40025a(context, resources, a.m40097b(), a.m40098a(), i);
        m39989a(a2, fontFamilyFilesResourceEntry);
        return a2;
    }

    @Nullable
    /* renamed from: a */
    public Typeface mo39994a(Context context, Resources resources, int i, String str, int i2) {
        File a = TypefaceCompatUtil.m39978a(context);
        if (a == null) {
            return null;
        }
        try {
            if (!TypefaceCompatUtil.m39972a(a, resources, i)) {
                return null;
            }
            return Typeface.createFromFile(a.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            a.delete();
        }
    }

    @Nullable
    /* renamed from: a */
    public FontResourcesParserCompat.FontFamilyFilesResourceEntry m39990a(Typeface typeface) {
        long b = m39985b(typeface);
        if (b == 0) {
            return null;
        }
        return this.f3295a.get(Long.valueOf(b));
    }

    /* renamed from: a */
    public final void m39989a(Typeface typeface, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry) {
        long b = m39985b(typeface);
        if (b != 0) {
            this.f3295a.put(Long.valueOf(b), fontFamilyFilesResourceEntry);
        }
    }
}
