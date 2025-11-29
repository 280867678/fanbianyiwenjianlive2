package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.graphics.l */
/* loaded from: classes.dex */
public class TypefaceCompatBaseImpl {

    /* renamed from: a */
    private static final String f3486a = "TypefaceCompatBaseImpl";

    /* renamed from: b */
    private static final int f3487b = 0;

    /* renamed from: c */
    private ConcurrentHashMap<Long, FontResourcesParserCompat.C0400b> f3488c = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TypefaceCompatBaseImpl.java */
    /* renamed from: androidx.core.graphics.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC0413a<T> {
        /* renamed from: a */
        boolean mo35592a(T t);

        /* renamed from: b */
        int mo35591b(T t);
    }

    /* renamed from: a */
    private static <T> T m35598a(T[] tArr, int i, AbstractC0413a<T> aVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = (Math.abs(aVar.mo35591b(t2) - i2) * 2) + (aVar.mo35592a(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    /* renamed from: b */
    private static long m35597b(@Nullable Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e(f3486a, "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e(f3486a, "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public FontsContractCompat.C0437c m35599a(FontsContractCompat.C0437c[] cVarArr, int i) {
        return (FontsContractCompat.C0437c) m35598a(cVarArr, i, new AbstractC0413a<FontsContractCompat.C0437c>() { // from class: androidx.core.graphics.l.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo35591b(FontsContractCompat.C0437c cVar) {
                return cVar.m35460c();
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public boolean mo35592a(FontsContractCompat.C0437c cVar) {
                return cVar.m35459d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Typeface m35603a(Context context, InputStream inputStream) {
        File a = TypefaceCompatUtil.m35590a(context);
        if (a == null) {
            return null;
        }
        try {
            if (!TypefaceCompatUtil.m35584a(a, inputStream)) {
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
    public Typeface mo35605a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.C0437c[] cVarArr, int i) {
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2 = null;
        if (cVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(m35599a(cVarArr, i).m35462a());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Typeface a = m35603a(context, inputStream);
            TypefaceCompatUtil.m35587a(inputStream);
            return a;
        } catch (IOException unused2) {
            TypefaceCompatUtil.m35587a(inputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream2 = inputStream;
            TypefaceCompatUtil.m35587a(inputStream2);
            throw th;
        }
    }

    /* renamed from: a */
    private FontResourcesParserCompat.C0401c m35600a(FontResourcesParserCompat.C0400b bVar, int i) {
        return (FontResourcesParserCompat.C0401c) m35598a(bVar.m35858a(), i, new AbstractC0413a<FontResourcesParserCompat.C0401c>() { // from class: androidx.core.graphics.l.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo35591b(FontResourcesParserCompat.C0401c cVar) {
                return cVar.m35856b();
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public boolean mo35592a(FontResourcesParserCompat.C0401c cVar) {
                return cVar.m35855c();
            }
        });
    }

    @Nullable
    /* renamed from: a */
    public Typeface mo35604a(Context context, FontResourcesParserCompat.C0400b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0401c a = m35600a(bVar, i);
        if (a == null) {
            return null;
        }
        Typeface a2 = TypefaceCompat.m35636a(context, resources, a.m35852f(), a.m35857a(), i);
        m35601a(a2, bVar);
        return a2;
    }

    @Nullable
    /* renamed from: a */
    public Typeface mo35606a(Context context, Resources resources, int i, String str, int i2) {
        File a = TypefaceCompatUtil.m35590a(context);
        if (a == null) {
            return null;
        }
        try {
            if (!TypefaceCompatUtil.m35585a(a, resources, i)) {
                return null;
            }
            return Typeface.createFromFile(a.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            a.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public FontResourcesParserCompat.C0400b m35602a(Typeface typeface) {
        long b = m35597b(typeface);
        if (b == 0) {
            return null;
        }
        return this.f3488c.get(Long.valueOf(b));
    }

    /* renamed from: a */
    private void m35601a(Typeface typeface, FontResourcesParserCompat.C0400b bVar) {
        long b = m35597b(typeface);
        if (b != 0) {
            this.f3488c.put(Long.valueOf(b), bVar);
        }
    }
}
