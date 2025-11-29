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
/* compiled from: TypefaceCompatBaseImpl.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class p {

    /* renamed from: b  reason: collision with root package name */
    private static final String f922b = "TypefaceCompatBaseImpl";

    /* renamed from: c  reason: collision with root package name */
    private static final int f923c = 0;

    /* renamed from: a  reason: collision with root package name */
    private ConcurrentHashMap<Long, FontResourcesParserCompat.b> f924a = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypefaceCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public class a implements c<FontsContractCompat.h> {
        a() {
        }

        public int a(FontsContractCompat.h hVar) {
            return hVar.d();
        }

        public boolean b(FontsContractCompat.h hVar) {
            return hVar.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypefaceCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public class b implements c<FontResourcesParserCompat.c> {
        b() {
        }

        public int a(FontResourcesParserCompat.c cVar) {
            return cVar.e();
        }

        public boolean b(FontResourcesParserCompat.c cVar) {
            return cVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TypefaceCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public interface c<T> {
        int a(T t);

        boolean b(T t);
    }

    private static <T> T a(T[] tArr, int i, c<T> cVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = (Math.abs(cVar.a(t2) - i2) * 2) + (cVar.b(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    private static long b(@Nullable Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e(f922b, "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e(f922b, "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FontsContractCompat.h a(FontsContractCompat.h[] hVarArr, int i) {
        return (FontsContractCompat.h) a(hVarArr, i, new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Typeface a(Context context, InputStream inputStream) {
        File a2 = q.a(context);
        if (a2 == null) {
            return null;
        }
        try {
            if (!q.a(a2, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(a2.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            a2.delete();
        }
    }

    @Nullable
    public Typeface a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.h[] hVarArr, int i) {
        InputStream inputStream;
        Throwable th;
        InputStream inputStream2 = null;
        if (hVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(a(hVarArr, i).c());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Typeface a2 = a(context, inputStream);
            q.a(inputStream);
            return a2;
        } catch (IOException unused2) {
            q.a(inputStream);
            return null;
        } catch (Throwable th3) {
            th = th3;
            inputStream2 = inputStream;
            q.a(inputStream2);
            throw th;
        }
    }

    private FontResourcesParserCompat.c a(FontResourcesParserCompat.b bVar, int i) {
        return (FontResourcesParserCompat.c) a(bVar.a(), i, new b());
    }

    @Nullable
    public Typeface a(Context context, FontResourcesParserCompat.b bVar, Resources resources, int i) {
        FontResourcesParserCompat.c a2 = a(bVar, i);
        if (a2 == null) {
            return null;
        }
        Typeface a3 = j.a(context, resources, a2.b(), a2.a(), i);
        a(a3, bVar);
        return a3;
    }

    @Nullable
    public Typeface a(Context context, Resources resources, int i, String str, int i2) {
        File a2 = q.a(context);
        if (a2 == null) {
            return null;
        }
        try {
            if (!q.a(a2, resources, i)) {
                return null;
            }
            return Typeface.createFromFile(a2.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            a2.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public FontResourcesParserCompat.b a(Typeface typeface) {
        long b2 = b(typeface);
        if (b2 == 0) {
            return null;
        }
        return this.f924a.get(Long.valueOf(b2));
    }

    private void a(Typeface typeface, FontResourcesParserCompat.b bVar) {
        long b2 = b(typeface);
        if (b2 != 0) {
            this.f924a.put(Long.valueOf(b2), bVar);
        }
    }
}
