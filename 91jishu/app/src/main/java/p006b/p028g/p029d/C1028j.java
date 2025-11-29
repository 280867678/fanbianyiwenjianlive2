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
import p006b.p028g.p035i.C1044b;

/* renamed from: b.g.d.j */
/* loaded from: classes.dex */
public class C1028j {

    /* renamed from: a */
    private ConcurrentHashMap<Long, C0469c.C0471b> f5533a = new ConcurrentHashMap<>();

    /* renamed from: b.g.d.j$a */
    /* loaded from: classes.dex */
    public class C1029a implements AbstractC1031c<C1044b.C1050f> {
        C1029a() {
            C1028j.this = r1;
        }

        @Override // p006b.p028g.p029d.C1028j.AbstractC1031c
        /* renamed from: c */
        public int mo21959a(C1044b.C1050f c1050f) {
            return c1050f.m21911d();
        }

        @Override // p006b.p028g.p029d.C1028j.AbstractC1031c
        /* renamed from: d */
        public boolean mo21958b(C1044b.C1050f c1050f) {
            return c1050f.m21910e();
        }
    }

    /* renamed from: b.g.d.j$b */
    /* loaded from: classes.dex */
    public class C1030b implements AbstractC1031c<C0469c.C0472c> {
        C1030b() {
            C1028j.this = r1;
        }

        @Override // p006b.p028g.p029d.C1028j.AbstractC1031c
        /* renamed from: c */
        public int mo21959a(C0469c.C0472c c0472c) {
            return c0472c.m24605e();
        }

        @Override // p006b.p028g.p029d.C1028j.AbstractC1031c
        /* renamed from: d */
        public boolean mo21958b(C0469c.C0472c c0472c) {
            return c0472c.m24604f();
        }
    }

    /* renamed from: b.g.d.j$c */
    /* loaded from: classes.dex */
    public interface AbstractC1031c<T> {
        /* renamed from: a */
        int mo21959a(T t);

        /* renamed from: b */
        boolean mo21958b(T t);
    }

    /* renamed from: a */
    private void m21973a(Typeface typeface, C0469c.C0471b c0471b) {
        long m21964j = m21964j(typeface);
        if (m21964j != 0) {
            this.f5533a.put(Long.valueOf(m21964j), c0471b);
        }
    }

    /* renamed from: f */
    private C0469c.C0472c m21968f(C0469c.C0471b c0471b, int i) {
        return (C0469c.C0472c) m21967g(c0471b.m24610a(), i, new C1030b());
    }

    /* renamed from: g */
    private static <T> T m21967g(T[] tArr, int i, AbstractC1031c<T> abstractC1031c) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        for (T t2 : tArr) {
            int abs = (Math.abs(abstractC1031c.mo21959a(t2) - i2) * 2) + (abstractC1031c.mo21958b(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    /* renamed from: j */
    private static long m21964j(Typeface typeface) {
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
    public Typeface mo21972b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c m21968f = m21968f(c0471b, i);
        if (m21968f == null) {
            return null;
        }
        Typeface m22000d = C1022d.m22000d(context, resources, m21968f.m24608b(), m21968f.m24609a(), i);
        m21973a(m22000d, c0471b);
        return m22000d;
    }

    /* renamed from: c */
    public Typeface mo21971c(Context context, CancellationSignal cancellationSignal, C1044b.C1050f[] c1050fArr, int i) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (c1050fArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(mo21966h(c1050fArr, i).m21912c());
        } catch (IOException unused) {
            inputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            Typeface mo21970d = mo21970d(context, inputStream);
            C1032k.m21957a(inputStream);
            return mo21970d;
        } catch (IOException unused2) {
            C1032k.m21957a(inputStream);
            return null;
        } catch (Throwable th2) {
            th = th2;
            inputStream2 = inputStream;
            C1032k.m21957a(inputStream2);
            throw th;
        }
    }

    /* renamed from: d */
    public Typeface mo21970d(Context context, InputStream inputStream) {
        File m21953e = C1032k.m21953e(context);
        if (m21953e == null) {
            return null;
        }
        try {
            if (C1032k.m21954d(m21953e, inputStream)) {
                return Typeface.createFromFile(m21953e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m21953e.delete();
        }
    }

    /* renamed from: e */
    public Typeface mo21969e(Context context, Resources resources, int i, String str, int i2) {
        File m21953e = C1032k.m21953e(context);
        if (m21953e == null) {
            return null;
        }
        try {
            if (C1032k.m21955c(m21953e, resources, i)) {
                return Typeface.createFromFile(m21953e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m21953e.delete();
        }
    }

    /* renamed from: h */
    public C1044b.C1050f mo21966h(C1044b.C1050f[] c1050fArr, int i) {
        return (C1044b.C1050f) m21967g(c1050fArr, i, new C1029a());
    }

    /* renamed from: i */
    public C0469c.C0471b m21965i(Typeface typeface) {
        long m21964j = m21964j(typeface);
        if (m21964j == 0) {
            return null;
        }
        return this.f5533a.get(Long.valueOf(m21964j));
    }
}
