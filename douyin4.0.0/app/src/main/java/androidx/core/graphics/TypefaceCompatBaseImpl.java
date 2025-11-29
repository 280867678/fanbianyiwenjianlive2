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
/* renamed from: androidx.core.graphics.p */
/* loaded from: classes.dex */
public class TypefaceCompatBaseImpl {

    /* renamed from: a */
    private static final String f4860a = "TypefaceCompatBaseImpl";

    /* renamed from: b */
    private static final int f4861b = 0;

    /* renamed from: c */
    private ConcurrentHashMap<Long, FontResourcesParserCompat.C0516b> f4862c = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TypefaceCompatBaseImpl.java */
    /* renamed from: androidx.core.graphics.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC0533a<T> {
        /* renamed from: a */
        boolean mo39367a(T t);

        /* renamed from: b */
        int mo39366b(T t);
    }

    /* renamed from: a */
    private static <T> T m39373a(T[] tArr, int i, AbstractC0533a<T> aVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = (Math.abs(aVar.mo39366b(t2) - i2) * 2) + (aVar.mo39367a(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    /* renamed from: b */
    private static long m39372b(@Nullable Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e(f4860a, "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e(f4860a, "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public FontsContractCompat.C0557c mo39374a(FontsContractCompat.C0557c[] cVarArr, int i) {
        return (FontsContractCompat.C0557c) m39373a(cVarArr, i, new AbstractC0533a<FontsContractCompat.C0557c>() { // from class: androidx.core.graphics.p.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo39366b(FontsContractCompat.C0557c cVar) {
                return cVar.m39228c();
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public boolean mo39367a(FontsContractCompat.C0557c cVar) {
                return cVar.m39227d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Typeface mo39378a(Context context, InputStream inputStream) {
        File a = TypefaceCompatUtil.m39365a(context);
        if (a == null) {
            return null;
        }
        try {
            if (!TypefaceCompatUtil.m39359a(a, inputStream)) {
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
    public Typeface mo39380a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.C0557c[] cVarArr, int i) {
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2 = null;
        if (cVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(mo39374a(cVarArr, i).m39230a());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Typeface a = mo39378a(context, inputStream);
            TypefaceCompatUtil.m39362a(inputStream);
            return a;
        } catch (IOException unused2) {
            TypefaceCompatUtil.m39362a(inputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream2 = inputStream;
            TypefaceCompatUtil.m39362a(inputStream2);
            throw th;
        }
    }

    /* renamed from: a */
    private FontResourcesParserCompat.C0517c m39375a(FontResourcesParserCompat.C0516b bVar, int i) {
        return (FontResourcesParserCompat.C0517c) m39373a(bVar.m39651a(), i, new AbstractC0533a<FontResourcesParserCompat.C0517c>() { // from class: androidx.core.graphics.p.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public int mo39366b(FontResourcesParserCompat.C0517c cVar) {
                return cVar.m39649b();
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public boolean mo39367a(FontResourcesParserCompat.C0517c cVar) {
                return cVar.m39648c();
            }
        });
    }

    @Nullable
    /* renamed from: a */
    public Typeface mo39379a(Context context, FontResourcesParserCompat.C0516b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0517c a = m39375a(bVar, i);
        if (a == null) {
            return null;
        }
        Typeface a2 = TypefaceCompat.m39411a(context, resources, a.m39645f(), a.m39650a(), i);
        m39376a(a2, bVar);
        return a2;
    }

    @Nullable
    /* renamed from: a */
    public Typeface mo39381a(Context context, Resources resources, int i, String str, int i2) {
        File a = TypefaceCompatUtil.m39365a(context);
        if (a == null) {
            return null;
        }
        try {
            if (!TypefaceCompatUtil.m39360a(a, resources, i)) {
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
    public FontResourcesParserCompat.C0516b m39377a(Typeface typeface) {
        long b = m39372b(typeface);
        if (b == 0) {
            return null;
        }
        return this.f4862c.get(Long.valueOf(b));
    }

    /* renamed from: a */
    private void m39376a(Typeface typeface, FontResourcesParserCompat.C0516b bVar) {
        long b = m39372b(typeface);
        if (b != 0) {
            this.f4862c.put(Long.valueOf(b), bVar);
        }
    }
}
