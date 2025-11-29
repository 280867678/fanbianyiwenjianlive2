package p006b.p028g.p029d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.p005d.C0469c;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import p006b.p028g.p035i.C1052b;

/* renamed from: b.g.d.j */
/* loaded from: classes.dex */
public class C1036j {

    /* renamed from: a */
    private ConcurrentHashMap<Long, C0469c.C0471b> f5518a = new ConcurrentHashMap<>();

    /* renamed from: b.g.d.j$a */
    /* loaded from: classes.dex */
    public class C1037a implements AbstractC1039c<C1052b.C1058f> {
        C1037a() {
            C1036j.this = r1;
        }

        @Override // p006b.p028g.p029d.C1036j.AbstractC1039c
        /* renamed from: c */
        public int mo23004a(C1052b.C1058f c1058f) {
            return c1058f.m22956d();
        }

        @Override // p006b.p028g.p029d.C1036j.AbstractC1039c
        /* renamed from: d */
        public boolean mo23003b(C1052b.C1058f c1058f) {
            return c1058f.m22955e();
        }
    }

    /* renamed from: b.g.d.j$b */
    /* loaded from: classes.dex */
    public class C1038b implements AbstractC1039c<C0469c.C0472c> {
        C1038b() {
            C1036j.this = r1;
        }

        @Override // p006b.p028g.p029d.C1036j.AbstractC1039c
        /* renamed from: c */
        public int mo23004a(C0469c.C0472c c0472c) {
            return c0472c.m25640e();
        }

        @Override // p006b.p028g.p029d.C1036j.AbstractC1039c
        /* renamed from: d */
        public boolean mo23003b(C0469c.C0472c c0472c) {
            return c0472c.m25639f();
        }
    }

    /* renamed from: b.g.d.j$c */
    /* loaded from: classes.dex */
    public interface AbstractC1039c<T> {
        /* renamed from: a */
        int mo23004a(T t);

        /* renamed from: b */
        boolean mo23003b(T t);
    }

    /* renamed from: a */
    private void m23018a(Typeface typeface, C0469c.C0471b c0471b) {
        long m23009j = m23009j(typeface);
        if (m23009j != 0) {
            this.f5518a.put(Long.valueOf(m23009j), c0471b);
        }
    }

    /* renamed from: f */
    private C0469c.C0472c m23013f(C0469c.C0471b c0471b, int i) {
        return (C0469c.C0472c) m23012g(c0471b.m25645a(), i, new C1038b());
    }

    /* renamed from: g */
    private static <T> T m23012g(T[] tArr, int i, AbstractC1039c<T> abstractC1039c) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        for (T t2 : tArr) {
            int abs = (Math.abs(abstractC1039c.mo23004a(t2) - i2) * 2) + (abstractC1039c.mo23003b(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    /* renamed from: j */
    private static long m23009j(Typeface typeface) {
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

    /* renamed from: b */
    public Typeface mo23017b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c m23013f = m23013f(c0471b, i);
        if (m23013f == null) {
            return null;
        }
        Typeface m23045d = C1030d.m23045d(context, resources, m23013f.m25643b(), m23013f.m25644a(), i);
        m23018a(m23045d, c0471b);
        return m23045d;
    }

    /* renamed from: c */
    public Typeface mo23016c(Context context, CancellationSignal cancellationSignal, C1052b.C1058f[] c1058fArr, int i) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (c1058fArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(mo23011h(c1058fArr, i).m22957c());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            Typeface mo23015d = mo23015d(context, inputStream);
            C1040k.m23002a(inputStream);
            return mo23015d;
        } catch (IOException unused2) {
            C1040k.m23002a(inputStream);
            return null;
        } catch (Throwable th2) {
            th = th2;
            inputStream2 = inputStream;
            C1040k.m23002a(inputStream2);
            throw th;
        }
    }

    /* renamed from: d */
    public Typeface mo23015d(Context context, InputStream inputStream) {
        File m22998e = C1040k.m22998e(context);
        if (m22998e == null) {
            return null;
        }
        try {
            if (C1040k.m22999d(m22998e, inputStream)) {
                return Typeface.createFromFile(m22998e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m22998e.delete();
        }
    }

    /* renamed from: e */
    public Typeface mo23014e(Context context, Resources resources, int i, String str, int i2) {
        File m22998e = C1040k.m22998e(context);
        if (m22998e == null) {
            return null;
        }
        try {
            if (C1040k.m23000c(m22998e, resources, i)) {
                return Typeface.createFromFile(m22998e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m22998e.delete();
        }
    }

    /* renamed from: h */
    public C1052b.C1058f mo23011h(C1052b.C1058f[] c1058fArr, int i) {
        return (C1052b.C1058f) m23012g(c1058fArr, i, new C1037a());
    }

    /* renamed from: i */
    public C0469c.C0471b m23010i(Typeface typeface) {
        long m23009j = m23009j(typeface);
        if (m23009j == 0) {
            return null;
        }
        return this.f5518a.get(Long.valueOf(m23009j));
    }
}
